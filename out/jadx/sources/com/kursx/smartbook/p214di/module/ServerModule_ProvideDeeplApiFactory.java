package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.server.text.deepl.DeeplApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideDeeplApiFactory implements Factory<DeeplApi> {

    /* JADX INFO: loaded from: classes14.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ServerModule_ProvideDeeplApiFactory f108437a = new ServerModule_ProvideDeeplApiFactory();
    }

    /* JADX INFO: renamed from: b */
    public static DeeplApi m102014b() {
        return (DeeplApi) Preconditions.m143820e(ServerModule.f108425a.m101998g());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DeeplApi get() {
        return m102014b();
    }
}
