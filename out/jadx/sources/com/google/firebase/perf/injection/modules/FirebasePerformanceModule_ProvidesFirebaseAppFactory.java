package com.google.firebase.perf.injection.modules;

import com.google.firebase.FirebaseApp;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class FirebasePerformanceModule_ProvidesFirebaseAppFactory implements Factory<FirebaseApp> {

    /* JADX INFO: renamed from: a */
    private final FirebasePerformanceModule f91472a;

    public FirebasePerformanceModule_ProvidesFirebaseAppFactory(FirebasePerformanceModule firebasePerformanceModule) {
        this.f91472a = firebasePerformanceModule;
    }

    /* JADX INFO: renamed from: a */
    public static FirebasePerformanceModule_ProvidesFirebaseAppFactory m85752a(FirebasePerformanceModule firebasePerformanceModule) {
        return new FirebasePerformanceModule_ProvidesFirebaseAppFactory(firebasePerformanceModule);
    }

    /* JADX INFO: renamed from: c */
    public static FirebaseApp m85753c(FirebasePerformanceModule firebasePerformanceModule) {
        return (FirebaseApp) Preconditions.m143818c(firebasePerformanceModule.m85743b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FirebaseApp get() {
        return m85753c(this.f91472a);
    }
}
