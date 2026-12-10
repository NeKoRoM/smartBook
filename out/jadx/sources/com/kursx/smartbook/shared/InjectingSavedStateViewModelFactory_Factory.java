package com.kursx.smartbook.shared;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class InjectingSavedStateViewModelFactory_Factory implements Factory<InjectingSavedStateViewModelFactory> {

    /* JADX INFO: renamed from: a */
    private final Provider f117339a;

    /* JADX INFO: renamed from: b */
    private final Provider f117340b;

    /* JADX INFO: renamed from: b */
    public static InjectingSavedStateViewModelFactory m108308b(Map map, Map map2) {
        return new InjectingSavedStateViewModelFactory(map, map2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public InjectingSavedStateViewModelFactory get() {
        return m108308b((Map) this.f117339a.get(), (Map) this.f117340b.get());
    }
}
