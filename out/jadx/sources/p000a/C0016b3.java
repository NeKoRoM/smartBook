package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.b3 */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0016b3 implements Factory<C0188s2> {

    /* JADX INFO: renamed from: a */
    public final C0034d f94a;

    /* JADX INFO: renamed from: b */
    public final Provider f95b;

    public C0016b3(C0034d c0034d, Provider provider) {
        this.f94a = c0034d;
        this.f95b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0188s2((C0125m) this.f94a.get(), (InterfaceC0087i1) this.f95b.get());
    }
}
