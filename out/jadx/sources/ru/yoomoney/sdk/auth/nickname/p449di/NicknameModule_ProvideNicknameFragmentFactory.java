package ru.yoomoney.sdk.auth.nickname.p449di;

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
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;

/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class NicknameModule_ProvideNicknameFragmentFactory implements Factory<Fragment> {
    private final Provider<AccountRepository> accountRepositoryProvider;
    private final Provider<AnalyticsLogger> analyticsLoggerProvider;
    private final Provider<Lazy<Config>> lazyConfigProvider;
    private final NicknameModule module;
    private final Provider<ProcessMapper> processMapperProvider;
    private final Provider<ResourceMapper> resourceMapperProvider;
    private final Provider<ResultData> resultDataProvider;
    private final Provider<Router> routerProvider;

    public NicknameModule_ProvideNicknameFragmentFactory(NicknameModule nicknameModule, Provider<ResultData> provider, Provider<Lazy<Config>> provider2, Provider<AccountRepository> provider3, Provider<Router> provider4, Provider<ProcessMapper> provider5, Provider<ResourceMapper> provider6, Provider<AnalyticsLogger> provider7) {
        this.module = nicknameModule;
        this.resultDataProvider = provider;
        this.lazyConfigProvider = provider2;
        this.accountRepositoryProvider = provider3;
        this.routerProvider = provider4;
        this.processMapperProvider = provider5;
        this.resourceMapperProvider = provider6;
        this.analyticsLoggerProvider = provider7;
    }

    public static NicknameModule_ProvideNicknameFragmentFactory create(NicknameModule nicknameModule, Provider<ResultData> provider, Provider<Lazy<Config>> provider2, Provider<AccountRepository> provider3, Provider<Router> provider4, Provider<ProcessMapper> provider5, Provider<ResourceMapper> provider6, Provider<AnalyticsLogger> provider7) {
        return new NicknameModule_ProvideNicknameFragmentFactory(nicknameModule, provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static Fragment provideNicknameFragment(NicknameModule nicknameModule, ResultData resultData, Lazy<Config> lazy, AccountRepository accountRepository, Router router, ProcessMapper processMapper, ResourceMapper resourceMapper, AnalyticsLogger analyticsLogger) {
        return (Fragment) Preconditions.m143820e(nicknameModule.provideNicknameFragment(resultData, lazy, accountRepository, router, processMapper, resourceMapper, analyticsLogger));
    }

    @Override // javax.inject.Provider
    public Fragment get() {
        return provideNicknameFragment(this.module, (ResultData) this.resultDataProvider.get(), (Lazy) this.lazyConfigProvider.get(), (AccountRepository) this.accountRepositoryProvider.get(), (Router) this.routerProvider.get(), (ProcessMapper) this.processMapperProvider.get(), (ResourceMapper) this.resourceMapperProvider.get(), (AnalyticsLogger) this.analyticsLoggerProvider.get());
    }
}
