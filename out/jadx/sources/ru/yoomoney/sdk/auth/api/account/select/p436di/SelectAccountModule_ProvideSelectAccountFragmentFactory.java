package ru.yoomoney.sdk.auth.api.account.select.p436di;

import androidx.fragment.app.Fragment;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SelectAccountModule_ProvideSelectAccountFragmentFactory implements Factory<Fragment> {
    private final Provider<AnalyticsLogger> analyticsLoggerProvider;
    private final Provider<EnrollmentRepository> enrollmentApiRepositoryProvider;
    private final Provider<LoginRepository> loginApiRepositoryProvider;
    private final SelectAccountModule module;
    private final Provider<PasswordRecoveryRepository> passwordRecoveryRepositoryProvider;
    private final Provider<ProcessMapper> processMapperProvider;
    private final Provider<ResourceMapper> resourceMapperProvider;
    private final Provider<ResultData> resultDataProvider;
    private final Provider<Router> routerProvider;
    private final Provider<ServerTimeRepository> serverTimeRepositoryProvider;

    public SelectAccountModule_ProvideSelectAccountFragmentFactory(SelectAccountModule selectAccountModule, Provider<LoginRepository> provider, Provider<EnrollmentRepository> provider2, Provider<PasswordRecoveryRepository> provider3, Provider<ServerTimeRepository> provider4, Provider<Router> provider5, Provider<ProcessMapper> provider6, Provider<ResourceMapper> provider7, Provider<AnalyticsLogger> provider8, Provider<ResultData> provider9) {
        this.module = selectAccountModule;
        this.loginApiRepositoryProvider = provider;
        this.enrollmentApiRepositoryProvider = provider2;
        this.passwordRecoveryRepositoryProvider = provider3;
        this.serverTimeRepositoryProvider = provider4;
        this.routerProvider = provider5;
        this.processMapperProvider = provider6;
        this.resourceMapperProvider = provider7;
        this.analyticsLoggerProvider = provider8;
        this.resultDataProvider = provider9;
    }

    public static SelectAccountModule_ProvideSelectAccountFragmentFactory create(SelectAccountModule selectAccountModule, Provider<LoginRepository> provider, Provider<EnrollmentRepository> provider2, Provider<PasswordRecoveryRepository> provider3, Provider<ServerTimeRepository> provider4, Provider<Router> provider5, Provider<ProcessMapper> provider6, Provider<ResourceMapper> provider7, Provider<AnalyticsLogger> provider8, Provider<ResultData> provider9) {
        return new SelectAccountModule_ProvideSelectAccountFragmentFactory(selectAccountModule, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static Fragment provideSelectAccountFragment(SelectAccountModule selectAccountModule, LoginRepository loginRepository, EnrollmentRepository enrollmentRepository, PasswordRecoveryRepository passwordRecoveryRepository, ServerTimeRepository serverTimeRepository, Router router, ProcessMapper processMapper, ResourceMapper resourceMapper, AnalyticsLogger analyticsLogger, ResultData resultData) {
        return (Fragment) Preconditions.m143820e(selectAccountModule.provideSelectAccountFragment(loginRepository, enrollmentRepository, passwordRecoveryRepository, serverTimeRepository, router, processMapper, resourceMapper, analyticsLogger, resultData));
    }

    @Override // javax.inject.Provider
    public Fragment get() {
        return provideSelectAccountFragment(this.module, (LoginRepository) this.loginApiRepositoryProvider.get(), (EnrollmentRepository) this.enrollmentApiRepositoryProvider.get(), (PasswordRecoveryRepository) this.passwordRecoveryRepositoryProvider.get(), (ServerTimeRepository) this.serverTimeRepositoryProvider.get(), (Router) this.routerProvider.get(), (ProcessMapper) this.processMapperProvider.get(), (ResourceMapper) this.resourceMapperProvider.get(), (AnalyticsLogger) this.analyticsLoggerProvider.get(), (ResultData) this.resultDataProvider.get());
    }
}
