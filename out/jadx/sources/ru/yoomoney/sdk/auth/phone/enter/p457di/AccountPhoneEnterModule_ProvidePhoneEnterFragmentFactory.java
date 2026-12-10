package ru.yoomoney.sdk.auth.phone.enter.p457di;

import androidx.fragment.app.Fragment;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.Lazy;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;

/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AccountPhoneEnterModule_ProvidePhoneEnterFragmentFactory implements Factory<Fragment> {
    private final Provider<AnalyticsLogger> analyticsLoggerProvider;
    private final Provider<Lazy<Config>> lazyConfigProvider;
    private final AccountPhoneEnterModule module;
    private final Provider<PasswordRecoveryRepository> passwordRecoveryRepositoryProvider;
    private final Provider<PhoneChangeRepository> phoneChangeRepositoryProvider;
    private final Provider<ProcessMapper> processMapperProvider;
    private final Provider<ResourceMapper> resourceMapperProvider;
    private final Provider<ResultData> resultDataProvider;
    private final Provider<Router> routerProvider;
    private final Provider<ServerTimeRepository> serverTimeRepositoryProvider;

    public AccountPhoneEnterModule_ProvidePhoneEnterFragmentFactory(AccountPhoneEnterModule accountPhoneEnterModule, Provider<PhoneChangeRepository> provider, Provider<PasswordRecoveryRepository> provider2, Provider<Router> provider3, Provider<Lazy<Config>> provider4, Provider<ProcessMapper> provider5, Provider<ResourceMapper> provider6, Provider<ResultData> provider7, Provider<ServerTimeRepository> provider8, Provider<AnalyticsLogger> provider9) {
        this.module = accountPhoneEnterModule;
        this.phoneChangeRepositoryProvider = provider;
        this.passwordRecoveryRepositoryProvider = provider2;
        this.routerProvider = provider3;
        this.lazyConfigProvider = provider4;
        this.processMapperProvider = provider5;
        this.resourceMapperProvider = provider6;
        this.resultDataProvider = provider7;
        this.serverTimeRepositoryProvider = provider8;
        this.analyticsLoggerProvider = provider9;
    }

    public static AccountPhoneEnterModule_ProvidePhoneEnterFragmentFactory create(AccountPhoneEnterModule accountPhoneEnterModule, Provider<PhoneChangeRepository> provider, Provider<PasswordRecoveryRepository> provider2, Provider<Router> provider3, Provider<Lazy<Config>> provider4, Provider<ProcessMapper> provider5, Provider<ResourceMapper> provider6, Provider<ResultData> provider7, Provider<ServerTimeRepository> provider8, Provider<AnalyticsLogger> provider9) {
        return new AccountPhoneEnterModule_ProvidePhoneEnterFragmentFactory(accountPhoneEnterModule, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static Fragment providePhoneEnterFragment(AccountPhoneEnterModule accountPhoneEnterModule, PhoneChangeRepository phoneChangeRepository, PasswordRecoveryRepository passwordRecoveryRepository, Router router, Lazy<Config> lazy, ProcessMapper processMapper, ResourceMapper resourceMapper, ResultData resultData, ServerTimeRepository serverTimeRepository, AnalyticsLogger analyticsLogger) {
        return (Fragment) Preconditions.m143820e(accountPhoneEnterModule.providePhoneEnterFragment(phoneChangeRepository, passwordRecoveryRepository, router, lazy, processMapper, resourceMapper, resultData, serverTimeRepository, analyticsLogger));
    }

    @Override // javax.inject.Provider
    public Fragment get() {
        return providePhoneEnterFragment(this.module, (PhoneChangeRepository) this.phoneChangeRepositoryProvider.get(), (PasswordRecoveryRepository) this.passwordRecoveryRepositoryProvider.get(), (Router) this.routerProvider.get(), (Lazy) this.lazyConfigProvider.get(), (ProcessMapper) this.processMapperProvider.get(), (ResourceMapper) this.resourceMapperProvider.get(), (ResultData) this.resultDataProvider.get(), (ServerTimeRepository) this.serverTimeRepositoryProvider.get(), (AnalyticsLogger) this.analyticsLoggerProvider.get());
    }
}
