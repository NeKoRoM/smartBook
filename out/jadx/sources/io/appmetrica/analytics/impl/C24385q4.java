package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q4 */
/* JADX INFO: loaded from: classes12.dex */
public final class C24385q4 {

    /* JADX INFO: renamed from: r */
    public static volatile C24385q4 f165549r;

    /* JADX INFO: renamed from: a */
    public final C23824Ub f165550a;

    /* JADX INFO: renamed from: b */
    public final C23412D7 f165551b;

    /* JADX INFO: renamed from: c */
    public final C24122g4 f165552c;

    /* JADX INFO: renamed from: d */
    public final C23479G1 f165553d;

    /* JADX INFO: renamed from: e */
    public final C24354p f165554e;

    /* JADX INFO: renamed from: f */
    public final C23952Zj f165555f;

    /* JADX INFO: renamed from: g */
    public final C23531I5 f165556g;

    /* JADX INFO: renamed from: h */
    public final C24250l f165557h;

    /* JADX INFO: renamed from: i */
    public final C24221jm f165558i;

    /* JADX INFO: renamed from: j */
    public C23921Yc f165559j;

    /* JADX INFO: renamed from: k */
    public final C24172i0 f165560k;

    /* JADX INFO: renamed from: l */
    public volatile C24307n4 f165561l;

    /* JADX INFO: renamed from: m */
    public final C23392Cc f165562m;

    /* JADX INFO: renamed from: n */
    public volatile C24291me f165563n;

    /* JADX INFO: renamed from: o */
    public C24425ri f165564o;

    /* JADX INFO: renamed from: p */
    public final C24329o0 f165565p;

    /* JADX INFO: renamed from: q */
    public final C23942Z9 f165566q;

    public C24385q4(C23824Ub c23824Ub, C23412D7 c23412d7, C24122g4 c24122g4, C24250l c24250l, C23479G1 c23479g1, C24354p c24354p, C23952Zj c23952Zj, C23531I5 c23531i5, C24221jm c24221jm, C24172i0 c24172i0) {
        this.f165562m = new C23392Cc();
        this.f165565p = new C24329o0();
        this.f165566q = new C23942Z9();
        this.f165550a = c23824Ub;
        this.f165551b = c23412d7;
        this.f165552c = c24122g4;
        this.f165557h = c24250l;
        this.f165553d = c23479g1;
        this.f165554e = c24354p;
        this.f165555f = c23952Zj;
        this.f165556g = c23531i5;
        this.f165558i = c24221jm;
        this.f165560k = c24172i0;
    }

    public C24385q4(C23824Ub c23824Ub, C24354p c24354p, C24122g4 c24122g4) {
        this(c23824Ub, c24354p, c24122g4, new C24250l(c24354p));
    }

    public C24385q4(C23824Ub c23824Ub, C24354p c24354p, C24122g4 c24122g4, C24250l c24250l) {
        this(c23824Ub, new C23412D7(), c24122g4, c24250l, new C23479G1(), c24354p, new C23952Zj(c24354p, c24250l), new C23531I5(c24354p), new C24221jm(), new C24172i0());
    }

    /* JADX INFO: renamed from: i */
    public static C24385q4 m145682i() {
        if (f165549r == null) {
            synchronized (C24385q4.class) {
                try {
                    if (f165549r == null) {
                        f165549r = new C24385q4(new C23824Ub(), new C24354p(), new C24122g4());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f165549r;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C23921Yc m145683a(Context context) {
        try {
            if (this.f165559j == null) {
                this.f165559j = new C23921Yc(context, new C24195in());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f165559j;
    }

    /* JADX INFO: renamed from: a */
    public final C24354p m145684a() {
        return this.f165554e;
    }

    /* JADX INFO: renamed from: b */
    public final C24172i0 m145685b() {
        return this.f165560k;
    }

    /* JADX INFO: renamed from: b */
    public final C24291me m145686b(Context context) {
        C24291me c24291me = this.f165563n;
        if (c24291me == null) {
            synchronized (this) {
                try {
                    c24291me = this.f165563n;
                    if (c24291me == null) {
                        c24291me = new C24291me(C23939Z6.m144815a(context).m144817a());
                        this.f165563n = c24291me;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c24291me;
    }

    /* JADX INFO: renamed from: c */
    public final C24329o0 m145687c() {
        return this.f165565p;
    }

    /* JADX INFO: renamed from: d */
    public final C23479G1 m145688d() {
        return this.f165553d;
    }

    /* JADX INFO: renamed from: e */
    public final C24122g4 m145689e() {
        return this.f165552c;
    }

    /* JADX INFO: renamed from: f */
    public final C23531I5 m145690f() {
        return this.f165556g;
    }

    /* JADX INFO: renamed from: g */
    public final C23412D7 m145691g() {
        return this.f165551b;
    }

    /* JADX INFO: renamed from: h */
    public final C23942Z9 m145692h() {
        return this.f165566q;
    }

    /* JADX INFO: renamed from: j */
    public final C23824Ub m145693j() {
        return this.f165550a;
    }

    /* JADX INFO: renamed from: k */
    public final C24307n4 m145694k() {
        C24307n4 c24307n4 = this.f165561l;
        if (c24307n4 == null) {
            synchronized (this) {
                try {
                    c24307n4 = this.f165561l;
                    if (c24307n4 == null) {
                        c24307n4 = new C24307n4();
                        this.f165561l = c24307n4;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c24307n4;
    }

    /* JADX INFO: renamed from: l */
    public final C23824Ub m145695l() {
        return this.f165550a;
    }

    /* JADX INFO: renamed from: m */
    public final C23952Zj m145696m() {
        return this.f165555f;
    }
}
