package ru.yoomoney.sdk.auth.api.p437di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeApi;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;

/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ProfileApiModule_ChangePasswordRepositoryFactory implements Factory<PasswordChangeRepository> {
    private final Provider<String> accountTokenProvider;
    private final Provider<PasswordChangeApi> apiProvider;
    private final ProfileApiModule module;

    public ProfileApiModule_ChangePasswordRepositoryFactory(ProfileApiModule profileApiModule, Provider<PasswordChangeApi> provider, Provider<String> provider2) {
        this.module = profileApiModule;
        this.apiProvider = provider;
        this.accountTokenProvider = provider2;
    }

    public static PasswordChangeRepository changePasswordRepository(ProfileApiModule profileApiModule, PasswordChangeApi passwordChangeApi, String str) {
        return (PasswordChangeRepository) Preconditions.m143820e(profileApiModule.changePasswordRepository(passwordChangeApi, str));
    }

    public static ProfileApiModule_ChangePasswordRepositoryFactory create(ProfileApiModule profileApiModule, Provider<PasswordChangeApi> provider, Provider<String> provider2) {
        return new ProfileApiModule_ChangePasswordRepositoryFactory(profileApiModule, provider, provider2);
    }

    @Override // javax.inject.Provider
    public PasswordChangeRepository get() {
        return changePasswordRepository(this.module, (PasswordChangeApi) this.apiProvider.get(), (String) this.accountTokenProvider.get());
    }
}
