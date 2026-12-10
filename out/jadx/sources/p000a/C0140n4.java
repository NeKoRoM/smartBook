package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.n4 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0140n4 implements Factory<C0193s7> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f817a;

    /* JADX INFO: renamed from: b */
    public final Provider f818b;

    /* JADX INFO: renamed from: c */
    public final C0036d1 f819c;

    public C0140n4(C0078h2 c0078h2, C0232w6 c0232w6, C0036d1 c0036d1) {
        this.f817a = c0078h2;
        this.f818b = c0232w6;
        this.f819c = c0036d1;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f817a;
        InterfaceC0208u2 sPayRepository = (InterfaceC0208u2) this.f818b.get();
        C0096j0 exceptionHandler = (C0096j0) this.f819c.get();
        c0078h2.getClass();
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        return (C0193s7) Preconditions.m143820e(new C0193s7(sPayRepository, exceptionHandler));
    }
}
