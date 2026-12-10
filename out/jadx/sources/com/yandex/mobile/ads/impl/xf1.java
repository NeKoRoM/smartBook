package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.drm.InterfaceC17577f;
import com.monetization.ads.exo.drm.InterfaceC17579g;
import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes11.dex */
final class xf1 implements xr0, i40, rn0.InterfaceC22383a<C22756a>, rn0.InterfaceC22387e, vm1.InterfaceC22637c {

    /* JADX INFO: renamed from: N */
    private static final Map<String, String> f160882N;

    /* JADX INFO: renamed from: O */
    private static final k80 f160883O;

    /* JADX INFO: renamed from: B */
    private boolean f160885B;

    /* JADX INFO: renamed from: D */
    private boolean f160887D;

    /* JADX INFO: renamed from: E */
    private boolean f160888E;

    /* JADX INFO: renamed from: F */
    private int f160889F;

    /* JADX INFO: renamed from: G */
    private boolean f160890G;

    /* JADX INFO: renamed from: H */
    private long f160891H;

    /* JADX INFO: renamed from: J */
    private boolean f160893J;

    /* JADX INFO: renamed from: K */
    private int f160894K;

    /* JADX INFO: renamed from: L */
    private boolean f160895L;

    /* JADX INFO: renamed from: M */
    private boolean f160896M;

    /* JADX INFO: renamed from: b */
    private final Uri f160897b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC21568et f160898c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC17579g f160899d;

    /* JADX INFO: renamed from: e */
    private final nn0 f160900e;

    /* JADX INFO: renamed from: f */
    private final es0.C21567a f160901f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC17577f.a f160902g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC22757b f160903h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC22307qb f160904i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final String f160905j;

    /* JADX INFO: renamed from: k */
    private final long f160906k;

    /* JADX INFO: renamed from: m */
    private final wf1 f160908m;

    /* JADX INFO: renamed from: r */
    @Nullable
    private xr0.InterfaceC22778a f160913r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private IcyHeaders f160914s;

    /* JADX INFO: renamed from: v */
    private boolean f160917v;

    /* JADX INFO: renamed from: w */
    private boolean f160918w;

    /* JADX INFO: renamed from: x */
    private boolean f160919x;

    /* JADX INFO: renamed from: y */
    private C22760e f160920y;

    /* JADX INFO: renamed from: z */
    private lq1 f160921z;

