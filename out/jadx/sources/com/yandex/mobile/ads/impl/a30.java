package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.drm.InterfaceC17575e;
import com.monetization.ads.exo.metadata.C17607a;
import com.monetization.ads.exo.metadata.Metadata;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
final class a30 implements Handler.Callback, xr0.InterfaceC22778a, yy1.InterfaceC22865a, gs0.InterfaceC21690d, C21958kx.a, mc1.InterfaceC22053a {

    /* JADX INFO: renamed from: A */
    private boolean f149707A;

    /* JADX INFO: renamed from: C */
    private boolean f149709C;

    /* JADX INFO: renamed from: D */
    private boolean f149710D;

    /* JADX INFO: renamed from: E */
    private boolean f149711E;

    /* JADX INFO: renamed from: F */
    private int f149712F;

    /* JADX INFO: renamed from: H */
    private boolean f149714H;

    /* JADX INFO: renamed from: I */
    private boolean f149715I;

    /* JADX INFO: renamed from: J */
    private boolean f149716J;

    /* JADX INFO: renamed from: K */
    private int f149717K;

    /* JADX INFO: renamed from: L */
    @Nullable
    private C21245g f149718L;

    /* JADX INFO: renamed from: M */
    private long f149719M;

    /* JADX INFO: renamed from: N */
    private int f149720N;

    /* JADX INFO: renamed from: O */
    private boolean f149721O;

    /* JADX INFO: renamed from: P */
    @Nullable
    private t20 f149722P;

    /* JADX INFO: renamed from: b */
    private final ni1[] f149724b;

    /* JADX INFO: renamed from: c */
    private final Set<ni1> f149725c;

    /* JADX INFO: renamed from: d */
    private final oi1[] f149726d;

    /* JADX INFO: renamed from: e */
    private final yy1 f149727e;

    /* JADX INFO: renamed from: f */
    private final zy1 f149728f;

    /* JADX INFO: renamed from: g */
    private final mn0 f149729g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC22835yg f149730h;

    /* JADX INFO: renamed from: i */
    private final eb0 f149731i;

    /* JADX INFO: renamed from: j */
    private final HandlerThread f149732j;

    /* JADX INFO: renamed from: k */
    private final Looper f149733k;

    /* JADX INFO: renamed from: l */
    private final cy1.C21441d f149734l;

    /* JADX INFO: renamed from: m */
    private final cy1.C21439b f149735m;

    /* JADX INFO: renamed from: n */
    private final long f149736n;

    /* JADX INFO: renamed from: o */
    private final boolean f149737o;

    /* JADX INFO: renamed from: p */
    private final C21958kx f149738p;

    /* JADX INFO: renamed from: q */
    private final ArrayList<C21241c> f149739q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC22899zm f149740r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC21243e f149741s;

    /* JADX INFO: renamed from: t */
    private final bs0 f149742t;

    /* JADX INFO: renamed from: u */
    private final gs0 f149743u;

    /* JADX INFO: renamed from: v */
    private final ln0 f149744v;

    /* JADX INFO: renamed from: w */
    private final long f149745w;

    /* JADX INFO: renamed from: x */
    private mq1 f149746x;

    /* JADX INFO: renamed from: y */
    private yb1 f149747y;

    /* JADX INFO: renamed from: z */
    private C21242d f149748z;

    /* JADX INFO: renamed from: G */
    private boolean f149713G = false;

    /* JADX INFO: renamed from: B */
    private boolean f149708B = false;

    /* JADX INFO: renamed from: Q */
    private long f149723Q = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a30$a */
    /* JADX INFO: loaded from: classes10.dex */
    private static final class C21239a {

        /* JADX INFO: renamed from: a */
        private final List<gs0.C21689c> f149749a;

        /* JADX INFO: renamed from: b */
        private final or1 f149750b;

        /* JADX INFO: renamed from: c */
        private final int f149751c;

        /* JADX INFO: renamed from: d */
        private final long f149752d;

