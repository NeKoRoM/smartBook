package p000a;

import android.content.Context;
import coil.ImageLoader;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: renamed from: a.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0025c1 implements InterfaceC0192s6 {

    /* JADX INFO: renamed from: a */
    public final C0260z4 f124a;

    /* JADX INFO: renamed from: b */
    public final C0216v0 f125b;

    /* JADX INFO: renamed from: c */
    public final C0224v8 f126c;

    /* JADX INFO: renamed from: d */
    public final Context f127d;

    /* JADX INFO: renamed from: e */
    public final C0025c1 f128e = this;

    /* JADX INFO: renamed from: f */
    public Factory f129f;

    /* JADX INFO: renamed from: g */
    public Provider f130g;

    /* JADX INFO: renamed from: h */
    public Provider f131h;

    /* JADX INFO: renamed from: i */
    public C0034d f132i;

    /* JADX INFO: renamed from: j */
    public C0162p6 f133j;

    /* JADX INFO: renamed from: k */
    public Provider f134k;

    /* JADX INFO: renamed from: l */
    public Provider f135l;

    /* JADX INFO: renamed from: m */
    public C0054e8 f136m;

    /* JADX INFO: renamed from: n */
    public C0036d1 f137n;

    /* JADX INFO: renamed from: o */
    public C0009a7 f138o;

    public C0025c1(C0143n7 c0143n7, C0141n5 c0141n5, C0115l c0115l, C0260z4 c0260z4, C0224v8 c0224v8, C0216v0 c0216v0, C0010a8 c0010a8, Context context, List list) {
        this.f124a = c0260z4;
        this.f125b = c0216v0;
        this.f126c = c0224v8;
        this.f127d = context;
        m22b(c0143n7, c0141n5, c0115l, c0260z4, c0224v8, c0216v0, c0010a8, context, list);
    }

    /* JADX INFO: renamed from: a */
    public final C0073g7 m21a() {
        return new C0073g7(this.f127d, (ImageLoader) this.f134k.get());
    }

    /* JADX INFO: renamed from: b */
    public final void m22b(C0143n7 c0143n7, C0141n5 c0141n5, C0115l c0115l, C0260z4 c0260z4, C0224v8 c0224v8, C0216v0 c0216v0, C0010a8 c0010a8, Context context, List list) {
        this.f129f = InstanceFactory.m143800a(context);
        this.f130g = DoubleCheck.m143798d(new C0241x5(c0141n5, this.f129f, InstanceFactory.m143800a(list)));
        this.f131h = DoubleCheck.m143798d(new C0243x7(c0143n7));
        C0034d c0034d = new C0034d(c0224v8);
        this.f132i = c0034d;
        C0162p6 c0162p6 = new C0162p6(c0260z4, new C0052e6(c0260z4, this.f130g, new C0101j5(c0260z4, new C0147o1(c0216v0, c0034d)), new C0201t5(c0260z4)));
        this.f133j = c0162p6;
        this.f134k = DoubleCheck.m143798d(new C0114k8(c0010a8, this.f129f, c0162p6));
        this.f135l = DoubleCheck.m143798d(new C0255z(c0115l));
        C0162p6 c0162p7 = this.f133j;
        this.f136m = new C0054e8(c0260z4, new C0113k7(c0260z4, c0162p7));
        this.f137n = new C0036d1(c0216v0);
        this.f138o = new C0009a7(c0260z4, new C0213u7(c0260z4, c0162p7));
    }

    /* JADX INFO: renamed from: c */
    public final C0125m m23c() {
        this.f126c.getClass();
        return (C0125m) Preconditions.m143820e(new C0125m());
    }
}
