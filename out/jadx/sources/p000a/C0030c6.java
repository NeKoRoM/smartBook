package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.c6 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0030c6 implements Factory<C0081h5> {

    /* JADX INFO: renamed from: a */
    public final C0009a7 f249a;

    /* JADX INFO: renamed from: b */
    public final Provider f250b;

    public C0030c6(C0009a7 c0009a7, Provider provider) {
        this.f249a = c0009a7;
        this.f250b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0081h5((InterfaceC0123l7) this.f249a.get(), (InterfaceC0087i1) this.f250b.get());
    }
}
