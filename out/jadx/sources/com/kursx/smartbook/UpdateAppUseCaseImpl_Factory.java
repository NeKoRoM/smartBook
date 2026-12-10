package com.kursx.smartbook;

import com.kursx.smartbook.common.RemoteConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class UpdateAppUseCaseImpl_Factory implements Factory<UpdateAppUseCaseImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f105648a;

    /* JADX INFO: renamed from: b */
    public static UpdateAppUseCaseImpl m100066b(RemoteConfig remoteConfig) {
        return new UpdateAppUseCaseImpl(remoteConfig);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UpdateAppUseCaseImpl get() {
        return m100066b((RemoteConfig) this.f105648a.get());
    }
}
