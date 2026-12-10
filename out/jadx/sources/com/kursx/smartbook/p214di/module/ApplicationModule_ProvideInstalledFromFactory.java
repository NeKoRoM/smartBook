package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.common.InstalledFrom;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationModule_ProvideInstalledFromFactory implements Factory<InstalledFrom> {

    /* JADX INFO: loaded from: classes8.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ApplicationModule_ProvideInstalledFromFactory f108377a = new ApplicationModule_ProvideInstalledFromFactory();
    }

    /* JADX INFO: renamed from: b */
    public static InstalledFrom m101887b() {
        return (InstalledFrom) Preconditions.m143820e(ApplicationModule.f108372a.m101874d());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public InstalledFrom get() {
        return m101887b();
    }
}
