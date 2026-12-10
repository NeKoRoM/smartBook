package com.kursx.smartbook.settings.reader;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes11.dex */
@DaggerGenerated
@QualifierMetadata
public final class InterfaceSettingsFragment_MembersInjector implements MembersInjector<InterfaceSettingsFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107523a(InterfaceSettingsFragment interfaceSettingsFragment, ABTesting aBTesting) {
        interfaceSettingsFragment.abTesting = aBTesting;
    }

    /* JADX INFO: renamed from: b */
    public static void m107524b(InterfaceSettingsFragment interfaceSettingsFragment, LanguageStorage languageStorage) {
        interfaceSettingsFragment.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: c */
    public static void m107525c(InterfaceSettingsFragment interfaceSettingsFragment, Preferences preferences) {
        interfaceSettingsFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: d */
    public static void m107526d(InterfaceSettingsFragment interfaceSettingsFragment, PurchasesChecker purchasesChecker) {
        interfaceSettingsFragment.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: e */
    public static void m107527e(InterfaceSettingsFragment interfaceSettingsFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        interfaceSettingsFragment.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: f */
    public static void m107528f(InterfaceSettingsFragment interfaceSettingsFragment, Router router) {
        interfaceSettingsFragment.router = router;
    }

    /* JADX INFO: renamed from: g */
    public static void m107529g(InterfaceSettingsFragment interfaceSettingsFragment, ABTesting aBTesting) {
        interfaceSettingsFragment.settings = aBTesting;
    }
}
