package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.x8 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0244x8 implements Factory<C0144n8> {

    /* JADX INFO: renamed from: a */
    public final Provider f1287a;

    /* JADX INFO: renamed from: b */
    public final Provider f1288b;

    /* JADX INFO: renamed from: c */
    public final Provider f1289c;

    /* JADX INFO: renamed from: d */
    public final C0036d1 f1290d;

    public C0244x8(C0232w6 c0232w6, Provider provider, Provider provider2, C0036d1 c0036d1) {
        this.f1287a = c0232w6;
        this.f1288b = provider;
        this.f1289c = provider2;
        this.f1290d = c0036d1;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0144n8((InterfaceC0208u2) this.f1287a.get(), (InterfaceC0029c5) this.f1288b.get(), (InterfaceC0087i1) this.f1289c.get(), (C0096j0) this.f1290d.get());
    }
}
