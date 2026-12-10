package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import zone.bi.mobile.fingerprint.api.FingerprintSdkFactory;

/* JADX INFO: renamed from: a.z7 */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0263z7 implements Factory<InterfaceC0084h8> {

    /* JADX INFO: renamed from: a */
    public final C0063f7 f1341a;

    /* JADX INFO: renamed from: b */
    public final Provider f1342b;

    /* JADX INFO: renamed from: c */
    public final Provider f1343c;

    public C0263z7(C0063f7 c0063f7, Provider provider, Provider provider2) {
        this.f1341a = c0063f7;
        this.f1342b = provider;
        this.f1343c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0063f7 c0063f7 = this.f1341a;
        FingerprintSdkFactory fingerprintSdkFactory = (FingerprintSdkFactory) this.f1342b.get();
        C0094i8 systemProperties = (C0094i8) this.f1343c.get();
        c0063f7.getClass();
        Intrinsics.m151744j(fingerprintSdkFactory, "fingerprintSdkFactory");
        Intrinsics.m151744j(systemProperties, "systemProperties");
        return (InterfaceC0084h8) Preconditions.m143820e(new C0184r8(fingerprintSdkFactory, systemProperties));
    }
}
