package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.server.google.GoogleWordApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideGoogleBrowserApiFactory implements Factory<GoogleWordApi> {

    /* JADX INFO: loaded from: classes9.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ServerModule_ProvideGoogleBrowserApiFactory f108439a = new ServerModule_ProvideGoogleBrowserApiFactory();
    }

    /* JADX INFO: renamed from: b */
    public static GoogleWordApi m102018b() {
        return (GoogleWordApi) Preconditions.m143820e(ServerModule.f108425a.m102000i());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GoogleWordApi get() {
        return m102018b();
    }
}
