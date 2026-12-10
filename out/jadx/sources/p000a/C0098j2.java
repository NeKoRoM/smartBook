package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.j2 */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0098j2 implements Factory<C0157p1> {

    /* JADX INFO: renamed from: a */
    public final Provider f559a;

    /* JADX INFO: renamed from: b */
    public final C0036d1 f560b;

    public C0098j2(C0232w6 c0232w6, C0036d1 c0036d1) {
        this.f559a = c0232w6;
        this.f560b = c0036d1;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new C0157p1((InterfaceC0208u2) this.f559a.get(), (C0096j0) this.f560b.get());
    }
}
