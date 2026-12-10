package p000a;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: renamed from: a.a7 */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0009a7 implements Factory<InterfaceC0123l7> {

    /* JADX INFO: renamed from: a */
    public final C0260z4 f65a;

    /* JADX INFO: renamed from: b */
    public final C0213u7 f66b;

    public C0009a7(C0260z4 c0260z4, C0213u7 c0213u7) {
        this.f65a = c0260z4;
        this.f66b = c0213u7;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0260z4 c0260z4 = this.f65a;
        Retrofit retrofit = (Retrofit) this.f66b.get();
        c0260z4.getClass();
        Intrinsics.m151744j(retrofit, "retrofit");
        Object objM165526b = retrofit.m165526b(InterfaceC0123l7.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(PageTitleApi::class.java)");
        return (InterfaceC0123l7) Preconditions.m143820e((InterfaceC0123l7) objM165526b);
    }
}
