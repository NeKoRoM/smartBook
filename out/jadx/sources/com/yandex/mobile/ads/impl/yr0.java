package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
final class yr0 {

    /* JADX INFO: renamed from: a */
    public final xr0 f161537a;

    /* JADX INFO: renamed from: b */
    public final Object f161538b;

    /* JADX INFO: renamed from: c */
    public final wm1[] f161539c;

    /* JADX INFO: renamed from: d */
    public boolean f161540d;

    /* JADX INFO: renamed from: e */
    public boolean f161541e;

    /* JADX INFO: renamed from: f */
    public as0 f161542f;

    /* JADX INFO: renamed from: g */
    public boolean f161543g;

    /* JADX INFO: renamed from: h */
    private final boolean[] f161544h;

    /* JADX INFO: renamed from: i */
    private final oi1[] f161545i;

    /* JADX INFO: renamed from: j */
    private final yy1 f161546j;

    /* JADX INFO: renamed from: k */
    private final gs0 f161547k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private yr0 f161548l;

    /* JADX INFO: renamed from: m */
    private sy1 f161549m;

    /* JADX INFO: renamed from: n */
    private zy1 f161550n;

    /* JADX INFO: renamed from: o */
    private long f161551o;

    public yr0(oi1[] oi1VarArr, long j3, yy1 yy1Var, InterfaceC22307qb interfaceC22307qb, gs0 gs0Var, as0 as0Var, zy1 zy1Var) {
        this.f161545i = oi1VarArr;
        this.f161551o = j3;
        this.f161546j = yy1Var;
        this.f161547k = gs0Var;
        ds0.C21498b c21498b = as0Var.f150056a;
        this.f161538b = c21498b.f161997a;
        this.f161542f = as0Var;
        this.f161549m = sy1.f158520e;
        this.f161550n = zy1Var;
        this.f161539c = new wm1[oi1VarArr.length];
        this.f161544h = new boolean[oi1VarArr.length];
        this.f161537a = m143314a(c21498b, gs0Var, interfaceC22307qb, as0Var.f150057b, as0Var.f150059d);
    }

    /* JADX INFO: renamed from: a */
    private static xr0 m143314a(ds0.C21498b c21498b, gs0 gs0Var, InterfaceC22307qb interfaceC22307qb, long j3, long j4) {
        sp0 sp0VarM136807a = gs0Var.m136807a(c21498b, interfaceC22307qb, j3);
        return j4 != C16907C.TIME_UNSET ? new C22847ym(sp0VarM136807a, true, 0L, j4) : sp0VarM136807a;
    }

