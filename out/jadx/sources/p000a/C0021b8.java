package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.b8 */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0021b8 implements Factory<C0112k6> {

    /* JADX INFO: renamed from: a */
    public final C0183r7 f108a;

    /* JADX INFO: renamed from: b */
    public final Provider f109b;

    public C0021b8(C0183r7 c0183r7, Provider provider) {
        this.f108a = c0183r7;
        this.f109b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0183r7 c0183r7 = this.f108a;
        InterfaceC0087i1 dataContract = (InterfaceC0087i1) this.f109b.get();
        c0183r7.getClass();
        Intrinsics.m151744j(dataContract, "dataContract");
        return (C0112k6) Preconditions.m143820e(new C0112k6(dataContract));
    }
}
