package com.kursx.smartbook;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.common.Scopes;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B»\u0002\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0006\u0012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0006\u0012\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0006\u0012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0006\u0012\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0006\u0012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0006\u0012\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0006\u0012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010;R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010;R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010;R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010;R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010;R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010;R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010;R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010;R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010;R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010;R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010;R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010;R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010;R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010;R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010;R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010;R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010;R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010OR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006T"}, m150671d2 = {"Lcom/kursx/smartbook/AppDataLoader;", "", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/interfaces/RefreshUserUseCase;", "refreshUserUseCase", "Lcom/kursx/smartbook/store/RefreshPaymentTokens;", "refreshPaymentTokens", "Lcom/kursx/smartbook/statistics/usecase/SynchronizeReadingTimeUseCase;", "synchronizeReadingTime", "Lcom/kursx/smartbook/server/Backends;", "backends", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/settings/reader/fonts/FontsReceiver;", "receiverPinyin", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "deviceIds", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/store/SendPaymentsUseCase;", "sendPaymentsUseCase", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/db/DatabaseHelper;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Lcom/kursx/smartbook/common/InstalledFrom;)V", "", "w", "()V", "a", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/DatabaseHelper;", "c", "Ljavax/inject/Provider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "r", "s", "t", "u", "v", "Lcom/kursx/smartbook/common/InstalledFrom;", "", "x", "Z", C14170v8.h.f104196r, "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AppDataLoader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Provider remoteConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Provider refreshUserUseCase;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Provider refreshPaymentTokens;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Provider synchronizeReadingTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Provider backends;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Provider analytics;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Provider receiverPinyin;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Provider readingTimeRepository;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Provider textTranslationRepository;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Provider tts;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Provider deviceIds;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Provider knownWordsRepository;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Provider recommendationsRepository;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Provider wordsRepository;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Provider purchasesChecker;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Provider encrData;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Provider sendPaymentsUseCase;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Provider directoriesManager;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Provider profile;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final InstalledFrom installedFrom;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean loaded;

    public AppDataLoader(CoroutineScope applicationScope, DatabaseHelper databaseHelper, Provider prefs, Provider remoteConfig, Provider refreshUserUseCase, Provider refreshPaymentTokens, Provider synchronizeReadingTime, Provider backends, Provider analytics, Provider receiverPinyin, Provider readingTimeRepository, Provider textTranslationRepository, Provider tts, Provider deviceIds, Provider knownWordsRepository, Provider recommendationsRepository, Provider wordsRepository, Provider purchasesChecker, Provider encrData, Provider sendPaymentsUseCase, Provider directoriesManager, Provider profile, InstalledFrom installedFrom) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(refreshUserUseCase, "refreshUserUseCase");
        Intrinsics.m151744j(refreshPaymentTokens, "refreshPaymentTokens");
        Intrinsics.m151744j(synchronizeReadingTime, "synchronizeReadingTime");
        Intrinsics.m151744j(backends, "backends");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(receiverPinyin, "receiverPinyin");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        Intrinsics.m151744j(textTranslationRepository, "textTranslationRepository");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(deviceIds, "deviceIds");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(sendPaymentsUseCase, "sendPaymentsUseCase");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        this.applicationScope = applicationScope;
        this.databaseHelper = databaseHelper;
        this.prefs = prefs;
        this.remoteConfig = remoteConfig;
        this.refreshUserUseCase = refreshUserUseCase;
        this.refreshPaymentTokens = refreshPaymentTokens;
        this.synchronizeReadingTime = synchronizeReadingTime;
        this.backends = backends;
        this.analytics = analytics;
        this.receiverPinyin = receiverPinyin;
        this.readingTimeRepository = readingTimeRepository;
        this.textTranslationRepository = textTranslationRepository;
        this.tts = tts;
        this.deviceIds = deviceIds;
        this.knownWordsRepository = knownWordsRepository;
        this.recommendationsRepository = recommendationsRepository;
        this.wordsRepository = wordsRepository;
        this.purchasesChecker = purchasesChecker;
        this.encrData = encrData;
        this.sendPaymentsUseCase = sendPaymentsUseCase;
        this.directoriesManager = directoriesManager;
        this.profile = profile;
        this.installedFrom = installedFrom;
    }

    /* JADX INFO: renamed from: w */
    public final void m99354w() {
        if (this.loaded) {
            return;
        }
        this.loaded = true;
        this.databaseHelper.mo101351e().mo101442h();
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, Dispatchers.m158454b(), null, new AppDataLoader$load$1(this, null), 2, null);
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, Dispatchers.m158454b(), null, new AppDataLoader$load$2(this, null), 2, null);
    }
}
