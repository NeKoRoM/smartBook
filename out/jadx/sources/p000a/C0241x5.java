package p000a;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.List;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.x5 */
/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C0241x5 implements Factory<InterfaceC0231w5> {

    /* JADX INFO: renamed from: a */
    public final C0141n5 f1282a;

    /* JADX INFO: renamed from: b */
    public final Provider f1283b;

    /* JADX INFO: renamed from: c */
    public final Factory f1284c;

    public C0241x5(C0141n5 c0141n5, Factory factory, Factory factory2) {
        this.f1282a = c0141n5;
        this.f1283b = factory;
        this.f1284c = factory2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C0141n5 c0141n5 = this.f1282a;
        Context context = (Context) this.f1283b.get();
        List certsResourceIds = (List) this.f1284c.get();
        c0141n5.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(certsResourceIds, "certsResourceIds");
        return (InterfaceC0231w5) Preconditions.m143820e(new C0082h6(context, certsResourceIds));
    }
}
