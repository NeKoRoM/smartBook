package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.f6 */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0062f6 implements Factory<C0180r4> {

    /* JADX INFO: renamed from: a */
    public final Provider f403a;

    /* JADX INFO: renamed from: b */
    public final Provider f404b;

    /* JADX INFO: renamed from: c */
    public final Provider f405c;

    /* JADX INFO: renamed from: d */
    public final Provider f406d;

    /* JADX INFO: renamed from: e */
    public final Provider f407e;

    public C0062f6(C0140n4 c0140n4, C0039d4 c0039d4, C0098j2 c0098j2, Provider provider, Provider provider2) {
        this.f403a = c0140n4;
        this.f404b = c0039d4;
        this.f405c = c0098j2;
        this.f406d = provider;
        this.f407e = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0180r4((C0193s7) this.f403a.get(), (C0234w8) this.f404b.get(), (C0157p1) this.f405c.get(), (InterfaceC0029c5) this.f406d.get(), (InterfaceC0087i1) this.f407e.get());
    }
}
