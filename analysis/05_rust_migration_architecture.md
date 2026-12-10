# 05. Аналіз архітектури для переписування на Rust (зі збереженням UX)

Оцінка побудована на фактичній будові `com.kursx.smartbook` ([00_overview.md](file:///Users/neko/Documents/PlatformIO/Projects/freeBook/analysis/00_overview.md) – [04_native_and_sdk_stack.md](file:///Users/neko/Documents/PlatformIO/Projects/freeBook/analysis/04_native_and_sdk_stack.md)).

## 1. Що формує оригінальний UX Smart Book
1. **Читалка по абзацах/сегментах (`ReaderViewController`, `ParagraphReaderAdapter`):**
   - Два режими перегляду: вертикальний скрол (`ScrollLayoutManager`) і посторінковий (`PagesLayoutManager` + `PagerSnapHelper`).
   - Інтелектуальна сегментація розділів (`ChapterSplitter` + мовні правила `Splitter`, мін. поріг `25` символів, кешування меж у БД).
   - Паралельне відображення оригіналу та перекладу (`SbParagraph`: `from`, `to`, `img`).
2. **Миттєвий переклад без виходу з книги (`BottomTranslationLayout` / `TopTranslationLayout`):**
   - Тап по окремому слову або виділення фрази; підсвітка слова; нижня шторка з миттєвим кешем, вибором провайдера, попередніми мовами та швидким збереженням картки слова (`WordCardManagerButtonControllerImpl`).
3. **Словник, відомі слова та статистика (`cards/`, `dictionary/`, `statistics/`):**
   - Облік відомих слів (`KnownWordsQueries`), виділень у тексті (`EmphasisQueries`), часу та швидкості читання (`ReadingTimeV2Queries`, `BookStatisticsQueries`), експорт карток.
4. **Озвучення TTS (`SpeakingControllerImpl`):**
   - Озвучування по поточній позиції (`SpeakingPosition`) з послідовним переходом по сегментах.

---

## 2. Межа розділення: що в Rust, а що в нативному UI

| Шар | Чи переносити в Rust | Обґрунтування та рекомендований стек |
| :--- | :---: | :--- |
| **Моделі книги, закладок, карток** | **Так** (`core-model`) | Чисті структури (`BookMeta`, `Chapter`, `Paragraph`, `WordToken`, `Bookmark`, `WordCard`) з `serde`. |
| **Парсери форматів (`.fb2`, `.epub`, `.txt`, `.sb`/`.sb2`)** | **Так** (`core-parsers`) | `quick-xml` + `zip` + `encoding_rs` замінюють `FictionBook` (SAX/DOM) і `epublib`: у рази менше споживання RAM на великих файлах. |
| **Сегментація тексту (`ChapterSplitter`, токенізація слів)** | **Так** (`core-text`) | `unicode-segmentation` + regex/правила скорочень для мов, нормалізація слів, точний підрахунок `wordsCount`. |
| **Локальна БД та FTS-пошук** | **Так** (`core-storage`) | `rusqlite` (SQLite + FTS5) як єдина заміна `SmartBookDatabase` (SQLDelight) + старого `DatabaseHelper`. |
| **Оркестратор перекладу та HTTP-роутинг** | **Так** (`core-translation`) | `tokio` + `reqwest`: локальний кеш БД -> локальний словник -> черга фолбеків (Google direct, Reverso, DeepL/OpenAI/Claude/OpenRouter BYOK) із трекінгом затримок. |
| **Офлайн ML-переклад** | **Частково** | На мобілці можна викликати системний/MLKit через FFI-колбек або підключити нативний Rust/C++ рушій (`ctranslate2`/`ort` + локальні словники StarDict/SQLite). |
| **Екранний рендеринг тексту, скрол, пагінація під шрифт** | **Ні (UI)** | Перенос рядків (`TextMeasurer`/`StaticLayout` на Android, `TextKit` на iOS) залежить від системних шрифтів, DPI й кеглю; Rust дає абзаци + масив офсетів слів (`WordSpan`), UI міряє та малює сторінки. |
| **TTS, файловий пікер, системний `PROCESS_TEXT`, Anki** | **Ні (UI/OS)** | Системні API ОС; Rust керує лише чергою сегментів і станом відтворення. |
| **10+ рекламних / трекінгових SDK** | **Викинути** | У власному переписуванні не потрібні (`AppLovin`, `Pangle`, `Mintegral`, `Group-IB`, `AppMetrica` тощо). |

---

## 3. Цільова архітектура (Cargo Workspace + UniFFI)

```text
smartbook-rust/
├── crates/
│   ├── core-model/        # Доменні типи: Book, Chapter, Paragraph, WordSpan, Direction, Card
│   ├── core-parsers/      # Парсери FB2, EPUB, TXT, SB/SB2 + визначення кодування
│   ├── core-text/         # ChapterSplitter, токенізатор слів, нормалізація для словника
│   ├── core-storage/      # SQLite (rusqlite) + міграції (таблиці за зразком SmartBookDatabase)
│   ├── core-translation/  # TranslationOrchestrator, кеш, провайдери (Google, Reverso, DeepL, LLM)
│   ├── core-app/          # Use-cases / state-машини (ReaderSession, Library, Dictionary, Stats)
│   └── core-ffi/          # UniFFI-контракт -> Kotlin (Android) / Swift (iOS) / Desktop
└── apps/
    └── android-compose/   # Тонкий Jetpack Compose UI (Library, Reader + BottomSheet, Dictionary)
```

---

## 4. З чого почати: покроковий порядок (без ризику «вічного рефакторингу»)

1. **Крок 1 — `core-model` + `core-parsers` + `core-text` (CLI-перевірка за 1-й спринт):**
   - Реалізувати парсинг `.fb2` та `.epub` в уніфіковане дерево `Book` (`chapters` + `paragraphs`) та мовний `ChapterSplitter` + токенізатор слів.
   - Покрити тестами на реальних книгах; перевірити швидкість і споживання пам'яті через CLI.
2. **Крок 2 — `core-storage` (SQLite) + базовий `ReaderSession`:**
   - Перенести ключові таблиці з `SmartBookDatabase` / `DatabaseHelper` (`books`, `bookmarks`, `known_words`, `dictionary_cards`, `text_translation`, `offline_translation`, `reading_time`, `emphasis`).
   - Зробити потокову/ліниву підгрузку розділу (`get_chapter(book_id, chapter_path)`), щоб книга будь-якого розміру відкривалася миттєво.
3. **Крок 3 — `core-translation`:**
   - Реалізувати чергу перекладу: локальний кеш SQLite → локальний словник → прямі мережеві провайдери (Google `translate_a/single`, Reverso, BYOK DeepL/LLM) з таймаутами та фолбеком.
4. **Крок 4 — `core-ffi` (`UniFFI`) + вертикальний зріз UI на Jetpack Compose:**
   - Підключити `core-ffi` у мінімальний Android-проєкт на Jetpack Compose:
     - Список книг + імпорт (`SAF`).
     - Екран читалки (`LazyColumn` для скрол-режиму + `HorizontalPager` для сторінкового), клікабельні слова через `AnnotatedString`, `ModalBottomSheet` перекладу (максимально близький до `BottomTranslationLayout`).
5. **Крок 5 — UX-паритет:**
   - Паралельні тексти (`from`/`to`), підсвітка відомих слів, екран словника/карток, TTS-читач із автопереходом по сегментах, статистика читання.
