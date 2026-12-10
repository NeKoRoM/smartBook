package com.kursx.smartbook.auth.view;

import com.kursx.smartbook.auth.LoginViewModel;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes4.dex */
@DaggerGenerated
@QualifierMetadata
public final class LoginFragment_MembersInjector implements MembersInjector<LoginFragment> {
    /* JADX INFO: renamed from: a */
    public static void m100253a(LoginFragment loginFragment, AnalyticsImpl analyticsImpl) {
        loginFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m100254b(LoginFragment loginFragment, NetworkManager networkManager) {
        loginFragment.networkManager = networkManager;
    }

    /* JADX INFO: renamed from: c */
    public static void m100255c(LoginFragment loginFragment, FirebaseRemoteConfig firebaseRemoteConfig) {
        loginFragment.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: d */
    public static void m100256d(LoginFragment loginFragment, StringResource stringResource) {
        loginFragment.stringResource = stringResource;
    }

    /* JADX INFO: renamed from: e */
    public static void m100257e(LoginFragment loginFragment, LoginViewModel.Factory factory) {
        loginFragment.viewModelFactory = factory;
    }
}
