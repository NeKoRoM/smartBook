package com.google.firebase.perf.injection.modules;

import com.google.firebase.perf.config.ConfigResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class FirebasePerformanceModule_ProvidesConfigResolverFactory implements Factory<ConfigResolver> {

    /* JADX INFO: renamed from: a */
    private final FirebasePerformanceModule f91471a;

    public FirebasePerformanceModule_ProvidesConfigResolverFactory(FirebasePerformanceModule firebasePerformanceModule) {
        this.f91471a = firebasePerformanceModule;
    }

    /* JADX INFO: renamed from: a */
    public static FirebasePerformanceModule_ProvidesConfigResolverFactory m85749a(FirebasePerformanceModule firebasePerformanceModule) {
        return new FirebasePerformanceModule_ProvidesConfigResolverFactory(firebasePerformanceModule);
    }

    /* JADX INFO: renamed from: c */
    public static ConfigResolver m85750c(FirebasePerformanceModule firebasePerformanceModule) {
        return (ConfigResolver) Preconditions.m143818c(firebasePerformanceModule.m85742a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConfigResolver get() {
        return m85750c(this.f91471a);
    }
}