    /* JADX INFO: renamed from: a */
    private void m143315a() {
        if (this.f161548l != null) {
            return;
        }
        int i3 = 0;
        while (true) {
            zy1 zy1Var = this.f161550n;
            if (i3 >= zy1Var.f162079a) {
                return;
            }
            boolean zM143647a = zy1Var.m143647a(i3);
            o30 o30Var = this.f161550n.f162081c[i3];
            if (zM143647a && o30Var != null) {
                o30Var.mo139344c();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m143316a(zy1 zy1Var, long j3, boolean z2, boolean[] zArr) {
        zy1 zy1Var2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= zy1Var.f162079a) {
                break;
            }
            boolean[] zArr2 = this.f161544h;
            if (z2 || (zy1Var2 = this.f161550n) == null || !u12.m141302a(zy1Var.f162080b[i4], zy1Var2.f162080b[i4]) || !u12.m141302a(zy1Var.f162081c[i4], zy1Var2.f162081c[i4])) {
                z3 = false;
            }
            zArr2[i4] = z3;
            i4++;
        }
        wm1[] wm1VarArr = this.f161539c;
        int i5 = 0;
        while (true) {
            oi1[] oi1VarArr = this.f161545i;
            if (i5 >= oi1VarArr.length) {
                break;
            }
            if (((AbstractC22319qi) oi1VarArr[i5]).mo139154m() == -2) {
                wm1VarArr[i5] = null;
            }
            i5++;
        }
        m143315a();
        this.f161550n = zy1Var;
        if (this.f161548l == null) {
            int i6 = 0;
            while (true) {
                zy1 zy1Var3 = this.f161550n;
                if (i6 >= zy1Var3.f162079a) {
                    break;
                }
                boolean zM143647a = zy1Var3.m143647a(i6);
                o30 o30Var = this.f161550n.f162081c[i6];
                if (zM143647a && o30Var != null) {
                    o30Var.mo139345d();
                }
                i6++;
            }
        }
        long jMo140802a = this.f161537a.mo140802a(zy1Var.f162081c, this.f161544h, this.f161539c, zArr, j3);
        wm1[] wm1VarArr2 = this.f161539c;
        int i7 = 0;
        while (true) {
            oi1[] oi1VarArr2 = this.f161545i;
            if (i7 >= oi1VarArr2.length) {
                break;
            }
            if (((AbstractC22319qi) oi1VarArr2[i7]).mo139154m() == -2 && this.f161550n.m143647a(i7)) {
                wm1VarArr2[i7] = new r10();
            }
            i7++;
        }
        this.f161541e = false;
        while (true) {
            wm1[] wm1VarArr3 = this.f161539c;
            if (i3 >= wm1VarArr3.length) {
                return jMo140802a;
            }
            if (wm1VarArr3[i3] != null) {
                if (!zy1Var.m143647a(i3)) {
                    throw new IllegalStateException();
                }
                if (((AbstractC22319qi) this.f161545i[i3]).mo139154m() != -2) {
                    this.f161541e = true;
                }
            } else if (zy1Var.f162081c[i3] != null) {
                throw new IllegalStateException();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143317a(float f3, cy1 cy1Var) throws t20 {
        this.f161540d = true;
        this.f161549m = this.f161537a.getTrackGroups();
        zy1 zy1VarM143322b = m143322b(f3, cy1Var);
        as0 as0Var = this.f161542f;
        long jMax = as0Var.f150057b;
        long j3 = as0Var.f150060e;
        if (j3 != C16907C.TIME_UNSET && jMax >= j3) {
            jMax = Math.max(0L, j3 - 1);
        }
        long jM143316a = m143316a(zy1VarM143322b, jMax, false, new boolean[this.f161545i.length]);
        long j4 = this.f161551o;
        as0 as0Var2 = this.f161542f;
        long j5 = as0Var2.f150057b;
        this.f161551o = (j5 - jM143316a) + j4;
        if (jM143316a != j5) {
            as0Var2 = new as0(as0Var2.f150056a, jM143316a, as0Var2.f150058c, as0Var2.f150059d, as0Var2.f150060e, as0Var2.f150061f, as0Var2.f150062g, as0Var2.f150063h, as0Var2.f150064i);
        }
        this.f161542f = as0Var2;
    }

    /* JADX INFO: renamed from: a */
    public final void m143318a(long j3) {
        if (this.f161548l != null) {
            throw new IllegalStateException();
        }
        this.f161537a.continueLoading(j3 - this.f161551o);
    }

    /* JADX INFO: renamed from: a */
    public final void m143319a(@Nullable yr0 yr0Var) {
        if (yr0Var == this.f161548l) {
            return;
        }
        m143315a();
        this.f161548l = yr0Var;
        if (yr0Var != null) {
            return;
        }
        int i3 = 0;
        while (true) {
            zy1 zy1Var = this.f161550n;
            if (i3 >= zy1Var.f162079a) {
                return;
            }
            boolean zM143647a = zy1Var.m143647a(i3);
            o30 o30Var = this.f161550n.f162081c[i3];
            if (zM143647a && o30Var != null) {
                o30Var.mo139345d();
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143320a(zy1 zy1Var, long j3) {
        m143316a(zy1Var, j3, false, new boolean[this.f161545i.length]);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final yr0 m143321b() {
        return this.f161548l;
    }

    /* JADX INFO: renamed from: b */
    public final zy1 m143322b(float f3, cy1 cy1Var) throws t20 {
        zy1 zy1VarMo138924a = this.f161546j.mo138924a(this.f161545i, this.f161549m, this.f161542f.f150056a, cy1Var);
        for (o30 o30Var : zy1VarMo138924a.f162081c) {
            if (o30Var != null) {
                o30Var.mo139342a(f3);
            }
        }
        return zy1VarMo138924a;
    }

    /* JADX INFO: renamed from: b */
    public final void m143323b(long j3) {
        if (this.f161548l != null) {
            throw new IllegalStateException();
        }
        if (this.f161540d) {
            this.f161537a.reevaluateBuffer(j3 - this.f161551o);
        }
    }

    /* JADX INFO: renamed from: c */
    public final long m143324c() {
        return this.f161551o;
    }

    /* JADX INFO: renamed from: c */
    public final long m143325c(long j3) {
        return j3 - this.f161551o;
    }

    /* JADX INFO: renamed from: d */
    public final long m143326d() {
        return this.f161542f.f150057b + this.f161551o;
    }

    /* JADX INFO: renamed from: d */
    public final long m143327d(long j3) {
        return j3 + this.f161551o;
    }

    /* JADX INFO: renamed from: e */
    public final sy1 m143328e() {
        return this.f161549m;
    }

    /* JADX INFO: renamed from: f */
    public final zy1 m143329f() {
        return this.f161550n;
    }

    /* JADX INFO: renamed from: g */
    public final void m143330g() {
        m143315a();
        gs0 gs0Var = this.f161547k;
        xr0 xr0Var = this.f161537a;
        try {
            if (xr0Var instanceof C22847ym) {
                gs0Var.m136809a(((C22847ym) xr0Var).f161461b);
            } else {
                gs0Var.m136809a(xr0Var);
            }
        } catch (RuntimeException e3) {
            oo0.m139502a("MediaPeriodHolder", "Period release failed.", e3);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m143331h() {
        this.f161551o = 1000000000000L;
    }
}
