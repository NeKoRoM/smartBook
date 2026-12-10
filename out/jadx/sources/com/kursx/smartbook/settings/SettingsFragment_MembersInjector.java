package com.kursx.smartbook.settings;

import com.kursx.smartbook.auth.UserDialog;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class SettingsFragment_MembersInjector implements MembersInjector<SettingsFragment> {
    /* JADX INFO: renamed from: a */
    public static void m106741a(SettingsFragment settingsFragment, AnalyticsImpl analyticsImpl) {
        settingsFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m106742b(SettingsFragment settingsFragment, LanguageStorage languageStorage) {
        settingsFragment.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: c */
    public static void m106743c(SettingsFragment settingsFragment, Preferences preferences) {
        settingsFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: d */
    public static void m106744d(SettingsFragment settingsFragment, Profile profile) {
        settingsFragment.profile = profile;
    }

    /* JADX INFO: renamed from: e */
    public static void m106745e(SettingsFragment settingsFragment, PurchasesChecker purchasesChecker) {
        settingsFragment.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: f */
    public static void m106746f(SettingsFragment settingsFragment, ReadingTimeRepository readingTimeRepository) {
        settingsFragment.readingTimeRepository = readingTimeRepository;
    }

    /* JADX INFO: renamed from: g */
    public static void m106747g(SettingsFragment settingsFragment, RegionManagerImpl regionManagerImpl) {
        settingsFragment.regionManager = regionManagerImpl;
    }

    /* JADX INFO: renamed from: h */
    public static void m106748h(SettingsFragment settingsFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        settingsFragment.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: i */
    public static void m106749i(SettingsFragment settingsFragment, Router router) {
        settingsFragment.router = router;
    }

    /* JADX INFO: renamed from: j */
    public static void m106750j(SettingsFragment settingsFragment, UpdatesManager updatesManager) {
        settingsFragment.updatesManager = updatesManager;
    }

    /* JADX INFO: renamed from: k */
    public static void m106751k(SettingsFragment settingsFragment, UserDialog userDialog) {
        settingsFragment.userDialog = userDialog;
    }
}
