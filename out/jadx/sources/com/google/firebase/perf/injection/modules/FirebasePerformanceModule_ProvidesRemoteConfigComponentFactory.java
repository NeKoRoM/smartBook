package com.google.firebase.perf.injection.modules;

import com.google.firebase.inject.Provider;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class FirebasePerformanceModule_ProvidesRemoteConfigComponentFactory implements Factory<Provider<RemoteConfigComponent>> {

    /* JADX INFO: renamed from: a */
    private final FirebasePerformanceModule f91474a;

    public FirebasePerformanceModule_ProvidesRemoteConfigComponentFactory(FirebasePerformanceModule firebasePerformanceModule) {
        this.f91474a = firebasePerformanceModule;
    }

    /* JADX INFO: renamed from: a */
    public static FirebasePerformanceModule_ProvidesRemoteConfigComponentFactory m85758a(FirebasePerformanceModule firebasePerformanceModule) {
        return new FirebasePerformanceModule_ProvidesRemoteConfigComponentFactory(firebasePerformanceModule);
    }

    /* JADX INFO: renamed from: c */
    public static Provider m85759c(FirebasePerformanceModule firebasePerformanceModule) {
        return (Provider) Preconditions.m143818c(firebasePerformanceModule.m85745d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Provider get() {
        return m85759c(this.f91474a);
    }
}
