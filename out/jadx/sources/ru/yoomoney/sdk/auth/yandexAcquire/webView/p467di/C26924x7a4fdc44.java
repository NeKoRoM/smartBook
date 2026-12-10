package ru.yoomoney.sdk.auth.yandexAcquire.webView.p467di;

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
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.webView.di.YandexAcquireWebViewModule_ProvideYandexAcquireWebViewFragmentFactory */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C26924x7a4fdc44 implements Factory<Fragment> {
    private final Provider<AnalyticsLogger> analyticsLoggerProvider;
    private final Provider<Lazy<Config>> lazyConfigProvider;
    private final Provider<MigrationRepository> migrationRepositoryProvider;
    private final YandexAcquireWebViewModule module;
    private final Provider<ProcessMapper> processMapperProvider;
    private final Provider<ResourceMapper> resourceMapperProvider;
    private final Provider<Router> routerProvider;
    private final Provider<ServerTimeRepository> serverTimeRepositoryProvider;

    public C26924x7a4fdc44(YandexAcquireWebViewModule yandexAcquireWebViewModule, Provider<MigrationRepository> provider, Provider<Router> provider2, Provider<ProcessMapper> provider3, Provider<Lazy<Config>> provider4, Provider<ResourceMapper> provider5, Provider<ServerTimeRepository> provider6, Provider<AnalyticsLogger> provider7) {
        this.module = yandexAcquireWebViewModule;
        this.migrationRepositoryProvider = provider;
        this.routerProvider = provider2;
        this.processMapperProvider = provider3;
        this.lazyConfigProvider = provider4;
        this.resourceMapperProvider = provider5;
        this.serverTimeRepositoryProvider = provider6;
        this.analyticsLoggerProvider = provider7;
    }

    public static C26924x7a4fdc44 create(YandexAcquireWebViewModule yandexAcquireWebViewModule, Provider<MigrationRepository> provider, Provider<Router> provider2, Provider<ProcessMapper> provider3, Provider<Lazy<Config>> provider4, Provider<ResourceMapper> provider5, Provider<ServerTimeRepository> provider6, Provider<AnalyticsLogger> provider7) {
        return new C26924x7a4fdc44(yandexAcquireWebViewModule, provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static Fragment provideYandexAcquireWebViewFragment(YandexAcquireWebViewModule yandexAcquireWebViewModule, MigrationRepository migrationRepository, Router router, ProcessMapper processMapper, Lazy<Config> lazy, ResourceMapper resourceMapper, ServerTimeRepository serverTimeRepository, AnalyticsLogger analyticsLogger) {
        return (Fragment) Preconditions.m143820e(yandexAcquireWebViewModule.provideYandexAcquireWebViewFragment(migrationRepository, router, processMapper, lazy, resourceMapper, serverTimeRepository, analyticsLogger));
    }

    @Override // javax.inject.Provider
    public Fragment get() {
        return provideYandexAcquireWebViewFragment(this.module, (MigrationRepository) this.migrationRepositoryProvider.get(), (Router) this.routerProvider.get(), (ProcessMapper) this.processMapperProvider.get(), (Lazy) this.lazyConfigProvider.get(), (ResourceMapper) this.resourceMapperProvider.get(), (ServerTimeRepository) this.serverTimeRepositoryProvider.get(), (AnalyticsLogger) this.analyticsLoggerProvider.get());
    }
}
