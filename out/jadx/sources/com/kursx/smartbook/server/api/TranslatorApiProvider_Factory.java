package com.kursx.smartbook.server.api;

import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Interceptors;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TranslatorApiProvider_Factory implements Factory<TranslatorApiProvider> {

    /* JADX INFO: renamed from: a */
    private final Provider f114746a;

    /* JADX INFO: renamed from: b */
    private final Provider f114747b;

    /* JADX INFO: renamed from: c */
    private final Provider f114748c;

    /* JADX INFO: renamed from: d */
    private final Provider f114749d;

    /* JADX INFO: renamed from: b */
    public static TranslatorApiProvider m106260b(FirebaseRemoteConfig firebaseRemoteConfig, Backends backends, Interceptors interceptors, Provider provider) {
        return new TranslatorApiProvider(firebaseRemoteConfig, backends, interceptors, provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TranslatorApiProvider get() {
        return m106260b((FirebaseRemoteConfig) this.f114746a.get(), (Backends) this.f114747b.get(), (Interceptors) this.f114748c.get(), this.f114749d);
    }
}
