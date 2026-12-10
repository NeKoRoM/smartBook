package com.kursx.smartbook.p214di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideJsonFactory implements Factory<Json> {

    /* JADX INFO: loaded from: classes13.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ServerModule_ProvideJsonFactory f108440a = new ServerModule_ProvideJsonFactory();
    }

    /* JADX INFO: renamed from: b */
    public static Json m102020b() {
        return (Json) Preconditions.m143820e(ServerModule.f108425a.m102001j());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Json get() {
        return m102020b();
    }
}
