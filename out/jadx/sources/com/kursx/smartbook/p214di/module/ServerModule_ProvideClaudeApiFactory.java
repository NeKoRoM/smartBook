package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.server.p220ai.claude.ClaudeApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideClaudeApiFactory implements Factory<ClaudeApi> {

    /* JADX INFO: loaded from: classes4.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ServerModule_ProvideClaudeApiFactory f108436a = new ServerModule_ProvideClaudeApiFactory();
    }

    /* JADX INFO: renamed from: b */
    public static ClaudeApi m102012b() {
        return (ClaudeApi) Preconditions.m143820e(ServerModule.f108425a.m101997f());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ClaudeApi get() {
        return m102012b();
    }
}
