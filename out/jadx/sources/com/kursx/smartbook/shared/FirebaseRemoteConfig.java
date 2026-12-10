package com.kursx.smartbook.shared;

import android.content.Context;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001-B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0016\u0010#\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\"R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006."}, m150671d2 = {"Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Lcom/kursx/smartbook/common/RemoteConfig;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/common/InstalledFrom;)V", "", C14170v8.i.f104218D, "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "j", "(Ljava/lang/String;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/prefs/Preferences;)Ljava/lang/String;", C14170v8.h.f104159W, "a", "(Ljava/lang/String;)Ljava/lang/String;", "", "c", "(Ljava/lang/String;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)I", "", "i", "(Ljava/lang/String;)Ljava/util/List;", "h", "()Ljava/util/List;", "Landroid/content/Context;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "config", "Z", "initialized", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Map;", "defaults", "getUrl", "()Ljava/lang/String;", "url", "e", "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FirebaseRemoteConfig implements RemoteConfig {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final com.google.firebase.remoteconfig.FirebaseRemoteConfig config;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map defaults;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b.\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\bR\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\bR\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\bR\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\bR\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\bR\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\bR\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\bR\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\bR\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\bR\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\bR\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\bR\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\bR\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\bR\u0014\u0010!\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\bR\u0014\u0010\"\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\bR\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\bR\u0014\u0010$\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\bR\u0014\u0010%\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\bR\u0014\u0010&\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\bR\u0014\u0010'\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\bR\u0014\u0010(\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\bR\u0014\u0010)\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\bR\u0014\u0010*\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\bR\u0014\u0010+\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\bR\u0014\u0010,\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\bR\u0014\u0010-\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\bR\u0014\u0010.\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\bR\u0014\u0010/\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\bR\u0014\u00100\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\bR\u0014\u00101\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\b¨\u00062"}, m150671d2 = {"Lcom/kursx/smartbook/shared/FirebaseRemoteConfig$Companion;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "TRANSLATION_LIMIT", "Ljava/lang/String;", "VERSION", "ACTUAL_VERSION_CODE", "BACKEND_URL", "BACKENDS", "INST", "TGM", "TGM_EN", "FB", "MAIL", "TOPICS", "OFFLINE_TRANSLATION_COUNT", "YANDEX_BROWSER_KEY", "DEEPL", "YOO_KASSA", "YOO_VERSION", "DEMONSTRATION_DAYS", "GOOGLE_WORDS_TRANSLATOR", "TIMEOUT", "TEXT_SIZE", "BUTTONS_SIZE", "COMPARING", "DISABLED_EVENTS", "BOOKS", "SHOP_ID", "CLIENT_APPLICATION_KEY", "AUTH_CENTER_CLIENT_ID", "YOO_SUBSCRIPTION_MONTH", "YOO_SUBSCRIPTION_YEAR", "YOO_PREMIUM", "YOO_PREMIUM_REWORD", "YOO_PREMIUM_DONATION", "VIDEO", "YANDEX_API_KEY", "BANNER_ADS", "ADS", "YANDEX_BANNER_ADS", "YANDEX_REWARD_ADS", "GOOGLE_CACHE_RATE", "CURRENT_RAFFLE", "AUTO_BOOKMARK", "FONT", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m108301a() {
            return EncrDataImpl.INSTANCE.m108271a(98);
        }
    }

    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f117331a;

        static {
            int[] iArr = new int[InstalledFrom.Store.values().length];
            try {
                iArr[InstalledFrom.Store.Google.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstalledFrom.Store.Huawei.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InstalledFrom.Store.Rustore.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InstalledFrom.Store.Xiaomi.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InstalledFrom.Store.Apk.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f117331a = iArr;
        }
    }

    public FirebaseRemoteConfig(Context context, InstalledFrom installedFrom) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        this.context = context;
        com.google.firebase.remoteconfig.FirebaseRemoteConfig firebaseRemoteConfigM86395m = com.google.firebase.remoteconfig.FirebaseRemoteConfig.m86395m();
        Intrinsics.m151743i(firebaseRemoteConfigM86395m, "getInstance(...)");
        this.config = firebaseRemoteConfigM86395m;
        Pair pairM150704a = TuplesKt.m150704a("internal_translator_key_1", "");
        Pair pairM150704a2 = TuplesKt.m150704a("disabled_events", "");
        Pair pairM150704a3 = TuplesKt.m150704a("current_raffle", "");
        Pair pairM150704a4 = TuplesKt.m150704a("books", "");
        Pair pairM150704a5 = TuplesKt.m150704a("question_links", "");
        Pair pairM150704a6 = TuplesKt.m150704a("translation_limit", 14000);
        Integer numValueOf = Integer.valueOf(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        Pair pairM150704a7 = TuplesKt.m150704a("offline_translation_count", numValueOf);
        Pair pairM150704a8 = TuplesKt.m150704a("demonstration_days", 10);
        Pair pairM150704a9 = TuplesKt.m150704a("timeout", 5);
        Pair pairM150704a10 = TuplesKt.m150704a("text_size", 22);
        Pair pairM150704a11 = TuplesKt.m150704a("buttons_size", 26);
        Pair pairM150704a12 = TuplesKt.m150704a("yoo_subscription_month", 200);
        Pair pairM150704a13 = TuplesKt.m150704a("yoo_subscription_year", 2000);
        Pair pairM150704a14 = TuplesKt.m150704a("yoo_premium_donation", numValueOf);
        Pair pairM150704a15 = TuplesKt.m150704a("yoo_premium", 1000);
        Pair pairM150704a16 = TuplesKt.m150704a("yoo_premium_reword", 900);
        Pair pairM150704a17 = TuplesKt.m150704a("google_cache_rate", 2);
        Pair pairM150704a18 = TuplesKt.m150704a("yoo_version", 0);
        Pair pairM150704a19 = TuplesKt.m150704a("actual_version_code", 0);
        Pair pairM150704a20 = TuplesKt.m150704a("raffle_days", 7);
        Pair pairM150704a21 = TuplesKt.m150704a("time_for_old_purchases_handling", Integer.valueOf(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED));
        Pair pairM150704a22 = TuplesKt.m150704a("font", "Alice.ttf,Bookerly.ttf,Roboto Thin.ttf,Roboto Light.ttf,Roboto Regular.ttf,Roboto Medium.ttf,Comfortaa.ttf,Droidserif Regular.ttf,Merriweather.ttf,Noto Serif.ttf,Nunito.ttf,Dyslexic.ttf,Bionic Regular.ttf,Bionic Bold.ttf,字体视界法棍体拼音版.ttf");
        Pair pairM150704a23 = TuplesKt.m150704a("video", "translators.mp4,chatgpt.mp4,google.mp4,reverso.mp4,oxford.mov,yandex.mp4,offline.mp4,autotranslation.mp4,recommendations.mp4,statistics.mp4");
        Pair pairM150704a24 = TuplesKt.m150704a("backend_url", "https://smart-book.net");
        Pair pairM150704a25 = TuplesKt.m150704a("backends", "https://smart-book.net,https://ru.smart-book.net,https://us.smart-book.net");
        Pair pairM150704a26 = TuplesKt.m150704a("fb_group", "https://www.facebook.com/kursxapps");
        Pair pairM150704a27 = TuplesKt.m150704a("telegram_group", "https://t.me/kursx");
        Pair pairM150704a28 = TuplesKt.m150704a("telegram_group_en", "https://t.me/kursx_en");
        Pair pairM150704a29 = TuplesKt.m150704a("inst_group", "https://instagram.com/_u/kursx");
        Pair pairM150704a30 = TuplesKt.m150704a("topics", "version,book");
        Pair pairM150704a31 = TuplesKt.m150704a("mail", "kursxinc@gmail.com");
        Pair pairM150704a32 = TuplesKt.m150704a("actual_version", "3.4");
        int i3 = WhenMappings.f117331a[((InstalledFrom.Store) installedFrom.invoke()).ordinal()];
        String str = "https://play.google.com/store/apps/details?id=com.kursx.smartbook";
        if (i3 != 1) {
            if (i3 == 2) {
                str = "https://appgallery.huawei.com/#/app/C107646007";
            } else if (i3 == 3) {
                str = "https://apps.rustore.ru/app/com.kursx.smartbook";
            } else if (i3 == 4) {
                str = "https://global.app.mi.com/details?id=com.kursx.smartbook";
            } else if (i3 != 5) {
                throw new NoWhenBranchMatchedException();
            }
        }
        Pair pairM150704a33 = TuplesKt.m150704a("play_store", str);
        Pair pairM150704a34 = TuplesKt.m150704a("comparing", "en,de,fr,es,it,ru,pt,pl,tr,ar,ja,zh");
        Pair pairM150704a35 = TuplesKt.m150704a("shop_id", "976216");
        Pair pairM150704a36 = TuplesKt.m150704a("yandex_api_key", "ba24a474-892c-4c2c-88e4-5f4045279ed8");
        Pair pairM150704a37 = TuplesKt.m150704a("yandex_reward_ads", "R-M-548515-4");
        Pair pairM150704a38 = TuplesKt.m150704a("yandex_banner_ads", "R-M-548515-5");
        Pair pairM150704a39 = TuplesKt.m150704a("auth_client_id", "live_OTc2MjE2roqMJ_4MKzWbuwq0x67OS434UeDBGimaKRg");
        Pair pairM150704a40 = TuplesKt.m150704a("shop_id", "ikcjma234jef7k4f8l4vke435bfdg5p6");
        Pair pairM150704a41 = TuplesKt.m150704a("feedback_site", "https://feedback.smart-book.net");
        Pair pairM150704a42 = TuplesKt.m150704a("reddit_site", "https://www.reddit.com/r/KursX");
        Pair pairM150704a43 = TuplesKt.m150704a("default_transcription_word_translator", "");
        Boolean bool = Boolean.TRUE;
        Map mapO = MapsKt.m151210o(pairM150704a, pairM150704a2, pairM150704a3, pairM150704a4, pairM150704a5, pairM150704a6, pairM150704a7, pairM150704a8, pairM150704a9, pairM150704a10, pairM150704a11, pairM150704a12, pairM150704a13, pairM150704a14, pairM150704a15, pairM150704a16, pairM150704a17, pairM150704a18, pairM150704a19, pairM150704a20, pairM150704a21, pairM150704a22, pairM150704a23, pairM150704a24, pairM150704a25, pairM150704a26, pairM150704a27, pairM150704a28, pairM150704a29, pairM150704a30, pairM150704a31, pairM150704a32, pairM150704a33, pairM150704a34, pairM150704a35, pairM150704a36, pairM150704a37, pairM150704a38, pairM150704a39, pairM150704a40, pairM150704a41, pairM150704a42, pairM150704a43, TuplesKt.m150704a("deepl", bool), TuplesKt.m150704a("banner_ads", AppLovinMediationProvider.IRONSOURCE), TuplesKt.m150704a(AbstractC16378b.JSON_KEY_ADS, AppLovinMediationProvider.IRONSOURCE), TuplesKt.m150704a("yoo_kassa", bool), TuplesKt.m150704a("google_words_translator", bool), TuplesKt.m150704a("auto_bookmark", bool), TuplesKt.m150704a("translators_visible", bool), TuplesKt.m150704a("new_tutors", Boolean.FALSE), TuplesKt.m150704a("init_tts_on_start", bool), TuplesKt.m150704a("first_day_offer", "first-day"), TuplesKt.m150704a("first_day_offer_text", 0), TuplesKt.m150704a("default_books_order", "good_news_in_levels.fb2,topics_in_english.sb,stories_for_beginners_level_a1.fb2,stories_with_most_used_nouns.fb2"));
        this.defaults = mapO;
        firebaseRemoteConfigM86395m.m86417z(mapO).addOnCompleteListener(new OnCompleteListener() { // from class: com.kursx.smartbook.shared.n
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                FirebaseRemoteConfig.m108295g(this.f118271a, task);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m108295g(final FirebaseRemoteConfig firebaseRemoteConfig, Task it) {
        Intrinsics.m151744j(it, "it");
        Task taskM86408i = firebaseRemoteConfig.config.m86408i();
        final Function1 function1 = new Function1() { // from class: com.kursx.smartbook.shared.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FirebaseRemoteConfig.m108296k(this.f118277b, (Boolean) obj);
            }
        };
        taskM86408i.addOnSuccessListener(new OnSuccessListener() { // from class: com.kursx.smartbook.shared.p
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseRemoteConfig.m108297l(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m108296k(FirebaseRemoteConfig firebaseRemoteConfig, Boolean bool) {
        firebaseRemoteConfig.initialized = true;
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m108297l(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    @Override // com.kursx.smartbook.common.RemoteConfig
    /* JADX INFO: renamed from: a */
    public String mo101051a(String key) {
        Intrinsics.m151744j(key, "key");
        String strM86414q = this.config.m86414q(key);
        Intrinsics.m151743i(strM86414q, "getString(...)");
        if (strM86414q.length() != 0 || this.initialized) {
            return strM86414q;
        }
        Object objL = MapsKt.m151207l(this.defaults, key);
        Intrinsics.m151742h(objL, "null cannot be cast to non-null type kotlin.String");
        return (String) objL;
    }

    @Override // com.kursx.smartbook.common.RemoteConfig
    /* JADX INFO: renamed from: b */
    public int mo101052b(String key) {
        Intrinsics.m151744j(key, "key");
        return (int) this.config.m86412o(key);
    }

    @Override // com.kursx.smartbook.common.RemoteConfig
    /* JADX INFO: renamed from: c */
    public boolean mo101053c(String key) {
        Intrinsics.m151744j(key, "key");
        return this.config.m86410k(key);
    }

    @Override // com.kursx.smartbook.common.RemoteConfig
    public String getUrl() {
        return mo101051a("backend_url");
    }

    /* JADX INFO: renamed from: h */
    public final List m108298h() {
        return m108299i("backends");
    }

    /* JADX INFO: renamed from: i */
    public final List m108299i(String key) {
        Intrinsics.m151744j(key, "key");
        List listO0 = StringsKt.m157995O0(mo101051a(key), new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x016b  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ce  */
    /* JADX INFO: renamed from: j */
    public final String m108300j(String domain, PurchasesChecker purchasesChecker, Preferences prefs) {
        boolean zAfter;
        boolean z2;
        boolean z3;
        int i3;
        String subscriptionEnd;
        String email;
        Intrinsics.m151744j(domain, "domain");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(prefs, "prefs");
        String string = this.context.getString(R.string.f117907x2);
        String strM101036h = ContextExtensionsKt.m101036h(this.context);
        Profile profile = purchasesChecker.getProfile();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                    email = "email";
                }
                LoggerKt.m108355b(e3, email);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.SUBSCRIPTION).invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.HALF_YEAR_SUBSCRIPTION).invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.YEAR_SUBSCRIPTION).invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.YEAR_SUBSCRIPTION_1).invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            z3 = true;
        } else {
            Product product = Product.PREMIUM;
            Product product2 = Product.OFFLINE;
            if ((product == product2 && purchasesChecker.mo108407f().m108431m()) || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), product).invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product).invoke(purchasesChecker)).booleanValue() || ((Boolean) new ProfileKt$isPurchased$1(purchasesChecker.getProfile(), product).invoke(purchasesChecker)).booleanValue()) {
                z3 = true;
            } else {
                Product product3 = Product.REWORD_PREMIUM;
                if ((product3 == product2 && purchasesChecker.mo108407f().m108431m()) || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), product3).invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product3).invoke(purchasesChecker)).booleanValue() || ((Boolean) new ProfileKt$isPurchased$1(purchasesChecker.getProfile(), product3).invoke(purchasesChecker)).booleanValue()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (!z3) {
            Product product4 = Product.PREMIUM_BOOKS;
            i3 = (((product4 == Product.OFFLINE && purchasesChecker.mo108407f().m108431m()) || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), product4).invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product4).invoke(purchasesChecker)).booleanValue() || ((Boolean) new ProfileKt$isPurchased$1(purchasesChecker.getProfile(), product4).invoke(purchasesChecker)).booleanValue()) || !Intrinsics.m151739e(prefs.m104959v(), "ru")) ? 1 : 0;
        }
        return domain + "/books?lang=" + string + "&v=" + strM101036h + "&platform=android&p=" + i3;
    }
}
