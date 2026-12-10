package com.kursx.smartbook.home.p216vm.mapper;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class InnovationItemMapper_Factory implements Factory<InnovationItemMapper> {

    /* JADX INFO: renamed from: a */
    private final Provider f110402a;

    /* JADX INFO: renamed from: b */
    private final Provider f110403b;

    /* JADX INFO: renamed from: c */
    private final Provider f110404c;

    /* JADX INFO: renamed from: b */
    public static InnovationItemMapper m103531b(StringResource stringResource, RegionManagerImpl regionManagerImpl, Preferences preferences) {
        return new InnovationItemMapper(stringResource, regionManagerImpl, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public InnovationItemMapper get() {
        return m103531b((StringResource) this.f110402a.get(), (RegionManagerImpl) this.f110403b.get(), (Preferences) this.f110404c.get());
    }
}
