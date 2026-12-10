# 04. Нативні `.so` бібліотеки та стек сторонніх SDK

Джерело: `out/apktool-meta/lib/arm64-v8a/*.so` (`nm -D`), `out/apktool-meta/unknown/META-INF/*.version`, `out/apktool-meta/AndroidManifest.xml`.

## 1. Нативні бібліотеки (`lib/<abi>/*.so`)

У застосунку немає власної бізнес-логіки читалки на C/C++ — усі `15` `.so` бібліотек (для `arm64-v8a` та `armeabi-v7a`) належать зовнішнім SDK:

| Бібліотека | Розмір (`arm64-v8a`) | Призначення та JNI-експорти |
| :--- | :---: | :--- |
| `libtranslate_jni.so` | `16M` | **Google ML Kit Translate:** `TranslateJni.nativeInit`, `nativeTranslate`, `nativeDestroy` (офлайн-переклад). |
| `liblanguage_id_l2c_jni.so` | `996K` | **Google ML Kit Language ID:** `ThickLanguageIdentifier.nativeInitFromBuffer`, `nativeIdentifyPossibleLanguages`, `nativeDestroy` (використовує `assets/tflite_langid.tflite.jpg`). |
| `libandroidx.graphics.path.so` | `9.9K` | **AndroidX Graphics Path `1.0.1`:** `JNI_OnLoad@@LIBANDROIDX.GRAPHICS.PATH`. |
| `libnative-keys-container.so` | `202K` | **YooMoney Auth SDK:** `ApiKeyProviderImpl` (`apiSecretKeyProdV1/V2`, `appSecretKey`). |
| `libnative-keys-pinning-container.so` | `206K` | **YooMoney Pinning SDK:** `CertRepositoryImpl` (`primaryKey`, `secondaryKey`, `whiteEncryptedCerts`, `blackEncryptedCerts`). |
| `liboauth-keys-container.so` | `202K` | **YooMoney OAuth SDK:** `OauthKeyProviderImpl` (`appSecretKey`, `oauthVkClientSecret*`). |
| `libapplovin-native-crash-reporter.so` | `848K` | **AppLovin MAX SDK:** `NativeCrashReporter.enable/disable/updateAdInfo/removeAdInfo`. |
| `libapminsighta.so`, `libapminsightb.so` | `106K` / `107K` | **ByteDance / Pangle APMInsight:** нативний моніторинг збоїв та продуктивності. |
| `libbuffer_pg.so`, `libfile_lock_pg.so` | `9.8K` / `9.8K` | **Pangle / GeckoX:** `MMapBuffer`, `MemoryBuffer`, `FileLock` для кешування медіа/ресурсів. |
| `libpglarmor.so`, `libtobEmbedPagEncrypt.so` | `54K` / `8.0K` | **Pangle SDK:** `PglCryptUtils.bc`, `PangleEncryptUtils.ttEncrypt/ttDecrypt`. |
| `libnms.so`, `libtt_ugen_yoga.so` | `273K` / `344K` | **Pangle SDK:** нативний медіа-/лейаут-рушій (Yoga layout). |

---

## 2. Базовий стек AndroidX / Kotlin / DI (`META-INF/*.version`)

- **UI:**
  - Jetpack Compose `1.7.2` (`ui`, `foundation`, `material`, `material3:1.3.0`, `constraintlayout-compose:1.1.0`, `activity-compose:1.8.2`)
  - JetBrains Compose Resources (`org.jetbrains.compose.resources.AndroidContextProvider`, `assets/composeResources/`)
  - Класичні View / XML: `appcompat:1.6.1`, `fragment-ktx:1.6.2`, `viewbinding:8.7.2`, `recyclerview`, `viewpager2`, `swiperefreshlayout`, `webkit`
- **DI та фонові задачі:**
  - Dagger / Hilt (`hilt-android`, `hilt-work:1.2.0`)
  - WorkManager (`work-runtime-ktx`)
  - Lifecycle (`2.8.5`), Navigation (`navigation-fragment-ktx`, `navigation-ui-ktx`)
- **Зберігання даних:**
  - Room (`room-runtime`, `room-ktx`) + SQLite
  - DataStore (`datastore`, `datastore-preferences:1.0.0`)
- **Медіа, мережа, серіалізація:**
  - OkHttp3 (`okhttp3/internal/publicsuffix/publicsuffixes.gz`), Jackson (`META-INF/services/com.fasterxml.jackson.*`), Picasso (`PicassoProvider`), Kotlin Coroutines.

---

## 3. Сторонні SDK (аналітика, реклама, платежі)
- **ML & Переклад:** Google ML Kit (`translate`, `language-id`).
- **Аналітика та моніторинг:** Firebase (`Analytics`, `Crashlytics`, `Performance`, `Messaging`, `RemoteConfig`, `Realtime Database`, `Storage`, `AppCheck`), AppMetrica / Yandex Metrica, Group-IB (`com.group_ib.sdk.MobileSdkService`).
- **Монетизація / Реклама:** Google Play Billing `7.1.1`, YooMoney SDK + SberPay (`spay.sdk`), AppLovin MAX, Google AdMob, Unity Ads, IronSource, Mintegral (`com.mbridge.msdk`), MyTarget (`com.my.target`), Yandex Mobile Ads, ByteDance Pangle (`6.3.0.0`), Facebook Audience Network (`assets/audience_network.dex`).
