package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.z2 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0258z2 implements Factory<C0088i2> {

    /* JADX INFO: renamed from: a */
    public final C0034d f1328a;

    /* JADX INFO: renamed from: b */
    public final Provider f1329b;

    /* JADX INFO: renamed from: c */
    public final Provider f1330c;

    public C0258z2(C0034d c0034d, Provider provider, C0011a9 c0011a9) {
        this.f1328a = c0034d;
        this.f1329b = provider;
        this.f1330c = c0011a9;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0088i2((C0125m) this.f1328a.get(), (InterfaceC0087i1) this.f1329b.get(), (C0174q8) this.f1330c.get());
    }
}
