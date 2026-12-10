package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qi */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC22319qi implements ni1, oi1 {

    /* JADX INFO: renamed from: b */
    private final int f157313b;

    /* JADX INFO: renamed from: d */
    @Nullable
    private pi1 f157315d;

    /* JADX INFO: renamed from: e */
    private int f157316e;

    /* JADX INFO: renamed from: f */
    private lc1 f157317f;

    /* JADX INFO: renamed from: g */
    private int f157318g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private wm1 f157319h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private k80[] f157320i;

    /* JADX INFO: renamed from: j */
    private long f157321j;

    /* JADX INFO: renamed from: l */
    private boolean f157323l;

    /* JADX INFO: renamed from: m */
    private boolean f157324m;

    /* JADX INFO: renamed from: c */
    private final l80 f157314c = new l80();

    /* JADX INFO: renamed from: k */
    private long f157322k = Long.MIN_VALUE;

    public AbstractC22319qi(int i3) {
        this.f157313b = i3;
    }

    /* JADX INFO: renamed from: a */
    protected final int m140071a(l80 l80Var, C21434cw c21434cw, int i3) {
        wm1 wm1Var = this.f157319h;
        wm1Var.getClass();
        int iMo140214a = wm1Var.mo140214a(l80Var, c21434cw, i3);
        if (iMo140214a == -4) {
            if (c21434cw.m134519f()) {
                this.f157322k = Long.MIN_VALUE;
                return this.f157323l ? -4 : -3;
            }
            long j3 = c21434cw.f151163f + this.f157321j;
            c21434cw.f151163f = j3;
            this.f157322k = Math.max(this.f157322k, j3);
        } else if (iMo140214a == -5) {
            k80 k80Var = l80Var.f155015b;
            k80Var.getClass();
            if (k80Var.f154459q != Long.MAX_VALUE) {
                l80Var.f155015b = k80Var.m137954a().m138019a(k80Var.f154459q + this.f157321j).m138026a();
            }
        }
        return iMo140214a;
    }

    /* JADX INFO: renamed from: a */
    protected final t20 m140072a(int i3, @Nullable k80 k80Var, Exception exc, boolean z2) {
        int i4;
        if (k80Var == null || this.f157324m) {
            i4 = 4;
        } else {
            this.f157324m = true;
            try {
                int iMo116251a = mo116251a(k80Var) & 7;
                this.f157324m = false;
                i4 = iMo116251a;
            } catch (t20 unused) {
                this.f157324m = false;
                i4 = 4;
            } catch (Throwable th) {
                this.f157324m = false;
                throw th;
            }
        }
        return t20.m140934a(exc, getName(), this.f157316e, k80Var, i4, z2, i3);
    }

    /* JADX INFO: renamed from: a */
    protected final t20 m140073a(Exception exc, @Nullable k80 k80Var, int i3) {
        return m140072a(i3, k80Var, exc, false);
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo135928a(float f3, float f4) {
        jo2.m137815a(this, f3, f4);
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final void mo139141a(int i3, lc1 lc1Var) {
        this.f157316e = i3;
        this.f157317f = lc1Var;
    }

    @Override // com.yandex.mobile.ads.impl.mc1.InterfaceC22054b
    /* JADX INFO: renamed from: a */
    public void mo135930a(int i3, @Nullable Object obj) throws t20 {
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final void mo139142a(long j3) throws t20 {
        this.f157323l = false;
        this.f157322k = j3;
        mo116253a(j3, false);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo116253a(long j3, boolean z2) throws t20;

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final void mo139143a(pi1 pi1Var, k80[] k80VarArr, wm1 wm1Var, long j3, boolean z2, boolean z3, long j4, long j5) throws t20 {
        if (this.f157318g != 0) {
            throw new IllegalStateException();
        }
        this.f157315d = pi1Var;
        this.f157318g = 1;
        mo135938a(z2, z3);
        mo139144a(k80VarArr, wm1Var, j4, j5);
        this.f157323l = false;
        this.f157322k = j3;
        mo116253a(j3, z2);
    }

    /* JADX INFO: renamed from: a */
    protected void mo135938a(boolean z2, boolean z3) throws t20 {
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo116254a(k80[] k80VarArr, long j3, long j4) throws t20;

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final void mo139144a(k80[] k80VarArr, wm1 wm1Var, long j3, long j4) throws t20 {
        if (this.f157323l) {
            throw new IllegalStateException();
        }
        this.f157319h = wm1Var;
        if (this.f157322k == Long.MIN_VALUE) {
            this.f157322k = j3;
        }
        this.f157320i = k80VarArr;
        this.f157321j = j4;
        mo116254a(k80VarArr, j3, j4);
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public boolean mo116255a() {
        return mo139147e();
    }

    /* JADX INFO: renamed from: b */
    protected final int m140074b(long j3) {
        wm1 wm1Var = this.f157319h;
        wm1Var.getClass();
        return wm1Var.mo140213a(j3 - this.f157321j);
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: b */
    public final void mo139145b() {
        if (this.f157318g != 0) {
            throw new IllegalStateException();
        }
        l80 l80Var = this.f157314c;
        l80Var.f155014a = null;
        l80Var.f155015b = null;
        mo135946v();
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: c */
    public final void mo139146c() {
        if (this.f157318g != 1) {
            throw new IllegalStateException();
        }
        l80 l80Var = this.f157314c;
        l80Var.f155014a = null;
        l80Var.f155015b = null;
        this.f157318g = 0;
        this.f157319h = null;
        this.f157320i = null;
        this.f157323l = false;
        mo116257u();
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: e */
    public final boolean mo139147e() {
        return this.f157322k == Long.MIN_VALUE;
    }

    @Override // com.yandex.mobile.ads.impl.oi1
    /* JADX INFO: renamed from: f */
    public int mo139474f() throws t20 {
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    @Nullable
    /* JADX INFO: renamed from: g */
    public final wm1 mo139148g() {
        return this.f157319h;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    public final int getState() {
        return this.f157318g;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: h */
    public final void mo139149h() {
        this.f157323l = true;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: i */
    public final void mo139150i() throws IOException {
        wm1 wm1Var = this.f157319h;
        wm1Var.getClass();
        wm1Var.mo140215a();
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: j */
    public final long mo139151j() {
        return this.f157322k;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: k */
    public final boolean mo139152k() {
        return this.f157323l;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    @Nullable
    /* JADX INFO: renamed from: l */
    public oq0 mo139153l() {
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: m */
    public final int mo139154m() {
        return this.f157313b;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: n */
    public final AbstractC22319qi mo139155n() {
        return this;
    }

    /* JADX INFO: renamed from: p */
    protected final pi1 m140075p() {
        pi1 pi1Var = this.f157315d;
        pi1Var.getClass();
        return pi1Var;
    }

    /* JADX INFO: renamed from: q */
    protected final l80 m140076q() {
        l80 l80Var = this.f157314c;
        l80Var.f155014a = null;
        l80Var.f155015b = null;
        return l80Var;
    }

    /* JADX INFO: renamed from: r */
    protected final lc1 m140077r() {
        lc1 lc1Var = this.f157317f;
        lc1Var.getClass();
        return lc1Var;
    }

    /* JADX INFO: renamed from: s */
    protected final k80[] m140078s() {
        k80[] k80VarArr = this.f157320i;
        k80VarArr.getClass();
        return k80VarArr;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    public final void start() throws t20 {
        if (this.f157318g != 1) {
            throw new IllegalStateException();
        }
        this.f157318g = 2;
        mo135947w();
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    public final void stop() {
        if (this.f157318g != 2) {
            throw new IllegalStateException();
        }
        this.f157318g = 1;
        mo135948x();
    }

    /* JADX INFO: renamed from: t */
    protected final boolean m140079t() {
        if (mo139147e()) {
            return this.f157323l;
        }
        wm1 wm1Var = this.f157319h;
        wm1Var.getClass();
        return wm1Var.mo140216d();
    }

    /* JADX INFO: renamed from: u */
    protected abstract void mo116257u();

    /* JADX INFO: renamed from: v */
    protected void mo135946v() {
    }

    /* JADX INFO: renamed from: w */
    protected void mo135947w() throws t20 {
    }

    /* JADX INFO: renamed from: x */
    protected void mo135948x() {
    }
}
