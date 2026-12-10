package com.kursx.smartbook.chapters.statistics.word;

import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@DaggerGenerated
@QualifierMetadata
public final class WordStatisticsDialog_MembersInjector implements MembersInjector<WordStatisticsDialog> {
    /* JADX INFO: renamed from: a */
    public static void m100993a(WordStatisticsDialog wordStatisticsDialog, ABTesting aBTesting) {
        wordStatisticsDialog.abTesting = aBTesting;
    }

    /* JADX INFO: renamed from: b */
    public static void m100994b(WordStatisticsDialog wordStatisticsDialog, AnalyticsImpl analyticsImpl) {
        wordStatisticsDialog.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: c */
    public static void m100995c(WordStatisticsDialog wordStatisticsDialog, ColorPreferences colorPreferences) {
        wordStatisticsDialog.colorPreferences = colorPreferences;
    }

    /* JADX INFO: renamed from: d */
    public static void m100996d(WordStatisticsDialog wordStatisticsDialog, DatabaseHelper databaseHelper) {
        wordStatisticsDialog.dbHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: e */
    public static void m100997e(WordStatisticsDialog wordStatisticsDialog, FilesManager filesManager) {
        wordStatisticsDialog.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: f */
    public static void m100998f(WordStatisticsDialog wordStatisticsDialog, KnownWordsRepository knownWordsRepository) {
        wordStatisticsDialog.knownWordsRepository = knownWordsRepository;
    }

    /* JADX INFO: renamed from: g */
    public static void m100999g(WordStatisticsDialog wordStatisticsDialog, Preferences preferences) {
        wordStatisticsDialog.prefs = preferences;
    }

    /* JADX INFO: renamed from: h */
    public static void m101000h(WordStatisticsDialog wordStatisticsDialog, PurchasesChecker purchasesChecker) {
        wordStatisticsDialog.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: i */
    public static void m101001i(WordStatisticsDialog wordStatisticsDialog, FirebaseRemoteConfig firebaseRemoteConfig) {
        wordStatisticsDialog.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: j */
    public static void m101002j(WordStatisticsDialog wordStatisticsDialog, Router router) {
        wordStatisticsDialog.router = router;
    }

    /* JADX INFO: renamed from: k */
    public static void m101003k(WordStatisticsDialog wordStatisticsDialog, Provider provider) {
        wordStatisticsDialog.wordCardManagerButtonController = provider;
    }
}
