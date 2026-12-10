package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.p2 */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0158p2 implements Factory<C0008a6> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f865a;

    /* JADX INFO: renamed from: b */
    public final Provider f866b;

    /* JADX INFO: renamed from: c */
    public final Provider f867c;

    public C0158p2(C0078h2 c0078h2, Provider provider, Provider provider2) {
        this.f865a = c0078h2;
        this.f866b = provider;
        this.f867c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f865a;
        InterfaceC0084h8 fingerprintInteractor = (InterfaceC0084h8) this.f866b.get();
        InterfaceC0029c5 sPayStorage = (InterfaceC0029c5) this.f867c.get();
        c0078h2.getClass();
        Intrinsics.m151744j(fingerprintInteractor, "fingerprintInteractor");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        return (C0008a6) Preconditions.m143820e(new C0008a6(fingerprintInteractor, sPayStorage));
    }
}
