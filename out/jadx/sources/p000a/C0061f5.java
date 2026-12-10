package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.f5 */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0061f5 implements Factory<C0220v4> {

    /* JADX INFO: renamed from: a */
    public final C0034d f401a;

    /* JADX INFO: renamed from: b */
    public final Provider f402b;

    public C0061f5(C0034d c0034d, Provider provider) {
        this.f401a = c0034d;
        this.f402b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0220v4((C0125m) this.f401a.get(), (InterfaceC0087i1) this.f402b.get());
    }
}
