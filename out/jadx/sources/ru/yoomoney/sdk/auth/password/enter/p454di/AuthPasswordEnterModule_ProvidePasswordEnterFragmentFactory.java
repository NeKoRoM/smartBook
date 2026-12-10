package ru.yoomoney.sdk.auth.password.enter.p454di;

import androidx.fragment.app.Fragment;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.Lazy;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AuthPasswordEnterModule_ProvidePasswordEnterFragmentFactory implements Factory<Fragment> {
    private final Provider<AnalyticsLogger> analyticsLoggerProvider;
    private final Provider<Lazy<Config>> lazyConfigProvider;
    private final Provider<LoginRepository> loginRepositoryProvider;
    private final AuthPasswordEnterModule module;
    private final Provider<PasswordRecoveryRepository> passwordRecoveryRepositoryProvider;
    private final Provider<ProcessMapper> processMapperProvider;
    private final Provider<YooProfiler> profilerProvider;
    private final Provider<ResourceMapper> resourceMapperProvider;
    private final Provider<Router> routerProvider;
    private final Provider<ServerTimeRepository> serverTimeRepositoryProvider;

    public AuthPasswordEnterModule_ProvidePasswordEnterFragmentFactory(AuthPasswordEnterModule authPasswordEnterModule, Provider<Router> provider, Provider<ProcessMapper> provider2, Provider<Lazy<Config>> provider3, Provider<LoginRepository> provider4, Provider<PasswordRecoveryRepository> provider5, Provider<ResourceMapper> provider6, Provider<ServerTimeRepository> provider7, Provider<AnalyticsLogger> provider8, Provider<YooProfiler> provider9) {
        this.module = authPasswordEnterModule;
        this.routerProvider = provider;
        this.processMapperProvider = provider2;
        this.lazyConfigProvider = provider3;
        this.loginRepositoryProvider = provider4;
        this.passwordRecoveryRepositoryProvider = provider5;
        this.resourceMapperProvider = provider6;
        this.serverTimeRepositoryProvider = provider7;
        this.analyticsLoggerProvider = provider8;
        this.profilerProvider = provider9;
    }

    public static AuthPasswordEnterModule_ProvidePasswordEnterFragmentFactory create(AuthPasswordEnterModule authPasswordEnterModule, Provider<Router> provider, Provider<ProcessMapper> provider2, Provider<Lazy<Config>> provider3, Provider<LoginRepository> provider4, Provider<PasswordRecoveryRepository> provider5, Provider<ResourceMapper> provider6, Provider<ServerTimeRepository> provider7, Provider<AnalyticsLogger> provider8, Provider<YooProfiler> provider9) {
        return new AuthPasswordEnterModule_ProvidePasswordEnterFragmentFactory(authPasswordEnterModule, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static Fragment providePasswordEnterFragment(AuthPasswordEnterModule authPasswordEnterModule, Router router, ProcessMapper processMapper, Lazy<Config> lazy, LoginRepository loginRepository, PasswordRecoveryRepository passwordRecoveryRepository, ResourceMapper resourceMapper, ServerTimeRepository serverTimeRepository, AnalyticsLogger analyticsLogger, YooProfiler yooProfiler) {
        return (Fragment) Preconditions.m143820e(authPasswordEnterModule.providePasswordEnterFragment(router, processMapper, lazy, loginRepository, passwordRecoveryRepository, resourceMapper, serverTimeRepository, analyticsLogger, yooProfiler));
    }

    @Override // javax.inject.Provider
    public Fragment get() {
        return providePasswordEnterFragment(this.module, (Router) this.routerProvider.get(), (ProcessMapper) this.processMapperProvider.get(), (Lazy) this.lazyConfigProvider.get(), (LoginRepository) this.loginRepositoryProvider.get(), (PasswordRecoveryRepository) this.passwordRecoveryRepositoryProvider.get(), (ResourceMapper) this.resourceMapperProvider.get(), (ServerTimeRepository) this.serverTimeRepositoryProvider.get(), (AnalyticsLogger) this.analyticsLoggerProvider.get(), (YooProfiler) this.profilerProvider.get());
    }
}
