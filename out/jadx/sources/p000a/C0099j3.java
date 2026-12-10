package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.j3 */
/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0099j3 implements Factory<C0142n6> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f561a;

    /* JADX INFO: renamed from: b */
    public final Provider f562b;

    public C0099j3(C0078h2 c0078h2, Provider provider) {
        this.f561a = c0078h2;
        this.f562b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f561a;
        InterfaceC0084h8 fingerprintInteractor = (InterfaceC0084h8) this.f562b.get();
        c0078h2.getClass();
        Intrinsics.m151744j(fingerprintInteractor, "fingerprintInteractor");
        return (C0142n6) Preconditions.m143820e(new C0142n6(fingerprintInteractor));
    }
}
