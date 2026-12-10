package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.l1 */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0117l1 implements Factory<C0186s0> {

    /* JADX INFO: renamed from: a */
    public final C0034d f648a;

    /* JADX INFO: renamed from: b */
    public final Provider f649b;

    public C0117l1(C0034d c0034d, Provider provider) {
        this.f648a = c0034d;
        this.f649b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0186s0((C0125m) this.f648a.get(), (InterfaceC0087i1) this.f649b.get());
    }
}
