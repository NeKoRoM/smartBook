package com.kursx.smartbook.home.onboarding;

import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class OldOnboardingFragment_MembersInjector implements MembersInjector<OldOnboardingFragment> {
    /* JADX INFO: renamed from: a */
    public static void m103313a(OldOnboardingFragment oldOnboardingFragment, AnalyticsImpl analyticsImpl) {
        oldOnboardingFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m103314b(OldOnboardingFragment oldOnboardingFragment, OnboardingViewModel.Factory factory) {
        oldOnboardingFragment.factory = factory;
    }

    /* JADX INFO: renamed from: c */
    public static void m103315c(OldOnboardingFragment oldOnboardingFragment, LanguageStorage languageStorage) {
        oldOnboardingFragment.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: d */
    public static void m103316d(OldOnboardingFragment oldOnboardingFragment, Preferences preferences) {
        oldOnboardingFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: e */
    public static void m103317e(OldOnboardingFragment oldOnboardingFragment, RegionManager regionManager) {
        oldOnboardingFragment.regionManager = regionManager;
    }

    /* JADX INFO: renamed from: f */
    public static void m103318f(OldOnboardingFragment oldOnboardingFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        oldOnboardingFragment.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: g */
    public static void m103319g(OldOnboardingFragment oldOnboardingFragment, Router router) {
        oldOnboardingFragment.router = router;
    }
}
