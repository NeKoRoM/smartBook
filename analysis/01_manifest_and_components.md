# 01. Маніфест, компоненти та системна інтеграція (`com.kursx.smartbook`)

Джерело: декодований `out/apktool-meta/AndroidManifest.xml`, `out/apktool-meta/apktool.yml`, `out/apktool-meta/res/xml/*`.

## 1. Загальні метадані пакета
- **Package ID:** `com.kursx.smartbook`
- **Версія:** `3.4` (`versionCode: 1324`)
- **SDK:** `minSdkVersion: 21`, `targetSdkVersion: 34`, `compileSdkVersion: 34` (Android 14)
- **Application клас:** `com.kursx.smartbook.SmartBook`
- **Локалізації (`res/xml/locale_config.xml` + `splits0.xml`):** `ar`, `be`, `bg`, `de`, `en`, `es`, `fr`, `hi`, `it`, `iw`, `pl`, `pt`, `ru`, `tr`, `uk`, `zh`.
- **Мережева безпека (`res/xml/network_security_config.xml`):**
  - Довіра системним та користувацьким сертифікатам (`<certificates src="system" />` і `<certificates src="user" />`).
  - Cleartext дозволено точково для `certs.yoomoney.ru` та `127.0.0.1`.

---

## 2. Ключові Activity застосунку (`com.kursx.smartbook.*`)

| Компонент | Призначення | Режим запуску / експортованість |
| :--- | :--- | :--- |
| `MainActivity` | Точка входу (`LAUNCHER`), обробка deep links (`smart-book://last-bookmark`, `smart-book://sbp`, `https://smart-book.net/payments/success`, `/raffles.*`) | `singleTask`, `exported=true` |
| `books.BooksActivity` | Бібліотека книг користувача | `singleTask` |
| `books.BookmarksActivity` | Закладки | стандартний |
| `chapters.ChaptersActivity` | Навігація по розділах книги | `singleTask`, `exported=false` |
| `reader.ReaderActivity` | Основний екран читання | `singleTask` |
| `reader.ImageActivity` | Перегляд ілюстрацій із книги | `Theme.Transparent` |
| `parallator.ParallatorActivity` | Створення / паралельне зіставлення книг (`@string/create_book`) | `exported=true` |
| `load.LoadActivity` | Імпорт та відкриття книг (`VIEW` / `SEND`) для `.sb`, `.sb2`, `.fb2`, `.epub`, `.txt`, `.zip` і посилань `https://[ru.|us.]smart-book.net/books/book/.*` | `singleInstance`, `exported=true` |
| `dictionary.DictionaryActivity` | Особистий словник | стандартний |
| `cards.WordCreatingActivity` / `WordEditingActivity` | Створення та редагування карток слів | `singleInstance` |
| `translation.translator.ExternalTranslatorActivity` | Зовнішній перекладач (`ACTION_DEFINE`, `ACTION_TRANSLATE`) | `singleInstance`, `exported=true` |
| `ContextMenuActivity` | Контекстний переклад виділеного тексту (`SEND`, `PROCESS_TEXT`, `text/plain`) | `singleInstance`, `exported=true` |
| `store.StoreActivity` | Вбудований каталог / магазин книг | `singleTop`, `exported=true` |
| `statistics.StatisticsActivity` | Статистика читання та вивчення слів | `singleTask` |
| `files.FilesActivity` | Локальний файловий браузер | стандартний |
| `settings.BookSettingsActivity` | Налаштування книги / підтвердження профілю (`/user/confirmation`) | `singleTop`, `exported=true` |
| `settings.reader.InterfaceSettingsActivity` | Налаштування інтерфейсу читалки | `exported=false` |
| `settings.translators.TranslatorsActivity` | Налаштування провайдерів перекладу | `exported=false` |
| `settings.pronunciation.VoicesActivity` | Налаштування TTS-голосів / вимови | `Theme.Transparent` |

---

## 3. Сервіси, віджети та контент-провайдери
- **Віджети робочого столу (`AppWidgetProvider`):**
  - `com.kursx.smartbook.widgets.TranslatorWidget` (`@xml/widget_translator`)
  - `com.kursx.smartbook.widgets.LastBookmarkWidget` (`@xml/widget_last_bookmark`)
- **Quick Settings Tile:** `com.kursx.smartbook.TranslateTileService` (`BIND_QUICK_SETTINGS_TILE`)
- **Push-сповіщення:** `com.kursx.smartbook.firebase.FireBaseMessaging` (`MESSAGING_EVENT`)
- **Контент-провайдери:**
  - `com.kursx.smartbook.ContentProvider` (`authorities="com.kursx.smartbook"`, `exported=true`, `grantUriPermissions=true`)
  - `androidx.core.content.FileProvider` (`authorities="com.kursx.smartbook.provider"`, `@xml/provider_paths`)
  - `org.jetbrains.compose.resources.AndroidContextProvider` (підтримка Compose Multiplatform Resources)

---

## 4. Інтеграція із зовнішніми застосунками (`<queries>` та дозволи)
- **Споріднені навчальні застосунки та Anki:**
  - `com.ichi2.anki` + дозвіл `com.ichi2.anki.permission.READ_WRITE_DATABASE` (експорт карток у AnkiDroid)
  - `kurs.englishteacher` + дозвіл `kurs.englishteacher.READ_WRITE`
  - Серія словникових застосунків `ru.poas.*` та `com.memeglish.*`
- **TTS:** `<intent><action android:name="android.intent.action.TTS_SERVICE" /></intent>`
- **Платіжні та банківські SDK (YooMoney / SBP / SberPay / Google Play Billing 7.1.1):**
  - Перевірка наявності банківських клієнтів (`ru.sberbankmobile`, `com.idamob.tinkoff.android`, `ru.vtb24.*`, `ru.alfabank.*`, `ru.raiffeisennews`, `com.openbank`, `ru.yoo.money`) та магазинів (`com.android.vending`, `com.amazon.venezia`, `com.sec.android.app.samsungapps`, `com.huawei.appmarket`, `com.xiaomi.mipicks`).
- **Google ML Kit:** `com.google.mlkit.vision.DEPENDENCIES` (`langid`) + сервіси перекладу та визначення мови (`NaturalLanguageTranslateRegistrar`, `ThickLanguageIdRegistrar`, `ThinLanguageIdRegistrar`).
