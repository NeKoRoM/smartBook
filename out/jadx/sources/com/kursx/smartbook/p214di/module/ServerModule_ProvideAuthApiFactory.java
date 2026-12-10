package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.server.Interceptors;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.serialization.json.Json;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideAuthApiFactory implements Factory<AuthApi> {

    /* JADX INFO: renamed from: a */
    private final Provider f108431a;

    /* JADX INFO: renamed from: b */
    private final Provider f108432b;

    /* JADX INFO: renamed from: c */
    private final Provider f108433c;

    /* JADX INFO: renamed from: d */
    private final Provider f108434d;

    /* JADX INFO: renamed from: b */
    public static AuthApi m102008b(FirebaseRemoteConfig firebaseRemoteConfig, Interceptors interceptors, OkHttpClient.Builder builder, Json json) {
        return (AuthApi) Preconditions.m143820e(ServerModule.f108425a.m101995d(firebaseRemoteConfig, interceptors, builder, json));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AuthApi get() {
        return m102008b((FirebaseRemoteConfig) this.f108431a.get(), (Interceptors) this.f108432b.get(), (OkHttpClient.Builder) this.f108433c.get(), (Json) this.f108434d.get());
    }
}
