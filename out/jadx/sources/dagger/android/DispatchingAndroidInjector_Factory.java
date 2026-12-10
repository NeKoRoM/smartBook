package dagger.android;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DispatchingAndroidInjector_Factory<T> implements Factory<DispatchingAndroidInjector<T>> {

    /* JADX INFO: renamed from: a */
    private final Provider f162326a;

    /* JADX INFO: renamed from: b */
    private final Provider f162327b;

    /* JADX INFO: renamed from: b */
    public static DispatchingAndroidInjector m143725b(Map map, Map map2) {
        return new DispatchingAndroidInjector(map, map2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DispatchingAndroidInjector get() {
        return m143725b((Map) this.f162326a.get(), (Map) this.f162327b.get());
    }
}
