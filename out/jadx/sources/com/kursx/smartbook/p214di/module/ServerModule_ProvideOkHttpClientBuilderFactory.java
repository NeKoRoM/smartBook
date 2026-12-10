package com.kursx.smartbook.p214di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideOkHttpClientBuilderFactory implements Factory<OkHttpClient.Builder> {

    /* JADX INFO: loaded from: classes2.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ServerModule_ProvideOkHttpClientBuilderFactory f108441a = new ServerModule_ProvideOkHttpClientBuilderFactory();
    }

    /* JADX INFO: renamed from: b */
    public static OkHttpClient.Builder m102022b() {
        return (OkHttpClient.Builder) Preconditions.m143820e(ServerModule.f108425a.m102002l());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OkHttpClient.Builder get() {
        return m102022b();
    }
}
