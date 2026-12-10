package com.kursx.smartbook.auth.view;

import com.kursx.smartbook.auth.RegistrationViewModel;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes8.dex */
@DaggerGenerated
@QualifierMetadata
public final class RegistrationFragment_MembersInjector implements MembersInjector<RegistrationFragment> {
    /* JADX INFO: renamed from: a */
    public static void m100286a(RegistrationFragment registrationFragment, AnalyticsImpl analyticsImpl) {
        registrationFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m100287b(RegistrationFragment registrationFragment, NetworkManager networkManager) {
        registrationFragment.networkManager = networkManager;
    }

    /* JADX INFO: renamed from: c */
    public static void m100288c(RegistrationFragment registrationFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        registrationFragment.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: d */
    public static void m100289d(RegistrationFragment registrationFragment, Router router) {
        registrationFragment.router = router;
    }

    /* JADX INFO: renamed from: e */
    public static void m100290e(RegistrationFragment registrationFragment, StringResource stringResource) {
        registrationFragment.stringResource = stringResource;
    }

    /* JADX INFO: renamed from: f */
    public static void m100291f(RegistrationFragment registrationFragment, RegistrationViewModel.Factory factory) {
        registrationFragment.viewModelFactory = factory;
    }
}
