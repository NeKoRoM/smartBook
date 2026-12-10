package com.google.firebase.perf.injection.modules;

import com.google.firebase.FirebaseApp;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import dagger.Module;

/* JADX INFO: loaded from: classes3.dex */
@Module
public class FirebasePerformanceModule {

    /* JADX INFO: renamed from: a */
    private final FirebaseApp f91467a;

    /* JADX INFO: renamed from: b */
    private final FirebaseInstallationsApi f91468b;

    /* JADX INFO: renamed from: c */
    private final Provider f91469c;

    /* JADX INFO: renamed from: d */
    private final Provider f91470d;

    public FirebasePerformanceModule(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, Provider provider, Provider provider2) {
        this.f91467a = firebaseApp;
        this.f91468b = firebaseInstallationsApi;
        this.f91469c = provider;
        this.f91470d = provider2;
    }

    /* JADX INFO: renamed from: a */
    ConfigResolver m85742a() {
        return ConfigResolver.m85639g();
    }

    /* JADX INFO: renamed from: b */
    FirebaseApp m85743b() {
        return this.f91467a;
    }

    /* JADX INFO: renamed from: c */
    FirebaseInstallationsApi m85744c() {
        return this.f91468b;
    }

    /* JADX INFO: renamed from: d */
    Provider m85745d() {
        return this.f91469c;
    }

    /* JADX INFO: renamed from: e */
    RemoteConfigManager m85746e() {
        return RemoteConfigManager.getInstance();
    }

    /* JADX INFO: renamed from: f */
    SessionManager m85747f() {
        return SessionManager.getInstance();
    }

    /* JADX INFO: renamed from: g */
    Provider m85748g() {
        return this.f91470d;
    }
}
