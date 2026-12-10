package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.o1 */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0147o1 implements Factory<C0055f> {

    /* JADX INFO: renamed from: a */
    public final C0216v0 f830a;

    /* JADX INFO: renamed from: b */
    public final C0034d f831b;

    public C0147o1(C0216v0 c0216v0, C0034d c0034d) {
        this.f830a = c0216v0;
        this.f831b = c0034d;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0216v0 c0216v0 = this.f830a;
        C0125m dynatraceUtil = (C0125m) this.f831b.get();
        c0216v0.getClass();
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        return (C0055f) Preconditions.m143820e(new C0055f(dynatraceUtil));
    }
}
