package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.g5 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0071g5 implements Factory<C0005a3> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f442a;

    /* JADX INFO: renamed from: b */
    public final C0232w6 f443b;

    /* JADX INFO: renamed from: c */
    public final Provider f444c;

    /* JADX INFO: renamed from: d */
    public final C0036d1 f445d;

    public C0071g5(C0078h2 c0078h2, C0232w6 c0232w6, Provider provider, C0036d1 c0036d1) {
        this.f442a = c0078h2;
        this.f443b = c0232w6;
        this.f444c = provider;
        this.f445d = c0036d1;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f442a;
        InterfaceC0208u2 sPayRepository = (InterfaceC0208u2) this.f443b.get();
        InterfaceC0029c5 sPayStorage = (InterfaceC0029c5) this.f444c.get();
        C0096j0 exceptionHandler = (C0096j0) this.f445d.get();
        c0078h2.getClass();
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        return (C0005a3) Preconditions.m143820e(new C0005a3(sPayRepository, sPayStorage, exceptionHandler));
    }
}
