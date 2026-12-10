package com.kursx.smartbook.parallator;

import com.kursx.smartbook.ads.interstitial.IronSourceInterstitialAds;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes14.dex */
@DaggerGenerated
@QualifierMetadata
public final class ParallatorActivity_MembersInjector implements MembersInjector<ParallatorActivity> {
    /* JADX INFO: renamed from: a */
    public static void m104812a(ParallatorActivity parallatorActivity, AnalyticsImpl analyticsImpl) {
        parallatorActivity.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m104813b(ParallatorActivity parallatorActivity, BooksDao booksDao) {
        parallatorActivity.booksDao = booksDao;
    }

    /* JADX INFO: renamed from: c */
    public static void m104814c(ParallatorActivity parallatorActivity, BooksRepository booksRepository) {
        parallatorActivity.booksRepository = booksRepository;
    }

    /* JADX INFO: renamed from: d */
    public static void m104815d(ParallatorActivity parallatorActivity, BookCreatingViewModel.Factory factory) {
        parallatorActivity.creatingViewModelAssistedFactory = factory;
    }

    /* JADX INFO: renamed from: e */
    public static void m104816e(ParallatorActivity parallatorActivity, DatabaseHelper databaseHelper) {
        parallatorActivity.dbHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: f */
    public static void m104817f(ParallatorActivity parallatorActivity, FilesManager filesManager) {
        parallatorActivity.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: g */
    public static void m104818g(ParallatorActivity parallatorActivity, IronSourceInterstitialAds ironSourceInterstitialAds) {
        parallatorActivity.ironSourceInterstitialAds = ironSourceInterstitialAds;
    }

    /* JADX INFO: renamed from: h */
    public static void m104819h(ParallatorActivity parallatorActivity, LanguageStorage languageStorage) {
        parallatorActivity.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: i */
    public static void m104820i(ParallatorActivity parallatorActivity, Preferences preferences) {
        parallatorActivity.prefs = preferences;
    }

    /* JADX INFO: renamed from: j */
    public static void m104821j(ParallatorActivity parallatorActivity, PurchasesChecker purchasesChecker) {
        parallatorActivity.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: k */
    public static void m104822k(ParallatorActivity parallatorActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        parallatorActivity.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: l */
    public static void m104823l(ParallatorActivity parallatorActivity, Router router) {
        parallatorActivity.router = router;
    }

    /* JADX INFO: renamed from: m */
    public static void m104824m(ParallatorActivity parallatorActivity, StringResource stringResource) {
        parallatorActivity.stringResource = stringResource;
    }

    /* JADX INFO: renamed from: n */
    public static void m104825n(ParallatorActivity parallatorActivity, BookUpdatingViewModel.Factory factory) {
        parallatorActivity.updatingViewModelAssistedFactory = factory;
    }
}
