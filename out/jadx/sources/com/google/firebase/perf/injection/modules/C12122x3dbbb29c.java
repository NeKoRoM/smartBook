package com.google.firebase.perf.injection.modules;

import com.google.android.datatransport.TransportFactory;
import com.google.firebase.inject.Provider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: renamed from: com.google.firebase.perf.injection.modules.FirebasePerformanceModule_ProvidesTransportFactoryProviderFactory */
/* JADX INFO: loaded from: classes8.dex */
public final class C12122x3dbbb29c implements Factory<Provider<TransportFactory>> {

    /* JADX INFO: renamed from: a */
    private final FirebasePerformanceModule f91477a;

    public C12122x3dbbb29c(FirebasePerformanceModule firebasePerformanceModule) {
        this.f91477a = firebasePerformanceModule;
    }

    /* JADX INFO: renamed from: a */
    public static C12122x3dbbb29c m85767a(FirebasePerformanceModule firebasePerformanceModule) {
        return new C12122x3dbbb29c(firebasePerformanceModule);
    }

    /* JADX INFO: renamed from: c */
    public static Provider m85768c(FirebasePerformanceModule firebasePerformanceModule) {
        return (Provider) Preconditions.m143818c(firebasePerformanceModule.m85748g(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Provider get() {
        return m85768c(this.f91477a);
    }
}
