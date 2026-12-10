# 03. Формати книг, парсери та база даних

Джерело: `out/jadx/sources/com/kursx/smartbook/book/text/`, `load/`, `shared/model/`, `database/`, `p211db/`.

## 1. Підтримувані формати та пайплайн завантаження

Вхідна точка імпорту — `LoadActivity` + підкласи `BookLoader`:

| Формат | Loader (`load/*`) | TextProvider (`book/text/*`) | Базовий парсер / бібліотека |
| :--- | :--- | :--- | :--- |
| `.fb2` / `.fb2.zip` | `FB2Loader` | `Fb2BookTextProvider` | Власний XML-парсер `com.kursx.fb2.FictionBook` (`SAX` / DOM) |
| `.epub` | `EpubLoader` | `EpubBookTextProvider` | `nl.siegmann.epublib.epub.EpubFileReader` + `net.sf.jazzlib.ZipFile` |
| `.txt` | `LoadActivity` / `Txt` | `TxtBookTextProvider` | Потокове розбиття на розділи (`ChapterSplitter`) |
| `.sb` | `SBLoader` | `SBBookTextProvider` | Внутрішній формат Smart Book (`SBSecurity` -> JSON-модель `SB`) |
| `.sb2` | `SBZipLoader` | `SB2BookTextProvider` | ZIP-архів (`net.lingala.zip4j.core.ZipFile`) із `.sb`, паралельними перекладами `/sbt/*.sbt` та ілюстраціями `/img/*` |

### Уніфікований доступ під час читання
- `BookTextProviderCreator.m100298a(bookEntity, filesManager, dbHelper)` обирає потрібний `BookTextProvider` за розширенням файлу або прапорцем `bookEntity.getIsWrapped()`.
- **Модель книги (`com.kursx.smartbook.shared.model.*`):**
  - `SB` (`C15665SB`): `name`, `author`, `direction` (наприклад, `"en-ru"`), `level`, `hash`, `filename`, `version`, `wrapped`, `langs: List<Lang>`, `chapters: ArrayList<Chapter>`, `config: String?`.
  - `BookConfig` / `ChapterConfig`: серіалізована JSON-конфігурація дерева розділів (кількість слів у розділі, вкладені підрозділи, шляхи на кшталт `"0/1"`).
  - `Chapter`: `chapterName`, `chapterDescription`, ієрархія `chapters` і `paragraphs: ArrayList<SbParagraph>`.
  - `SbParagraph`: `from` (`@SerializedName("en")`), `to` (`@SerializedName("ru")`), `img` (`@SerializedName("img")`).

### Структура `.sb2` (`SBZipLoader`)
При імпорті `.sb2` архів розпаковується у каталог книг `FilesManager.getDirectoriesManager().getBooksDirectory()`:
1. Основний файл книги (`*.sb`) декодується в об'єкт `Sb2` через `SBSecurity`.
2. Обкладинка (`*.jpg`) переноситься в директорію обкладинок.
3. Файли перекладів з `/sbt/*.sbt` розкладаються по мовних піддиректоріях (`directoriesManager.m101096n(activity, lang)`).
4. Зображення з `/img/` переносяться у директорію медіафайлів конкретної книги.

---

## 2. Архітектура бази даних (подвійний шар + міграції)

У кодовій базі співіснують два шари БД, що відображає перехід на Kotlin Multiplatform (`SQLDelight`):

1. **Новий шар (`com.kursx.smartbook.database` — SQLDelight `SmartBookDatabase`):**
   - `Delight*Dao` реалізації поверх згенерованих SQLDelight-запитів `tables.*`:
     - `BookStatisticsQueries` — прогрес і статистика прочитаного по книгах.
     - `ReadingTimeV2Queries` — час читання (використовується для синхронізації через `/statistics/time`).
     - `KnownWordsQueries` — вивчені / відомі слова користувача.
     - `OfflineTranslationQueries`, `TextTranslationQueries` — локальний кеш перекладів слів і речень.
     - `RecommendationQueries` — рекомендації та частотність перекладених слів.
     - `EmphasisQueries` — текстові виділення / нотатки у книгах.
     - `DividingQueries` — користувацьке розбиття / межі.
     - `NotTranslatableQueries` — винятки слів, що не потребують перекладу.
     - `NotificationQueries`, `RewordReferenceQueries`.

2. **Історичний Android-шар (`com.kursx.smartbook.db` — `DatabaseHelper`):**
   - Керує таблицями книг (`BooksDao` / `BookEntity`), закладок (`BookmarksDao` / `Bookmark`), словника/карток (`WordsDao` / `DictionaryCard`), мов книги (`LangEntity`) і вбудованих словників (`RelDao`, `SBRelDao`, `SDRelDao`).
   - Містить класи міграції даних між версіями (`Migrations`, `OldDBImport`, `NewDBImport`, `OfflineTranslationMigration`).
