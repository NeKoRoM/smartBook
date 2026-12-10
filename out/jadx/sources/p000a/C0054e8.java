package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: a.e8 */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0054e8 implements Factory<InterfaceC0146o0> {

    /* JADX INFO: renamed from: a */
    public final C0260z4 f372a;

    /* JADX INFO: renamed from: b */
    public final C0113k7 f373b;

    public C0054e8(C0260z4 c0260z4, C0113k7 c0113k7) {
        this.f372a = c0260z4;
        this.f373b = c0113k7;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0260z4 c0260z4 = this.f372a;
        Retrofit retrofit = (Retrofit) this.f373b.get();
        c0260z4.getClass();
        Intrinsics.m151744j(retrofit, "retrofit");
        Object objM165526b = retrofit.m165526b(InterfaceC0146o0.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(SPayApi::class.java)");
        return (InterfaceC0146o0) Preconditions.m143820e((InterfaceC0146o0) objM165526b);
    }
}
