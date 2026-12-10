package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.wd */
/* JADX INFO: loaded from: classes12.dex */
final class C5239wd {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5202vd f60060a;

    /* JADX INFO: renamed from: b */
    public final Object f60061b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4252cj[] f60062c;

    /* JADX INFO: renamed from: d */
    public boolean f60063d;

    /* JADX INFO: renamed from: e */
    public boolean f60064e;

    /* JADX INFO: renamed from: f */
    public C5313yd f60065f;

    /* JADX INFO: renamed from: g */
    public boolean f60066g;

    /* JADX INFO: renamed from: h */
    private final boolean[] f60067h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC4914ri[] f60068i;

    /* JADX INFO: renamed from: j */
    private final AbstractC5213vo f60069j;

    /* JADX INFO: renamed from: k */
    private final C4323ee f60070k;

    /* JADX INFO: renamed from: l */
    private C5239wd f60071l;

    /* JADX INFO: renamed from: m */
    private C4840po f60072m;

    /* JADX INFO: renamed from: n */
    private C5250wo f60073n;

    /* JADX INFO: renamed from: o */
    private long f60074o;

    public C5239wd(InterfaceC4914ri[] interfaceC4914riArr, long j3, AbstractC5213vo abstractC5213vo, InterfaceC4742n0 interfaceC4742n0, C4323ee c4323ee, C5313yd c5313yd, C5250wo c5250wo) {
        this.f60068i = interfaceC4914riArr;
        this.f60074o = j3;
        this.f60069j = abstractC5213vo;
        this.f60070k = c4323ee;
        InterfaceC4174ae.a aVar = c5313yd.f60647a;
        this.f60061b = aVar.f60422a;
        this.f60065f = c5313yd;
        this.f60072m = C4840po.f57407d;
        this.f60073n = c5250wo;
        this.f60062c = new InterfaceC4252cj[interfaceC4914riArr.length];
        this.f60067h = new boolean[interfaceC4914riArr.length];
        this.f60060a = m53460a(aVar, c4323ee, interfaceC4742n0, c5313yd.f60648b, c5313yd.f60650d);
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC5202vd m53460a(InterfaceC4174ae.a aVar, C4323ee c4323ee, InterfaceC4742n0 interfaceC4742n0, long j3, long j4) {
        InterfaceC5202vd interfaceC5202vdM47609a = c4323ee.m47609a(aVar, interfaceC4742n0, j3);
        return j4 != C16907C.TIME_UNSET ? new C4533k3(interfaceC5202vdM47609a, true, 0L, j4) : interfaceC5202vdM47609a;
    }

    /* JADX INFO: renamed from: a */
    private void m53461a() {
        if (!m53466k()) {
            return;
        }
        int i3 = 0;
        while (true) {
            C5250wo c5250wo = this.f60073n;
            if (i3 >= c5250wo.f60142a) {
                return;
            }
            boolean zM53596a = c5250wo.m53596a(i3);
            InterfaceC4391g8 interfaceC4391g8 = this.f60073n.f60144c[i3];
            if (zM53596a && interfaceC4391g8 != null) {
                interfaceC4391g8.mo47765f();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m53462a(C4323ee c4323ee, InterfaceC5202vd interfaceC5202vd) {
        try {
            if (interfaceC5202vd instanceof C4533k3) {
                c4323ee.m47610a(((C4533k3) interfaceC5202vd).f55675a);
            } else {
                c4323ee.m47610a(interfaceC5202vd);
            }
        } catch (RuntimeException e3) {
            AbstractC4791oc.m50446a("MediaPeriodHolder", "Period release failed.", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53463a(InterfaceC4252cj[] interfaceC4252cjArr) {
        int i3 = 0;
        while (true) {
            InterfaceC4914ri[] interfaceC4914riArr = this.f60068i;
            if (i3 >= interfaceC4914riArr.length) {
                return;
            }
            if (interfaceC4914riArr[i3].mo47435e() == -2 && this.f60073n.m53596a(i3)) {
                interfaceC4252cjArr[i3] = new C4903r7();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m53464b() {
        if (!m53466k()) {
            return;
        }
        int i3 = 0;
        while (true) {
            C5250wo c5250wo = this.f60073n;
            if (i3 >= c5250wo.f60142a) {
                return;
            }
            boolean zM53596a = c5250wo.m53596a(i3);
            InterfaceC4391g8 interfaceC4391g8 = this.f60073n.f60144c[i3];
            if (zM53596a && interfaceC4391g8 != null) {
                interfaceC4391g8.mo47767i();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m53465b(InterfaceC4252cj[] interfaceC4252cjArr) {
        int i3 = 0;
        while (true) {
            InterfaceC4914ri[] interfaceC4914riArr = this.f60068i;
            if (i3 >= interfaceC4914riArr.length) {
                return;
            }
            if (interfaceC4914riArr[i3].mo47435e() == -2) {
                interfaceC4252cjArr[i3] = null;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m53466k() {
        return this.f60071l == null;
    }

    /* JADX INFO: renamed from: a */
    public long m53467a(C5250wo c5250wo, long j3, boolean z2) {
        return m53468a(c5250wo, j3, z2, new boolean[this.f60068i.length]);
    }

    /* JADX INFO: renamed from: a */
    public long m53468a(C5250wo c5250wo, long j3, boolean z2, boolean[] zArr) {
        int i3 = 0;
        while (true) {
            boolean z3 = true;
            if (i3 >= c5250wo.f60142a) {
                break;
            }
            boolean[] zArr2 = this.f60067h;
            if (z2 || !c5250wo.m53598a(this.f60073n, i3)) {
                z3 = false;
            }
            zArr2[i3] = z3;
            i3++;
        }
        m53465b(this.f60062c);
        m53461a();
        this.f60073n = c5250wo;
        m53464b();
        long jMo46148a = this.f60060a.mo46148a(c5250wo.f60144c, this.f60067h, this.f60062c, zArr, j3);
        m53463a(this.f60062c);
        this.f60064e = false;
        int i4 = 0;
        while (true) {
            InterfaceC4252cj[] interfaceC4252cjArr = this.f60062c;
            if (i4 >= interfaceC4252cjArr.length) {
                return jMo46148a;
            }
            if (interfaceC4252cjArr[i4] != null) {
                AbstractC4198b1.m46369b(c5250wo.m53596a(i4));
                if (this.f60068i[i4].mo47435e() != -2) {
                    this.f60064e = true;
                }
            } else {
                AbstractC4198b1.m46369b(c5250wo.f60144c[i4] == null);
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53469a(float f3, AbstractC4370fo abstractC4370fo) {
        this.f60063d = true;
        this.f60072m = this.f60060a.mo46162b();
        C5250wo c5250woM53472b = m53472b(f3, abstractC4370fo);
        C5313yd c5313yd = this.f60065f;
        long jMax = c5313yd.f60648b;
        long j3 = c5313yd.f60651e;
        if (j3 != C16907C.TIME_UNSET && jMax >= j3) {
            jMax = Math.max(0L, j3 - 1);
        }
        long jM53467a = m53467a(c5250woM53472b, jMax, false);
        long j4 = this.f60074o;
        C5313yd c5313yd2 = this.f60065f;
        this.f60074o = j4 + (c5313yd2.f60648b - jM53467a);
        this.f60065f = c5313yd2.m54151b(jM53467a);
    }

    /* JADX INFO: renamed from: a */
    public void m53470a(long j3) {
        AbstractC4198b1.m46369b(m53466k());
        this.f60060a.mo46163b(m53476d(j3));
    }

    /* JADX INFO: renamed from: a */
    public void m53471a(C5239wd c5239wd) {
        if (c5239wd == this.f60071l) {
            return;
        }
        m53461a();
        this.f60071l = c5239wd;
        m53464b();
    }

    /* JADX INFO: renamed from: b */
    public C5250wo m53472b(float f3, AbstractC4370fo abstractC4370fo) {
        C5250wo c5250woMo51495a = this.f60069j.mo51495a(this.f60068i, m53482h(), this.f60065f.f60647a, abstractC4370fo);
        for (InterfaceC4391g8 interfaceC4391g8 : c5250woMo51495a.f60144c) {
            if (interfaceC4391g8 != null) {
                interfaceC4391g8.mo47761a(f3);
            }
        }
        return c5250woMo51495a;
    }

    /* JADX INFO: renamed from: b */
    public void m53473b(long j3) {
        AbstractC4198b1.m46369b(m53466k());
        if (this.f60063d) {
            this.f60060a.mo46165c(m53476d(j3));
        }
    }

    /* JADX INFO: renamed from: c */
    public long m53474c() {
        if (!this.f60063d) {
            return this.f60065f.f60648b;
        }
        long jMo46168e = this.f60064e ? this.f60060a.mo46168e() : Long.MIN_VALUE;
        return jMo46168e == Long.MIN_VALUE ? this.f60065f.f60651e : jMo46168e;
    }

    /* JADX INFO: renamed from: c */
    public void m53475c(long j3) {
        this.f60074o = j3;
    }

    /* JADX INFO: renamed from: d */
    public long m53476d(long j3) {
        return j3 - m53480f();
    }

    /* JADX INFO: renamed from: d */
    public C5239wd m53477d() {
        return this.f60071l;
    }

    /* JADX INFO: renamed from: e */
    public long m53478e() {
        if (this.f60063d) {
            return this.f60060a.mo46170g();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public long m53479e(long j3) {
        return j3 + m53480f();
    }

    /* JADX INFO: renamed from: f */
    public long m53480f() {
        return this.f60074o;
    }

    /* JADX INFO: renamed from: g */
    public long m53481g() {
        return this.f60065f.f60648b + this.f60074o;
    }

    /* JADX INFO: renamed from: h */
    public C4840po m53482h() {
        return this.f60072m;
    }

    /* JADX INFO: renamed from: i */
    public C5250wo m53483i() {
        return this.f60073n;
    }

    /* JADX INFO: renamed from: j */
    public boolean m53484j() {
        return this.f60063d && (!this.f60064e || this.f60060a.mo46168e() == Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: l */
    public void m53485l() {
        m53461a();
        m53462a(this.f60070k, this.f60060a);
    }

    /* JADX INFO: renamed from: m */
    public void m53486m() {
        InterfaceC5202vd interfaceC5202vd = this.f60060a;
        if (interfaceC5202vd instanceof C4533k3) {
            long j3 = this.f60065f.f60650d;
            if (j3 == C16907C.TIME_UNSET) {
                j3 = Long.MIN_VALUE;
            }
            ((C4533k3) interfaceC5202vd).m49211a(0L, j3);
        }
    }
}
