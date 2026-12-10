package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.g1 */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0067g1 implements Factory<C0126m0> {

    /* JADX INFO: renamed from: a */
    public final C0034d f413a;

    /* JADX INFO: renamed from: b */
    public final Provider f414b;

    /* JADX INFO: renamed from: c */
    public final Provider f415c;

    public C0067g1(C0034d c0034d, Provider provider, C0021b8 c0021b8) {
        this.f413a = c0034d;
        this.f414b = provider;
        this.f415c = c0021b8;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0126m0((C0125m) this.f413a.get(), (InterfaceC0087i1) this.f414b.get(), (C0112k6) this.f415c.get());
    }
}
