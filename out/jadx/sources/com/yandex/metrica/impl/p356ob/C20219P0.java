package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.P0 */
/* JADX INFO: loaded from: classes.dex */
public final class C20219P0 {

    /* JADX INFO: renamed from: y */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C20219P0 f145851y;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f145852a;

    /* JADX INFO: renamed from: b */
    private volatile C20359Ug f145853b;

    /* JADX INFO: renamed from: c */
    private volatile C20111Kh f145854c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private volatile C20809lg f145855d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private volatile C20230Pb f145856e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private volatile C20146M2 f145857f;

    /* JADX INFO: renamed from: h */
    @Nullable
    private volatile C19936Dh f145859h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private volatile C20144M0 f145860i;

    /* JADX INFO: renamed from: k */
    @Nullable
    private volatile C21164yk f145862k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private volatile C20143M f145863l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private volatile C19921D2 f145864m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private volatile C20269R1 f145865n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private volatile C20455Yc f145866o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private volatile C20616ec f145867p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private volatile C20724ic f145868q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private volatile C20551c2 f145869r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private volatile C20243Q f145870s;

    /* JADX INFO: renamed from: t */
    @Nullable
    private volatile C20053I9 f145871t;

    /* JADX INFO: renamed from: u */
    @Nullable
    private volatile C20102K8 f145872u;

    /* JADX INFO: renamed from: w */
    @NonNull
    private C20875o1 f145874w;

    /* JADX INFO: renamed from: x */
    @Nullable
    private C20481Zd f145875x;

    /* JADX INFO: renamed from: j */
    @NonNull
    private volatile C21194zn f145861j = new C21194zn();

    /* JADX INFO: renamed from: g */
    @NonNull
    private C21089w f145858g = new C21089w();

    /* JADX INFO: renamed from: v */
    @NonNull
    private C21146y2 f145873v = new C21146y2();

    private C20219P0(@NonNull Context context) {
        this.f145852a = context;
        this.f145874w = new C20875o1(context, this.f145861j.m133549b());
        this.f145863l = new C20143M(this.f145861j.m133549b(), this.f145874w.m132692b());
    }

