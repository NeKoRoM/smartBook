package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.y2 */
/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0248y2 implements Factory<C0023c> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f1302a;

    /* JADX INFO: renamed from: b */
    public final Provider f1303b;

    /* JADX INFO: renamed from: c */
    public final Provider f1304c;

    /* JADX INFO: renamed from: d */
    public final Provider f1305d;

    /* JADX INFO: renamed from: e */
    public final Provider f1306e;

    public C0248y2(C0078h2 c0078h2, C0232w6 c0232w6, Provider provider, Provider provider2, C0062f6 c0062f6) {
        this.f1302a = c0078h2;
        this.f1303b = c0232w6;
        this.f1304c = provider;
        this.f1305d = provider2;
        this.f1306e = c0062f6;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f1302a;
        InterfaceC0208u2 sPayRepository = (InterfaceC0208u2) this.f1303b.get();
        InterfaceC0087i1 sPayDataContract = (InterfaceC0087i1) this.f1304c.get();
        InterfaceC0029c5 sPayStorage = (InterfaceC0029c5) this.f1305d.get();
        C0180r4 orderScreenInteractor = (C0180r4) this.f1306e.get();
        c0078h2.getClass();
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(orderScreenInteractor, "orderScreenInteractor");
        return (C0023c) Preconditions.m143820e(new C0023c(sPayRepository, sPayDataContract, sPayStorage, orderScreenInteractor));
    }
}
