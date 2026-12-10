package ru.yoomoney.sdk.auth.api.p437di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountApi;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountRepository;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ProfileApiModule_SocialAccountRepositoryImplFactory implements Factory<SocialAccountRepository> {
    private final Provider<String> accountTokenProvider;
    private final Provider<SocialAccountApi> apiProvider;
    private final ProfileApiModule module;

    public ProfileApiModule_SocialAccountRepositoryImplFactory(ProfileApiModule profileApiModule, Provider<SocialAccountApi> provider, Provider<String> provider2) {
        this.module = profileApiModule;
        this.apiProvider = provider;
        this.accountTokenProvider = provider2;
    }

    public static ProfileApiModule_SocialAccountRepositoryImplFactory create(ProfileApiModule profileApiModule, Provider<SocialAccountApi> provider, Provider<String> provider2) {
        return new ProfileApiModule_SocialAccountRepositoryImplFactory(profileApiModule, provider, provider2);
    }

    public static SocialAccountRepository socialAccountRepositoryImpl(ProfileApiModule profileApiModule, SocialAccountApi socialAccountApi, String str) {
        return (SocialAccountRepository) Preconditions.m143820e(profileApiModule.socialAccountRepositoryImpl(socialAccountApi, str));
    }

    @Override // javax.inject.Provider
    public SocialAccountRepository get() {
        return socialAccountRepositoryImpl(this.module, (SocialAccountApi) this.apiProvider.get(), (String) this.accountTokenProvider.get());
    }
}
