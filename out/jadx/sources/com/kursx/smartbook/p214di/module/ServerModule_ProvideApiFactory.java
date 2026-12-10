package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Interceptors;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideApiFactory implements Factory<Api> {

    /* JADX INFO: renamed from: a */
    private final Provider f108426a;

    /* JADX INFO: renamed from: b */
    private final Provider f108427b;

    /* JADX INFO: renamed from: c */
    private final Provider f108428c;

    /* JADX INFO: renamed from: d */
    private final Provider f108429d;

    /* JADX INFO: renamed from: e */
    private final Provider f108430e;

    /* JADX INFO: renamed from: b */
    public static Api m102006b(Context context, FirebaseRemoteConfig firebaseRemoteConfig, Interceptors interceptors, Preferences preferences, OkHttpClient.Builder builder) {
        return (Api) Preconditions.m143820e(ServerModule.f108425a.m101994c(context, firebaseRemoteConfig, interceptors, preferences, builder));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Api get() {
        return m102006b((Context) this.f108426a.get(), (FirebaseRemoteConfig) this.f108427b.get(), (Interceptors) this.f108428c.get(), (Preferences) this.f108429d.get(), (OkHttpClient.Builder) this.f108430e.get());
    }
}