        private C21239a(int i3, long j3, or1 or1Var, ArrayList arrayList) {
            this.f149749a = arrayList;
            this.f149750b = or1Var;
            this.f149751c = i3;
            this.f149752d = j3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a30$b */
    /* JADX INFO: loaded from: classes12.dex */
    private static class C21240b {
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a30$c */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C21241c implements Comparable<C21241c> {
        @Override // java.lang.Comparable
        public final int compareTo(C21241c c21241c) {
            c21241c.getClass();
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a30$d */
    public static final class C21242d {

        /* JADX INFO: renamed from: a */
        private boolean f149753a;

        /* JADX INFO: renamed from: b */
        public yb1 f149754b;

        /* JADX INFO: renamed from: c */
        public int f149755c;

        /* JADX INFO: renamed from: d */
        public boolean f149756d;

        /* JADX INFO: renamed from: e */
        public int f149757e;

        /* JADX INFO: renamed from: f */
        public boolean f149758f;

        /* JADX INFO: renamed from: g */
        public int f149759g;

        public C21242d(yb1 yb1Var) {
            this.f149754b = yb1Var;
        }

        /* JADX INFO: renamed from: a */
        public final void m133781a(int i3) {
            this.f149753a |= i3 > 0;
            this.f149755c += i3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a30$e */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC21243e {
        /* JADX INFO: renamed from: a */
        void mo133782a(C21242d c21242d);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a30$f */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C21244f {

        /* JADX INFO: renamed from: a */
        public final ds0.C21498b f149760a;

        /* JADX INFO: renamed from: b */
        public final long f149761b;

        /* JADX INFO: renamed from: c */
        public final long f149762c;

        /* JADX INFO: renamed from: d */
        public final boolean f149763d;

        /* JADX INFO: renamed from: e */
        public final boolean f149764e;

        /* JADX INFO: renamed from: f */
        public final boolean f149765f;

        public C21244f(ds0.C21498b c21498b, long j3, long j4, boolean z2, boolean z3, boolean z4) {
            this.f149760a = c21498b;
            this.f149761b = j3;
            this.f149762c = j4;
            this.f149763d = z2;
            this.f149764e = z3;
            this.f149765f = z4;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a30$g */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class C21245g {

        /* JADX INFO: renamed from: a */
        public final cy1 f149766a;

        /* JADX INFO: renamed from: b */
        public final int f149767b;

        /* JADX INFO: renamed from: c */
        public final long f149768c;

        public C21245g(cy1 cy1Var, int i3, long j3) {
            this.f149766a = cy1Var;
            this.f149767b = i3;
            this.f149768c = j3;
        }
    }

    public a30(ni1[] ni1VarArr, yy1 yy1Var, zy1 zy1Var, mn0 mn0Var, InterfaceC22835yg interfaceC22835yg, int i3, InterfaceC22431sb interfaceC22431sb, mq1 mq1Var, C21755hx c21755hx, long j3, Looper looper, vw1 vw1Var, InterfaceC21243e interfaceC21243e, lc1 lc1Var) {
        this.f149741s = interfaceC21243e;
        this.f149724b = ni1VarArr;
        this.f149727e = yy1Var;
        this.f149728f = zy1Var;
        this.f149729g = mn0Var;
        this.f149730h = interfaceC22835yg;
        this.f149712F = i3;
        this.f149746x = mq1Var;
        this.f149744v = c21755hx;
        this.f149745w = j3;
        this.f149740r = vw1Var;
        this.f149736n = mn0Var.mo137614e();
        this.f149737o = mn0Var.mo137608a();
        yb1 yb1VarM143140a = yb1.m143140a(zy1Var);
        this.f149747y = yb1VarM143140a;
        this.f149748z = new C21242d(yb1VarM143140a);
        this.f149726d = new oi1[ni1VarArr.length];
        for (int i4 = 0; i4 < ni1VarArr.length; i4++) {
            ni1VarArr[i4].mo139141a(i4, lc1Var);
            this.f149726d[i4] = ni1VarArr[i4].mo139155n();
        }
        this.f149738p = new C21958kx(this, vw1Var);
        this.f149739q = new ArrayList<>();
        this.f149725c = cr1.m135054a();
        this.f149734l = new cy1.C21441d();
        this.f149735m = new cy1.C21439b();
        yy1Var.m143455a(this, interfaceC22835yg);
        this.f149721O = true;
        Handler handler = new Handler(looper);
        this.f149742t = new bs0(interfaceC22431sb, handler);
        this.f149743u = new gs0(this, interfaceC22431sb, handler, lc1Var);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f149732j = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f149733k = looper2;
        this.f149731i = vw1Var.mo142257a(looper2, this);
    }

    /* JADX INFO: renamed from: a */
    private long m133705a(long j3) {
        yr0 yr0VarM134614d = this.f149742t.m134614d();
        if (yr0VarM134614d == null) {
            return 0L;
        }
        return Math.max(0L, j3 - yr0VarM134614d.m143325c(this.f149719M));
    }

    /* JADX INFO: renamed from: a */
    private long m133706a(cy1 cy1Var, Object obj, long j3) {
        cy1Var.mo135135a(cy1Var.mo135134a(obj, this.f149735m).f151188d, this.f149734l, 0L);
        cy1.C21441d c21441d = this.f149734l;
        if (c21441d.f151206g != C16907C.TIME_UNSET && c21441d.m135163a()) {
            cy1.C21441d c21441d2 = this.f149734l;
            if (c21441d2.f151209j) {
                long j4 = c21441d2.f151207h;
                int i3 = u12.f159069a;
                return u12.m141286a((j4 == C16907C.TIME_UNSET ? System.currentTimeMillis() : j4 + SystemClock.elapsedRealtime()) - this.f149734l.f151206g) - (j3 + this.f149735m.f151190f);
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private long m133707a(ds0.C21498b c21498b, long j3, boolean z2, boolean z3) throws t20 {
        long jSeekToUs;
        m133760q();
        this.f149710D = false;
        if (z3 || this.f149747y.f161360e == 3) {
            m133736b(2);
        }
        yr0 yr0VarM134615e = this.f149742t.m134615e();
        yr0 yr0VarM143321b = yr0VarM134615e;
        while (yr0VarM143321b != null && !c21498b.equals(yr0VarM143321b.f161542f.f150056a)) {
            yr0VarM143321b = yr0VarM143321b.m143321b();
        }
        if (z2 || yr0VarM134615e != yr0VarM143321b || (yr0VarM143321b != null && yr0VarM143321b.m143327d(j3) < 0)) {
            for (ni1 ni1Var : this.f149724b) {
                m133724a(ni1Var);
            }
            if (yr0VarM143321b != null) {
                while (this.f149742t.m134615e() != yr0VarM143321b) {
                    this.f149742t.m134604a();
                }
                this.f149742t.m134611a(yr0VarM143321b);
                yr0VarM143321b.m143331h();
                m133733a(new boolean[this.f149724b.length]);
            }
        }
        if (yr0VarM143321b != null) {
            this.f149742t.m134611a(yr0VarM143321b);
            if (yr0VarM143321b.f161540d) {
                yr0 yr0Var = yr0VarM143321b;
                if (yr0Var.f161541e) {
                    jSeekToUs = yr0Var.f161537a.seekToUs(j3);
                    yr0Var.f161537a.discardBuffer(jSeekToUs - this.f149736n, this.f149737o);
                }
                m133737b(jSeekToUs);
                m133753f();
            } else {
                as0 as0Var = yr0VarM143321b.f161542f;
                if (j3 != as0Var.f150057b) {
                    as0Var = new as0(as0Var.f150056a, j3, as0Var.f150058c, as0Var.f150059d, as0Var.f150060e, as0Var.f150061f, as0Var.f150062g, as0Var.f150063h, as0Var.f150064i);
                }
                yr0VarM143321b.f161542f = as0Var;
            }
            jSeekToUs = j3;
            m133737b(jSeekToUs);
            m133753f();
        } else {
            this.f149742t.m134613c();
            m133737b(j3);
            jSeekToUs = j3;
        }
        m133728a(false);
        this.f149731i.mo135741a(2);
        return jSeekToUs;
    }

    /* JADX INFO: renamed from: a */
    private Pair<ds0.C21498b, Long> m133708a(cy1 cy1Var) {
        long jM135151b = 0;
        if (cy1Var.m135140c()) {
            return Pair.create(yb1.m143139a(), 0L);
        }
        Pair<Object, Long> pairM135130a = cy1Var.m135130a(this.f149734l, this.f149735m, cy1Var.mo135129a(this.f149713G), C16907C.TIME_UNSET);
        ds0.C21498b c21498bM134603a = this.f149742t.m134603a(cy1Var, pairM135130a.first, 0L);
        long jLongValue = ((Long) pairM135130a.second).longValue();
        if (c21498bM134603a.m143605a()) {
            cy1Var.mo135134a(c21498bM134603a.f161997a, this.f149735m);
            if (c21498bM134603a.f161999c == this.f149735m.m135157d(c21498bM134603a.f161998b)) {
                jM135151b = this.f149735m.m135151b();
            }
        } else {
            jM135151b = jLongValue;
        }
        return Pair.create(c21498bM134603a, Long.valueOf(jM135151b));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Pair<Object, Long> m133709a(cy1 cy1Var, C21245g c21245g, boolean z2, int i3, boolean z3, cy1.C21441d c21441d, cy1.C21439b c21439b) {
        Object objM133712a;
        cy1 cy1Var2 = c21245g.f149766a;
        if (cy1Var.m135140c()) {
            return null;
        }
        cy1 cy1Var3 = cy1Var2.m135140c() ? cy1Var : cy1Var2;
        try {
            Pair<Object, Long> pairM135130a = cy1Var3.m135130a(c21441d, c21439b, c21245g.f149767b, c21245g.f149768c);
            if (cy1Var.equals(cy1Var3)) {
                return pairM135130a;
            }
            if (cy1Var.mo135128a(pairM135130a.first) != -1) {
                return (cy1Var3.mo135134a(pairM135130a.first, c21439b).f151191g && cy1Var3.mo135135a(c21439b.f151188d, c21441d, 0L).f151215p == cy1Var3.mo135128a(pairM135130a.first)) ? cy1Var.m135130a(c21441d, c21439b, cy1Var.mo135134a(pairM135130a.first, c21439b).f151188d, c21245g.f149768c) : pairM135130a;
            }
            if (z2 && (objM133712a = m133712a(c21441d, c21439b, i3, z3, pairM135130a.first, cy1Var3, cy1Var)) != null) {
                return cy1Var.m135130a(c21441d, c21439b, cy1Var.mo135134a(objM133712a, c21439b).f151188d, C16907C.TIME_UNSET);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    @CheckResult
    /* JADX INFO: renamed from: a */
    private yb1 m133710a(ds0.C21498b c21498b, long j3, long j4, long j5, boolean z2, int i3) {
        List<Metadata> listM143224h;
        sy1 sy1Var;
        zy1 zy1Var;
        this.f149721O = (!this.f149721O && j3 == this.f149747y.f161373r && c21498b.equals(this.f149747y.f161357b)) ? false : true;
        m133758n();
        yb1 yb1Var = this.f149747y;
        sy1 sy1Var2 = yb1Var.f161363h;
        zy1 zy1Var2 = yb1Var.f161364i;
        List<Metadata> list = yb1Var.f161365j;
        if (this.f149743u.m136811c()) {
            yr0 yr0VarM134615e = this.f149742t.m134615e();
            sy1 sy1VarM143328e = yr0VarM134615e == null ? sy1.f158520e : yr0VarM134615e.m143328e();
            zy1 zy1VarM143329f = yr0VarM134615e == null ? this.f149728f : yr0VarM134615e.m143329f();
            o30[] o30VarArr = zy1VarM143329f.f162081c;
            yf0.C22831a c22831a = new yf0.C22831a();
            boolean z3 = false;
            for (o30 o30Var : o30VarArr) {
                if (o30Var != null) {
                    Metadata metadata = o30Var.mo140744a(0).f154453k;
                    if (metadata == null) {
                        c22831a.m142412b(new Metadata(new Metadata.Entry[0]));
                    } else {
                        c22831a.m142412b(metadata);
                        z3 = true;
                    }
                }
            }
            yf0 yf0VarM143227a = z3 ? c22831a.m143227a() : yf0.m143224h();
            if (yr0VarM134615e != null) {
                as0 as0Var = yr0VarM134615e.f161542f;
                long j6 = as0Var.f150058c;
                if (j6 != j4) {
                    if (j4 != j6) {
                        as0Var = new as0(as0Var.f150056a, as0Var.f150057b, j4, as0Var.f150059d, as0Var.f150060e, as0Var.f150061f, as0Var.f150062g, as0Var.f150063h, as0Var.f150064i);
                    }
                    yr0VarM134615e.f161542f = as0Var;
                } else {
                    zy1VarM143329f = zy1VarM143329f;
                }
            } else {
                zy1VarM143329f = zy1VarM143329f;
            }
            sy1Var = sy1VarM143328e;
            listM143224h = yf0VarM143227a;
            zy1Var = zy1VarM143329f;
        } else if (c21498b.equals(this.f149747y.f161357b)) {
            listM143224h = list;
            sy1Var = sy1Var2;
            zy1Var = zy1Var2;
        } else {
            sy1Var = sy1.f158520e;
            zy1Var = this.f149728f;
            listM143224h = yf0.m143224h();
        }
        if (z2) {
            C21242d c21242d = this.f149748z;
            if (!c21242d.f149756d || c21242d.f149757e == 5) {
                c21242d.f149753a = true;
                c21242d.f149756d = true;
                c21242d.f149757e = i3;
            } else if (i3 != 5) {
                throw new IllegalArgumentException();
            }
        }
        yb1 yb1Var2 = this.f149747y;
        return yb1Var2.m143144a(c21498b, j3, j4, j5, m133705a(yb1Var2.f161371p), sy1Var, zy1Var, listM143224h);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    static Object m133712a(cy1.C21441d c21441d, cy1.C21439b c21439b, int i3, boolean z2, Object obj, cy1 cy1Var, cy1 cy1Var2) {
        int iMo135128a = cy1Var.mo135128a(obj);
        int iMo135125a = cy1Var.mo135125a();
        int iM135127a = iMo135128a;
        int iMo135128a2 = -1;
        for (int i4 = 0; i4 < iMo135125a && iMo135128a2 == -1; i4++) {
            iM135127a = cy1Var.m135127a(iM135127a, c21439b, c21441d, i3, z2);
            if (iM135127a == -1) {
                break;
            }
            iMo135128a2 = cy1Var2.mo135128a(cy1Var.mo135136a(iM135127a));
        }
        if (iMo135128a2 == -1) {
            return null;
        }
        return cy1Var2.mo135136a(iMo135128a2);
    }

    /* JADX INFO: renamed from: a */
    private void m133713a(int i3) throws t20 {
        this.f149712F = i3;
        if (!this.f149742t.m134607a(this.f149747y.f161356a, i3)) {
            m133742b(true);
        }
        m133728a(false);
    }

    /* JADX INFO: renamed from: a */
    private void m133714a(int i3, int i4, or1 or1Var) throws t20 {
        this.f149748z.m133781a(1);
        m133722a(this.f149743u.m136803a(i3, i4, or1Var), false);
    }

    /* JADX INFO: renamed from: a */
    private void m133715a(C21239a c21239a) throws t20 {
        this.f149748z.m133781a(1);
        if (c21239a.f149751c != -1) {
            this.f149718L = new C21245g(new hd1(c21239a.f149749a, c21239a.f149750b), c21239a.f149751c, c21239a.f149752d);
        }
        m133722a(this.f149743u.m136806a(c21239a.f149749a, c21239a.f149750b), false);
    }

    /* JADX INFO: renamed from: a */
    private void m133716a(C21239a c21239a, int i3) throws t20 {
        this.f149748z.m133781a(1);
        gs0 gs0Var = this.f149743u;
        if (i3 == -1) {
            i3 = gs0Var.m136810b();
        }
        m133722a(gs0Var.m136804a(i3, c21239a.f149749a, c21239a.f149750b), false);
    }

    /* JADX INFO: renamed from: a */
    private void m133717a(C21240b c21240b) throws t20 {
        this.f149748z.m133781a(1);
        gs0 gs0Var = this.f149743u;
        c21240b.getClass();
        m133722a(gs0Var.m136812d(), false);
    }

    /* JADX INFO: renamed from: a */
    private void m133718a(C21245g c21245g) throws Throwable {
        long j3;
        long j4;
        boolean z2;
        ds0.C21498b c21498b;
        long j5;
        long j6;
        long j7;
        yb1 yb1Var;
        int i3;
        this.f149748z.m133781a(1);
        Pair<Object, Long> pairM133709a = m133709a(this.f149747y.f161356a, c21245g, true, this.f149712F, this.f149713G, this.f149734l, this.f149735m);
        if (pairM133709a == null) {
            Pair<ds0.C21498b, Long> pairM133708a = m133708a(this.f149747y.f161356a);
            c21498b = (ds0.C21498b) pairM133708a.first;
            long jLongValue = ((Long) pairM133708a.second).longValue();
            z2 = !this.f149747y.f161356a.m135140c();
            j4 = jLongValue;
            j3 = -9223372036854775807L;
        } else {
            Object obj = pairM133709a.first;
            long jLongValue2 = ((Long) pairM133709a.second).longValue();
            j3 = c21245g.f149768c == C16907C.TIME_UNSET ? -9223372036854775807L : jLongValue2;
            ds0.C21498b c21498bM134603a = this.f149742t.m134603a(this.f149747y.f161356a, obj, jLongValue2);
            if (c21498bM134603a.m143605a()) {
                this.f149747y.f161356a.mo135134a(c21498bM134603a.f161997a, this.f149735m);
                jLongValue2 = this.f149735m.m135157d(c21498bM134603a.f161998b) == c21498bM134603a.f161999c ? this.f149735m.m135151b() : 0L;
            } else {
                if (c21245g.f149768c != C16907C.TIME_UNSET) {
                    j4 = jLongValue2;
                    z2 = false;
                }
                c21498b = c21498bM134603a;
            }
            j4 = jLongValue2;
            z2 = true;
            c21498b = c21498bM134603a;
        }
        try {
            if (!this.f149747y.f161356a.m135140c()) {
                if (pairM133709a == null) {
                    if (this.f149747y.f161360e != 1) {
                        m133736b(4);
                    }
                    m133732a(false, true, false, true);
                } else {
                    if (c21498b.equals(this.f149747y.f161357b)) {
                        yr0 yr0VarM134615e = this.f149742t.m134615e();
                        long jMo140801a = (yr0VarM134615e == null || !yr0VarM134615e.f161540d || j4 == 0) ? j4 : yr0VarM134615e.f161537a.mo140801a(j4, this.f149746x);
                        if (u12.m141309b(jMo140801a) == u12.m141309b(this.f149747y.f161373r) && ((i3 = (yb1Var = this.f149747y).f161360e) == 2 || i3 == 3)) {
                            long j8 = yb1Var.f161373r;
                            this.f149747y = m133710a(c21498b, j8, j3, j8, z2, 2);
                            return;
                        }
                        j6 = jMo140801a;
                    } else {
                        j6 = j4;
                    }
                    long jM133707a = m133707a(c21498b, j6, this.f149742t.m134615e() != this.f149742t.m134616f(), this.f149747y.f161360e == 4);
                    boolean z3 = (j4 != jM133707a) | z2;
                    try {
                        yb1 yb1Var2 = this.f149747y;
                        cy1 cy1Var = yb1Var2.f161356a;
                        m133721a(cy1Var, c21498b, cy1Var, yb1Var2.f161357b, j3);
                        z2 = z3;
                        j7 = jM133707a;
                    } catch (Throwable th) {
                        th = th;
                        z2 = z3;
                        j5 = jM133707a;
                        this.f149747y = m133710a(c21498b, j5, j3, j5, z2, 2);
                        throw th;
                    }
                }
                this.f149747y = m133710a(c21498b, j7, j3, j7, z2, 2);
            }
            this.f149718L = c21245g;
            j7 = j4;
            this.f149747y = m133710a(c21498b, j7, j3, j7, z2, 2);
        } catch (Throwable th2) {
            th = th2;
            j5 = j4;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133719a(ac1 ac1Var, float f3, boolean z2, boolean z3) throws t20 {
        int i3;
        a30 a30Var = this;
        if (z2) {
            if (z3) {
                a30Var.f149748z.m133781a(1);
            }
            yb1 yb1Var = a30Var.f149747y;
            a30Var = this;
            a30Var.f149747y = new yb1(yb1Var.f161356a, yb1Var.f161357b, yb1Var.f161358c, yb1Var.f161359d, yb1Var.f161360e, yb1Var.f161361f, yb1Var.f161362g, yb1Var.f161363h, yb1Var.f161364i, yb1Var.f161365j, yb1Var.f161366k, yb1Var.f161367l, yb1Var.f161368m, ac1Var, yb1Var.f161371p, yb1Var.f161372q, yb1Var.f161373r, yb1Var.f161370o);
        }
        float f4 = ac1Var.f149884b;
        yr0 yr0VarM134615e = a30Var.f149742t.m134615e();
        while (true) {
            i3 = 0;
            if (yr0VarM134615e == null) {
                break;
            }
            o30[] o30VarArr = yr0VarM134615e.m143329f().f162081c;
            int length = o30VarArr.length;
            while (i3 < length) {
                o30 o30Var = o30VarArr[i3];
                if (o30Var != null) {
                    o30Var.mo139342a(f4);
                }
                i3++;
            }
            yr0VarM134615e = yr0VarM134615e.m143321b();
        }
        ni1[] ni1VarArr = a30Var.f149724b;
        int length2 = ni1VarArr.length;
        while (i3 < length2) {
            ni1 ni1Var = ni1VarArr[i3];
            if (ni1Var != null) {
                ni1Var.mo135928a(f3, ac1Var.f149884b);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133720a(cy1 cy1Var, cy1 cy1Var2) {
        if (cy1Var.m135140c() && cy1Var2.m135140c()) {
            return;
        }
        int size = this.f149739q.size() - 1;
        if (size < 0) {
            Collections.sort(this.f149739q);
        } else {
            this.f149739q.get(size).getClass();
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133721a(cy1 cy1Var, ds0.C21498b c21498b, cy1 cy1Var2, ds0.C21498b c21498b2, long j3) {
        if (!m133734a(cy1Var, c21498b)) {
            ac1 ac1Var = c21498b.m143605a() ? ac1.f149883e : this.f149747y.f161369n;
            if (this.f149738p.getPlaybackParameters().equals(ac1Var)) {
                return;
            }
            this.f149738p.mo138325a(ac1Var);
            return;
        }
        cy1Var.mo135135a(cy1Var.mo135134a(c21498b.f161997a, this.f149735m).f151188d, this.f149734l, 0L);
        ln0 ln0Var = this.f149744v;
        rr0.C22399e c22399e = this.f149734l.f151211l;
        int i3 = u12.f159069a;
        ((C21755hx) ln0Var).m137103a(c22399e);
        if (j3 != C16907C.TIME_UNSET) {
            ((C21755hx) this.f149744v).m137102a(m133706a(cy1Var, c21498b.f161997a, j3));
            return;
        }
        if (u12.m141302a(!cy1Var2.m135140c() ? cy1Var2.mo135135a(cy1Var2.mo135134a(c21498b2.f161997a, this.f149735m).f151188d, this.f149734l, 0L).f151201b : null, this.f149734l.f151201b)) {
            return;
        }
        ((C21755hx) this.f149744v).m137102a(C16907C.TIME_UNSET);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v44 ??, still in use, count: 1, list:
          (r0v44 ?? I:??[OBJECT, ARRAY]) from 0x0036: MOVE (r7v26 ?? I:??[OBJECT, ARRAY]) = (r0v44 ?? I:??[OBJECT, ARRAY])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    /* JADX INFO: renamed from: a */
    private void m133722a(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v44 ??, still in use, count: 1, list:
          (r0v44 ?? I:??[OBJECT, ARRAY]) from 0x0036: MOVE (r7v26 ?? I:??[OBJECT, ARRAY]) = (r0v44 ?? I:??[OBJECT, ARRAY])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r39v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    /* JADX INFO: renamed from: a */
    private static void m133723a(mc1 mc1Var) throws t20 {
        synchronized (mc1Var) {
        }
        try {
            mc1Var.m138838c().mo135930a(mc1Var.m138839d(), mc1Var.m138837b());
        } finally {
            mc1Var.m138836a(true);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133724a(ni1 ni1Var) throws t20 {
        if (m133743b(ni1Var)) {
            this.f149738p.m138331a(ni1Var);
            if (ni1Var.getState() == 2) {
                ni1Var.stop();
            }
            ni1Var.mo139146c();
            this.f149717K--;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133725a(or1 or1Var) throws t20 {
        this.f149748z.m133781a(1);
        m133722a(this.f149743u.m136805a(or1Var), false);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m133726a(qw1<Boolean> qw1Var, long j3) {
        long jMo142258b = this.f149740r.mo142258b() + j3;
        boolean z2 = false;
        while (!qw1Var.get().booleanValue() && j3 > 0) {
            try {
                this.f149740r.getClass();
                wait(j3);
            } catch (InterruptedException unused) {
                z2 = true;
            }
            j3 = jMo142258b - this.f149740r.mo142258b();
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133727a(IOException iOException, int i3) {
        t20 t20VarM140933a = t20.m140933a(iOException, i3);
        yr0 yr0VarM134615e = this.f149742t.m134615e();
        if (yr0VarM134615e != null) {
            t20VarM140933a = t20VarM140933a.m140939a(yr0VarM134615e.f161542f.f150056a);
        }
        oo0.m139502a("ExoPlayerImplInternal", "Playback error", t20VarM140933a);
        m133731a(false, false);
        this.f149747y = this.f149747y.m143145a(t20VarM140933a);
    }

    /* JADX INFO: renamed from: a */
    private void m133728a(boolean z2) {
        long j3;
        yr0 yr0VarM134614d = this.f149742t.m134614d();
        ds0.C21498b c21498b = yr0VarM134614d == null ? this.f149747y.f161357b : yr0VarM134614d.f161542f.f150056a;
        boolean zEquals = this.f149747y.f161366k.equals(c21498b);
        if (!zEquals) {
            this.f149747y = this.f149747y.m143143a(c21498b);
        }
        yb1 yb1Var = this.f149747y;
        if (yr0VarM134614d == null) {
            j3 = yb1Var.f161373r;
        } else if (yr0VarM134614d.f161540d) {
            long bufferedPositionUs = yr0VarM134614d.f161541e ? yr0VarM134614d.f161537a.getBufferedPositionUs() : Long.MIN_VALUE;
            j3 = bufferedPositionUs == Long.MIN_VALUE ? yr0VarM134614d.f161542f.f150060e : bufferedPositionUs;
        } else {
            j3 = yr0VarM134614d.f161542f.f150057b;
        }
        yb1Var.f161371p = j3;
        yb1 yb1Var2 = this.f149747y;
        yb1Var2.f161372q = m133705a(yb1Var2.f161371p);
        if ((!zEquals || z2) && yr0VarM134614d != null && yr0VarM134614d.f161540d) {
            this.f149729g.mo137607a(this.f149724b, yr0VarM134614d.m143329f().f162081c);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133729a(boolean z2, int i3, boolean z3, int i4) throws t20 {
        this.f149748z.m133781a(z3 ? 1 : 0);
        C21242d c21242d = this.f149748z;
        c21242d.f149753a = true;
        c21242d.f149758f = true;
        c21242d.f149759g = i4;
        yb1 yb1Var = this.f149747y;
        this.f149747y = new yb1(yb1Var.f161356a, yb1Var.f161357b, yb1Var.f161358c, yb1Var.f161359d, yb1Var.f161360e, yb1Var.f161361f, yb1Var.f161362g, yb1Var.f161363h, yb1Var.f161364i, yb1Var.f161365j, yb1Var.f161366k, z2, i3, yb1Var.f161369n, yb1Var.f161371p, yb1Var.f161372q, yb1Var.f161373r, yb1Var.f161370o);
        this.f149710D = false;
        for (yr0 yr0VarM134615e = this.f149742t.m134615e(); yr0VarM134615e != null; yr0VarM134615e = yr0VarM134615e.m143321b()) {
            for (o30 o30Var : yr0VarM134615e.m143329f().f162081c) {
                if (o30Var != null) {
                    o30Var.mo139343a(z2);
                }
            }
        }
        if (!m133759o()) {
            m133760q();
            m133762s();
            return;
        }
        int i5 = this.f149747y.f161360e;
        if (i5 != 3) {
            if (i5 == 2) {
                this.f149731i.mo135741a(2);
                return;
            }
            return;
        }
        this.f149710D = false;
        this.f149738p.m138329a();
        for (ni1 ni1Var : this.f149724b) {
            if (m133743b(ni1Var)) {
                ni1Var.start();
            }
        }
        this.f149731i.mo135741a(2);
    }

    /* JADX INFO: renamed from: a */
    private void m133730a(boolean z2, @Nullable AtomicBoolean atomicBoolean) {
        if (this.f149714H != z2) {
            this.f149714H = z2;
            if (!z2) {
                for (ni1 ni1Var : this.f149724b) {
                    if (!m133743b(ni1Var) && this.f149725c.remove(ni1Var)) {
                        ni1Var.mo139145b();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133731a(boolean z2, boolean z3) {
        m133732a(z2 || !this.f149714H, false, true, false);
        this.f149748z.m133781a(z3 ? 1 : 0);
        this.f149729g.mo137613d();
        m133736b(1);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b3 A[PHI: r4 r5 r7
      0x00b3: PHI (r4v3 com.yandex.mobile.ads.impl.ds0$b) = (r4v2 com.yandex.mobile.ads.impl.ds0$b), (r4v8 com.yandex.mobile.ads.impl.ds0$b) binds: [B:32:0x0086, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r5v2 long) = (r5v1 long), (r5v4 long) binds: [B:32:0x0086, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:32:0x0086, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    private void m133732a(boolean z2, boolean z3, boolean z4, boolean z5) {
        long j3;
        ds0.C21498b c21498b;
        long j4;
        boolean z6;
        this.f149731i.mo135747c();
        this.f149722P = null;
        this.f149710D = false;
        this.f149738p.m138332b();
        this.f149719M = 1000000000000L;
        for (ni1 ni1Var : this.f149724b) {
            try {
                m133724a(ni1Var);
            } catch (t20 | RuntimeException e3) {
                oo0.m139502a("ExoPlayerImplInternal", "Disable failed.", e3);
            }
        }
        if (z2) {
            for (ni1 ni1Var2 : this.f149724b) {
                if (this.f149725c.remove(ni1Var2)) {
                    try {
                        ni1Var2.mo139145b();
                    } catch (RuntimeException e4) {
                        oo0.m139502a("ExoPlayerImplInternal", "Reset failed.", e4);
                    }
                }
            }
        }
        this.f149717K = 0;
        yb1 yb1Var = this.f149747y;
        ds0.C21498b c21498b2 = yb1Var.f161357b;
        long jLongValue = yb1Var.f161373r;
        if (this.f149747y.f161357b.m143605a()) {
            j3 = this.f149747y.f161358c;
        } else {
            yb1 yb1Var2 = this.f149747y;
            cy1.C21439b c21439b = this.f149735m;
            ds0.C21498b c21498b3 = yb1Var2.f161357b;
            cy1 cy1Var = yb1Var2.f161356a;
            if (cy1Var.m135140c() || cy1Var.mo135134a(c21498b3.f161997a, c21439b).f151191g) {
                j3 = this.f149747y.f161358c;
            } else {
                j3 = this.f149747y.f161373r;
            }
        }
        if (z3) {
            this.f149718L = null;
            Pair<ds0.C21498b, Long> pairM133708a = m133708a(this.f149747y.f161356a);
            c21498b2 = (ds0.C21498b) pairM133708a.first;
            jLongValue = ((Long) pairM133708a.second).longValue();
            boolean zEquals = c21498b2.equals(this.f149747y.f161357b);
            j3 = C16907C.TIME_UNSET;
            if (zEquals) {
                c21498b = c21498b2;
                j4 = jLongValue;
                z6 = false;
            } else {
                z6 = true;
                c21498b = c21498b2;
                j4 = jLongValue;
            }
        } else {
            c21498b = c21498b2;
            j4 = jLongValue;
            z6 = false;
        }
        this.f149742t.m134613c();
        this.f149711E = false;
        yb1 yb1Var3 = this.f149747y;
        cy1 cy1Var2 = yb1Var3.f161356a;
        int i3 = yb1Var3.f161360e;
        t20 t20Var = z5 ? null : yb1Var3.f161361f;
        sy1 sy1Var = z6 ? sy1.f158520e : yb1Var3.f161363h;
        zy1 zy1Var = z6 ? this.f149728f : yb1Var3.f161364i;
        List listM143224h = z6 ? yf0.m143224h() : yb1Var3.f161365j;
        yb1 yb1Var4 = this.f149747y;
        this.f149747y = new yb1(cy1Var2, c21498b, j3, j4, i3, t20Var, false, sy1Var, zy1Var, listM143224h, c21498b, yb1Var4.f161367l, yb1Var4.f161368m, yb1Var4.f161369n, j4, 0L, j4, false);
        if (z4) {
            this.f149743u.m136813e();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m133733a(boolean[] zArr) throws t20 {
        yr0 yr0VarM134616f = this.f149742t.m134616f();
        zy1 zy1VarM143329f = yr0VarM134616f.m143329f();
        for (int i3 = 0; i3 < this.f149724b.length; i3++) {
            if (!zy1VarM143329f.m143647a(i3) && this.f149725c.remove(this.f149724b[i3])) {
                this.f149724b[i3].mo139145b();
            }
        }
        for (int i4 = 0; i4 < this.f149724b.length; i4++) {
            if (zy1VarM143329f.m143647a(i4)) {
                boolean z2 = zArr[i4];
                ni1 ni1Var = this.f149724b[i4];
                if (!m133743b(ni1Var)) {
                    yr0 yr0VarM134616f2 = this.f149742t.m134616f();
                    boolean z3 = yr0VarM134616f2 == this.f149742t.m134615e();
                    zy1 zy1VarM143329f2 = yr0VarM134616f2.m143329f();
                    pi1 pi1Var = zy1VarM143329f2.f162080b[i4];
                    o30 o30Var = zy1VarM143329f2.f162081c[i4];
                    int iMo140746b = o30Var != null ? o30Var.mo140746b() : 0;
                    k80[] k80VarArr = new k80[iMo140746b];
                    for (int i5 = 0; i5 < iMo140746b; i5++) {
                        k80VarArr[i5] = o30Var.mo140744a(i5);
                    }
                    boolean z4 = m133759o() && this.f149747y.f161360e == 3;
                    boolean z5 = !z2 && z4;
                    this.f149717K++;
                    this.f149725c.add(ni1Var);
                    ni1Var.mo139143a(pi1Var, k80VarArr, yr0VarM134616f2.f161539c[i4], this.f149719M, z5, z3, yr0VarM134616f2.m143326d(), yr0VarM134616f2.m143324c());
                    ni1Var.mo135930a(11, new z20(this));
                    this.f149738p.m138333b(ni1Var);
                    if (z4) {
                        ni1Var.start();
                    }
                }
            }
        }
        yr0VarM134616f.f161543g = true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m133734a(cy1 cy1Var, ds0.C21498b c21498b) {
        if (c21498b.m143605a() || cy1Var.m135140c()) {
            return false;
        }
        cy1Var.mo135135a(cy1Var.mo135134a(c21498b.f161997a, this.f149735m).f151188d, this.f149734l, 0L);
        if (!this.f149734l.m135163a()) {
            return false;
        }
        cy1.C21441d c21441d = this.f149734l;
        return c21441d.f151209j && c21441d.f151206g != C16907C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:191:0x0339  */
    /* JADX WARN: Code duplicated, block: B:258:0x043d  */
    /* JADX WARN: Code duplicated, block: B:264:0x0450  */
    /* JADX WARN: Code duplicated, block: B:266:0x0456  */
    /* JADX WARN: Code duplicated, block: B:268:0x045a  */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:270:0x0468  */
    /* JADX WARN: Code duplicated, block: B:277:0x047c  */
    /* JADX WARN: Code duplicated, block: B:279:0x0480  */
    /* JADX WARN: Code duplicated, block: B:282:0x0486  */
    /* JADX WARN: Code duplicated, block: B:284:0x0498  */
    /* JADX WARN: Code duplicated, block: B:285:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:288:0x04af  */
    /* JADX WARN: Code duplicated, block: B:295:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:298:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:301:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:303:0x04d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:308:0x0507  */
    /* JADX WARN: Code duplicated, block: B:310:0x0514  */
    /* JADX WARN: Code duplicated, block: B:312:0x051c  */
    /* JADX WARN: Code duplicated, block: B:314:0x0522  */
    /* JADX WARN: Code duplicated, block: B:316:0x0528  */
    /* JADX WARN: Code duplicated, block: B:318:0x052c  */
    /* JADX WARN: Code duplicated, block: B:320:0x053a  */
    /* JADX WARN: Code duplicated, block: B:327:0x054d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:328:0x054f  */
    /* JADX WARN: Code duplicated, block: B:330:0x055c  */
    /* JADX WARN: Code duplicated, block: B:332:0x0564  */
    /* JADX WARN: Code duplicated, block: B:334:0x056e  */
    /* JADX WARN: Code duplicated, block: B:336:0x0572  */
    /* JADX WARN: Code duplicated, block: B:343:0x058d  */
    /* JADX WARN: Code duplicated, block: B:346:0x0593  */
    /* JADX WARN: Code duplicated, block: B:374:0x0604  */
    /* JADX WARN: Code duplicated, block: B:380:0x0614  */
    /* JADX WARN: Code duplicated, block: B:387:0x0621  */
    /* JADX WARN: Code duplicated, block: B:390:0x0628  */
    /* JADX WARN: Code duplicated, block: B:451:0x05b3 A[EDGE_INSN: B:451:0x05b3->B:352:0x05b3 BREAK  A[LOOP:8: B:344:0x058e->B:351:0x05b0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x051f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x0575 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:308:0x0507, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:332:0x0564, please report this as an issue */
    /* JADX INFO: renamed from: b */
    private void m133735b() throws IOException, t20 {
        boolean z2;
        boolean z3;
        long j3;
        boolean z4;
        boolean z5;
        yb1 yb1Var;
        yr0 yr0VarM134615e;
        int i3;
        yr0 yr0VarM134615e2;
        long jM137101a;
        yr0 yr0VarM134614d;
        boolean z6;
        boolean z7;
        int i4;
        yr0 yr0VarM134615e3;
        boolean z8;
        boolean z9;
        yb1 yb1Var2;
        int i5;
        int i6;
        ni1[] ni1VarArr;
        yb1 yb1Var3;
        yr0 yr0VarM134614d2;
        yr0 yr0VarM134615e4;
        yr0 yr0VarM143321b;
        boolean z10;
        ni1[] ni1VarArr2;
        boolean z11;
        as0 as0VarM134601a;
        long jMo142256a = this.f149740r.mo142256a();
        this.f149731i.mo135747c();
        if (!this.f149747y.f161356a.m135140c() && this.f149743u.m136811c()) {
            this.f149742t.m134606a(this.f149719M);
            if (this.f149742t.m134617h() && (as0VarM134601a = this.f149742t.m134601a(this.f149719M, this.f149747y)) != null) {
                yr0 yr0VarM134605a = this.f149742t.m134605a(this.f149726d, this.f149727e, this.f149729g.mo137612c(), this.f149743u, as0VarM134601a, this.f149728f);
                yr0VarM134605a.f161537a.mo140806a(this, as0VarM134601a.f150057b);
                if (this.f149742t.m134615e() == yr0VarM134605a) {
                    m133737b(as0VarM134601a.f150057b);
                }
                m133728a(false);
            }
            if (this.f149711E) {
                yr0 yr0VarM134614d3 = this.f149742t.m134614d();
                if (yr0VarM134614d3 == null) {
                    z11 = false;
                } else if ((!yr0VarM134614d3.f161540d ? 0L : yr0VarM134614d3.f161537a.getNextLoadPositionUs()) == Long.MIN_VALUE) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                this.f149711E = z11;
                m133761r();
            } else {
                m133753f();
            }
            yr0 yr0VarM134616f = this.f149742t.m134616f();
            if (yr0VarM134616f != null) {
                if (yr0VarM134616f.m143321b() != null && !this.f149709C) {
                    yr0 yr0VarM134616f2 = this.f149742t.m134616f();
                    if (yr0VarM134616f2.f161540d) {
                        int i7 = 0;
                        while (true) {
                            ni1[] ni1VarArr3 = this.f149724b;
                            if (i7 >= ni1VarArr3.length) {
                                if (!yr0VarM134616f.m143321b().f161540d && this.f149719M < yr0VarM134616f.m143321b().m143326d()) {
                                    break;
                                }
                                zy1 zy1VarM143329f = yr0VarM134616f.m143329f();
                                yr0 yr0VarM134612b = this.f149742t.m134612b();
                                zy1 zy1VarM143329f2 = yr0VarM134612b.m143329f();
                                cy1 cy1Var = this.f149747y.f161356a;
                                m133721a(cy1Var, yr0VarM134612b.f161542f.f150056a, cy1Var, yr0VarM134616f.f161542f.f150056a, C16907C.TIME_UNSET);
                                if (yr0VarM134612b.f161540d && yr0VarM134612b.f161537a.readDiscontinuity() != C16907C.TIME_UNSET) {
                                    long jM143326d = yr0VarM134612b.m143326d();
                                    for (ni1 ni1Var : this.f149724b) {
                                        if (ni1Var.mo139148g() != null) {
                                            ni1Var.mo139149h();
                                            if (ni1Var instanceof rx1) {
                                                ((rx1) ni1Var).m140580c(jM143326d);
                                            }
                                        }
                                    }
                                    break;
                                }
                                for (int i8 = 0; i8 < this.f149724b.length; i8++) {
                                    boolean zM143647a = zy1VarM143329f.m143647a(i8);
                                    boolean zM143647a2 = zy1VarM143329f2.m143647a(i8);
                                    if (zM143647a && !this.f149724b[i8].mo139152k()) {
                                        boolean z12 = ((AbstractC22319qi) this.f149726d[i8]).mo139154m() == -2;
                                        pi1 pi1Var = zy1VarM143329f.f162080b[i8];
                                        pi1 pi1Var2 = zy1VarM143329f2.f162080b[i8];
                                        if (!zM143647a2 || !pi1Var2.equals(pi1Var) || z12) {
                                            ni1 ni1Var2 = this.f149724b[i8];
                                            long jM143326d2 = yr0VarM134612b.m143326d();
                                            ni1Var2.mo139149h();
                                            if (ni1Var2 instanceof rx1) {
                                                ((rx1) ni1Var2).m140580c(jM143326d2);
                                            }
                                        }
                                    }
                                }
                                break;
                            }
                            ni1 ni1Var3 = ni1VarArr3[i7];
                            wm1 wm1Var = yr0VarM134616f2.f161539c[i7];
                            if (ni1Var3.mo139148g() != wm1Var) {
                                break;
                            }
                            if (wm1Var != null && !ni1Var3.mo139147e()) {
                                yr0 yr0VarM143321b2 = yr0VarM134616f2.m143321b();
                                if (!yr0VarM134616f2.f161542f.f150061f || !yr0VarM143321b2.f161540d || (!(ni1Var3 instanceof rx1) && !(ni1Var3 instanceof C17607a) && ni1Var3.mo139151j() < yr0VarM143321b2.m143326d())) {
                                    break;
                                }
                            }
                            i7++;
                        }
                    }
                } else if (yr0VarM134616f.f161542f.f150064i || this.f149709C) {
                    int i9 = 0;
                    while (true) {
                        ni1[] ni1VarArr4 = this.f149724b;
                        if (i9 >= ni1VarArr4.length) {
                            break;
                        }
                        ni1 ni1Var4 = ni1VarArr4[i9];
                        wm1 wm1Var2 = yr0VarM134616f.f161539c[i9];
                        if (wm1Var2 != null && ni1Var4.mo139148g() == wm1Var2 && ni1Var4.mo139147e()) {
                            long j4 = yr0VarM134616f.f161542f.f150060e;
                            long jM143324c = (j4 == C16907C.TIME_UNSET || j4 == Long.MIN_VALUE) ? -9223372036854775807L : yr0VarM134616f.m143324c() + yr0VarM134616f.f161542f.f150060e;
                            ni1Var4.mo139149h();
                            if (ni1Var4 instanceof rx1) {
                                ((rx1) ni1Var4).m140580c(jM143324c);
                            }
                        }
                        i9++;
                    }
                }
            }
            yr0 yr0VarM134616f3 = this.f149742t.m134616f();
            if (yr0VarM134616f3 != null && this.f149742t.m134615e() != yr0VarM134616f3 && !yr0VarM134616f3.f161543g) {
                yr0 yr0VarM134616f4 = this.f149742t.m134616f();
                zy1 zy1VarM143329f3 = yr0VarM134616f4.m143329f();
                boolean z13 = false;
                int i10 = 0;
                while (true) {
                    ni1VarArr2 = this.f149724b;
                    if (i10 >= ni1VarArr2.length) {
                        break;
                    }
                    ni1 ni1Var5 = ni1VarArr2[i10];
                    if (m133743b(ni1Var5)) {
                        boolean z14 = ni1Var5.mo139148g() != yr0VarM134616f4.f161539c[i10];
                        if (!zy1VarM143329f3.m143647a(i10) || z14) {
                            if (!ni1Var5.mo139152k()) {
                                o30 o30Var = zy1VarM143329f3.f162081c[i10];
                                int iMo140746b = o30Var != null ? o30Var.mo140746b() : 0;
                                k80[] k80VarArr = new k80[iMo140746b];
                                for (int i11 = 0; i11 < iMo140746b; i11++) {
                                    k80VarArr[i11] = o30Var.mo140744a(i11);
                                }
                                ni1Var5.mo139144a(k80VarArr, yr0VarM134616f4.f161539c[i10], yr0VarM134616f4.m143326d(), yr0VarM134616f4.m143324c());
                            } else if (ni1Var5.mo116255a()) {
                                m133724a(ni1Var5);
                            } else {
                                z13 = true;
                            }
                        }
                    }
                    i10++;
                }
                if (!z13) {
                    m133733a(new boolean[ni1VarArr2.length]);
                }
            }
            boolean z15 = false;
            while (m133759o() && !this.f149709C && (yr0VarM134615e4 = this.f149742t.m134615e()) != null && (yr0VarM143321b = yr0VarM134615e4.m143321b()) != null && this.f149719M >= yr0VarM143321b.m143326d() && yr0VarM143321b.f161543g) {
                if (z15) {
                    C21242d c21242d = this.f149748z;
                    yb1 yb1Var4 = this.f149747y;
                    boolean z16 = c21242d.f149753a | (c21242d.f149754b != yb1Var4);
                    c21242d.f149753a = z16;
                    c21242d.f149754b = yb1Var4;
                    if (z16) {
                        this.f149741s.mo133782a(c21242d);
                        this.f149748z = new C21242d(this.f149747y);
                    }
                }
                yr0 yr0VarM134604a = this.f149742t.m134604a();
                yr0VarM134604a.getClass();
                if (this.f149747y.f161357b.f161997a.equals(yr0VarM134604a.f161542f.f150056a.f161997a)) {
                    ds0.C21498b c21498b = this.f149747y.f161357b;
                    if (c21498b.f161998b == -1) {
                        ds0.C21498b c21498b2 = yr0VarM134604a.f161542f.f150056a;
                        if (c21498b2.f161998b != -1 || c21498b.f162001e == c21498b2.f162001e) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                as0 as0Var = yr0VarM134604a.f161542f;
                ds0.C21498b c21498b3 = as0Var.f150056a;
                long j5 = as0Var.f150057b;
                this.f149747y = m133710a(c21498b3, j5, as0Var.f150058c, j5, !z10, 0);
                m133758n();
                m133762s();
                z15 = true;
            }
        }
        int i12 = this.f149747y.f161360e;
        if (i12 == 1 || i12 == 4) {
            return;
        }
        yr0 yr0VarM134615e5 = this.f149742t.m134615e();
        if (yr0VarM134615e5 == null) {
            this.f149731i.mo135742a(jMo142256a + 10);
            return;
        }
        ny1.m139267a("doSomeWork");
        m133762s();
        if (yr0VarM134615e5.f161540d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            yr0VarM134615e5.f161537a.discardBuffer(this.f149747y.f161373r - this.f149736n, this.f149737o);
            int i13 = 0;
            boolean z17 = true;
            z2 = true;
            while (true) {
                ni1[] ni1VarArr5 = this.f149724b;
                if (i13 >= ni1VarArr5.length) {
                    break;
                }
                ni1 ni1Var6 = ni1VarArr5[i13];
                if (m133743b(ni1Var6)) {
                    ni1Var6.mo116252a(this.f149719M, jElapsedRealtime);
                    z17 = z17 && ni1Var6.mo116255a();
                    boolean z18 = yr0VarM134615e5.f161539c[i13] != ni1Var6.mo139148g();
                    boolean z19 = z18 || (!z18 && ni1Var6.mo139147e()) || ni1Var6.mo116256d() || ni1Var6.mo116255a();
                    z2 = z2 && z19;
                    if (!z19) {
                        ni1Var6.mo139150i();
                    }
                }
                i13++;
            }
            z3 = z17;
        } else {
            yr0VarM134615e5.f161537a.maybeThrowPrepareError();
            z2 = true;
            z3 = true;
        }
        long j6 = yr0VarM134615e5.f161542f.f150060e;
        if (z3 && yr0VarM134615e5.f161540d) {
            j3 = C16907C.TIME_UNSET;
            z4 = j6 == C16907C.TIME_UNSET || j6 <= this.f149747y.f161373r;
            if (z4 || !this.f149709C) {
                z5 = false;
            } else {
                z5 = false;
                this.f149709C = false;
                m133729a(false, this.f149747y.f161368m, false, 5);
            }
            if (z4 || !yr0VarM134615e5.f161542f.f150064i) {
                yb1Var = this.f149747y;
                if (yb1Var.f161360e != 2) {
                    if (this.f149747y.f161360e == 3) {
                        if (this.f149717K == 0) {
                            yr0VarM134615e2 = this.f149742t.m134615e();
                            long j7 = yr0VarM134615e2.f161542f.f150060e;
                            if (yr0VarM134615e2.f161540d || (j7 != j3 && this.f149747y.f161373r >= j7 && m133759o())) {
                                this.f149710D = m133759o();
                                m133736b(2);
                                if (this.f149710D) {
                                    for (yr0VarM134615e = this.f149742t.m134615e(); yr0VarM134615e != null; yr0VarM134615e = yr0VarM134615e.m143321b()) {
                                        for (o30 o30Var2 : yr0VarM134615e.m143329f().f162081c) {
                                            if (o30Var2 != null) {
                                                o30Var2.mo139348g();
                                            }
                                        }
                                    }
                                    ((C21755hx) this.f149744v).m137104c();
                                }
                                m133760q();
                            }
                        } else if (!z2) {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        }
                    }
                } else if (this.f149717K == 0) {
                    yr0VarM134615e3 = this.f149742t.m134615e();
                    long j8 = yr0VarM134615e3.f161542f.f150060e;
                    if (!yr0VarM134615e3.f161540d && (j8 == j3 || this.f149747y.f161373r < j8 || !m133759o())) {
                        m133736b(3);
                        this.f149722P = null;
                        if (m133759o()) {
                            this.f149710D = z5;
                            this.f149738p.m138329a();
                            for (ni1 ni1Var7 : this.f149724b) {
                                if (m133743b(ni1Var7)) {
                                    ni1Var7.start();
                                }
                            }
                        }
                    } else if (this.f149747y.f161360e == 3) {
                        if (this.f149717K == 0) {
                            yr0VarM134615e2 = this.f149742t.m134615e();
                            long j9 = yr0VarM134615e2.f161542f.f150060e;
                            if (yr0VarM134615e2.f161540d) {
                                this.f149710D = m133759o();
                                m133736b(2);
                                if (this.f149710D) {
                                    while (yr0VarM134615e != null) {
                                        while (i3 < r4) {
                                            if (o30Var2 != null) {
                                                o30Var2.mo139348g();
                                            }
                                        }
                                    }
                                    ((C21755hx) this.f149744v).m137104c();
                                }
                                m133760q();
                            } else {
                                this.f149710D = m133759o();
                                m133736b(2);
                                if (this.f149710D) {
                                    while (yr0VarM134615e != null) {
                                        while (i3 < r4) {
                                            if (o30Var2 != null) {
                                                o30Var2.mo139348g();
                                            }
                                        }
                                    }
                                    ((C21755hx) this.f149744v).m137104c();
                                }
                                m133760q();
                            }
                        } else if (!z2) {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        }
                    }
                } else {
                    if (z2) {
                        if (yb1Var.f161362g) {
                            if (m133734a(yb1Var.f161356a, this.f149742t.m134615e().f161542f.f150056a)) {
                                jM137101a = ((C21755hx) this.f149744v).m137101a();
                            } else {
                                jM137101a = j3;
                            }
                            yr0VarM134614d = this.f149742t.m134614d();
                            if (yr0VarM134614d.f161540d || ((yr0VarM134614d.f161541e && yr0VarM134614d.f161537a.getBufferedPositionUs() != Long.MIN_VALUE) || !yr0VarM134614d.f161542f.f150064i)) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (yr0VarM134614d.f161542f.f150056a.m143605a() || yr0VarM134614d.f161540d) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (!z6 || z7 || this.f149729g.mo137610a(m133705a(this.f149747y.f161371p), this.f149738p.getPlaybackParameters().f149884b, this.f149710D, jM137101a)) {
                            }
                        }
                        m133736b(3);
                        this.f149722P = null;
                        if (m133759o()) {
                            this.f149710D = z5;
                            this.f149738p.m138329a();
                            while (i4 < r2) {
                                if (m133743b(ni1Var7)) {
                                    ni1Var7.start();
                                }
                            }
                        }
                    }
                    if (this.f149747y.f161360e == 3) {
                        if (this.f149717K == 0) {
                            yr0VarM134615e2 = this.f149742t.m134615e();
                            long j10 = yr0VarM134615e2.f161542f.f150060e;
                            if (yr0VarM134615e2.f161540d) {
                                this.f149710D = m133759o();
                                m133736b(2);
                                if (this.f149710D) {
                                    while (yr0VarM134615e != null) {
                                        while (i3 < r4) {
                                            if (o30Var2 != null) {
                                                o30Var2.mo139348g();
                                            }
                                        }
                                    }
                                    ((C21755hx) this.f149744v).m137104c();
                                }
                                m133760q();
                            } else {
                                this.f149710D = m133759o();
                                m133736b(2);
                                if (this.f149710D) {
                                    while (yr0VarM134615e != null) {
                                        while (i3 < r4) {
                                            if (o30Var2 != null) {
                                                o30Var2.mo139348g();
                                            }
                                        }
                                    }
                                    ((C21755hx) this.f149744v).m137104c();
                                }
                                m133760q();
                            }
                        } else if (!z2) {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        }
                    }
                }
            } else {
                m133736b(4);
                m133760q();
            }
            if (this.f149747y.f161360e == 2) {
                i6 = 0;
                while (true) {
                    ni1VarArr = this.f149724b;
                    if (i6 < ni1VarArr.length) {
                        break;
                    }
                    if (!m133743b(ni1VarArr[i6]) && this.f149724b[i6].mo139148g() == yr0VarM134615e5.f161539c[i6]) {
                        this.f149724b[i6].mo139150i();
                    }
                    i6++;
                }
                yb1Var3 = this.f149747y;
                if (!yb1Var3.f161362g || yb1Var3.f161372q >= 500000 || (yr0VarM134614d2 = this.f149742t.m134614d()) == null) {
                    this.f149723Q = j3;
                } else if ((!yr0VarM134614d2.f161540d ? 0L : yr0VarM134614d2.f161537a.getNextLoadPositionUs()) == Long.MIN_VALUE) {
                    this.f149723Q = j3;
                } else if (this.f149723Q == j3) {
                    this.f149723Q = this.f149740r.mo142258b();
                } else if (this.f149740r.mo142258b() - this.f149723Q >= 4000) {
                    throw new IllegalStateException("Playback stuck buffering and not loading");
                }
            } else {
                this.f149723Q = j3;
            }
            if (m133759o() || this.f149747y.f161360e != 3) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!this.f149716J && this.f149715I && z8) {
                z9 = true;
            } else {
                z9 = false;
            }
            yb1Var2 = this.f149747y;
            if (yb1Var2.f161370o != z9) {
                this.f149747y = new yb1(yb1Var2.f161356a, yb1Var2.f161357b, yb1Var2.f161358c, yb1Var2.f161359d, yb1Var2.f161360e, yb1Var2.f161361f, yb1Var2.f161362g, yb1Var2.f161363h, yb1Var2.f161364i, yb1Var2.f161365j, yb1Var2.f161366k, yb1Var2.f161367l, yb1Var2.f161368m, yb1Var2.f161369n, yb1Var2.f161371p, yb1Var2.f161372q, yb1Var2.f161373r, z9);
            }
            this.f149715I = z5;
            if (!z9 || (i5 = this.f149747y.f161360e) == 4) {
            }
            if (z8 || i5 == 2) {
                this.f149731i.mo135742a(jMo142256a + 10);
            } else if (i5 == 3 && this.f149717K != 0) {
                this.f149731i.mo135742a(jMo142256a + 1000);
            }
            ny1.m139266a();
            return;
        }
        j3 = C16907C.TIME_UNSET;
        if (z4) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (z4) {
            yb1Var = this.f149747y;
            if (yb1Var.f161360e != 2) {
                if (this.f149747y.f161360e == 3) {
                    if (this.f149717K == 0) {
                        yr0VarM134615e2 = this.f149742t.m134615e();
                        long j11 = yr0VarM134615e2.f161542f.f150060e;
                        if (yr0VarM134615e2.f161540d) {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        } else {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        }
                    } else if (!z2) {
                        this.f149710D = m133759o();
                        m133736b(2);
                        if (this.f149710D) {
                            while (yr0VarM134615e != null) {
                                while (i3 < r4) {
                                    if (o30Var2 != null) {
                                        o30Var2.mo139348g();
                                    }
                                }
                            }
                            ((C21755hx) this.f149744v).m137104c();
                        }
                        m133760q();
                    }
                }
            } else if (this.f149717K == 0) {
                yr0VarM134615e3 = this.f149742t.m134615e();
                long j12 = yr0VarM134615e3.f161542f.f150060e;
                if (!yr0VarM134615e3.f161540d) {
                }
                if (this.f149747y.f161360e == 3) {
                    if (this.f149717K == 0) {
                        yr0VarM134615e2 = this.f149742t.m134615e();
                        long j13 = yr0VarM134615e2.f161542f.f150060e;
                        if (yr0VarM134615e2.f161540d) {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        } else {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        }
                    } else if (!z2) {
                        this.f149710D = m133759o();
                        m133736b(2);
                        if (this.f149710D) {
                            while (yr0VarM134615e != null) {
                                while (i3 < r4) {
                                    if (o30Var2 != null) {
                                        o30Var2.mo139348g();
                                    }
                                }
                            }
                            ((C21755hx) this.f149744v).m137104c();
                        }
                        m133760q();
                    }
                }
            } else {
                if (z2) {
                    if (yb1Var.f161362g) {
                        if (m133734a(yb1Var.f161356a, this.f149742t.m134615e().f161542f.f150056a)) {
                            jM137101a = ((C21755hx) this.f149744v).m137101a();
                        } else {
                            jM137101a = j3;
                        }
                        yr0VarM134614d = this.f149742t.m134614d();
                        if (yr0VarM134614d.f161540d) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (yr0VarM134614d.f161542f.f150056a.m143605a()) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        if (!z6) {
                        }
                    }
                    m133736b(3);
                    this.f149722P = null;
                    if (m133759o()) {
                        this.f149710D = z5;
                        this.f149738p.m138329a();
                        while (i4 < r2) {
                            if (m133743b(ni1Var7)) {
                                ni1Var7.start();
                            }
                        }
                    }
                }
                if (this.f149747y.f161360e == 3) {
                    if (this.f149717K == 0) {
                        yr0VarM134615e2 = this.f149742t.m134615e();
                        long j14 = yr0VarM134615e2.f161542f.f150060e;
                        if (yr0VarM134615e2.f161540d) {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        } else {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        }
                    } else if (!z2) {
                        this.f149710D = m133759o();
                        m133736b(2);
                        if (this.f149710D) {
                            while (yr0VarM134615e != null) {
                                while (i3 < r4) {
                                    if (o30Var2 != null) {
                                        o30Var2.mo139348g();
                                    }
                                }
                            }
                            ((C21755hx) this.f149744v).m137104c();
                        }
                        m133760q();
                    }
                }
            }
        } else {
            yb1Var = this.f149747y;
            if (yb1Var.f161360e != 2) {
                if (this.f149747y.f161360e == 3) {
                    if (this.f149717K == 0) {
                        yr0VarM134615e2 = this.f149742t.m134615e();
                        long j15 = yr0VarM134615e2.f161542f.f150060e;
                        if (yr0VarM134615e2.f161540d) {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        } else {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        }
                    } else if (!z2) {
                        this.f149710D = m133759o();
                        m133736b(2);
                        if (this.f149710D) {
                            while (yr0VarM134615e != null) {
                                while (i3 < r4) {
                                    if (o30Var2 != null) {
                                        o30Var2.mo139348g();
                                    }
                                }
                            }
                            ((C21755hx) this.f149744v).m137104c();
                        }
                        m133760q();
                    }
                }
            } else if (this.f149717K == 0) {
                yr0VarM134615e3 = this.f149742t.m134615e();
                long j16 = yr0VarM134615e3.f161542f.f150060e;
                if (!yr0VarM134615e3.f161540d) {
                }
                if (this.f149747y.f161360e == 3) {
                    if (this.f149717K == 0) {
                        yr0VarM134615e2 = this.f149742t.m134615e();
                        long j17 = yr0VarM134615e2.f161542f.f150060e;
                        if (yr0VarM134615e2.f161540d) {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        } else {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        }
                    } else if (!z2) {
                        this.f149710D = m133759o();
                        m133736b(2);
                        if (this.f149710D) {
                            while (yr0VarM134615e != null) {
                                while (i3 < r4) {
                                    if (o30Var2 != null) {
                                        o30Var2.mo139348g();
                                    }
                                }
                            }
                            ((C21755hx) this.f149744v).m137104c();
                        }
                        m133760q();
                    }
                }
            } else {
                if (z2) {
                    if (yb1Var.f161362g) {
                        if (m133734a(yb1Var.f161356a, this.f149742t.m134615e().f161542f.f150056a)) {
                            jM137101a = ((C21755hx) this.f149744v).m137101a();
                        } else {
                            jM137101a = j3;
                        }
                        yr0VarM134614d = this.f149742t.m134614d();
                        if (yr0VarM134614d.f161540d) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (yr0VarM134614d.f161542f.f150056a.m143605a()) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        if (!z6) {
                        }
                    }
                    m133736b(3);
                    this.f149722P = null;
                    if (m133759o()) {
                        this.f149710D = z5;
                        this.f149738p.m138329a();
                        while (i4 < r2) {
                            if (m133743b(ni1Var7)) {
                                ni1Var7.start();
                            }
                        }
                    }
                }
                if (this.f149747y.f161360e == 3) {
                    if (this.f149717K == 0) {
                        yr0VarM134615e2 = this.f149742t.m134615e();
                        long j18 = yr0VarM134615e2.f161542f.f150060e;
                        if (yr0VarM134615e2.f161540d) {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        } else {
                            this.f149710D = m133759o();
                            m133736b(2);
                            if (this.f149710D) {
                                while (yr0VarM134615e != null) {
                                    while (i3 < r4) {
                                        if (o30Var2 != null) {
                                            o30Var2.mo139348g();
                                        }
                                    }
                                }
                                ((C21755hx) this.f149744v).m137104c();
                            }
                            m133760q();
                        }
                    } else if (!z2) {
                        this.f149710D = m133759o();
                        m133736b(2);
                        if (this.f149710D) {
                            while (yr0VarM134615e != null) {
                                while (i3 < r4) {
                                    if (o30Var2 != null) {
                                        o30Var2.mo139348g();
                                    }
                                }
                            }
                            ((C21755hx) this.f149744v).m137104c();
                        }
                        m133760q();
                    }
                }
            }
        }
        if (this.f149747y.f161360e == 2) {
            i6 = 0;
            while (true) {
                ni1VarArr = this.f149724b;
                if (i6 < ni1VarArr.length) {
                    break;
                    break;
                } else {
                    if (!m133743b(ni1VarArr[i6])) {
                    }
                    i6++;
                }
            }
            yb1Var3 = this.f149747y;
            if (yb1Var3.f161362g) {
                this.f149723Q = j3;
            } else {
                this.f149723Q = j3;
            }
        } else {
            this.f149723Q = j3;
        }
        if (m133759o()) {
            z8 = false;
        } else {
            z8 = false;
        }
        if (!this.f149716J) {
            z9 = false;
        } else {
            z9 = false;
        }
        yb1Var2 = this.f149747y;
        if (yb1Var2.f161370o != z9) {
            this.f149747y = new yb1(yb1Var2.f161356a, yb1Var2.f161357b, yb1Var2.f161358c, yb1Var2.f161359d, yb1Var2.f161360e, yb1Var2.f161361f, yb1Var2.f161362g, yb1Var2.f161363h, yb1Var2.f161364i, yb1Var2.f161365j, yb1Var2.f161366k, yb1Var2.f161367l, yb1Var2.f161368m, yb1Var2.f161369n, yb1Var2.f161371p, yb1Var2.f161372q, yb1Var2.f161373r, z9);
        }
        this.f149715I = z5;
        if (z9) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m133736b(int i3) {
        yb1 yb1Var = this.f149747y;
        if (yb1Var.f161360e != i3) {
            if (i3 != 2) {
                this.f149723Q = C16907C.TIME_UNSET;
            }
            this.f149747y = yb1Var.m143141a(i3);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m133737b(long j3) throws t20 {
        yr0 yr0VarM134615e = this.f149742t.m134615e();
        long jM143327d = yr0VarM134615e == null ? j3 + 1000000000000L : yr0VarM134615e.m143327d(j3);
        this.f149719M = jM143327d;
        this.f149738p.m138330a(jM143327d);
        for (ni1 ni1Var : this.f149724b) {
            if (m133743b(ni1Var)) {
                ni1Var.mo139142a(this.f149719M);
            }
        }
        for (yr0 yr0VarM134615e2 = this.f149742t.m134615e(); yr0VarM134615e2 != null; yr0VarM134615e2 = yr0VarM134615e2.m143321b()) {
            for (o30 o30Var : yr0VarM134615e2.m143329f().f162081c) {
                if (o30Var != null) {
                    o30Var.mo139347f();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m133739b(ac1 ac1Var) throws t20 {
        this.f149738p.mo138325a(ac1Var);
        ac1 playbackParameters = this.f149738p.getPlaybackParameters();
        m133719a(playbackParameters, playbackParameters.f149884b, true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m133740b(mc1 mc1Var) {
        try {
            m133723a(mc1Var);
        } catch (t20 e3) {
            oo0.m139502a("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e3);
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m133741b(xr0 xr0Var) {
        if (this.f149742t.m134610a(xr0Var)) {
            this.f149742t.m134606a(this.f149719M);
            m133753f();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m133742b(boolean z2) throws t20 {
        ds0.C21498b c21498b = this.f149742t.m134615e().f161542f.f150056a;
        long jM133707a = m133707a(c21498b, this.f149747y.f161373r, true, false);
        if (jM133707a != this.f149747y.f161373r) {
            yb1 yb1Var = this.f149747y;
            this.f149747y = m133710a(c21498b, jM133707a, yb1Var.f161358c, yb1Var.f161359d, z2, 5);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m133743b(ni1 ni1Var) {
        return ni1Var.getState() != 0;
    }

    /* JADX INFO: renamed from: c */
    private long m133744c() {
        yr0 yr0VarM134616f = this.f149742t.m134616f();
        if (yr0VarM134616f == null) {
            return 0L;
        }
        long jM143324c = yr0VarM134616f.m143324c();
        if (!yr0VarM134616f.f161540d) {
            return jM143324c;
        }
        int i3 = 0;
        while (true) {
            ni1[] ni1VarArr = this.f149724b;
            if (i3 >= ni1VarArr.length) {
                return jM143324c;
            }
            if (m133743b(ni1VarArr[i3]) && this.f149724b[i3].mo139148g() == yr0VarM134616f.f161539c[i3]) {
                long jMo139151j = this.f149724b[i3].mo139151j();
                if (jMo139151j == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM143324c = Math.max(jMo139151j, jM143324c);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m133746c(xr0 xr0Var) throws t20 {
        if (this.f149742t.m134610a(xr0Var)) {
            yr0 yr0VarM134614d = this.f149742t.m134614d();
            yr0VarM134614d.m143317a(this.f149738p.getPlaybackParameters().f149884b, this.f149747y.f161356a);
            this.f149729g.mo137607a(this.f149724b, yr0VarM134614d.m143329f().f162081c);
            if (yr0VarM134614d == this.f149742t.m134615e()) {
                m133737b(yr0VarM134614d.f161542f.f150057b);
                m133733a(new boolean[this.f149724b.length]);
                yb1 yb1Var = this.f149747y;
                ds0.C21498b c21498b = yb1Var.f161357b;
                long j3 = yr0VarM134614d.f161542f.f150057b;
                this.f149747y = m133710a(c21498b, j3, yb1Var.f161358c, j3, false, 5);
            }
            m133753f();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m133747c(boolean z2) {
        if (z2 == this.f149716J) {
            return;
        }
        this.f149716J = z2;
        if (z2 || !this.f149747y.f161370o) {
            return;
        }
        this.f149731i.mo135741a(2);
    }

    /* JADX INFO: renamed from: d */
    private void m133749d(final mc1 mc1Var) {
        Looper looperM138832a = mc1Var.m138832a();
        if (looperM138832a.getThread().isAlive()) {
            this.f149740r.mo142257a(looperM138832a, null).mo135744a(new Runnable() { // from class: com.yandex.mobile.ads.impl.yg2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f161427b.m133740b(mc1Var);
                }
            });
        } else {
            oo0.m139506d("TAG", "Trying to send message on a dead thread.");
            mc1Var.m138836a(false);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m133750d(boolean z2) throws t20 {
        this.f149708B = z2;
        m133758n();
        if (!this.f149709C || this.f149742t.m134616f() == this.f149742t.m134615e()) {
            return;
        }
        m133742b(true);
        m133728a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ Boolean m133751e() {
        return Boolean.valueOf(this.f149707A);
    }

    /* JADX INFO: renamed from: e */
    private void m133752e(boolean z2) throws t20 {
        this.f149713G = z2;
        if (!this.f149742t.m134609a(this.f149747y.f161356a, z2)) {
            m133742b(true);
        }
        m133728a(false);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    /* JADX INFO: renamed from: f */
    private void m133753f() {
        boolean zMo137609a;
        yr0 yr0VarM134614d = this.f149742t.m134614d();
        if (yr0VarM134614d == null) {
            zMo137609a = false;
        } else {
            if ((!yr0VarM134614d.f161540d ? 0L : yr0VarM134614d.f161537a.getNextLoadPositionUs()) == Long.MIN_VALUE) {
                zMo137609a = false;
            } else {
                yr0 yr0VarM134614d2 = this.f149742t.m134614d();
                long jM133705a = m133705a(yr0VarM134614d2.f161540d ? yr0VarM134614d2.f161537a.getNextLoadPositionUs() : 0L);
                if (yr0VarM134614d2 != this.f149742t.m134615e()) {
                    long j3 = yr0VarM134614d2.f161542f.f150057b;
                }
                zMo137609a = this.f149729g.mo137609a(jM133705a, this.f149738p.getPlaybackParameters().f149884b);
            }
        }
        this.f149711E = zMo137609a;
        if (zMo137609a) {
            this.f149742t.m134614d().m143318a(this.f149719M);
        }
        m133761r();
    }

    /* JADX INFO: renamed from: g */
    private void m133754g() throws t20 {
        m133722a(this.f149743u.m136802a(), true);
    }

    /* JADX INFO: renamed from: j */
    private void m133755j() {
        this.f149748z.m133781a(1);
        m133732a(false, false, false, true);
        this.f149729g.mo137615f();
        m133736b(this.f149747y.f161356a.m135140c() ? 4 : 2);
        this.f149743u.m136808a(this.f149730h.mo141238a());
        this.f149731i.mo135741a(2);
    }

    /* JADX INFO: renamed from: l */
    private void m133756l() {
        m133732a(true, false, true, false);
        this.f149729g.mo137611b();
        m133736b(1);
        this.f149732j.quit();
        synchronized (this) {
            this.f149707A = true;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m133757m() throws t20 {
        float f3 = this.f149738p.getPlaybackParameters().f149884b;
        yr0 yr0VarM134616f = this.f149742t.m134616f();
        boolean z2 = true;
        for (yr0 yr0VarM134615e = this.f149742t.m134615e(); yr0VarM134615e != null && yr0VarM134615e.f161540d; yr0VarM134615e = yr0VarM134615e.m143321b()) {
            zy1 zy1VarM143322b = yr0VarM134615e.m143322b(f3, this.f149747y.f161356a);
            zy1 zy1VarM143329f = yr0VarM134615e.m143329f();
            if (zy1VarM143329f != null && zy1VarM143329f.f162081c.length == zy1VarM143322b.f162081c.length) {
                int i3 = 0;
                while (true) {
                    if (i3 >= zy1VarM143322b.f162081c.length) {
                        if (yr0VarM134615e == yr0VarM134616f) {
                            z2 = false;
                        }
                    } else if (u12.m141302a(zy1VarM143322b.f162080b[i3], zy1VarM143329f.f162080b[i3]) && u12.m141302a(zy1VarM143322b.f162081c[i3], zy1VarM143329f.f162081c[i3])) {
                        i3++;
                    }
                }
            }
            if (z2) {
                yr0 yr0VarM134615e2 = this.f149742t.m134615e();
                boolean zM134611a = this.f149742t.m134611a(yr0VarM134615e2);
                boolean[] zArr = new boolean[this.f149724b.length];
                long jM143316a = yr0VarM134615e2.m143316a(zy1VarM143322b, this.f149747y.f161373r, zM134611a, zArr);
                yb1 yb1Var = this.f149747y;
                boolean z3 = (yb1Var.f161360e == 4 || jM143316a == yb1Var.f161373r) ? false : true;
                yb1 yb1Var2 = this.f149747y;
                this.f149747y = m133710a(yb1Var2.f161357b, jM143316a, yb1Var2.f161358c, yb1Var2.f161359d, z3, 5);
                if (z3) {
                    m133737b(jM143316a);
                }
                boolean[] zArr2 = new boolean[this.f149724b.length];
                int i4 = 0;
                while (true) {
                    ni1[] ni1VarArr = this.f149724b;
                    if (i4 >= ni1VarArr.length) {
                        break;
                    }
                    ni1 ni1Var = ni1VarArr[i4];
                    boolean zM133743b = m133743b(ni1Var);
                    zArr2[i4] = zM133743b;
                    wm1 wm1Var = yr0VarM134615e2.f161539c[i4];
                    if (zM133743b) {
                        if (wm1Var != ni1Var.mo139148g()) {
                            m133724a(ni1Var);
                        } else if (zArr[i4]) {
                            ni1Var.mo139142a(this.f149719M);
                        }
                    }
                    i4++;
                }
                m133733a(zArr2);
            } else {
                this.f149742t.m134611a(yr0VarM134615e);
                if (yr0VarM134615e.f161540d) {
                    yr0VarM134615e.m143320a(zy1VarM143322b, Math.max(yr0VarM134615e.f161542f.f150057b, yr0VarM134615e.m143325c(this.f149719M)));
                }
            }
            m133728a(true);
            if (this.f149747y.f161360e != 4) {
                m133753f();
                m133762s();
                this.f149731i.mo135741a(2);
                return;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m133758n() {
        yr0 yr0VarM134615e = this.f149742t.m134615e();
        this.f149709C = yr0VarM134615e != null && yr0VarM134615e.f161542f.f150063h && this.f149708B;
    }

    /* JADX INFO: renamed from: o */
    private boolean m133759o() {
        yb1 yb1Var = this.f149747y;
        return yb1Var.f161367l && yb1Var.f161368m == 0;
    }

    /* JADX INFO: renamed from: q */
    private void m133760q() throws t20 {
        this.f149738p.m138332b();
        for (ni1 ni1Var : this.f149724b) {
            if (m133743b(ni1Var) && ni1Var.getState() == 2) {
                ni1Var.stop();
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private void m133761r() {
        yr0 yr0VarM134614d = this.f149742t.m134614d();
        boolean z2 = this.f149711E || (yr0VarM134614d != null && yr0VarM134614d.f161537a.isLoading());
        yb1 yb1Var = this.f149747y;
        if (z2 != yb1Var.f161362g) {
            this.f149747y = new yb1(yb1Var.f161356a, yb1Var.f161357b, yb1Var.f161358c, yb1Var.f161359d, yb1Var.f161360e, yb1Var.f161361f, z2, yb1Var.f161363h, yb1Var.f161364i, yb1Var.f161365j, yb1Var.f161366k, yb1Var.f161367l, yb1Var.f161368m, yb1Var.f161369n, yb1Var.f161371p, yb1Var.f161372q, yb1Var.f161373r, yb1Var.f161370o);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m133762s() throws t20 {
        long j3;
        yr0 yr0VarM134615e = this.f149742t.m134615e();
        if (yr0VarM134615e == null) {
            return;
        }
        long discontinuity = yr0VarM134615e.f161540d ? yr0VarM134615e.f161537a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != C16907C.TIME_UNSET) {
            m133737b(discontinuity);
            if (discontinuity != this.f149747y.f161373r) {
                yb1 yb1Var = this.f149747y;
                this.f149747y = m133710a(yb1Var.f161357b, discontinuity, yb1Var.f161358c, discontinuity, true, 5);
            }
        } else {
            long jM138328a = this.f149738p.m138328a(yr0VarM134615e != this.f149742t.m134616f());
            this.f149719M = jM138328a;
            long jM143325c = yr0VarM134615e.m143325c(jM138328a);
            long j4 = this.f149747y.f161373r;
            if (!this.f149739q.isEmpty() && !this.f149747y.f161357b.m143605a()) {
                if (this.f149721O) {
                    j4--;
                    this.f149721O = false;
                }
                yb1 yb1Var2 = this.f149747y;
                int iMo135128a = yb1Var2.f161356a.mo135128a(yb1Var2.f161357b.f161997a);
                int iMin = Math.min(this.f149720N, this.f149739q.size());
                C21241c c21241c = iMin > 0 ? this.f149739q.get(iMin - 1) : null;
                while (c21241c != null && (iMo135128a < 0 || (iMo135128a == 0 && 0 > j4))) {
                    int i3 = iMin - 1;
                    c21241c = i3 > 0 ? this.f149739q.get(iMin - 2) : null;
                    iMin = i3;
                }
                if (iMin < this.f149739q.size()) {
                    this.f149739q.get(iMin);
                }
                this.f149720N = iMin;
            }
            this.f149747y.f161373r = jM143325c;
        }
        yr0 yr0VarM134614d = this.f149742t.m134614d();
        yb1 yb1Var3 = this.f149747y;
        if (yr0VarM134614d.f161540d) {
            long bufferedPositionUs = yr0VarM134614d.f161541e ? yr0VarM134614d.f161537a.getBufferedPositionUs() : Long.MIN_VALUE;
            j3 = bufferedPositionUs == Long.MIN_VALUE ? yr0VarM134614d.f161542f.f150060e : bufferedPositionUs;
        } else {
            j3 = yr0VarM134614d.f161542f.f150057b;
        }
        yb1Var3.f161371p = j3;
        yb1 yb1Var4 = this.f149747y;
        yb1Var4.f161372q = m133705a(yb1Var4.f161371p);
        yb1 yb1Var5 = this.f149747y;
        if (yb1Var5.f161367l && yb1Var5.f161360e == 3 && m133734a(yb1Var5.f161356a, yb1Var5.f161357b)) {
            yb1 yb1Var6 = this.f149747y;
            if (yb1Var6.f161369n.f149884b == 1.0f) {
                float fM137100a = ((C21755hx) this.f149744v).m137100a(m133706a(yb1Var6.f161356a, yb1Var6.f161357b.f161997a, yb1Var6.f161373r), m133705a(this.f149747y.f161371p));
                if (this.f149738p.getPlaybackParameters().f149884b != fM137100a) {
                    this.f149738p.mo138325a(new ac1(fM137100a, this.f149747y.f161369n.f149885c));
                    m133719a(this.f149747y.f161369n, this.f149738p.getPlaybackParameters().f149884b, false, false);
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.yy1.InterfaceC22865a
    /* JADX INFO: renamed from: a */
    public final void mo133763a() {
        this.f149731i.mo135741a(10);
    }

    /* JADX INFO: renamed from: a */
    public final void m133764a(int i3, long j3, or1 or1Var, ArrayList arrayList) {
        this.f149731i.mo135739a(17, new C21239a(i3, j3, or1Var, arrayList)).mo135748a();
    }

    /* JADX INFO: renamed from: a */
    public final void m133765a(ac1 ac1Var) {
        this.f149731i.mo135739a(16, ac1Var).mo135748a();
    }

    @Override // com.yandex.mobile.ads.impl.tq1.InterfaceC22518a
    /* JADX INFO: renamed from: a */
    public final void mo133766a(tq1 tq1Var) {
        this.f149731i.mo135739a(9, (xr0) tq1Var).mo135748a();
    }

    @Override // com.yandex.mobile.ads.impl.xr0.InterfaceC22778a
    /* JADX INFO: renamed from: a */
    public final void mo133767a(xr0 xr0Var) {
        this.f149731i.mo135739a(8, xr0Var).mo135748a();
    }

    /* JADX INFO: renamed from: a */
    public final void m133768a(boolean z2, int i3) {
        this.f149731i.mo135738a(z2 ? 1 : 0, i3).mo135748a();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m133769c(mc1 mc1Var) {
        if (!this.f149707A && this.f149732j.isAlive()) {
            this.f149731i.mo135739a(14, mc1Var).mo135748a();
            return;
        }
        oo0.m139506d("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        mc1Var.m138836a(false);
    }

    /* JADX INFO: renamed from: d */
    public final Looper m133770d() {
        return this.f149733k;
    }

    /* JADX INFO: renamed from: h */
    public final void m133771h() {
        this.f149731i.mo135741a(22);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        yr0 yr0VarM134616f;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 0:
                    m133755j();
                    break;
                case 1:
                    m133729a(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m133735b();
                    break;
                case 3:
                    m133718a((C21245g) message.obj);
                    break;
                case 4:
                    m133739b((ac1) message.obj);
                    break;
                case 5:
                    this.f149746x = (mq1) message.obj;
                    break;
                case 6:
                    m133731a(false, true);
                    break;
                case 7:
                    m133756l();
                    return true;
                case 8:
                    m133746c((xr0) message.obj);
                    break;
                case 9:
                    m133741b((xr0) message.obj);
                    break;
                case 10:
                    m133757m();
                    break;
                case 11:
                    m133713a(message.arg1);
                    break;
                case 12:
                    m133752e(message.arg1 != 0);
                    break;
                case 13:
                    m133730a(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    mc1 mc1Var = (mc1) message.obj;
                    mc1Var.getClass();
                    if (mc1Var.m138832a() != this.f149733k) {
                        this.f149731i.mo135739a(15, mc1Var).mo135748a();
                    } else {
                        m133723a(mc1Var);
                        int i4 = this.f149747y.f161360e;
                        if (i4 == 3 || i4 == 2) {
                            this.f149731i.mo135741a(2);
                        }
                    }
                    break;
                case 15:
                    m133749d((mc1) message.obj);
                    break;
                case 16:
                    ac1 ac1Var = (ac1) message.obj;
                    m133719a(ac1Var, ac1Var.f149884b, true, false);
                    break;
                case 17:
                    m133715a((C21239a) message.obj);
                    break;
                case 18:
                    m133716a((C21239a) message.obj, message.arg1);
                    break;
                case 19:
                    m133717a((C21240b) message.obj);
                    break;
                case 20:
                    m133714a(message.arg1, message.arg2, (or1) message.obj);
                    break;
                case 21:
                    m133725a((or1) message.obj);
                    break;
                case 22:
                    m133754g();
                    break;
                case 23:
                    m133750d(message.arg1 != 0);
                    break;
                case 24:
                    m133747c(message.arg1 == 1);
                    break;
                case 25:
                    m133742b(true);
                    break;
                default:
                    return false;
            }
        } catch (InterfaceC17575e.a e3) {
            m133727a(e3, e3.f127445b);
        } catch (C21626ft e4) {
            m133727a(e4, e4.f152534b);
        } catch (ga1 e5) {
            int i5 = e5.f152732c;
            if (i5 == 1) {
                i3 = e5.f152731b ? 3001 : 3003;
            } else if (i5 == 4) {
                i3 = e5.f152731b ? 3002 : 3004;
            }
            m133727a(e5, i3);
        } catch (t20 e6) {
            e = e6;
            if (e.f158564d == 1 && (yr0VarM134616f = this.f149742t.m134616f()) != null) {
                e = e.m140939a(yr0VarM134616f.f161542f.f150056a);
            }
            if (e.f158570j && this.f149722P == null) {
                oo0.m139504b("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f149722P = e;
                eb0 eb0Var = this.f149731i;
                eb0Var.mo135743a(eb0Var.mo135739a(25, e));
            } else {
                t20 t20Var = this.f149722P;
                if (t20Var != null) {
                    t20Var.addSuppressed(e);
                    e = this.f149722P;
                }
                oo0.m139502a("ExoPlayerImplInternal", "Playback error", e);
                m133731a(true, false);
                this.f149747y = this.f149747y.m143145a(e);
            }
        } catch (IOException e7) {
            m133727a(e7, 2000);
        } catch (RuntimeException e8) {
            t20 t20VarM140936a = t20.m140936a(e8, ((e8 instanceof IllegalStateException) || (e8 instanceof IllegalArgumentException)) ? 1004 : 1000);
            oo0.m139502a("ExoPlayerImplInternal", "Playback error", t20VarM140936a);
            m133731a(true, false);
            this.f149747y = this.f149747y.m143145a(t20VarM140936a);
        }
        C21242d c21242d = this.f149748z;
        yb1 yb1Var = this.f149747y;
        boolean z2 = c21242d.f149753a | (c21242d.f149754b != yb1Var);
        c21242d.f149753a = z2;
        c21242d.f149754b = yb1Var;
        if (z2) {
            this.f149741s.mo133782a(c21242d);
            this.f149748z = new C21242d(this.f149747y);
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m133772i() {
        this.f149731i.mo135745b(0).mo135748a();
    }

    /* JADX INFO: renamed from: k */
    public final synchronized boolean m133773k() {
        if (!this.f149707A && this.f149732j.isAlive()) {
            this.f149731i.mo135741a(7);
            m133726a(new qw1() { // from class: com.yandex.mobile.ads.impl.zg2
                @Override // com.yandex.mobile.ads.impl.qw1
                public final Object get() {
                    return this.f161914b.m133751e();
                }
            }, this.f149745w);
            return this.f149707A;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m133774p() {
        this.f149731i.mo135745b(6).mo135748a();
    }
}
