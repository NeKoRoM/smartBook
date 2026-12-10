package com.google.firebase.perf.injection.modules;

import com.google.firebase.perf.session.SessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes11.dex */
public final class FirebasePerformanceModule_ProvidesSessionManagerFactory implements Factory<SessionManager> {

    /* JADX INFO: renamed from: a */
    private final FirebasePerformanceModule f91476a;

    public FirebasePerformanceModule_ProvidesSessionManagerFactory(FirebasePerformanceModule firebasePerformanceModule) {
        this.f91476a = firebasePerformanceModule;
    }

    /* JADX INFO: renamed from: a */
    public static FirebasePerformanceModule_ProvidesSessionManagerFactory m85764a(FirebasePerformanceModule firebasePerformanceModule) {
        return new FirebasePerformanceModule_ProvidesSessionManagerFactory(firebasePerformanceModule);
    }

    /* JADX INFO: renamed from: c */
    public static SessionManager m85765c(FirebasePerformanceModule firebasePerformanceModule) {
        return (SessionManager) Preconditions.m143818c(firebasePerformanceModule.m85747f(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SessionManager get() {
        return m85765c(this.f91476a);
    }
}
