package com.kursx.smartbook;

import com.kursx.smartbook.auth.UserDialog;
import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.database.dao.OfflineTranslationDao;
import com.kursx.smartbook.home.Referrer;
import com.kursx.smartbook.onyx.OnyxApi;
import com.kursx.smartbook.p211db.Hacker;
import com.kursx.smartbook.p211db.repository.NotificationsRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.statistics.usecase.SendTimeStatisticsToGooglePlay;
import com.kursx.smartbook.store.RegisterDonate;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@DaggerGenerated
@QualifierMetadata
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
    /* JADX INFO: renamed from: a */
    public static void m99982a(MainActivity mainActivity, AnalyticsImpl analyticsImpl) {
        mainActivity.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m99983b(MainActivity mainActivity, CoroutineScope coroutineScope) {
        mainActivity.applicationScope = coroutineScope;
    }

    /* JADX INFO: renamed from: c */
    public static void m99984c(MainActivity mainActivity, DeepLinkHandler deepLinkHandler) {
        mainActivity.deepLinkHandler = deepLinkHandler;
    }

    /* JADX INFO: renamed from: d */
    public static void m99985d(MainActivity mainActivity, Lazy lazy) {
        mainActivity.defaultViewModelFactory = lazy;
    }

    /* JADX INFO: renamed from: e */
    public static void m99986e(MainActivity mainActivity, Hacker hacker) {
        mainActivity.hacker = hacker;
    }

    /* JADX INFO: renamed from: f */
    public static void m99987f(MainActivity mainActivity, NetworkManager networkManager) {
        mainActivity.networkManager = networkManager;
    }

    /* JADX INFO: renamed from: g */
    public static void m99988g(MainActivity mainActivity, NotificationsRepository notificationsRepository) {
        mainActivity.notificationsRepository = notificationsRepository;
    }

    /* JADX INFO: renamed from: h */
    public static void m99989h(MainActivity mainActivity, OfflineTranslationDao offlineTranslationDao) {
        mainActivity.offlineTranslationDao = offlineTranslationDao;
    }

    /* JADX INFO: renamed from: i */
    public static void m99990i(MainActivity mainActivity, OnyxApi onyxApi) {
        mainActivity.onyxApi = onyxApi;
    }

    /* JADX INFO: renamed from: j */
    public static void m99991j(MainActivity mainActivity, Preferences preferences) {
        mainActivity.prefs = preferences;
    }

    /* JADX INFO: renamed from: k */
    public static void m99992k(MainActivity mainActivity, Profile profile) {
        mainActivity.com.google.android.gms.common.Scopes.PROFILE java.lang.String = profile;
    }

    /* JADX INFO: renamed from: l */
    public static void m99993l(MainActivity mainActivity, PurchasesChecker purchasesChecker) {
        mainActivity.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: m */
    public static void m99994m(MainActivity mainActivity, RecommendationsRepository recommendationsRepository) {
        mainActivity.recommendationsRepository = recommendationsRepository;
    }

    /* JADX INFO: renamed from: n */
    public static void m99995n(MainActivity mainActivity, Referrer referrer) {
        mainActivity.referrer = referrer;
    }

    /* JADX INFO: renamed from: o */
    public static void m99996o(MainActivity mainActivity, RegisterDonate registerDonate) {
        mainActivity.registerDonate = registerDonate;
    }

    /* JADX INFO: renamed from: p */
    public static void m99997p(MainActivity mainActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        mainActivity.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: q */
    public static void m99998q(MainActivity mainActivity, Router router) {
        mainActivity.router = router;
    }

    /* JADX INFO: renamed from: r */
    public static void m99999r(MainActivity mainActivity, SendTimeStatisticsToGooglePlay sendTimeStatisticsToGooglePlay) {
        mainActivity.sendTimeStatisticsToGooglePlay = sendTimeStatisticsToGooglePlay;
    }

    /* JADX INFO: renamed from: s */
    public static void m100000s(MainActivity mainActivity, UpdatesManager updatesManager) {
        mainActivity.updatesManager = updatesManager;
    }

    /* JADX INFO: renamed from: t */
    public static void m100001t(MainActivity mainActivity, UserDialog userDialog) {
        mainActivity.userDialog = userDialog;
    }

    /* JADX INFO: renamed from: u */
    public static void m100002u(MainActivity mainActivity, UserEmailProvider userEmailProvider) {
        mainActivity.userEmailProvider = userEmailProvider;
    }
}
