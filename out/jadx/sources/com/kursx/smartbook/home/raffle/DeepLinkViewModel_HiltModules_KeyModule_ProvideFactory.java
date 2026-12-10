package com.kursx.smartbook.home.raffle;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DeepLinkViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {

    /* JADX INFO: loaded from: classes13.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final DeepLinkViewModel_HiltModules_KeyModule_ProvideFactory f110086a = new DeepLinkViewModel_HiltModules_KeyModule_ProvideFactory();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m103328b() {
        return DeepLinkViewModel_HiltModules.KeyModule.m103327a();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean get() {
        return Boolean.valueOf(m103328b());
    }
}
