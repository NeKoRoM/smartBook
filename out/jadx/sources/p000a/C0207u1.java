package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.MapProviderFactory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.u1 */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0207u1<T> implements Factory<C0107k1<T>> {

    /* JADX INFO: renamed from: a */
    public final Provider f1105a;

    public C0207u1(MapProviderFactory mapProviderFactory) {
        this.f1105a = mapProviderFactory;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0107k1((Map) this.f1105a.get());
    }
}
