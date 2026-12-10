package p000a;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.w6 */
/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0232w6 implements Factory<InterfaceC0208u2> {

    /* JADX INFO: renamed from: a */
    public final C0078h2 f1229a;

    /* JADX INFO: renamed from: b */
    public final Factory f1230b;

    /* JADX INFO: renamed from: c */
    public final C0054e8 f1231c;

    /* JADX INFO: renamed from: d */
    public final Provider f1232d;

    public C0232w6(C0078h2 c0078h2, Factory factory, C0054e8 c0054e8, Provider provider) {
        this.f1229a = c0078h2;
        this.f1230b = factory;
        this.f1231c = c0054e8;
        this.f1232d = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0078h2 c0078h2 = this.f1229a;
        Context context = (Context) this.f1230b.get();
        InterfaceC0146o0 sPayApi = (InterfaceC0146o0) this.f1231c.get();
        InterfaceC0087i1 sPayDataContract = (InterfaceC0087i1) this.f1232d.get();
        c0078h2.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sPayApi, "sPayApi");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        return (InterfaceC0208u2) Preconditions.m143820e(C0092i6.f507a == 5 ? new C0159p3(context) : new C0049e3(sPayApi, sPayDataContract));
    }
}
