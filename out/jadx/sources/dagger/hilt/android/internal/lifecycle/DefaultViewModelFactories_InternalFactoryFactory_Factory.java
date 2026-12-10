package dagger.hilt.android.internal.lifecycle;

import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DefaultViewModelFactories_InternalFactoryFactory_Factory implements Factory<DefaultViewModelFactories.InternalFactoryFactory> {

    /* JADX INFO: renamed from: a */
    private final Provider f162332a;

    /* JADX INFO: renamed from: b */
    private final Provider f162333b;

    /* JADX INFO: renamed from: b */
    public static DefaultViewModelFactories.InternalFactoryFactory m143739b(Map map, ViewModelComponentBuilder viewModelComponentBuilder) {
        return new DefaultViewModelFactories.InternalFactoryFactory(map, viewModelComponentBuilder);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DefaultViewModelFactories.InternalFactoryFactory get() {
        return m143739b((Map) this.f162332a.get(), (ViewModelComponentBuilder) this.f162333b.get());
    }
}
