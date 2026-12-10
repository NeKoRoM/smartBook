package ru.yoomoney.sdk.auth.api.p437di.account;

import androidx.fragment.app.Fragment;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Map;
import javax.inject.Provider;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.di.account.AccountEntryModule_ProvidesAuthEntryActivityFragmentFactoryFactory */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C26206x30ec51c9 implements Factory<ActivityFragmentFactory> {
    private final Provider<Map<Class<?>, Provider<Fragment>>> fragmentsProvider;
    private final AccountEntryModule module;

    public C26206x30ec51c9(AccountEntryModule accountEntryModule, Provider<Map<Class<?>, Provider<Fragment>>> provider) {
        this.module = accountEntryModule;
        this.fragmentsProvider = provider;
    }

    public static C26206x30ec51c9 create(AccountEntryModule accountEntryModule, Provider<Map<Class<?>, Provider<Fragment>>> provider) {
        return new C26206x30ec51c9(accountEntryModule, provider);
    }

    public static ActivityFragmentFactory providesAuthEntryActivityFragmentFactory(AccountEntryModule accountEntryModule, Map<Class<?>, Provider<Fragment>> map) {
        return (ActivityFragmentFactory) Preconditions.m143820e(accountEntryModule.providesAuthEntryActivityFragmentFactory(map));
    }

    @Override // javax.inject.Provider
    public ActivityFragmentFactory get() {
        return providesAuthEntryActivityFragmentFactory(this.module, (Map) this.fragmentsProvider.get());
    }
}
