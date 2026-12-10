package com.google.firebase.perf;

import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes10.dex */
public final class FirebasePerformance_Factory implements Factory<FirebasePerformance> {

    /* JADX INFO: renamed from: a */
    private final Provider f91387a;

    /* JADX INFO: renamed from: b */
    private final Provider f91388b;

    /* JADX INFO: renamed from: c */
    private final Provider f91389c;

    /* JADX INFO: renamed from: d */
    private final Provider f91390d;

    /* JADX INFO: renamed from: e */
    private final Provider f91391e;

    /* JADX INFO: renamed from: f */
    private final Provider f91392f;

    /* JADX INFO: renamed from: g */
    private final Provider f91393g;

    public FirebasePerformance_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.f91387a = provider;
        this.f91388b = provider2;
        this.f91389c = provider3;
        this.f91390d = provider4;
        this.f91391e = provider5;
        this.f91392f = provider6;
        this.f91393g = provider7;
    }

    /* JADX INFO: renamed from: a */
    public static FirebasePerformance_Factory m85602a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new FirebasePerformance_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    /* JADX INFO: renamed from: c */
    public static FirebasePerformance m85603c(FirebaseApp firebaseApp, com.google.firebase.inject.Provider provider, FirebaseInstallationsApi firebaseInstallationsApi, com.google.firebase.inject.Provider provider2, RemoteConfigManager remoteConfigManager, ConfigResolver configResolver, SessionManager sessionManager) {
        return new FirebasePerformance(firebaseApp, provider, firebaseInstallationsApi, provider2, remoteConfigManager, configResolver, sessionManager);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FirebasePerformance get() {
        return m85603c((FirebaseApp) this.f91387a.get(), (com.google.firebase.inject.Provider) this.f91388b.get(), (FirebaseInstallationsApi) this.f91389c.get(), (com.google.firebase.inject.Provider) this.f91390d.get(), (RemoteConfigManager) this.f91391e.get(), (ConfigResolver) this.f91392f.get(), (SessionManager) this.f91393g.get());
    }
}
