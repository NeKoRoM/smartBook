package ru.yoomoney.sdk.auth.api.p437di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryApi;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AccountApiModule_PasswordRecoveryRepositoryFactory implements Factory<PasswordRecoveryRepository> {
    private final Provider<PasswordRecoveryApi> apiProvider;
    private final Provider<ClientAppParams> clientAppParamsProvider;
    private final Provider<Boolean> isDebugModeProvider;
    private final AccountApiModule module;
    private final Provider<ServerTimeRepository> serverTimeRepositoryProvider;

    public AccountApiModule_PasswordRecoveryRepositoryFactory(AccountApiModule accountApiModule, Provider<PasswordRecoveryApi> provider, Provider<ClientAppParams> provider2, Provider<ServerTimeRepository> provider3, Provider<Boolean> provider4) {
        this.module = accountApiModule;
        this.apiProvider = provider;
        this.clientAppParamsProvider = provider2;
        this.serverTimeRepositoryProvider = provider3;
        this.isDebugModeProvider = provider4;
    }

    public static AccountApiModule_PasswordRecoveryRepositoryFactory create(AccountApiModule accountApiModule, Provider<PasswordRecoveryApi> provider, Provider<ClientAppParams> provider2, Provider<ServerTimeRepository> provider3, Provider<Boolean> provider4) {
        return new AccountApiModule_PasswordRecoveryRepositoryFactory(accountApiModule, provider, provider2, provider3, provider4);
    }

    public static PasswordRecoveryRepository passwordRecoveryRepository(AccountApiModule accountApiModule, PasswordRecoveryApi passwordRecoveryApi, ClientAppParams clientAppParams, ServerTimeRepository serverTimeRepository, boolean z2) {
        return (PasswordRecoveryRepository) Preconditions.m143820e(accountApiModule.passwordRecoveryRepository(passwordRecoveryApi, clientAppParams, serverTimeRepository, z2));
    }

    @Override // javax.inject.Provider
    public PasswordRecoveryRepository get() {
        return passwordRecoveryRepository(this.module, (PasswordRecoveryApi) this.apiProvider.get(), (ClientAppParams) this.clientAppParamsProvider.get(), (ServerTimeRepository) this.serverTimeRepositoryProvider.get(), ((Boolean) this.isDebugModeProvider.get()).booleanValue());
    }
}
