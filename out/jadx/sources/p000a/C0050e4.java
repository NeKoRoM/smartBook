package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.e4 */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0050e4 implements Factory<C0209u3> {

    /* JADX INFO: renamed from: a */
    public final C0034d f364a;

    /* JADX INFO: renamed from: b */
    public final Provider f365b;

    /* JADX INFO: renamed from: c */
    public final Provider f366c;

    public C0050e4(C0034d c0034d, Provider provider, C0021b8 c0021b8) {
        this.f364a = c0034d;
        this.f365b = provider;
        this.f366c = c0021b8;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0209u3((C0125m) this.f364a.get(), (InterfaceC0087i1) this.f365b.get(), (C0112k6) this.f366c.get());
    }
}
