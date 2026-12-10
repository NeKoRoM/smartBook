package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.server.p220ai.open.router.OpenRouterApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideOpenRouterApiFactory implements Factory<OpenRouterApi> {

    /* JADX INFO: loaded from: classes4.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ServerModule_ProvideOpenRouterApiFactory f108442a = new ServerModule_ProvideOpenRouterApiFactory();
    }

    /* JADX INFO: renamed from: b */
    public static OpenRouterApi m102024b() {
        return (OpenRouterApi) Preconditions.m143820e(ServerModule.f108425a.m102003n());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OpenRouterApi get() {
        return m102024b();
    }
}
