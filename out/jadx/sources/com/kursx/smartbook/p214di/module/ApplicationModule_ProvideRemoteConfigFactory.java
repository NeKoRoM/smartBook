package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.common.RemoteConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationModule_ProvideRemoteConfigFactory implements Factory<RemoteConfig> {

    /* JADX INFO: renamed from: a */
    private final Provider f108379a;

    /* JADX INFO: renamed from: b */
    public static RemoteConfig m101891b(Context context) {
        return (RemoteConfig) Preconditions.m143820e(ApplicationModule.f108372a.m101876f(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RemoteConfig get() {
        return m101891b((Context) this.f108379a.get());
    }
}
