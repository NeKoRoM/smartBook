package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.y3 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0249y3 implements Factory<C0139n3> {

    /* JADX INFO: renamed from: a */
    public final C0034d f1307a;

    /* JADX INFO: renamed from: b */
    public final Provider f1308b;

    /* JADX INFO: renamed from: c */
    public final Provider f1309c;

    public C0249y3(C0034d c0034d, Provider provider, Provider provider2) {
        this.f1307a = c0034d;
        this.f1308b = provider;
        this.f1309c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0139n3((C0125m) this.f1307a.get(), (InterfaceC0087i1) this.f1308b.get(), (C0127m1) this.f1309c.get());
    }
}
