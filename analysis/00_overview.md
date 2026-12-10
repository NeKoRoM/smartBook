# 00. Загальний огляд архітектури Smart Book (`com.kursx.smartbook` v3.4)

Аналіз виконано статично на базі декодованого маніфесту/ресурсів (`out/apktool-meta/`) та декомпільованих Kotlin/Java-модулів (`out/jadx/sources/com/kursx/`).

## Ключові характеристики
- **Застосунок:** `com.kursx.smartbook` (`versionName=3.4`, `versionCode=1324`, `minSdk=21`, `targetSdk=34`).
- **Архітектурний стиль:** багатомодульний проєкт (понад 45 Gradle-модулів) із модулями `shared` (Kotlin Multiplatform + JetBrains Compose Resources), класичним Android UI (`Fragment`/`Activity` + `ViewBinding` + `RecyclerView`/`ViewPager2`) та новими екранами/віджетами на **Jetpack Compose `1.7.2` + Material 3**.
- **Dependency Injection:** гібрид **Dagger Hilt** (`@HiltAndroidApp` у `SmartBook`) + **Koin** (`KoinInitializer`, `KoinAppComponent` для шару `shared`).
- **Персистентність:** міграція з класичного `SQLiteDatabase`/`DatabaseHelper` (`com.kursx.smartbook.db`) на типізовану схему **SQLDelight** (`com.kursx.smartbook.database.SmartBookDatabase`, `11` наборів запитів `tables.*`) + `DataStore Preferences` + `Room`.
- **Читалка та переклад:** єдина абстракція `BookTextProvider` / `BookLoader` для форматів `.sb`, `.sb2` (ZIP з паралельними перекладами `.sbt` та зображеннями), `.fb2` (`com.kursx.fb2.FictionBook`), `.epub` (`nl.siegmann.epublib`) і `.txt`. Багатосервісний перекладач (`TranslationManager`) поєднує офлайн ML Kit (`libtranslate_jni.so`, `liblanguage_id_l2c_jni.so`), власний бекенд (`Backends` + `ServerImpl`), сторонні словники (Google, Yandex, Reverso, Oxford, DeepL) та LLM-провайдери (ChatGPT, Claude, OpenRouter).

## Схема взаємодії шарів

```mermaid
flowchart TD
    UI["UI Layer: Activities, Fragments, Compose (home_new, reader, books, parallator)"]
    Nav["Navigation: AppRouter, DeepLinkHandler, BottomSheetManagerImpl"]
    DI["DI Bridge: Hilt (@HiltAndroidApp) -> KoinInitializer -> KoinAppComponent"]
    Reader["Reader & Text Engine: ReaderViewController, BookTextProviderCreator, Adapters"]
    Parsers["Format Loaders: SBLoader, SBZipLoader, FB2Loader, EpubLoader, TxtBookTextProvider"]
    Trans["Translation Engine: TranslationManager, GoogleOfflineTranslator, AI/API Translators"]
    DB["Persistence: SQLDelight (SmartBookDatabase) + Legacy DBHelper + DataStore"]
    Net["Network: Backends, TranslatorApiProvider, Retrofit2 + OkHttp3 + Kotlinx/Gson"]

    UI --> Nav
    UI --> Reader
    UI --> Trans
    DI --> UI
    DI --> Trans
    DI --> Net
    Reader --> Parsers
    Reader --> DB
    Trans --> DB
    Trans --> Net
```

## Зміст папки `analysis/`
1. [01_manifest_and_components.md](file:///Users/neko/Documents/PlatformIO/Projects/freeBook/analysis/01_manifest_and_components.md) — `AndroidManifest.xml`, точки входу, deep links, сервіси, віджети, `<queries>` та дозволи.
2. [02_packages_and_modules.md](file:///Users/neko/Documents/PlatformIO/Projects/freeBook/analysis/02_packages_and_modules.md) — карта модулів, гібридний DI (Hilt + Koin), UI/навігація, мережевий шар та архітектура перекладу.
3. [03_data_and_book_formats.md](file:///Users/neko/Documents/PlatformIO/Projects/freeBook/analysis/03_data_and_book_formats.md) — пайплайн завантаження та парсингу книг (`.sb`, `.sb2`, `.fb2`, `.epub`, `.txt`), модель `SB`/`Chapter`/`SbParagraph` і будова баз даних.
4. [04_native_and_sdk_stack.md](file:///Users/neko/Documents/PlatformIO/Projects/freeBook/analysis/04_native_and_sdk_stack.md) — нативні `.so` бібліотеки (JNI-експорти), версії AndroidX/Jetpack і сторонні SDK.
