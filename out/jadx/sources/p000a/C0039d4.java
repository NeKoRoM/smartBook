package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.d4 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0039d4 implements Factory<C0234w8> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f294a;

    /* JADX INFO: renamed from: b */
    public final Provider f295b;

    /* JADX INFO: renamed from: c */
    public final C0036d1 f296c;

    public C0039d4(C0078h2 c0078h2, C0232w6 c0232w6, C0036d1 c0036d1) {
        this.f294a = c0078h2;
        this.f295b = c0232w6;
        this.f296c = c0036d1;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f294a;
        InterfaceC0208u2 sPayRepository = (InterfaceC0208u2) this.f295b.get();
        C0096j0 exceptionHandler = (C0096j0) this.f296c.get();
        c0078h2.getClass();
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        return (C0234w8) Preconditions.m143820e(new C0234w8(sPayRepository, exceptionHandler));
    }
}
