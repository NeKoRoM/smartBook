package com.kursx.smartbook.settings.advanced;

import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class AdvancedSettingsFragment_MembersInjector implements MembersInjector<AdvancedSettingsFragment> {
    /* JADX INFO: renamed from: a */
    public static void m106958a(AdvancedSettingsFragment advancedSettingsFragment, ABTesting aBTesting) {
        advancedSettingsFragment.abTesting = aBTesting;
    }

    /* JADX INFO: renamed from: b */
    public static void m106959b(AdvancedSettingsFragment advancedSettingsFragment, Backends backends) {
        advancedSettingsFragment.backends = backends;
    }

    /* JADX INFO: renamed from: c */
    public static void m106960c(AdvancedSettingsFragment advancedSettingsFragment, DatabaseHelper databaseHelper) {
        advancedSettingsFragment.dbHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: d */
    public static void m106961d(AdvancedSettingsFragment advancedSettingsFragment, DirectoriesManager directoriesManager) {
        advancedSettingsFragment.directoriesManager = directoriesManager;
    }

    /* JADX INFO: renamed from: e */
    public static void m106962e(AdvancedSettingsFragment advancedSettingsFragment, EInkApi eInkApi) {
        advancedSettingsFragment.eInkApi = eInkApi;
    }

    /* JADX INFO: renamed from: f */
    public static void m106963f(AdvancedSettingsFragment advancedSettingsFragment, EmphasisM emphasisM) {
        advancedSettingsFragment.emphasisM = emphasisM;
    }

    /* JADX INFO: renamed from: g */
    public static void m106964g(AdvancedSettingsFragment advancedSettingsFragment, AdvancedSettingsViewModel.Factory factory) {
        advancedSettingsFragment.factory = factory;
    }

    /* JADX INFO: renamed from: h */
    public static void m106965h(AdvancedSettingsFragment advancedSettingsFragment, FilesManager filesManager) {
        advancedSettingsFragment.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: i */
    public static void m106966i(AdvancedSettingsFragment advancedSettingsFragment, InstalledFrom installedFrom) {
        advancedSettingsFragment.installedFrom = installedFrom;
    }

    /* JADX INFO: renamed from: j */
    public static void m106967j(AdvancedSettingsFragment advancedSettingsFragment, LanguageStorage languageStorage) {
        advancedSettingsFragment.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: k */
    public static void m106968k(AdvancedSettingsFragment advancedSettingsFragment, Preferences preferences) {
        advancedSettingsFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: l */
    public static void m106969l(AdvancedSettingsFragment advancedSettingsFragment, PurchasesChecker purchasesChecker) {
        advancedSettingsFragment.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: m */
    public static void m106970m(AdvancedSettingsFragment advancedSettingsFragment, RegionManagerImpl regionManagerImpl) {
        advancedSettingsFragment.regionManager = regionManagerImpl;
    }

    /* JADX INFO: renamed from: n */
    public static void m106971n(AdvancedSettingsFragment advancedSettingsFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        advancedSettingsFragment.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: o */
    public static void m106972o(AdvancedSettingsFragment advancedSettingsFragment, Router router) {
        advancedSettingsFragment.router = router;
    }

    /* JADX INFO: renamed from: p */
    public static void m106973p(AdvancedSettingsFragment advancedSettingsFragment, Server server) {
        advancedSettingsFragment.com.ironsource.zk.a java.lang.String = server;
    }

    /* JADX INFO: renamed from: q */
    public static void m106974q(AdvancedSettingsFragment advancedSettingsFragment, SettingsAdapter settingsAdapter) {
        advancedSettingsFragment.settingsAdapter = settingsAdapter;
    }

    /* JADX INFO: renamed from: r */
    public static void m106975r(AdvancedSettingsFragment advancedSettingsFragment, TranslateInspector translateInspector) {
        advancedSettingsFragment.translateInspector = translateInspector;
    }
}
