package ru.yoomoney.sdk.auth.api.p437di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeApi;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;

/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ProfileApiModule_ChangeEmailRepositoryFactory implements Factory<EmailChangeRepository> {
    private final Provider<String> accountTokenProvider;
    private final Provider<EmailChangeApi> apiProvider;
    private final ProfileApiModule module;

    public ProfileApiModule_ChangeEmailRepositoryFactory(ProfileApiModule profileApiModule, Provider<EmailChangeApi> provider, Provider<String> provider2) {
        this.module = profileApiModule;
        this.apiProvider = provider;
        this.accountTokenProvider = provider2;
    }

    public static EmailChangeRepository changeEmailRepository(ProfileApiModule profileApiModule, EmailChangeApi emailChangeApi, String str) {
        return (EmailChangeRepository) Preconditions.m143820e(profileApiModule.changeEmailRepository(emailChangeApi, str));
    }

    public static ProfileApiModule_ChangeEmailRepositoryFactory create(ProfileApiModule profileApiModule, Provider<EmailChangeApi> provider, Provider<String> provider2) {
        return new ProfileApiModule_ChangeEmailRepositoryFactory(profileApiModule, provider, provider2);
    }

    @Override // javax.inject.Provider
    public EmailChangeRepository get() {
        return changeEmailRepository(this.module, (EmailChangeApi) this.apiProvider.get(), (String) this.accountTokenProvider.get());
    }
}
