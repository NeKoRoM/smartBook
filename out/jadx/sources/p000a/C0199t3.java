package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.t3 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0199t3 implements Factory<C0252y6> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f1055a;

    /* JADX INFO: renamed from: b */
    public final Provider f1056b;

    public C0199t3(C0078h2 c0078h2, Provider provider) {
        this.f1055a = c0078h2;
        this.f1056b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f1055a;
        InterfaceC0084h8 fingerprintInteractor = (InterfaceC0084h8) this.f1056b.get();
        c0078h2.getClass();
        Intrinsics.m151744j(fingerprintInteractor, "fingerprintInteractor");
        return (C0252y6) Preconditions.m143820e(new C0252y6(fingerprintInteractor));
    }
}
