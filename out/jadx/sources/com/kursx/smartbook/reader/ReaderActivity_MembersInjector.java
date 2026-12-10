package com.kursx.smartbook.reader;

import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.ads.video.VideoAdsManager;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.controllers.ReaderViewController;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.ReaderShitStub;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.SharedTranslationTextReceiver;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@DaggerGenerated
@QualifierMetadata
public final class ReaderActivity_MembersInjector implements MembersInjector<ReaderActivity> {
    /* JADX INFO: renamed from: a */
    public static void m105133a(ReaderActivity readerActivity, Ads ads) {
        readerActivity.com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS java.lang.String = ads;
    }

    /* JADX INFO: renamed from: b */
    public static void m105134b(ReaderActivity readerActivity, AnalyticsImpl analyticsImpl) {
        readerActivity.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: c */
    public static void m105135c(ReaderActivity readerActivity, CoroutineScope coroutineScope) {
        readerActivity.applicationScope = coroutineScope;
    }

    /* JADX INFO: renamed from: d */
    public static void m105136d(ReaderActivity readerActivity, BannerAds bannerAds) {
        readerActivity.bannerAds = bannerAds;
    }

    /* JADX INFO: renamed from: e */
    public static void m105137e(ReaderActivity readerActivity, ColorPreferences colorPreferences) {
        readerActivity.colorPreferences = colorPreferences;
    }

    /* JADX INFO: renamed from: f */
    public static void m105138f(ReaderActivity readerActivity, Colors colors) {
        readerActivity.colors = colors;
    }

    /* JADX INFO: renamed from: g */
    public static void m105139g(ReaderActivity readerActivity, DatabaseHelper databaseHelper) {
        readerActivity.dbHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: h */
    public static void m105140h(ReaderActivity readerActivity, Lazy lazy) {
        readerActivity.defaultViewModelFactory = lazy;
    }

    /* JADX INFO: renamed from: i */
    public static void m105141i(ReaderActivity readerActivity, EncrDataImpl encrDataImpl) {
        readerActivity.encrData = encrDataImpl;
    }

    /* JADX INFO: renamed from: j */
    public static void m105142j(ReaderActivity readerActivity, FilesManager filesManager) {
        readerActivity.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: k */
    public static void m105143k(ReaderActivity readerActivity, Preferences preferences) {
        readerActivity.prefs = preferences;
    }

    /* JADX INFO: renamed from: l */
    public static void m105144l(ReaderActivity readerActivity, PurchasesChecker purchasesChecker) {
        readerActivity.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: m */
    public static void m105145m(ReaderActivity readerActivity, RecommendationsRepository recommendationsRepository) {
        readerActivity.recommendationsRepository = recommendationsRepository;
    }

    /* JADX INFO: renamed from: n */
    public static void m105146n(ReaderActivity readerActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        readerActivity.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: o */
    public static void m105147o(ReaderActivity readerActivity, Router router) {
        readerActivity.router = router;
    }

    /* JADX INFO: renamed from: p */
    public static void m105148p(ReaderActivity readerActivity, SharedTranslationTextReceiver sharedTranslationTextReceiver) {
        readerActivity.sharedTranslationTextReceiver = sharedTranslationTextReceiver;
    }

    /* JADX INFO: renamed from: q */
    public static void m105149q(ReaderActivity readerActivity, ReaderShitStub readerShitStub) {
        readerActivity.shitStub = readerShitStub;
    }

    /* JADX INFO: renamed from: r */
    public static void m105150r(ReaderActivity readerActivity, UpdatesManager updatesManager) {
        readerActivity.updatesManager = updatesManager;
    }

    /* JADX INFO: renamed from: s */
    public static void m105151s(ReaderActivity readerActivity, VideoAdsManager videoAdsManager) {
        readerActivity.videoAdsManager = videoAdsManager;
    }

    /* JADX INFO: renamed from: t */
    public static void m105152t(ReaderActivity readerActivity, ReaderViewController.Factory factory) {
        readerActivity.viewControllerFactory = factory;
    }
}
