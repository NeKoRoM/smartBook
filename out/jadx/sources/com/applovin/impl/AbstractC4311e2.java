package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.e2 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4311e2 implements InterfaceC4877qi, InterfaceC4914ri {

    /* JADX INFO: renamed from: a */
    private final int f54075a;

    /* JADX INFO: renamed from: c */
    private C5096si f54077c;

    /* JADX INFO: renamed from: d */
    private int f54078d;

    /* JADX INFO: renamed from: f */
    private int f54079f;

    /* JADX INFO: renamed from: g */
    private InterfaceC4252cj f54080g;

    /* JADX INFO: renamed from: h */
    private C4318e9[] f54081h;

    /* JADX INFO: renamed from: i */
    private long f54082i;

    /* JADX INFO: renamed from: j */
    private long f54083j;

    /* JADX INFO: renamed from: l */
    private boolean f54085l;

    /* JADX INFO: renamed from: m */
    private boolean f54086m;

    /* JADX INFO: renamed from: b */
    private final C4355f9 f54076b = new C4355f9();

    /* JADX INFO: renamed from: k */
    private long f54084k = Long.MIN_VALUE;

    public AbstractC4311e2(int i3) {
        this.f54075a = i3;
    }

    /* JADX INFO: renamed from: a */
    protected final int m47424a(C4355f9 c4355f9, C4784o5 c4784o5, int i3) {
        int iMo46189a = ((InterfaceC4252cj) AbstractC4198b1.m46363a(this.f54080g)).mo46189a(c4355f9, c4784o5, i3);
        if (iMo46189a == -4) {
            if (c4784o5.m49371e()) {
                this.f54084k = Long.MIN_VALUE;
                return this.f54085l ? -4 : -3;
            }
            long j3 = c4784o5.f57080f + this.f54082i;
            c4784o5.f57080f = j3;
            this.f54084k = Math.max(this.f54084k, j3);
        } else if (iMo46189a == -5) {
            C4318e9 c4318e9 = (C4318e9) AbstractC4198b1.m46363a(c4355f9.f54389b);
            if (c4318e9.f54150q != Long.MAX_VALUE) {
                c4355f9.f54389b = c4318e9.m47506a().m47542a(c4318e9.f54150q + this.f54082i).m47549a();
            }
        }
        return iMo46189a;
    }

    /* JADX INFO: renamed from: a */
    protected final C5344z7 m47425a(Throwable th, C4318e9 c4318e9, int i3) {
        return m47426a(th, c4318e9, false, i3);
    }

    /* JADX INFO: renamed from: a */
    protected final C5344z7 m47426a(Throwable th, C4318e9 c4318e9, boolean z2, int i3) {
        int i4;
        if (c4318e9 == null || this.f54086m) {
            i4 = 4;
        } else {
            this.f54086m = true;
            try {
                int iM47102d = d50.m47102d(mo46703a(c4318e9));
                this.f54086m = false;
                i4 = iM47102d;
            } catch (C5344z7 unused) {
                this.f54086m = false;
                i4 = 4;
            } catch (Throwable th2) {
                this.f54086m = false;
                throw th2;
            }
        }
        return C5344z7.m54405a(th, getName(), m47448s(), c4318e9, i4, z2, i3);
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo47427a(float f3, float f4) {
        x10.m53669a(this, f3, f4);
    }

    @Override // com.applovin.impl.C4913rh.b
    /* JADX INFO: renamed from: a */
    public void mo46964a(int i3, Object obj) {
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: a */
    public final void mo47428a(long j3) {
        this.f54085l = false;
        this.f54083j = j3;
        this.f54084k = j3;
        mo46705a(j3, false);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo46705a(long j3, boolean z2);

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: a */
    public final void mo47429a(C5096si c5096si, C4318e9[] c4318e9Arr, InterfaceC4252cj interfaceC4252cj, long j3, boolean z2, boolean z3, long j4, long j5) {
        AbstractC4198b1.m46369b(this.f54079f == 0);
        this.f54077c = c5096si;
        this.f54079f = 1;
        this.f54083j = j3;
        mo47430a(z2, z3);
        mo47431a(c4318e9Arr, interfaceC4252cj, j4, j5);
        mo46705a(j3, z2);
    }

    /* JADX INFO: renamed from: a */
    protected void mo47430a(boolean z2, boolean z3) {
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo46706a(C4318e9[] c4318e9Arr, long j3, long j4);

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: a */
    public final void mo47431a(C4318e9[] c4318e9Arr, InterfaceC4252cj interfaceC4252cj, long j3, long j4) {
        AbstractC4198b1.m46369b(!this.f54085l);
        this.f54080g = interfaceC4252cj;
        if (this.f54084k == Long.MIN_VALUE) {
            this.f54084k = j3;
        }
        this.f54081h = c4318e9Arr;
        this.f54082i = j4;
        mo46706a(c4318e9Arr, j3, j4);
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: b */
    public final int mo47432b() {
        return this.f54079f;
    }

    /* JADX INFO: renamed from: b */
    protected int m47433b(long j3) {
        return ((InterfaceC4252cj) AbstractC4198b1.m46363a(this.f54080g)).mo46188a(j3 - this.f54082i);
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: b */
    public final void mo47434b(int i3) {
        this.f54078d = i3;
    }

    @Override // com.applovin.impl.InterfaceC4877qi, com.applovin.impl.InterfaceC4914ri
    /* JADX INFO: renamed from: e */
    public final int mo47435e() {
        return this.f54075a;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: f */
    public final void mo47436f() {
        AbstractC4198b1.m46369b(this.f54079f == 1);
        this.f54076b.m47793a();
        this.f54079f = 0;
        this.f54080g = null;
        this.f54081h = null;
        this.f54085l = false;
        mo46710v();
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: g */
    public final void mo47437g() {
        this.f54085l = true;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: h */
    public final void mo47438h() {
        ((InterfaceC4252cj) AbstractC4198b1.m46363a(this.f54080g)).mo46190a();
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: i */
    public final long mo47439i() {
        return this.f54084k;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: j */
    public final boolean mo47440j() {
        return this.f54084k == Long.MIN_VALUE;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: k */
    public final boolean mo47441k() {
        return this.f54085l;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: l */
    public InterfaceC4359fd mo47442l() {
        return null;
    }

    @Override // com.applovin.impl.InterfaceC4914ri
    /* JADX INFO: renamed from: m */
    public int mo47443m() {
        return 0;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: n */
    public final InterfaceC4914ri mo47444n() {
        return this;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: o */
    public final InterfaceC4252cj mo47445o() {
        return this.f54080g;
    }

    /* JADX INFO: renamed from: q */
    protected final C5096si m47446q() {
        return (C5096si) AbstractC4198b1.m46363a(this.f54077c);
    }

    /* JADX INFO: renamed from: r */
    protected final C4355f9 m47447r() {
        this.f54076b.m47793a();
        return this.f54076b;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    public final void reset() {
        AbstractC4198b1.m46369b(this.f54079f == 0);
        this.f54076b.m47793a();
        mo47451w();
    }

    /* JADX INFO: renamed from: s */
    protected final int m47448s() {
        return this.f54078d;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    public final void start() {
        AbstractC4198b1.m46369b(this.f54079f == 1);
        this.f54079f = 2;
        mo47452x();
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    public final void stop() {
        AbstractC4198b1.m46369b(this.f54079f == 2);
        this.f54079f = 1;
        mo47453y();
    }

    /* JADX INFO: renamed from: t */
    protected final C4318e9[] m47449t() {
        return (C4318e9[]) AbstractC4198b1.m46363a(this.f54081h);
    }

    /* JADX INFO: renamed from: u */
    protected final boolean m47450u() {
        return mo47440j() ? this.f54085l : ((InterfaceC4252cj) AbstractC4198b1.m46363a(this.f54080g)).mo46191d();
    }

    /* JADX INFO: renamed from: v */
    protected abstract void mo46710v();

    /* JADX INFO: renamed from: w */
    protected void mo47451w() {
    }

    /* JADX INFO: renamed from: x */
    protected void mo47452x() {
    }

    /* JADX INFO: renamed from: y */
    protected void mo47453y() {
    }
}
