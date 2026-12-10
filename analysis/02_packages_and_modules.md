# 02. Модулі, DI, UI та мережева архітектура

Джерело: `out/jadx/sources/com/kursx/smartbook/` та `out/jadx/sources/com/kursx/`.

## 1. Модульна декомпозиція проєкту

За окремими `R.java` / `BuildConfig.java` та Kotlin-метаданими проєкт розбитий на ~47 Gradle-модулів:
- **Core / Shared KMP & Resources:** `shared` (`shared_release`), `common`, `entities`, `prefs`, `res`, `strings`, `colors`, `drawables`.
- **Persistence:** `database` (`database_release`, SQLDelight), `db` (`db_release`, SQLite `DatabaseHelper` + DAO + міграції).
- **Networking & Translation:** `server` (`server_release`), `server/impl`, `translation` (`translation_release`), `offline`, `dictionary`.
- **Book Parsing & Reader:** `book/text` (`book-text_release`), `com.kursx.fb2`, `epub`, `fb`, `load` (`load_release`), `reader`, `chapters`, `parallator`, `export`, `imports`.
- **UI Features:** `home`, `home_new` (Compose-віджети для головного екрана), `books`, `cards`, `search`, `statistics`, `store`, `settings`, `onboarding`, `faq`, `news`, `sharing`, `widgets`, `known_words`, `words/count`, `auth`, `trial`, `ads`, `files`.
- **Device-Specific:** `onyx/impl` (`EInkApi`, `EInkImpl`, `OnyxBoox` для E-Ink пристроїв Onyx).

---

## 2. Ініціалізація та гібридний DI (`Hilt` + `Koin`)

1. **`SmartBook` (`@HiltAndroidApp`, `MultiDexApplication`, `Configuration.Provider`):**
   - Ініціалізує `FirebaseApp` та отримує FCM-токен (`FirebaseToken`).
   - Викликає `KoinInitializer` (`com.kursx.smartbook.di.KoinInitializer`), який передає Hilt `dagger.Lazy<...>` залежності (`EncrDataImpl`, `Preferences`, `RegionManagerImpl`, `EInkApi`, `LanguageStorage`, `DeviceIds`, `AnalyticsImpl`, `PurchasesChecker`, `FirebaseRemoteConfig`, `Api`, `ActivateTrialUseCaseImpl`) у **Koin** (`KoinAppComponent`) для модулів `shared`.
   - Ініціалізує `DBComponent` (SQLDelight) через ліниву властивість `dbComponent`.
   - Запускає міграції (`Migrations`) та початкове завантаження (`AppDataLoader`).
   - Налаштовує `WorkManager` через `HiltWorkerFactory`.
2. **Hilt-модулі (`com.kursx.smartbook.di.module.*`):**
   - `ApplicationModule`, `ActivityModule`, `CoroutinesDispatchersModule`, `DBModule`, `ServerModule`, `OnyxModule`, `WorkManagerModule`, `AndroidModule`.

---

## 3. UI, навігація та E-Ink підтримка

- **Головний контейнер:** `MainActivity` + `MainHostFragment` (використовує `FragmentMainHostBinding` через `ViewBindingProperty`, `NavHostFragment` + `BottomNavigationView` із обробкою `WindowInsets` через `SoftKeysPanel`).
- **Навігація та deep links:** `AppRouter` (`navigation/AppRouter.java`), `DeepLinkHandler`, `BottomSheetManagerImpl`.
- **Гібридний UI:**
  - Складні екрани читалки та редактора (`ReaderActivity`, `ReaderViewController`, `ParallatorActivity`) побудовані на XML + `ViewBinding` + спеціалізованих `RecyclerView`/`ViewPager` адаптерах (`ParagraphReaderAdapter`, `FB2ReaderAdapter`, `EpubParagraphReaderAdapter`).
  - Нові UI-блоки (`home_new/*Kt.java`: `ExpandItemKt`, `FirstDayTrialWidgetKt`, `RateAppWidgetKt`, `SiteItemKt` та ресурси в `assets/composeResources/`) написані на **Jetpack Compose + Compose Multiplatform Resources**.
  - `ReaderViewController` інтегрує `SpeakingControllerImpl` (TTS-озвучення по абзацах/позиціях), `TranslateButtonController`, `ActionModeCallback` (виділення тексту) та `ReadingTimeInteractor` (трекінг часу і кліків).

---

## 4. Мережевий шар та архітектура перекладу

- **Відмовостійкий роутинг бекендів (`Backends` + `TranslatorApiProvider`):**
  - `Backends` тримає список доменів із `FirebaseRemoteConfig`, вимірює затримку (`PingApi`) і кешує пінги у `Preferences` (`SBKey.PING`), автоматично перемикаючись між дзеркалами у `ServerImpl` при мережевих помилках.
  - `ServerModule` та `TranslatorApiProvider` створюють клієнти **Retrofit 2 + OkHttp3** (з конвертерами `Gson`, `Scalars`, `Kotlinx Serialization`, адаптером `RxJava2` та інтерсепторами `Interceptors`).
- **Ключові API-інтерфейси (`com.kursx.smartbook.server.api.*`):**
  - `Api`: синхронізація статистики (`POST statistics/time`, `GET statistics/top`), генерація/робота з `.sb2` (`GET sb2`), завантаження/синхронізація виділень (`emphasis`), шаринг (`GET sharing/{sharing}`), розіграші (`raffles`), платежі (`GET payments/create`), фідбек.
  - `TranslationApi` та окремі провайдери: Google (`GoogleWordTranslator`, `GoogleBrowserApi`), Yandex (`YandexWordTranslator`), Oxford (`OxfordTranslator`), Reverso (`ReversoTranslator`), DeepL (`DeeplTextTranslator`), OpenRouter (`OpenRouterTextTranslator`), ChatGPT (`ChatGptTextTranslator`), Claude (`ClaudeTextTranslator`).
- **Оркестратор перекладу (`TranslationManager`):**
  - Валідатори запитів (`DirectionValidator`, `EmptyValidator`, `NonTranslatableWordValidator`, `NotWordTextValidator`, `WrongTextValidator`).
  - Послідовний/комбінований пайплайн: локальний кеш БД (`TextTranslationRepository`, `OfflineTranslationRepository`, `RecommendationsRepository`) -> офлайн ML Kit (`GoogleOfflineTranslator`) -> мережеві перекладачі або AI-провайдери через `Server` / `SingleShotTranslator`.
