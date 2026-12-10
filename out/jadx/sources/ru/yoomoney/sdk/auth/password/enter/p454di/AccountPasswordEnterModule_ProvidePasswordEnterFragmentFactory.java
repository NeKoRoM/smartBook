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
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AccountPasswordEnterModule_ProvidePasswordEnterFragmentFactory implements Factory<Fragment> {
    private final Provider<EmailChangeRepository> emailChangeRepositoryProvider;
    private final Provider<Lazy<Config>> lazyConfigProvider;
    private final AccountPasswordEnterModule module;
    private final Provider<PasswordChangeRepository> passwordChangeRepositoryProvider;
    private final Provider<PasswordRecoveryRepository> passwordRecoveryRepositoryProvider;
    private final Provider<ProcessMapper> processMapperProvider;
    private final Provider<YooProfiler> profilerProvider;
    private final Provider<ResourceMapper> resourceMapperProvider;
    private final Provider<Router> routerProvider;
    private final Provider<ServerTimeRepository> serverTimeRepositoryProvider;

    public AccountPasswordEnterModule_ProvidePasswordEnterFragmentFactory(AccountPasswordEnterModule accountPasswordEnterModule, Provider<EmailChangeRepository> provider, Provider<PasswordChangeRepository> provider2, Provider<PasswordRecoveryRepository> provider3, Provider<Router> provider4, Provider<Lazy<Config>> provider5, Provider<ProcessMapper> provider6, Provider<ResourceMapper> provider7, Provider<ServerTimeRepository> provider8, Provider<YooProfiler> provider9) {
        this.module = accountPasswordEnterModule;
        this.emailChangeRepositoryProvider = provider;
        this.passwordChangeRepositoryProvider = provider2;
        this.passwordRecoveryRepositoryProvider = provider3;
        this.routerProvider = provider4;
        this.lazyConfigProvider = provider5;
        this.processMapperProvider = provider6;
        this.resourceMapperProvider = provider7;
        this.serverTimeRepositoryProvider = provider8;
        this.profilerProvider = provider9;
    }

    public static AccountPasswordEnterModule_ProvidePasswordEnterFragmentFactory create(AccountPasswordEnterModule accountPasswordEnterModule, Provider<EmailChangeRepository> provider, Provider<PasswordChangeRepository> provider2, Provider<PasswordRecoveryRepository> provider3, Provider<Router> provider4, Provider<Lazy<Config>> provider5, Provider<ProcessMapper> provider6, Provider<ResourceMapper> provider7, Provider<ServerTimeRepository> provider8, Provider<YooProfiler> provider9) {
        return new AccountPasswordEnterModule_ProvidePasswordEnterFragmentFactory(accountPasswordEnterModule, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static Fragment providePasswordEnterFragment(AccountPasswordEnterModule accountPasswordEnterModule, EmailChangeRepository emailChangeRepository, PasswordChangeRepository passwordChangeRepository, PasswordRecoveryRepository passwordRecoveryRepository, Router router, Lazy<Config> lazy, ProcessMapper processMapper, ResourceMapper resourceMapper, ServerTimeRepository serverTimeRepository, YooProfiler yooProfiler) {
        return (Fragment) Preconditions.m143820e(accountPasswordEnterModule.providePasswordEnterFragment(emailChangeRepository, passwordChangeRepository, passwordRecoveryRepository, router, lazy, processMapper, resourceMapper, serverTimeRepository, yooProfiler));
    }

    @Override // javax.inject.Provider
    public Fragment get() {
        return providePasswordEnterFragment(this.module, (EmailChangeRepository) this.emailChangeRepositoryProvider.get(), (PasswordChangeRepository) this.passwordChangeRepositoryProvider.get(), (PasswordRecoveryRepository) this.passwordRecoveryRepositoryProvider.get(), (Router) this.routerProvider.get(), (Lazy) this.lazyConfigProvider.get(), (ProcessMapper) this.processMapperProvider.get(), (ResourceMapper) this.resourceMapperProvider.get(), (ServerTimeRepository) this.serverTimeRepositoryProvider.get(), (YooProfiler) this.profilerProvider.get());
    }
}
