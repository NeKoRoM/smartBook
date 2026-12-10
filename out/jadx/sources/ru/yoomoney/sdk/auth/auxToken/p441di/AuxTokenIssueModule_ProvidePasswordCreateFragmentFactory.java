package ru.yoomoney.sdk.auth.auxToken.p441di;

import androidx.fragment.app.Fragment;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepository;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;

/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AuxTokenIssueModule_ProvidePasswordCreateFragmentFactory implements Factory<Fragment> {
    private final Provider<AccountRepository> accountRepositoryProvider;
    private final Provider<AuxAuthorizationRepository> auxAuthorizationRepositoryProvider;
    private final AuxTokenIssueModule module;
    private final Provider<ResourceMapper> resourceMapperProvider;

    public AuxTokenIssueModule_ProvidePasswordCreateFragmentFactory(AuxTokenIssueModule auxTokenIssueModule, Provider<AuxAuthorizationRepository> provider, Provider<AccountRepository> provider2, Provider<ResourceMapper> provider3) {
        this.module = auxTokenIssueModule;
        this.auxAuthorizationRepositoryProvider = provider;
        this.accountRepositoryProvider = provider2;
        this.resourceMapperProvider = provider3;
    }

    public static AuxTokenIssueModule_ProvidePasswordCreateFragmentFactory create(AuxTokenIssueModule auxTokenIssueModule, Provider<AuxAuthorizationRepository> provider, Provider<AccountRepository> provider2, Provider<ResourceMapper> provider3) {
        return new AuxTokenIssueModule_ProvidePasswordCreateFragmentFactory(auxTokenIssueModule, provider, provider2, provider3);
    }

    public static Fragment providePasswordCreateFragment(AuxTokenIssueModule auxTokenIssueModule, AuxAuthorizationRepository auxAuthorizationRepository, AccountRepository accountRepository, ResourceMapper resourceMapper) {
        return (Fragment) Preconditions.m143820e(auxTokenIssueModule.providePasswordCreateFragment(auxAuthorizationRepository, accountRepository, resourceMapper));
    }

    @Override // javax.inject.Provider
    public Fragment get() {
        return providePasswordCreateFragment(this.module, (AuxAuthorizationRepository) this.auxAuthorizationRepositoryProvider.get(), (AccountRepository) this.accountRepositoryProvider.get(), (ResourceMapper) this.resourceMapperProvider.get());
    }
}
