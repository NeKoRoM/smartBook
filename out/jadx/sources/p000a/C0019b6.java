package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.b6 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0019b6 implements Factory<C0191s5> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f103a;

    /* JADX INFO: renamed from: b */
    public final C0232w6 f104b;

    /* JADX INFO: renamed from: c */
    public final Provider f105c;

    /* JADX INFO: renamed from: d */
    public final Provider f106d;

    /* JADX INFO: renamed from: e */
    public final C0036d1 f107e;

    public C0019b6(C0078h2 c0078h2, C0232w6 c0232w6, Provider provider, Provider provider2, C0036d1 c0036d1) {
        this.f103a = c0078h2;
        this.f104b = c0232w6;
        this.f105c = provider;
        this.f106d = provider2;
        this.f107e = c0036d1;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f103a;
        InterfaceC0208u2 sPayRepository = (InterfaceC0208u2) this.f104b.get();
        InterfaceC0029c5 sPayStorage = (InterfaceC0029c5) this.f105c.get();
        C0127m1 bnplHandler = (C0127m1) this.f106d.get();
        C0096j0 exceptionHandler = (C0096j0) this.f107e.get();
        c0078h2.getClass();
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(bnplHandler, "bnplHandler");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        return (C0191s5) Preconditions.m143820e(new C0191s5(sPayRepository, sPayStorage, bnplHandler, exceptionHandler));
    }
}