    /* JADX INFO: renamed from: l */
    private final rn0 f160907l = new rn0("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: n */
    private final C22850yo f160909n = new C22850yo();

    /* JADX INFO: renamed from: o */
    private final Runnable f160910o = new Runnable() { // from class: com.yandex.mobile.ads.impl.tw2
        @Override // java.lang.Runnable
        public final void run() {
            this.f159015b.m142733f();
        }
    };

    /* JADX INFO: renamed from: p */
    private final Runnable f160911p = new Runnable() { // from class: com.yandex.mobile.ads.impl.uw2
        @Override // java.lang.Runnable
        public final void run() {
            this.f159633b.m142729d();
        }
    };

    /* JADX INFO: renamed from: q */
    private final Handler f160912q = u12.m141288a();

    /* JADX INFO: renamed from: u */
    private C22759d[] f160916u = new C22759d[0];

    /* JADX INFO: renamed from: t */
    private vm1[] f160915t = new vm1[0];

    /* JADX INFO: renamed from: I */
    private long f160892I = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: A */
    private long f160884A = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: C */
    private int f160886C = 1;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xf1$a */
    /* JADX INFO: loaded from: classes8.dex */
    final class C22756a implements rn0.InterfaceC22386d, je0.InterfaceC21864a {

        /* JADX INFO: renamed from: a */
        private final Uri f160922a;

        /* JADX INFO: renamed from: b */
        private final qv1 f160923b;

        /* JADX INFO: renamed from: c */
        private final wf1 f160924c;

        /* JADX INFO: renamed from: d */
        private final i40 f160925d;

        /* JADX INFO: renamed from: e */
        private final C22850yo f160926e;

        /* JADX INFO: renamed from: g */
        private volatile boolean f160928g;

        /* JADX INFO: renamed from: i */
        private long f160930i;

        /* JADX INFO: renamed from: j */
        private C21884jt f160931j;

        /* JADX INFO: renamed from: k */
        @Nullable
        private vm1 f160932k;

        /* JADX INFO: renamed from: l */
        private boolean f160933l;

        /* JADX INFO: renamed from: f */
        private final od1 f160927f = new od1();

        /* JADX INFO: renamed from: h */
        private boolean f160929h = true;

        public C22756a(Uri uri, InterfaceC21568et interfaceC21568et, wf1 wf1Var, i40 i40Var, C22850yo c22850yo) {
            this.f160922a = uri;
            this.f160923b = new qv1(interfaceC21568et);
            this.f160924c = wf1Var;
            this.f160925d = i40Var;
            this.f160926e = c22850yo;
            on0.m139497a();
            this.f160931j = m142759a(0L);
        }

        /* JADX INFO: renamed from: a */
        private C21884jt m142759a(long j3) {
            return new C21884jt.a().m137837a(this.f160922a).m137843b(j3).m137838a(xf1.this.f160905j).m137835a(6).m137839a(xf1.f160882N).m137841a();
        }

        @Override // com.yandex.mobile.ads.impl.rn0.InterfaceC22386d
        /* JADX INFO: renamed from: a */
        public final void mo140415a() throws IOException {
            InterfaceC21568et je0Var;
            int i3;
            int iM137496a = 0;
            while (iM137496a == 0 && !this.f160928g) {
                try {
                    long j3 = this.f160927f.f156251a;
                    C21884jt c21884jtM142759a = m142759a(j3);
                    this.f160931j = c21884jtM142759a;
                    long jMo135066a = this.f160923b.mo135066a(c21884jtM142759a);
                    if (jMo135066a != -1) {
                        jMo135066a += j3;
                        xf1.this.m142736g();
                    }
                    long j4 = jMo135066a;
                    xf1.this.f160914s = IcyHeaders.m116261a(this.f160923b.getResponseHeaders());
                    qv1 qv1Var = this.f160923b;
                    IcyHeaders icyHeaders = xf1.this.f160914s;
                    if (icyHeaders == null || (i3 = icyHeaders.f127518g) == -1) {
                        je0Var = qv1Var;
                    } else {
                        je0Var = new je0(qv1Var, i3, this);
                        xf1 xf1Var = xf1.this;
                        xf1Var.getClass();
                        vm1 vm1VarM142722a = xf1Var.m142722a(new C22759d(true, 0));
                        this.f160932k = vm1VarM142722a;
                        vm1VarM142722a.mo136066a(xf1.f160883O);
                    }
                    long jM137500b = j3;
                    ((C21801ik) this.f160924c).m137499a(je0Var, this.f160922a, this.f160923b.getResponseHeaders(), j3, j4, this.f160925d);
                    if (xf1.this.f160914s != null) {
                        ((C21801ik) this.f160924c).m137497a();
                    }
                    if (this.f160929h) {
                        ((C21801ik) this.f160924c).m137498a(jM137500b, this.f160930i);
                        this.f160929h = false;
                    }
                    while (true) {
                        long j5 = jM137500b;
                        while (true) {
                            if (iM137496a != 0 || this.f160928g) {
                                break;
                            }
                            try {
                                this.f160926e.m143282a();
                                iM137496a = ((C21801ik) this.f160924c).m137496a(this.f160927f);
                                jM137500b = ((C21801ik) this.f160924c).m137500b();
                                if (jM137500b > xf1.this.f160906k + j5) {
                                    this.f160926e.m143285c();
                                    xf1 xf1Var2 = xf1.this;
                                    xf1Var2.f160912q.post(xf1Var2.f160911p);
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                    }
                    if (iM137496a == 1) {
                        iM137496a = 0;
                    } else if (((C21801ik) this.f160924c).m137500b() != -1) {
                        this.f160927f.f156251a = ((C21801ik) this.f160924c).m137500b();
                    }
                    C21750ht.m137090a(this.f160923b);
                } catch (Throwable th) {
                    if (iM137496a != 1 && ((C21801ik) this.f160924c).m137500b() != -1) {
                        this.f160927f.f156251a = ((C21801ik) this.f160924c).m137500b();
                    }
                    C21750ht.m137090a(this.f160923b);
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m142767a(ca1 ca1Var) {
            long jMax = !this.f160933l ? this.f160930i : Math.max(xf1.this.m142721a(true), this.f160930i);
            int iM134753a = ca1Var.m134753a();
            vm1 vm1Var = this.f160932k;
            vm1Var.getClass();
            vm1Var.mo136068b(iM134753a, ca1Var);
            vm1Var.mo136065a(jMax, 1, iM134753a, 0, (ty1.C22530a) null);
            this.f160933l = true;
        }

        @Override // com.yandex.mobile.ads.impl.rn0.InterfaceC22386d
        /* JADX INFO: renamed from: b */
        public final void mo140416b() {
            this.f160928g = true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xf1$b */
    /* JADX INFO: loaded from: classes14.dex */
    interface InterfaceC22757b {
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xf1$c */
    /* JADX INFO: loaded from: classes3.dex */
    private final class C22758c implements wm1 {

        /* JADX INFO: renamed from: a */
        private final int f160935a;

        public C22758c(int i3) {
            this.f160935a = i3;
        }

        @Override // com.yandex.mobile.ads.impl.wm1
        /* JADX INFO: renamed from: a */
        public final int mo140213a(long j3) {
            xf1 xf1Var = xf1.this;
            int i3 = this.f160935a;
            int iM142081a = 0;
            if (!xf1Var.f160888E && xf1Var.f160892I == C16907C.TIME_UNSET) {
                xf1Var.m142727c();
                C22760e c22760e = xf1Var.f160920y;
                boolean[] zArr = c22760e.f160942d;
                if (!zArr[i3]) {
                    k80 k80VarM140585a = c22760e.f160939a.m140896a(i3).m140585a(0);
                    xf1Var.f160901f.m135971a(xv0.m142843c(k80VarM140585a.f154455m), k80VarM140585a, xf1Var.f160891H);
                    zArr[i3] = true;
                }
                vm1 vm1Var = xf1Var.f160915t[i3];
                iM142081a = vm1Var.m142081a(j3, xf1Var.f160895L);
                vm1Var.m142093d(iM142081a);
                if (iM142081a == 0) {
                    xf1Var.m142723a(i3);
                }
            }
            return iM142081a;
        }

        @Override // com.yandex.mobile.ads.impl.wm1
        /* JADX INFO: renamed from: a */
        public final int mo140214a(l80 l80Var, C21434cw c21434cw, int i3) {
            xf1 xf1Var = xf1.this;
            int i4 = this.f160935a;
            if (xf1Var.f160888E || xf1Var.f160892I != C16907C.TIME_UNSET) {
                return -3;
            }
            xf1Var.m142727c();
            C22760e c22760e = xf1Var.f160920y;
            boolean[] zArr = c22760e.f160942d;
            if (!zArr[i4]) {
                k80 k80VarM140585a = c22760e.f160939a.m140896a(i4).m140585a(0);
                xf1Var.f160901f.m135971a(xv0.m142843c(k80VarM140585a.f154455m), k80VarM140585a, xf1Var.f160891H);
                zArr[i4] = true;
            }
            int iM142082a = xf1Var.f160915t[i4].m142082a(l80Var, c21434cw, i3, xf1Var.f160895L);
            if (iM142082a == -3) {
                xf1Var.m142723a(i4);
            }
            return iM142082a;
        }

        @Override // com.yandex.mobile.ads.impl.wm1
        /* JADX INFO: renamed from: a */
        public final void mo140215a() throws IOException {
            xf1 xf1Var = xf1.this;
            xf1Var.f160915t[this.f160935a].m142096g();
            xf1Var.f160907l.m140400a(xf1Var.f160900e.mo137869a(xf1Var.f160886C));
        }

        @Override // com.yandex.mobile.ads.impl.wm1
        /* JADX INFO: renamed from: d */
        public final boolean mo140216d() {
            xf1 xf1Var = xf1.this;
            return !xf1Var.f160888E && xf1Var.f160892I == C16907C.TIME_UNSET && xf1Var.f160915t[this.f160935a].m142087a(xf1Var.f160895L);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xf1$d */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class C22759d {

        /* JADX INFO: renamed from: a */
        public final int f160937a;

        /* JADX INFO: renamed from: b */
        public final boolean f160938b;

        public C22759d(boolean z2, int i3) {
            this.f160937a = i3;
            this.f160938b = z2;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C22759d.class != obj.getClass()) {
                return false;
            }
            C22759d c22759d = (C22759d) obj;
            return this.f160937a == c22759d.f160937a && this.f160938b == c22759d.f160938b;
        }

        public final int hashCode() {
            return (this.f160937a * 31) + (this.f160938b ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xf1$e */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class C22760e {

        /* JADX INFO: renamed from: a */
        public final sy1 f160939a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f160940b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f160941c;

        /* JADX INFO: renamed from: d */
        public final boolean[] f160942d;

        public C22760e(sy1 sy1Var, boolean[] zArr) {
            this.f160939a = sy1Var;
            this.f160940b = zArr;
            int i3 = sy1Var.f158522b;
            this.f160941c = new boolean[i3];
            this.f160942d = new boolean[i3];
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        f160882N = Collections.unmodifiableMap(map);
        f160883O = new k80.C21912a().m138031b("icy").m138037e("application/x-icy").m138026a();
    }

    public xf1(Uri uri, InterfaceC21568et interfaceC21568et, wf1 wf1Var, InterfaceC17579g interfaceC17579g, InterfaceC17577f.a aVar, nn0 nn0Var, es0.C21567a c21567a, InterfaceC22757b interfaceC22757b, InterfaceC22307qb interfaceC22307qb, @Nullable String str, int i3) {
        this.f160897b = uri;
        this.f160898c = interfaceC21568et;
        this.f160899d = interfaceC17579g;
        this.f160902g = aVar;
        this.f160900e = nn0Var;
        this.f160901f = c21567a;
        this.f160903h = interfaceC22757b;
        this.f160904i = interfaceC22307qb;
        this.f160905j = str;
        this.f160906k = i3;
        this.f160908m = wf1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX INFO: renamed from: a */
    public long m142721a(boolean z2) {
        long jMax = Long.MIN_VALUE;
        for (int i3 = 0; i3 < this.f160915t.length; i3++) {
            if (z2) {
                jMax = Math.max(jMax, this.f160915t[i3].m142088b());
            } else {
                C22760e c22760e = this.f160920y;
                c22760e.getClass();
                if (c22760e.f160941c[i3]) {
                    jMax = Math.max(jMax, this.f160915t[i3].m142088b());
                }
            }
        }
        return jMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public vm1 m142722a(C22759d c22759d) {
        int length = this.f160915t.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (c22759d.equals(this.f160916u[i3])) {
                return this.f160915t[i3];
            }
        }
        InterfaceC22307qb interfaceC22307qb = this.f160904i;
        InterfaceC17579g interfaceC17579g = this.f160899d;
        InterfaceC17577f.a aVar = this.f160902g;
        interfaceC17579g.getClass();
        aVar.getClass();
        vm1 vm1Var = new vm1(interfaceC22307qb, interfaceC17579g, aVar);
        vm1Var.m142086a(this);
        int i4 = length + 1;
        C22759d[] c22759dArr = (C22759d[]) Arrays.copyOf(this.f160916u, i4);
        c22759dArr[length] = c22759d;
        this.f160916u = c22759dArr;
        vm1[] vm1VarArr = (vm1[]) Arrays.copyOf(this.f160915t, i4);
        vm1VarArr[length] = vm1Var;
        this.f160915t = vm1VarArr;
        return vm1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m142723a(int i3) {
        m142727c();
        boolean[] zArr = this.f160920y.f160940b;
        if (this.f160893J && zArr[i3] && !this.f160915t[i3].m142087a(false)) {
            this.f160892I = 0L;
            this.f160893J = false;
            this.f160888E = true;
            this.f160891H = 0L;
            this.f160894K = 0;
            for (vm1 vm1Var : this.f160915t) {
                vm1Var.m142089b(false);
            }
            xr0.InterfaceC22778a interfaceC22778a = this.f160913r;
            interfaceC22778a.getClass();
            interfaceC22778a.mo133766a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m142725b(lq1 lq1Var) {
        this.f160921z = this.f160914s == null ? lq1Var : new lq1.C22017b(C16907C.TIME_UNSET, 0L);
        this.f160884A = lq1Var.mo133865c();
        boolean z2 = !this.f160890G && lq1Var.mo133865c() == C16907C.TIME_UNSET;
        this.f160885B = z2;
        this.f160886C = z2 ? 7 : 1;
        ((zf1) this.f160903h).m143552a(this.f160884A, lq1Var.mo133864b(), this.f160885B);
        if (this.f160918w) {
            return;
        }
        m142733f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @EnsuresNonNull
    /* JADX INFO: renamed from: c */
    public void m142727c() {
        if (!this.f160918w) {
            throw new IllegalStateException();
        }
        this.f160920y.getClass();
        this.f160921z.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m142729d() {
        if (this.f160896M) {
            return;
        }
        xr0.InterfaceC22778a interfaceC22778a = this.f160913r;
        interfaceC22778a.getClass();
        interfaceC22778a.mo133766a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m142732e() {
        this.f160890G = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m142733f() {
        if (this.f160896M || this.f160918w || !this.f160917v || this.f160921z == null) {
            return;
        }
        for (vm1 vm1Var : this.f160915t) {
            if (vm1Var.m142092d() == null) {
                return;
            }
        }
        this.f160909n.m143285c();
        int length = this.f160915t.length;
        ry1[] ry1VarArr = new ry1[length];
        boolean[] zArr = new boolean[length];
        for (int i3 = 0; i3 < length; i3++) {
            k80 k80VarM142092d = this.f160915t[i3].m142092d();
            k80VarM142092d.getClass();
            String str = k80VarM142092d.f154455m;
            boolean zM142844d = xv0.m142844d(str);
            boolean z2 = zM142844d || xv0.m142846f(str);
            zArr[i3] = z2;
            this.f160919x = z2 | this.f160919x;
            IcyHeaders icyHeaders = this.f160914s;
            if (icyHeaders != null) {
                if (zM142844d || this.f160916u[i3].f160938b) {
                    Metadata metadata = k80VarM142092d.f154453k;
                    k80VarM142092d = k80VarM142092d.m137954a().m138021a(metadata == null ? new Metadata(icyHeaders) : metadata.m116245a(icyHeaders)).m138026a();
                }
                if (zM142844d && k80VarM142092d.f154449g == -1 && k80VarM142092d.f154450h == -1 && icyHeaders.f127513b != -1) {
                    k80VarM142092d = k80VarM142092d.m137954a().m138030b(icyHeaders.f127513b).m138026a();
                }
            }
            ry1VarArr[i3] = new ry1(Integer.toString(i3), k80VarM142092d.m137955a(this.f160899d.mo116144a(k80VarM142092d)));
        }
        this.f160920y = new C22760e(new sy1(ry1VarArr), zArr);
        this.f160918w = true;
        xr0.InterfaceC22778a interfaceC22778a = this.f160913r;
        interfaceC22778a.getClass();
        interfaceC22778a.mo133767a((xr0) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m142736g() {
        this.f160912q.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.vw2
            @Override // java.lang.Runnable
            public final void run() {
                this.f160340b.m142732e();
            }
        });
    }

    /* JADX INFO: renamed from: j */
    private void m142740j() {
        C22756a c22756a = new C22756a(this.f160897b, this.f160898c, this.f160908m, this, this.f160909n);
        if (this.f160918w) {
            long j3 = this.f160892I;
            if (j3 == C16907C.TIME_UNSET) {
                throw new IllegalStateException();
            }
            long j4 = this.f160884A;
            if (j4 != C16907C.TIME_UNSET && j3 > j4) {
                this.f160895L = true;
                this.f160892I = C16907C.TIME_UNSET;
                return;
            }
            lq1 lq1Var = this.f160921z;
            lq1Var.getClass();
            long j5 = lq1Var.mo133863b(this.f160892I).f155212a.f155988b;
            long j6 = this.f160892I;
            c22756a.f160927f.f156251a = j5;
            c22756a.f160930i = j6;
            c22756a.f160929h = true;
            c22756a.f160933l = false;
            for (vm1 vm1Var : this.f160915t) {
                vm1Var.m142084a(this.f160892I);
            }
            this.f160892I = C16907C.TIME_UNSET;
        }
        int iM142094e = 0;
        for (vm1 vm1Var2 : this.f160915t) {
            iM142094e += vm1Var2.m142094e();
        }
        this.f160894K = iM142094e;
        this.f160907l.m140398a(c22756a, this, this.f160900e.mo137869a(this.f160886C));
        C21884jt c21884jt = c22756a.f160931j;
        es0.C21567a c21567a = this.f160901f;
        Uri uri = c21884jt.f154280a;
        Collections.emptyMap();
        c21567a.m135980b(new on0(), null, c22756a.f160930i, this.f160884A);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
    
        if (java.lang.Math.abs(r7 - r18) <= java.lang.Math.abs(r9 - r18)) goto L33;
     */
    @Override // com.yandex.mobile.ads.impl.xr0
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo140801a(long j3, mq1 mq1Var) {
        m142727c();
        if (!this.f160921z.mo133864b()) {
            return 0L;
        }
        lq1.C22016a c22016aMo133863b = this.f160921z.mo133863b(j3);
        long j4 = c22016aMo133863b.f155212a.f155987a;
        long j5 = c22016aMo133863b.f155213b.f155987a;
        long j6 = mq1Var.f155621a;
        if (j6 == 0 && mq1Var.f155622b == 0) {
            return j3;
        }
        int i3 = u12.f159069a;
        long j7 = j3 - j6;
        if (((j6 ^ j3) & (j3 ^ j7)) < 0) {
            j7 = Long.MIN_VALUE;
        }
        long j8 = mq1Var.f155622b;
        long j9 = j3 + j8;
        if (((j8 ^ j9) & (j3 ^ j9)) < 0) {
            j9 = Long.MAX_VALUE;
        }
        boolean z2 = false;
        boolean z3 = j7 <= j4 && j4 <= j9;
        if (j7 <= j5 && j5 <= j9) {
            z2 = true;
        }
        if (!z3 || !z2) {
            if (!z3) {
                if (!z2) {
                    return j7;
                }
                return j5;
            }
            return j4;
        }
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    /* JADX INFO: renamed from: a */
    public final long mo140802a(o30[] o30VarArr, boolean[] zArr, wm1[] wm1VarArr, boolean[] zArr2, long j3) {
        o30 o30Var;
        m142727c();
        C22760e c22760e = this.f160920y;
        sy1 sy1Var = c22760e.f160939a;
        boolean[] zArr3 = c22760e.f160941c;
        int i3 = this.f160889F;
        int i4 = 0;
        for (int i5 = 0; i5 < o30VarArr.length; i5++) {
            wm1 wm1Var = wm1VarArr[i5];
            if (wm1Var != null && (o30VarArr[i5] == null || !zArr[i5])) {
                int i6 = ((C22758c) wm1Var).f160935a;
                if (!zArr3[i6]) {
                    throw new IllegalStateException();
                }
                this.f160889F--;
                zArr3[i6] = false;
                wm1VarArr[i5] = null;
            }
        }
        boolean z2 = !this.f160887D ? j3 == 0 : i3 != 0;
        for (int i7 = 0; i7 < o30VarArr.length; i7++) {
            if (wm1VarArr[i7] == null && (o30Var = o30VarArr[i7]) != null) {
                if (o30Var.mo140746b() != 1) {
                    throw new IllegalStateException();
                }
                if (o30Var.mo140747b(0) != 0) {
                    throw new IllegalStateException();
                }
                int iM140895a = sy1Var.m140895a(o30Var.mo140745a());
                if (zArr3[iM140895a]) {
                    throw new IllegalStateException();
                }
                this.f160889F++;
                zArr3[iM140895a] = true;
                wm1VarArr[i7] = new C22758c(iM140895a);
                zArr2[i7] = true;
                if (!z2) {
                    vm1 vm1Var = this.f160915t[iM140895a];
                    z2 = (vm1Var.m142090b(j3, true) || vm1Var.m142091c() == 0) ? false : true;
                }
            }
        }
        if (this.f160889F == 0) {
            this.f160893J = false;
            this.f160888E = false;
            if (this.f160907l.m140404d()) {
                vm1[] vm1VarArr = this.f160915t;
                int length = vm1VarArr.length;
                while (i4 < length) {
                    vm1VarArr[i4].m142083a();
                    i4++;
                }
                this.f160907l.m140399a();
            } else {
                for (vm1 vm1Var2 : this.f160915t) {
                    vm1Var2.m142089b(false);
                }
            }
        } else if (z2) {
            j3 = seekToUs(j3);
            while (i4 < wm1VarArr.length) {
                if (wm1VarArr[i4] != null) {
                    zArr2[i4] = true;
                }
                i4++;
            }
        }
        this.f160887D = true;
        return j3;
    }

    @Override // com.yandex.mobile.ads.impl.rn0.InterfaceC22383a
    /* JADX INFO: renamed from: a */
    public final rn0.C22384b mo140405a(rn0.InterfaceC22386d interfaceC22386d, long j3, long j4, IOException iOException, int i3) {
        rn0.C22384b c22384bM140393a;
        lq1 lq1Var;
        C22756a c22756a = (C22756a) interfaceC22386d;
        c22756a.f160923b.getClass();
        on0 on0Var = new on0();
        u12.m141309b(c22756a.f160930i);
        u12.m141309b(this.f160884A);
        long jMo137870a = this.f160900e.mo137870a(new nn0.C22138a(iOException, i3));
        if (jMo137870a == C16907C.TIME_UNSET) {
            c22384bM140393a = rn0.f157829e;
        } else {
            int iM142094e = 0;
            for (vm1 vm1Var : this.f160915t) {
                iM142094e += vm1Var.m142094e();
            }
            boolean z2 = iM142094e > this.f160894K;
            if (this.f160890G || !((lq1Var = this.f160921z) == null || lq1Var.mo133865c() == C16907C.TIME_UNSET)) {
                this.f160894K = iM142094e;
            } else {
                boolean z3 = this.f160918w;
                if (z3 && !this.f160888E && this.f160892I == C16907C.TIME_UNSET) {
                    this.f160893J = true;
                    c22384bM140393a = rn0.f157828d;
                } else {
                    this.f160888E = z3;
                    this.f160891H = 0L;
                    this.f160894K = 0;
                    for (vm1 vm1Var2 : this.f160915t) {
                        vm1Var2.m142089b(false);
                    }
                    c22756a.f160927f.f156251a = 0L;
                    c22756a.f160930i = 0L;
                    c22756a.f160929h = true;
                    c22756a.f160933l = false;
                }
            }
            c22384bM140393a = rn0.m140393a(jMo137870a, z2);
        }
        boolean zM140410a = c22384bM140393a.m140410a();
        this.f160901f.m135974a(on0Var, 1, null, c22756a.f160930i, this.f160884A, iOException, !zM140410a);
        if (!zM140410a) {
            this.f160900e.getClass();
        }
        return c22384bM140393a;
    }

    @Override // com.yandex.mobile.ads.impl.i40
    /* JADX INFO: renamed from: a */
    public final ty1 mo135627a(int i3, int i4) {
        return m142722a(new C22759d(false, i3));
    }

    @Override // com.yandex.mobile.ads.impl.i40
    /* JADX INFO: renamed from: a */
    public final void mo135628a() {
        this.f160917v = true;
        this.f160912q.post(this.f160910o);
    }

    @Override // com.yandex.mobile.ads.impl.i40
    /* JADX INFO: renamed from: a */
    public final void mo135629a(final lq1 lq1Var) {
        this.f160912q.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.sw2
            @Override // java.lang.Runnable
            public final void run() {
                this.f158509b.m142725b(lq1Var);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.rn0.InterfaceC22383a
    /* JADX INFO: renamed from: a */
    public final void mo140406a(rn0.InterfaceC22386d interfaceC22386d, long j3, long j4) {
        lq1 lq1Var;
        C22756a c22756a = (C22756a) interfaceC22386d;
        if (this.f160884A == C16907C.TIME_UNSET && (lq1Var = this.f160921z) != null) {
            boolean zMo133864b = lq1Var.mo133864b();
            long jM142721a = m142721a(true);
            long j5 = jM142721a == Long.MIN_VALUE ? 0L : jM142721a + 10000;
            this.f160884A = j5;
            ((zf1) this.f160903h).m143552a(j5, zMo133864b, this.f160885B);
        }
        c22756a.f160923b.getClass();
        on0 on0Var = new on0();
        this.f160900e.getClass();
        this.f160901f.m135976a(on0Var, (k80) null, c22756a.f160930i, this.f160884A);
        this.f160895L = true;
        xr0.InterfaceC22778a interfaceC22778a = this.f160913r;
        interfaceC22778a.getClass();
        interfaceC22778a.mo133766a(this);
    }

    @Override // com.yandex.mobile.ads.impl.rn0.InterfaceC22383a
    /* JADX INFO: renamed from: a */
    public final void mo140407a(rn0.InterfaceC22386d interfaceC22386d, long j3, long j4, boolean z2) {
        C22756a c22756a = (C22756a) interfaceC22386d;
        c22756a.f160923b.getClass();
        on0 on0Var = new on0();
        this.f160900e.getClass();
        this.f160901f.m135975a(on0Var, c22756a.f160930i, this.f160884A);
        if (z2) {
            return;
        }
        for (vm1 vm1Var : this.f160915t) {
            vm1Var.m142089b(false);
        }
        if (this.f160889F > 0) {
            xr0.InterfaceC22778a interfaceC22778a = this.f160913r;
            interfaceC22778a.getClass();
            interfaceC22778a.mo133766a(this);
        }
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    /* JADX INFO: renamed from: a */
    public final void mo140806a(xr0.InterfaceC22778a interfaceC22778a, long j3) {
        this.f160913r = interfaceC22778a;
        this.f160909n.m143287e();
        m142740j();
    }

    @Override // com.yandex.mobile.ads.impl.rn0.InterfaceC22387e
    /* JADX INFO: renamed from: b */
    public final void mo140417b() {
        for (vm1 vm1Var : this.f160915t) {
            vm1Var.m142098i();
        }
        ((C21801ik) this.f160908m).m137501c();
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final boolean continueLoading(long j3) {
        if (this.f160895L || this.f160907l.m140403c() || this.f160893J) {
            return false;
        }
        if (this.f160918w && this.f160889F == 0) {
            return false;
        }
        boolean zM143287e = this.f160909n.m143287e();
        if (this.f160907l.m140404d()) {
            return zM143287e;
        }
        m142740j();
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final void discardBuffer(long j3, boolean z2) {
        m142727c();
        if (this.f160892I != C16907C.TIME_UNSET) {
            return;
        }
        boolean[] zArr = this.f160920y.f160941c;
        int length = this.f160915t.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f160915t[i3].m142085a(j3, z2, zArr[i3]);
        }
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final long getBufferedPositionUs() {
        long jM142721a;
        m142727c();
        if (this.f160895L || this.f160889F == 0) {
            return Long.MIN_VALUE;
        }
        long j3 = this.f160892I;
        if (j3 != C16907C.TIME_UNSET) {
            return j3;
        }
        if (this.f160919x) {
            int length = this.f160915t.length;
            jM142721a = Long.MAX_VALUE;
            for (int i3 = 0; i3 < length; i3++) {
                C22760e c22760e = this.f160920y;
                if (c22760e.f160940b[i3] && c22760e.f160941c[i3] && !this.f160915t[i3].m142095f()) {
                    jM142721a = Math.min(jM142721a, this.f160915t[i3].m142088b());
                }
            }
        } else {
            jM142721a = Long.MAX_VALUE;
        }
        if (jM142721a == Long.MAX_VALUE) {
            jM142721a = m142721a(false);
        }
        return jM142721a == Long.MIN_VALUE ? this.f160891H : jM142721a;
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final sy1 getTrackGroups() {
        m142727c();
        return this.f160920y.f160939a;
    }

    /* JADX INFO: renamed from: h */
    public final void m142757h() {
        this.f160912q.post(this.f160910o);
    }

    /* JADX INFO: renamed from: i */
    public final void m142758i() {
        if (this.f160918w) {
            for (vm1 vm1Var : this.f160915t) {
                vm1Var.m142097h();
            }
        }
        this.f160907l.m140401a(this);
        this.f160912q.removeCallbacksAndMessages(null);
        this.f160913r = null;
        this.f160896M = true;
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final boolean isLoading() {
        return this.f160907l.m140404d() && this.f160909n.m143286d();
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final void maybeThrowPrepareError() throws IOException {
        this.f160907l.m140400a(this.f160900e.mo137869a(this.f160886C));
        if (this.f160895L && !this.f160918w) {
            throw ga1.m136630a("Loading finished before preparation is complete.", (Exception) null);
        }
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final long readDiscontinuity() {
        if (!this.f160888E) {
            return C16907C.TIME_UNSET;
        }
        if (!this.f160895L) {
            int iM142094e = 0;
            for (vm1 vm1Var : this.f160915t) {
                iM142094e += vm1Var.m142094e();
            }
            if (iM142094e <= this.f160894K) {
                return C16907C.TIME_UNSET;
            }
        }
        this.f160888E = false;
        return this.f160891H;
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final void reevaluateBuffer(long j3) {
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final long seekToUs(long j3) {
        m142727c();
        boolean[] zArr = this.f160920y.f160940b;
        if (!this.f160921z.mo133864b()) {
            j3 = 0;
        }
        this.f160888E = false;
        this.f160891H = j3;
        if (this.f160892I != C16907C.TIME_UNSET) {
            this.f160892I = j3;
            return j3;
        }
        if (this.f160886C != 7) {
            int length = this.f160915t.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (this.f160915t[i3].m142090b(j3, false) || (!zArr[i3] && this.f160919x)) {
                }
            }
            return j3;
        }
        this.f160893J = false;
        this.f160892I = j3;
        this.f160895L = false;
        if (this.f160907l.m140404d()) {
            for (vm1 vm1Var : this.f160915t) {
                vm1Var.m142083a();
            }
            this.f160907l.m140399a();
        } else {
            this.f160907l.m140402b();
            for (vm1 vm1Var2 : this.f160915t) {
                vm1Var2.m142089b(false);
            }
        }
        return j3;
    }
}
