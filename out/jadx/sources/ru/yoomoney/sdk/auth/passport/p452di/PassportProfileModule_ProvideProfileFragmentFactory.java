package ru.yoomoney.sdk.auth.passport.p452di;

import androidx.fragment.app.Fragment;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.Lazy;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeRepository;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class PassportProfileModule_ProvideProfileFragmentFactory implements Factory<Fragment> {
    private final Provider<AccountRepository> accountRepositoryProvider;
    private final Provider<AnalyticsLogger> analyticsLoggerProvider;
    private final Provider<ClientAppParams> clientAppParamsProvider;
    private final Provider<EmailChangeRepository> emailChangeRepositoryProvider;
    private final Provider<Lazy<Config>> lazyConfigProvider;
    private final Provider<Lazy<RemoteConfig>> lazyRemoteConfigProvider;
    private final PassportProfileModule module;
    private final Provider<PasswordChangeRepository> passwordChangeRepositoryProvider;
    private final Provider<PhoneChangeRepository> phoneChangeRepositoryProvider;
    private final Provider<ProcessMapper> processMapperProvider;
    private final Provider<YooProfiler> profilerProvider;
    private final Provider<ResourceMapper> resourceMapperProvider;
    private final Provider<ResultData> resultDataProvider;
    private final Provider<Router> routerProvider;
    private final Provider<ServerTimeRepository> serverTimeRepositoryProvider;
    private final Provider<SocialAccountRepository> socialAccountRepositoryProvider;

    public PassportProfileModule_ProvideProfileFragmentFactory(PassportProfileModule passportProfileModule, Provider<ResultData> provider, Provider<Lazy<Config>> provider2, Provider<AccountRepository> provider3, Provider<EmailChangeRepository> provider4, Provider<PhoneChangeRepository> provider5, Provider<PasswordChangeRepository> provider6, Provider<YooProfiler> provider7, Provider<Router> provider8, Provider<ProcessMapper> provider9, Provider<ResourceMapper> provider10, Provider<AnalyticsLogger> provider11, Provider<ServerTimeRepository> provider12, Provider<SocialAccountRepository> provider13, Provider<ClientAppParams> provider14, Provider<Lazy<RemoteConfig>> provider15) {
        this.module = passportProfileModule;
        this.resultDataProvider = provider;
        this.lazyConfigProvider = provider2;
        this.accountRepositoryProvider = provider3;
        this.emailChangeRepositoryProvider = provider4;
        this.phoneChangeRepositoryProvider = provider5;
        this.passwordChangeRepositoryProvider = provider6;
        this.profilerProvider = provider7;
        this.routerProvider = provider8;
        this.processMapperProvider = provider9;
        this.resourceMapperProvider = provider10;
        this.analyticsLoggerProvider = provider11;
        this.serverTimeRepositoryProvider = provider12;
        this.socialAccountRepositoryProvider = provider13;
        this.clientAppParamsProvider = provider14;
        this.lazyRemoteConfigProvider = provider15;
    }

    public static PassportProfileModule_ProvideProfileFragmentFactory create(PassportProfileModule passportProfileModule, Provider<ResultData> provider, Provider<Lazy<Config>> provider2, Provider<AccountRepository> provider3, Provider<EmailChangeRepository> provider4, Provider<PhoneChangeRepository> provider5, Provider<PasswordChangeRepository> provider6, Provider<YooProfiler> provider7, Provider<Router> provider8, Provider<ProcessMapper> provider9, Provider<ResourceMapper> provider10, Provider<AnalyticsLogger> provider11, Provider<ServerTimeRepository> provider12, Provider<SocialAccountRepository> provider13, Provider<ClientAppParams> provider14, Provider<Lazy<RemoteConfig>> provider15) {
        return new PassportProfileModule_ProvideProfileFragmentFactory(passportProfileModule, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static Fragment provideProfileFragment(PassportProfileModule passportProfileModule, ResultData resultData, Lazy<Config> lazy, AccountRepository accountRepository, EmailChangeRepository emailChangeRepository, PhoneChangeRepository phoneChangeRepository, PasswordChangeRepository passwordChangeRepository, YooProfiler yooProfiler, Router router, ProcessMapper processMapper, ResourceMapper resourceMapper, AnalyticsLogger analyticsLogger, ServerTimeRepository serverTimeRepository, SocialAccountRepository socialAccountRepository, ClientAppParams clientAppParams, Lazy<RemoteConfig> lazy2) {
        return (Fragment) Preconditions.m143820e(passportProfileModule.provideProfileFragment(resultData, lazy, accountRepository, emailChangeRepository, phoneChangeRepository, passwordChangeRepository, yooProfiler, router, processMapper, resourceMapper, analyticsLogger, serverTimeRepository, socialAccountRepository, clientAppParams, lazy2));
    }

    @Override // javax.inject.Provider
    public Fragment get() {
        return provideProfileFragment(this.module, (ResultData) this.resultDataProvider.get(), (Lazy) this.lazyConfigProvider.get(), (AccountRepository) this.accountRepositoryProvider.get(), (EmailChangeRepository) this.emailChangeRepositoryProvider.get(), (PhoneChangeRepository) this.phoneChangeRepositoryProvider.get(), (PasswordChangeRepository) this.passwordChangeRepositoryProvider.get(), (YooProfiler) this.profilerProvider.get(), (Router) this.routerProvider.get(), (ProcessMapper) this.processMapperProvider.get(), (ResourceMapper) this.resourceMapperProvider.get(), (AnalyticsLogger) this.analyticsLoggerProvider.get(), (ServerTimeRepository) this.serverTimeRepositoryProvider.get(), (SocialAccountRepository) this.socialAccountRepositoryProvider.get(), (ClientAppParams) this.clientAppParamsProvider.get(), (Lazy) this.lazyRemoteConfigProvider.get());
    }
}
