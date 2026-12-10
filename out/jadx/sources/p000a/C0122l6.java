package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.l6 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0122l6 implements Factory<C0262z6> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f664a;

    /* JADX INFO: renamed from: b */
    public final C0232w6 f665b;

    /* JADX INFO: renamed from: c */
    public final Provider f666c;

    /* JADX INFO: renamed from: d */
    public final Provider f667d;

    /* JADX INFO: renamed from: e */
    public final C0036d1 f668e;

    public C0122l6(C0078h2 c0078h2, C0232w6 c0232w6, Provider provider, Provider provider2, C0036d1 c0036d1) {
        this.f664a = c0078h2;
        this.f665b = c0232w6;
        this.f666c = provider;
        this.f667d = provider2;
        this.f668e = c0036d1;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f664a;
        InterfaceC0208u2 sPayRepository = (InterfaceC0208u2) this.f665b.get();
        InterfaceC0029c5 sPayStorage = (InterfaceC0029c5) this.f666c.get();
        C0127m1 bnplHandler = (C0127m1) this.f667d.get();
        C0096j0 exceptionHandler = (C0096j0) this.f668e.get();
        c0078h2.getClass();
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(bnplHandler, "bnplHandler");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        return (C0262z6) Preconditions.m143820e(new C0262z6(sPayRepository, sPayStorage, bnplHandler, exceptionHandler));
    }
}
