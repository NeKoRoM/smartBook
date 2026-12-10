package ru.yoomoney.sdk.auth.api.p437di.auth;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import ru.yoomoney.sdk.auth.router.Router;

/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AuthEntryModule_ProvideRouterFactory implements Factory<Router> {
    private final AuthEntryModule module;

    public AuthEntryModule_ProvideRouterFactory(AuthEntryModule authEntryModule) {
        this.module = authEntryModule;
    }

    public static AuthEntryModule_ProvideRouterFactory create(AuthEntryModule authEntryModule) {
        return new AuthEntryModule_ProvideRouterFactory(authEntryModule);
    }

    public static Router provideRouter(AuthEntryModule authEntryModule) {
        return (Router) Preconditions.m143820e(authEntryModule.provideRouter());
    }

    @Override // javax.inject.Provider
    public Router get() {
        return provideRouter(this.module);
    }
}
