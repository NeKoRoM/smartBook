package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.w4 */
/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0230w4 implements Factory<C0106k0> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f1225a;

    /* JADX INFO: renamed from: b */
    public final C0232w6 f1226b;

    /* JADX INFO: renamed from: c */
    public final Provider f1227c;

    /* JADX INFO: renamed from: d */
    public final C0036d1 f1228d;

    public C0230w4(C0078h2 c0078h2, C0232w6 c0232w6, Provider provider, C0036d1 c0036d1) {
        this.f1225a = c0078h2;
        this.f1226b = c0232w6;
        this.f1227c = provider;
        this.f1228d = c0036d1;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f1225a;
        InterfaceC0208u2 sPayRepository = (InterfaceC0208u2) this.f1226b.get();
        InterfaceC0029c5 sPayStorage = (InterfaceC0029c5) this.f1227c.get();
        C0096j0 exceptionHandler = (C0096j0) this.f1228d.get();
        c0078h2.getClass();
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        return (C0106k0) Preconditions.m143820e(new C0106k0(sPayRepository, sPayStorage, exceptionHandler));
    }
}