    /* JADX INFO: renamed from: A */
    private void m130900A() {
        if (this.f145869r == null) {
            synchronized (this) {
                try {
                    if (this.f145869r == null) {
                        C20253Q9 c20253q9Mo130781a = InterfaceC20154Ma.b.m130783a(C19883Be.class).mo130781a(this.f145852a);
                        C19883Be c19883Be = (C19883Be) c20253q9Mo130781a.m130988b();
                        Context context = this.f145852a;
                        C20058Ie c20058Ie = new C20058Ie();
                        C19858Ae c19858Ae = new C19858Ae(c19883Be);
                        C20183Ne c20183Ne = new C20183Ne();
                        C20033He c20033He = new C20033He(this.f145852a);
                        C20219P0 c20219p0M130902i = m130902i();
                        Intrinsics.m151743i(c20219p0M130902i, "GlobalServiceLocator.getInstance()");
                        C20053I9 c20053i9M130924u = c20219p0M130902i.m130924u();
                        Intrinsics.m151743i(c20053i9M130924u, "GlobalServiceLocator.get…ance().servicePreferences");
                        this.f145869r = new C20551c2(context, c20253q9Mo130781a, c20058Ie, c19858Ae, c20183Ne, c20033He, new C20083Je(c20053i9M130924u), new C19908Ce(), c19883Be, "[PreloadInfoStorage]");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m130901a(@NonNull Context context) {
        if (f145851y == null) {
            synchronized (C20219P0.class) {
                try {
                    if (f145851y == null) {
                        f145851y = new C20219P0(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static C20219P0 m130902i() {
        return f145851y;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C21089w m130903a() {
        return this.f145858g;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130904a(@NonNull C19946E2 c19946e2) {
        this.f145864m = new C19921D2(this.f145852a, c19946e2);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130905a(@NonNull C20262Qi c20262Qi) {
        try {
            if (this.f145867p != null) {
                this.f145867p.m132022a(c20262Qi);
            }
            if (this.f145859h != null) {
                this.f145859h.m130185b(c20262Qi);
            }
            if (this.f145860i != null) {
                this.f145860i.m130746a(c20262Qi);
            }
            if (this.f145856e != null) {
                this.f145856e.m130941b(c20262Qi);
            }
            C20481Zd c20481Zd = this.f145875x;
            if (c20481Zd != null) {
                c20481Zd.m131715a(c20262Qi);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C20724ic m130906b() {
        if (this.f145868q == null) {
            synchronized (this) {
                try {
                    if (this.f145868q == null) {
                        this.f145868q = new C20724ic(this.f145852a, C20751jc.m132304a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f145868q;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C19943E m130907c() {
        return this.f145874w.m132690a();
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C20143M m130908d() {
        return this.f145863l;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C20243Q m130909e() {
        if (this.f145870s == null) {
            synchronized (this) {
                try {
                    if (this.f145870s == null) {
                        C20253Q9 c20253q9Mo130781a = InterfaceC20154Ma.b.m130783a(C20222P3.class).mo130781a(this.f145852a);
                        this.f145870s = new C20243Q(this.f145852a, c20253q9Mo130781a, new C20247Q3(), new C20122L3(), new C20296S3(), new C21038u2(this.f145852a), new C20271R3(m130924u()), new C20147M3(), (C20222P3) c20253q9Mo130781a.m130988b(), "[ClidsInfoStorage]");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f145870s;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public Context m130910f() {
        return this.f145852a;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public C20230Pb m130911g() {
        if (this.f145856e == null) {
            synchronized (this) {
                try {
                    if (this.f145856e == null) {
                        this.f145856e = new C20230Pb(this.f145874w.m132690a(), new C20180Nb());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f145856e;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public C20144M0 m130912h() {
        if (this.f145860i == null) {
            synchronized (this) {
                try {
                    if (this.f145860i == null) {
                        this.f145860i = new C20144M0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f145860i;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public C20875o1 m130913j() {
        return this.f145874w;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public C20455Yc m130914k() {
        C20455Yc c20455Yc = this.f145866o;
        if (c20455Yc == null) {
            synchronized (this) {
                try {
                    c20455Yc = this.f145866o;
                    if (c20455Yc == null) {
                        c20455Yc = new C20455Yc(this.f145852a);
                        this.f145866o = c20455Yc;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c20455Yc;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public C20269R1 m130915l() {
        return this.f145865n;
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public C20551c2 m130916m() {
        m130900A();
        return this.f145869r;
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public C20809lg m130917n() {
        if (this.f145855d == null) {
            synchronized (this) {
                try {
                    if (this.f145855d == null) {
                        Context context = this.f145852a;
                        C20253Q9 c20253q9Mo130781a = InterfaceC20154Ma.b.m130783a(C20809lg.e.class).mo130781a(this.f145852a);
                        C20146M2 c20146m2M130925v = m130925v();
                        if (this.f145854c == null) {
                            synchronized (this) {
                                try {
                                    if (this.f145854c == null) {
                                        this.f145854c = new C20111Kh();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        this.f145855d = new C20809lg(context, c20253q9Mo130781a, c20146m2M130925v, this.f145854c, this.f145861j.m133556h(), new C20977rm());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f145855d;
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public C20359Ug m130918o() {
        if (this.f145853b == null) {
            synchronized (this) {
                try {
                    if (this.f145853b == null) {
                        this.f145853b = new C20359Ug(this.f145852a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f145853b;
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public C21146y2 m130919p() {
        return this.f145873v;
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public C19936Dh m130920q() {
        if (this.f145859h == null) {
            synchronized (this) {
                try {
                    if (this.f145859h == null) {
                        this.f145859h = new C19936Dh(this.f145852a, this.f145861j.m133556h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f145859h;
    }

    @Nullable
    /* JADX INFO: renamed from: r */
    public synchronized C19921D2 m130921r() {
        return this.f145864m;
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public C21194zn m130922s() {
        return this.f145861j;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public C20616ec m130923t() {
        if (this.f145867p == null) {
            synchronized (this) {
                try {
                    if (this.f145867p == null) {
                        this.f145867p = new C20616ec(new C20616ec.h(), new C20616ec.d(), new C20616ec.c(), this.f145861j.m133549b(), "ServiceInternal");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f145867p;
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public C20053I9 m130924u() {
        if (this.f145871t == null) {
            synchronized (this) {
                try {
                    if (this.f145871t == null) {
                        this.f145871t = new C20053I9(C20254Qa.m130989a(this.f145852a).m131007i());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f145871t;
    }

    @NonNull
    /* JADX INFO: renamed from: v */
    public C20146M2 m130925v() {
        if (this.f145857f == null) {
            synchronized (this) {
                try {
                    if (this.f145857f == null) {
                        this.f145857f = new C20146M2(new C20146M2.b(m130924u()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f145857f;
    }

    @NonNull
    /* JADX INFO: renamed from: w */
    public C21164yk m130926w() {
        if (this.f145862k == null) {
            synchronized (this) {
                try {
                    if (this.f145862k == null) {
                        this.f145862k = new C21164yk(this.f145852a, this.f145861j.m133558j());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f145862k;
    }

    @NonNull
    /* JADX INFO: renamed from: x */
    public synchronized C20481Zd m130927x() {
        try {
            if (this.f145875x == null) {
                this.f145875x = new C20481Zd(this.f145852a, new C20456Yd(), new C20431Xd());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145875x;
    }

    @NonNull
    /* JADX INFO: renamed from: y */
    public synchronized C20102K8 m130928y() {
        try {
            if (this.f145872u == null) {
                this.f145872u = new C20102K8(this.f145852a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f145872u;
    }

    /* JADX INFO: renamed from: z */
    public synchronized void m130929z() {
        try {
            m130917n().m132587a();
            m130900A();
            if (this.f145865n == null) {
                C20269R1 c20269r1 = new C20269R1(this.f145852a, this.f145861j.m133557i(), m130924u());
                c20269r1.setName(ThreadFactoryC21113wn.m133349a("YMM-NC"));
                this.f145874w.m132691a(c20269r1);
                c20269r1.start();
                this.f145865n = c20269r1;
            }
            m130914k().m131658b();
        } catch (Throwable th) {
            throw th;
        }
    }
}
