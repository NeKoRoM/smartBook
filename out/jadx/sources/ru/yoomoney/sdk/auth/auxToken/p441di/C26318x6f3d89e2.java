package ru.yoomoney.sdk.auth.auxToken.p441di;

import androidx.fragment.app.Fragment;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Map;
import javax.inject.Provider;
import ru.yoomoney.sdk.auth.api.p437di.ActivityFragmentFactory;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.auxToken.di.AuxTokenIssueModule_ProvidesAuxTokenIssueActivityFragmentFactoryFactory */
/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C26318x6f3d89e2 implements Factory<ActivityFragmentFactory> {
    private final Provider<Map<Class<?>, Provider<Fragment>>> fragmentsProvider;
    private final AuxTokenIssueModule module;

    public C26318x6f3d89e2(AuxTokenIssueModule auxTokenIssueModule, Provider<Map<Class<?>, Provider<Fragment>>> provider) {
        this.module = auxTokenIssueModule;
        this.fragmentsProvider = provider;
    }

    public static C26318x6f3d89e2 create(AuxTokenIssueModule auxTokenIssueModule, Provider<Map<Class<?>, Provider<Fragment>>> provider) {
        return new C26318x6f3d89e2(auxTokenIssueModule, provider);
    }

    public static ActivityFragmentFactory providesAuxTokenIssueActivityFragmentFactory(AuxTokenIssueModule auxTokenIssueModule, Map<Class<?>, Provider<Fragment>> map) {
        return (ActivityFragmentFactory) Preconditions.m143820e(auxTokenIssueModule.providesAuxTokenIssueActivityFragmentFactory(map));
    }

    @Override // javax.inject.Provider
    public ActivityFragmentFactory get() {
        return providesAuxTokenIssueActivityFragmentFactory(this.module, (Map) this.fragmentsProvider.get());
    }
}
