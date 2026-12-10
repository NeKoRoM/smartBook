package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.p */
/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0155p implements Factory<C0065g> {

    /* JADX INFO: renamed from: a */
    public final C0034d f850a;

    /* JADX INFO: renamed from: b */
    public final Provider f851b;

    /* JADX INFO: renamed from: c */
    public final Provider f852c;

    public C0155p(C0034d c0034d, Provider provider, C0021b8 c0021b8) {
        this.f850a = c0034d;
        this.f851b = provider;
        this.f852c = c0021b8;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0065g((C0125m) this.f850a.get(), (InterfaceC0087i1) this.f851b.get(), (C0112k6) this.f852c.get());
    }
}
