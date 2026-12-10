package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.b1 */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0014b1 implements Factory<C0235x> {

    /* JADX INFO: renamed from: a */
    public final C0034d f89a;

    /* JADX INFO: renamed from: b */
    public final Provider f90b;

    /* JADX INFO: renamed from: c */
    public final Provider f91c;

    /* JADX INFO: renamed from: d */
    public final Provider f92d;

    public C0014b1(C0034d c0034d, Provider provider, Provider provider2, C0030c6 c0030c6) {
        this.f89a = c0034d;
        this.f90b = provider;
        this.f91c = provider2;
        this.f92d = c0030c6;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0235x((C0125m) this.f89a.get(), (InterfaceC0087i1) this.f90b.get(), (C0127m1) this.f91c.get(), (C0081h5) this.f92d.get());
    }
}
