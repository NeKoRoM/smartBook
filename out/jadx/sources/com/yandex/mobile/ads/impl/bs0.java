package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes4.dex */
final class bs0 {

    /* JADX INFO: renamed from: a */
    private final cy1.C21439b f150620a = new cy1.C21439b();

    /* JADX INFO: renamed from: b */
    private final cy1.C21441d f150621b = new cy1.C21441d();

    /* JADX INFO: renamed from: c */
    private final InterfaceC22431sb f150622c;

    /* JADX INFO: renamed from: d */
    private final Handler f150623d;

    /* JADX INFO: renamed from: e */
    private long f150624e;

    /* JADX INFO: renamed from: f */
    private int f150625f;

    /* JADX INFO: renamed from: g */
    private boolean f150626g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private yr0 f150627h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private yr0 f150628i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private yr0 f150629j;

    /* JADX INFO: renamed from: k */
    private int f150630k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private Object f150631l;

    /* JADX INFO: renamed from: m */
    private long f150632m;

    public bs0(InterfaceC22431sb interfaceC22431sb, Handler handler) {
        this.f150622c = interfaceC22431sb;
        this.f150623d = handler;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e3  */
    @Nullable
    /* JADX INFO: renamed from: a */
    private as0 m134592a(cy1 cy1Var, yr0 yr0Var, long j3) {
        long j4;
        long j5;
        long j6;
        boolean z2;
        long j7;
        as0 as0Var = yr0Var.f161542f;
        long jM143324c = (yr0Var.m143324c() + as0Var.f150060e) - j3;
        if (!as0Var.f150062g) {
            ds0.C21498b c21498b = as0Var.f150056a;
            cy1Var.mo135134a(c21498b.f161997a, this.f150620a);
            if (!c21498b.m143605a()) {
                int iM135157d = this.f150620a.m135157d(c21498b.f162001e);
                boolean z3 = this.f150620a.m135159f(c21498b.f162001e) && this.f150620a.m135149b(c21498b.f162001e, iM135157d) == 3;
                if (iM135157d != this.f150620a.m135145a(c21498b.f162001e) && !z3) {
                    return m134593a(cy1Var, c21498b.f161997a, c21498b.f162001e, iM135157d, as0Var.f150060e, c21498b.f162000d);
                }
                Object obj = c21498b.f161997a;
                int i3 = c21498b.f162001e;
                cy1Var.mo135134a(obj, this.f150620a);
                long jM135152b = this.f150620a.m135152b(i3);
                return m134594a(cy1Var, c21498b.f161997a, jM135152b == Long.MIN_VALUE ? this.f150620a.f151189e : this.f150620a.m135155c(i3) + jM135152b, as0Var.f150060e, c21498b.f162000d);
            }
            int i4 = c21498b.f161998b;
            int iM135145a = this.f150620a.m135145a(i4);
            if (iM135145a == -1) {
                return null;
            }
            int iM135153c = this.f150620a.m135153c(i4, c21498b.f161999c);
            if (iM135153c < iM135145a) {
                return m134593a(cy1Var, c21498b.f161997a, i4, iM135153c, as0Var.f150058c, c21498b.f162000d);
            }
            long jLongValue = as0Var.f150058c;
            if (jLongValue == C16907C.TIME_UNSET) {
                cy1.C21441d c21441d = this.f150621b;
                cy1.C21439b c21439b = this.f150620a;
                Pair<Object, Long> pairM135131a = cy1Var.m135131a(c21441d, c21439b, c21439b.f151188d, C16907C.TIME_UNSET, Math.max(0L, jM143324c));
                if (pairM135131a == null) {
                    return null;
                }
                jLongValue = ((Long) pairM135131a.second).longValue();
            }
            Object obj2 = c21498b.f161997a;
            int i5 = c21498b.f161998b;
            cy1Var.mo135134a(obj2, this.f150620a);
            long jM135152b2 = this.f150620a.m135152b(i5);
            return m134594a(cy1Var, c21498b.f161997a, Math.max(jM135152b2 == Long.MIN_VALUE ? this.f150620a.f151189e : this.f150620a.m135155c(i5) + jM135152b2, jLongValue), as0Var.f150058c, c21498b.f162000d);
        }
        int iM135127a = cy1Var.m135127a(cy1Var.mo135128a(as0Var.f150056a.f161997a), this.f150620a, this.f150621b, this.f150625f, this.f150626g);
        if (iM135127a == -1) {
            return null;
        }
        int i6 = cy1Var.mo135133a(iM135127a, this.f150620a, true).f151188d;
        Object obj3 = this.f150620a.f151187c;
        obj3.getClass();
        long j8 = as0Var.f150056a.f162000d;
        long j9 = 0;
        if (cy1Var.mo135135a(i6, this.f150621b, 0L).f151215p == iM135127a) {
            Pair<Object, Long> pairM135131a2 = cy1Var.m135131a(this.f150621b, this.f150620a, i6, C16907C.TIME_UNSET, Math.max(0L, jM143324c));
            if (pairM135131a2 == null) {
                return null;
            }
            obj3 = pairM135131a2.first;
            long jLongValue2 = ((Long) pairM135131a2.second).longValue();
            yr0 yr0VarM143321b = yr0Var.m143321b();
            if (yr0VarM143321b == null || !yr0VarM143321b.f161538b.equals(obj3)) {
                j7 = this.f150624e;
                this.f150624e = 1 + j7;
            } else {
                j7 = yr0VarM143321b.f161542f.f150056a.f162000d;
            }
            j4 = jLongValue2;
            j9 = -9223372036854775807L;
            j8 = j7;
        } else {
            j4 = 0;
        }
        ds0.C21498b c21498bM134595a = m134595a(cy1Var, obj3, j4, j8, this.f150621b, this.f150620a);
        if (j9 == C16907C.TIME_UNSET || as0Var.f150058c == C16907C.TIME_UNSET) {
            j5 = j9;
            j6 = j4;
        } else {
            if (cy1Var.mo135134a(as0Var.f150056a.f161997a, this.f150620a).m135144a() > 0) {
                cy1.C21439b c21439b2 = this.f150620a;
                z2 = c21439b2.m135159f(c21439b2.m135156d());
            }
            if (c21498bM134595a.m143605a() && z2) {
                j5 = as0Var.f150058c;
                j6 = j4;
            } else if (z2) {
                j6 = as0Var.f150058c;
                j5 = j9;
            } else {
                j5 = j9;
                j6 = j4;
            }
        }
        cy1Var.mo135134a(c21498bM134595a.f161997a, this.f150620a);
        return c21498bM134595a.m143605a() ? m134593a(cy1Var, c21498bM134595a.f161997a, c21498bM134595a.f161998b, c21498bM134595a.f161999c, j5, c21498bM134595a.f162000d) : m134594a(cy1Var, c21498bM134595a.f161997a, j6, j5, c21498bM134595a.f162000d);
    }

    /* JADX INFO: renamed from: a */
    private as0 m134593a(cy1 cy1Var, Object obj, int i3, int i4, long j3, long j4) {
        ds0.C21498b c21498b = new ds0.C21498b(obj, i3, i4, j4);
        long jM135147a = cy1Var.mo135134a(obj, this.f150620a).m135147a(i3, i4);
        long jM135151b = i4 == this.f150620a.m135157d(i3) ? this.f150620a.m135151b() : 0L;
        return new as0(c21498b, (jM135147a == C16907C.TIME_UNSET || jM135151b < jM135147a) ? jM135151b : Math.max(0L, jM135147a - 1), j3, C16907C.TIME_UNSET, jM135147a, this.f150620a.m135159f(i3), false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX INFO: renamed from: a */
    private as0 m134594a(cy1 cy1Var, Object obj, long j3, long j4, long j5) {
        boolean z2;
        boolean z3;
        long jM135152b;
        long jMax;
        cy1Var.mo135134a(obj, this.f150620a);
        int iM135146a = this.f150620a.m135146a(j3);
        if (iM135146a == -1) {
            if (this.f150620a.m135144a() > 0) {
                cy1.C21439b c21439b = this.f150620a;
                z2 = c21439b.m135159f(c21439b.m135156d());
            }
        } else {
            if (this.f150620a.m135159f(iM135146a)) {
                long jM135152b2 = this.f150620a.m135152b(iM135146a);
                cy1.C21439b c21439b2 = this.f150620a;
                if (jM135152b2 == c21439b2.f151189e && c21439b2.m135158e(iM135146a)) {
                    iM135146a = -1;
                }
            }
        }
        ds0.C21498b c21498b = new ds0.C21498b(iM135146a, j5, obj);
        boolean z4 = !c21498b.m143605a() && iM135146a == -1;
        if (c21498b.m143605a() || iM135146a != -1) {
            z3 = false;
        } else {
            if (cy1Var.mo135135a(cy1Var.mo135134a(obj, this.f150620a).f151188d, this.f150621b, 0L).f151216q == cy1Var.mo135128a(obj)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        boolean zM134599a = m134599a(cy1Var, c21498b, z4);
        boolean z5 = iM135146a != -1 && this.f150620a.m135159f(iM135146a);
        if (iM135146a != -1) {
            jM135152b = this.f150620a.m135152b(iM135146a);
        } else {
            jM135152b = z2 ? this.f150620a.f151189e : -9223372036854775807L;
        }
        long j6 = (jM135152b == C16907C.TIME_UNSET || jM135152b == Long.MIN_VALUE) ? this.f150620a.f151189e : jM135152b;
        if (j6 == C16907C.TIME_UNSET || j3 < j6) {
            jMax = j3;
        } else {
            jMax = Math.max(0L, j6 - ((long) ((zM134599a || !z2) ? 1 : 0)));
        }
        return new as0(c21498b, jMax, j4, jM135152b, j6, z5, z4, z3, zM134599a);
    }

    /* JADX INFO: renamed from: a */
    private static ds0.C21498b m134595a(cy1 cy1Var, Object obj, long j3, long j4, cy1.C21441d c21441d, cy1.C21439b c21439b) {
        Object obj2 = obj;
        cy1Var.mo135134a(obj, c21439b);
        cy1Var.mo135135a(c21439b.f151188d, c21441d, 0L);
        int iMo135128a = cy1Var.mo135128a(obj);
        while (c21439b.f151189e == 0 && c21439b.m135144a() > 0 && c21439b.m135159f(c21439b.m135156d()) && c21439b.m135150b(0L) == -1) {
            int i3 = iMo135128a + 1;
            if (iMo135128a >= c21441d.f151216q) {
                break;
            }
            cy1Var.mo135133a(i3, c21439b, true);
            obj2 = c21439b.f151187c;
            obj2.getClass();
            iMo135128a = i3;
        }
        cy1Var.mo135134a(obj2, c21439b);
        int iM135150b = c21439b.m135150b(j3);
        if (iM135150b == -1) {
            return new ds0.C21498b(c21439b.m135146a(j3), j4, obj2);
        }
        return new ds0.C21498b(obj2, iM135150b, c21439b.m135157d(iM135150b), j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m134597a(yf0.C22831a c22831a, ds0.C21498b c21498b) {
        this.f150622c.mo139686a(c22831a.m143227a(), c21498b);
    }

    /* JADX INFO: renamed from: a */
    private boolean m134598a(cy1 cy1Var) {
        yr0 yr0VarM143321b = this.f150627h;
        if (yr0VarM143321b == null) {
            return true;
        }
        int iMo135128a = cy1Var.mo135128a(yr0VarM143321b.f161538b);
        while (true) {
            iMo135128a = cy1Var.m135127a(iMo135128a, this.f150620a, this.f150621b, this.f150625f, this.f150626g);
            while (yr0VarM143321b.m143321b() != null && !yr0VarM143321b.f161542f.f150062g) {
                yr0VarM143321b = yr0VarM143321b.m143321b();
            }
            yr0 yr0VarM143321b2 = yr0VarM143321b.m143321b();
            if (iMo135128a == -1 || yr0VarM143321b2 == null || cy1Var.mo135128a(yr0VarM143321b2.f161538b) != iMo135128a) {
                break;
            }
            yr0VarM143321b = yr0VarM143321b2;
        }
        boolean zM134611a = m134611a(yr0VarM143321b);
        yr0VarM143321b.f161542f = m134602a(cy1Var, yr0VarM143321b.f161542f);
        return !zM134611a;
    }

    /* JADX INFO: renamed from: a */
    private boolean m134599a(cy1 cy1Var, ds0.C21498b c21498b, boolean z2) {
        int iMo135128a = cy1Var.mo135128a(c21498b.f161997a);
        return !cy1Var.mo135135a(cy1Var.mo135133a(iMo135128a, this.f150620a, false).f151188d, this.f150621b, 0L).f151209j && cy1Var.m135127a(iMo135128a, this.f150620a, this.f150621b, this.f150625f, this.f150626g) == -1 && z2;
    }

    /* JADX INFO: renamed from: g */
    private void m134600g() {
        int i3 = yf0.f161414d;
        final yf0.C22831a c22831a = new yf0.C22831a();
        for (yr0 yr0VarM143321b = this.f150627h; yr0VarM143321b != null; yr0VarM143321b = yr0VarM143321b.m143321b()) {
            c22831a.m142412b(yr0VarM143321b.f161542f.f150056a);
        }
        yr0 yr0Var = this.f150628i;
        final ds0.C21498b c21498b = yr0Var == null ? null : yr0Var.f161542f.f150056a;
        this.f150623d.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ri2
            @Override // java.lang.Runnable
            public final void run() {
                this.f157766b.m134597a(c22831a, c21498b);
            }
        });
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final as0 m134601a(long j3, yb1 yb1Var) {
        yr0 yr0Var = this.f150629j;
        if (yr0Var != null) {
            return m134592a(yb1Var.f161356a, yr0Var, j3);
        }
        cy1 cy1Var = yb1Var.f161356a;
        ds0.C21498b c21498b = yb1Var.f161357b;
        long j4 = yb1Var.f161358c;
        long j5 = yb1Var.f161373r;
        cy1Var.mo135134a(c21498b.f161997a, this.f150620a);
        return c21498b.m143605a() ? m134593a(cy1Var, c21498b.f161997a, c21498b.f161998b, c21498b.f161999c, j4, c21498b.f162000d) : m134594a(cy1Var, c21498b.f161997a, j5, j4, c21498b.f162000d);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    /* JADX INFO: renamed from: a */
    public final as0 m134602a(cy1 cy1Var, as0 as0Var) {
        boolean z2;
        long jM135147a;
        long j3;
        int i3;
        boolean zM135159f;
        int i4;
        ds0.C21498b c21498b = as0Var.f150056a;
        boolean z3 = !c21498b.m143605a() && c21498b.f162001e == -1;
        if (c21498b.m143605a() || c21498b.f162001e != -1) {
            z2 = false;
        } else {
            if (cy1Var.mo135135a(cy1Var.mo135134a(c21498b.f161997a, this.f150620a).f151188d, this.f150621b, 0L).f151216q == cy1Var.mo135128a(c21498b.f161997a)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        boolean zM134599a = m134599a(cy1Var, c21498b, z3);
        cy1Var.mo135134a(as0Var.f150056a.f161997a, this.f150620a);
        long jM135152b = (c21498b.m143605a() || (i4 = c21498b.f162001e) == -1) ? -9223372036854775807L : this.f150620a.m135152b(i4);
        if (!c21498b.m143605a()) {
            if (jM135152b == C16907C.TIME_UNSET || jM135152b == Long.MIN_VALUE) {
                jM135147a = this.f150620a.f151189e;
            } else {
                j3 = jM135152b;
            }
            if (c21498b.m143605a()) {
                zM135159f = this.f150620a.m135159f(c21498b.f161998b);
            } else {
                i3 = c21498b.f162001e;
                if (i3 == -1 && this.f150620a.m135159f(i3)) {
                    zM135159f = true;
                } else {
                    zM135159f = false;
                }
            }
            return new as0(c21498b, as0Var.f150057b, as0Var.f150058c, jM135152b, j3, zM135159f, z3, z2, zM134599a);
        }
        jM135147a = this.f150620a.m135147a(c21498b.f161998b, c21498b.f161999c);
        j3 = jM135147a;
        if (c21498b.m143605a()) {
            zM135159f = this.f150620a.m135159f(c21498b.f161998b);
        } else {
            i3 = c21498b.f162001e;
            if (i3 == -1) {
                zM135159f = false;
            } else {
                zM135159f = false;
            }
        }
        return new as0(c21498b, as0Var.f150057b, as0Var.f150058c, jM135152b, j3, zM135159f, z3, z2, zM134599a);
    }

    /* JADX INFO: renamed from: a */
    public final ds0.C21498b m134603a(cy1 cy1Var, Object obj, long j3) {
        long j4;
        int iMo135128a;
        Object obj2 = obj;
        int i3 = cy1Var.mo135134a(obj2, this.f150620a).f151188d;
        Object obj3 = this.f150631l;
        if (obj3 == null || (iMo135128a = cy1Var.mo135128a(obj3)) == -1 || cy1Var.mo135133a(iMo135128a, this.f150620a, false).f151188d != i3) {
            yr0 yr0VarM143321b = this.f150627h;
            while (true) {
                if (yr0VarM143321b == null) {
                    yr0 yr0VarM143321b2 = this.f150627h;
                    while (true) {
                        if (yr0VarM143321b2 == null) {
                            j4 = this.f150624e;
                            this.f150624e = 1 + j4;
                            if (this.f150627h != null) {
                                break;
                            }
                            this.f150631l = obj2;
                            this.f150632m = j4;
                            break;
                        }
                        int iMo135128a2 = cy1Var.mo135128a(yr0VarM143321b2.f161538b);
                        if (iMo135128a2 != -1 && cy1Var.mo135133a(iMo135128a2, this.f150620a, false).f151188d == i3) {
                            j4 = yr0VarM143321b2.f161542f.f150056a.f162000d;
                            break;
                        }
                        yr0VarM143321b2 = yr0VarM143321b2.m143321b();
                    }
                } else {
                    if (yr0VarM143321b.f161538b.equals(obj2)) {
                        j4 = yr0VarM143321b.f161542f.f150056a.f162000d;
                        break;
                    }
                    yr0VarM143321b = yr0VarM143321b.m143321b();
                }
            }
        } else {
            j4 = this.f150632m;
        }
        long j5 = j4;
        cy1Var.mo135134a(obj2, this.f150620a);
        cy1Var.mo135135a(this.f150620a.f151188d, this.f150621b, 0L);
        boolean z2 = false;
        for (int iMo135128a3 = cy1Var.mo135128a(obj); iMo135128a3 >= this.f150621b.f151215p; iMo135128a3--) {
            cy1Var.mo135133a(iMo135128a3, this.f150620a, true);
            boolean z3 = this.f150620a.m135144a() > 0;
            z2 |= z3;
            cy1.C21439b c21439b = this.f150620a;
            if (c21439b.m135150b(c21439b.f151189e) != -1) {
                obj2 = this.f150620a.f151187c;
                obj2.getClass();
            }
            if (z2 && (!z3 || this.f150620a.f151189e != 0)) {
                break;
            }
        }
        return m134595a(cy1Var, obj2, j3, j5, this.f150621b, this.f150620a);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final yr0 m134604a() {
        yr0 yr0Var = this.f150627h;
        if (yr0Var == null) {
            return null;
        }
        if (yr0Var == this.f150628i) {
            this.f150628i = yr0Var.m143321b();
        }
        this.f150627h.m143330g();
        int i3 = this.f150630k - 1;
        this.f150630k = i3;
        if (i3 == 0) {
            this.f150629j = null;
            yr0 yr0Var2 = this.f150627h;
            this.f150631l = yr0Var2.f161538b;
            this.f150632m = yr0Var2.f161542f.f150056a.f162000d;
        }
        this.f150627h = this.f150627h.m143321b();
        m134600g();
        return this.f150627h;
    }

    /* JADX INFO: renamed from: a */
    public final yr0 m134605a(oi1[] oi1VarArr, yy1 yy1Var, InterfaceC22307qb interfaceC22307qb, gs0 gs0Var, as0 as0Var, zy1 zy1Var) {
        yr0 yr0Var = this.f150629j;
        yr0 yr0Var2 = new yr0(oi1VarArr, yr0Var == null ? 1000000000000L : (yr0Var.m143324c() + this.f150629j.f161542f.f150060e) - as0Var.f150057b, yy1Var, interfaceC22307qb, gs0Var, as0Var, zy1Var);
        yr0 yr0Var3 = this.f150629j;
        if (yr0Var3 != null) {
            yr0Var3.m143319a(yr0Var2);
        } else {
            this.f150627h = yr0Var2;
            this.f150628i = yr0Var2;
        }
        this.f150631l = null;
        this.f150629j = yr0Var2;
        this.f150630k++;
        m134600g();
        return yr0Var2;
    }

    /* JADX INFO: renamed from: a */
    public final void m134606a(long j3) {
        yr0 yr0Var = this.f150629j;
        if (yr0Var != null) {
            yr0Var.m143323b(j3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134607a(cy1 cy1Var, int i3) {
        this.f150625f = i3;
        return m134598a(cy1Var);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134608a(cy1 cy1Var, long j3, long j4) {
        as0 as0VarM134602a;
        yr0 yr0VarM143321b = this.f150627h;
        yr0 yr0Var = null;
        while (yr0VarM143321b != null) {
            as0 as0Var = yr0VarM143321b.f161542f;
            if (yr0Var == null) {
                as0VarM134602a = m134602a(cy1Var, as0Var);
            } else {
                as0 as0VarM134592a = m134592a(cy1Var, yr0Var, j3);
                if (as0VarM134592a == null) {
                    return !m134611a(yr0Var);
                }
                if (as0Var.f150057b != as0VarM134592a.f150057b || !as0Var.f150056a.equals(as0VarM134592a.f150056a)) {
                    return !m134611a(yr0Var);
                }
                as0VarM134602a = as0VarM134592a;
            }
            long j5 = as0Var.f150058c;
            as0 as0Var2 = j5 == as0VarM134602a.f150058c ? as0VarM134602a : new as0(as0VarM134602a.f150056a, as0VarM134602a.f150057b, j5, as0VarM134602a.f150059d, as0VarM134602a.f150060e, as0VarM134602a.f150061f, as0VarM134602a.f150062g, as0VarM134602a.f150063h, as0VarM134602a.f150064i);
            yr0VarM143321b.f161542f = as0Var2;
            long j6 = as0Var.f150060e;
            long j7 = as0VarM134602a.f150060e;
            if (j6 != C16907C.TIME_UNSET && j6 != j7) {
                xr0 xr0Var = yr0VarM143321b.f161537a;
                if (xr0Var instanceof C22847ym) {
                    long j8 = as0Var2.f150059d;
                    if (j8 == C16907C.TIME_UNSET) {
                        j8 = Long.MIN_VALUE;
                    }
                    ((C22847ym) xr0Var).m143266a(j8);
                }
                long j9 = as0VarM134602a.f150060e;
                return (m134611a(yr0VarM143321b) || (yr0VarM143321b == this.f150628i && !yr0VarM143321b.f161542f.f150061f && ((j4 > Long.MIN_VALUE ? 1 : (j4 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j4 > ((j9 > C16907C.TIME_UNSET ? 1 : (j9 == C16907C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : yr0VarM143321b.m143327d(j9)) ? 1 : (j4 == ((j9 > C16907C.TIME_UNSET ? 1 : (j9 == C16907C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : yr0VarM143321b.m143327d(j9)) ? 0 : -1)) >= 0))) ? false : true;
            }
            yr0Var = yr0VarM143321b;
            yr0VarM143321b = yr0VarM143321b.m143321b();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134609a(cy1 cy1Var, boolean z2) {
        this.f150626g = z2;
        return m134598a(cy1Var);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134610a(xr0 xr0Var) {
        yr0 yr0Var = this.f150629j;
        return yr0Var != null && yr0Var.f161537a == xr0Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134611a(yr0 yr0Var) {
        if (yr0Var == null) {
            throw new IllegalStateException();
        }
        boolean z2 = false;
        if (yr0Var.equals(this.f150629j)) {
            return false;
        }
        this.f150629j = yr0Var;
        while (yr0Var.m143321b() != null) {
            yr0Var = yr0Var.m143321b();
            if (yr0Var == this.f150628i) {
                this.f150628i = this.f150627h;
                z2 = true;
            }
            yr0Var.m143330g();
            this.f150630k--;
        }
        this.f150629j.m143319a((yr0) null);
        m134600g();
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public final yr0 m134612b() {
        yr0 yr0Var = this.f150628i;
        if (yr0Var == null || yr0Var.m143321b() == null) {
            throw new IllegalStateException();
        }
        this.f150628i = this.f150628i.m143321b();
        m134600g();
        return this.f150628i;
    }

    /* JADX INFO: renamed from: c */
    public final void m134613c() {
        if (this.f150630k == 0) {
            return;
        }
        yr0 yr0VarM143321b = this.f150627h;
        if (yr0VarM143321b == null) {
            throw new IllegalStateException();
        }
        this.f150631l = yr0VarM143321b.f161538b;
        this.f150632m = yr0VarM143321b.f161542f.f150056a.f162000d;
        while (yr0VarM143321b != null) {
            yr0VarM143321b.m143330g();
            yr0VarM143321b = yr0VarM143321b.m143321b();
        }
        this.f150627h = null;
        this.f150629j = null;
        this.f150628i = null;
        this.f150630k = 0;
        m134600g();
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final yr0 m134614d() {
        return this.f150629j;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final yr0 m134615e() {
        return this.f150627h;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final yr0 m134616f() {
        return this.f150628i;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m134617h() {
        yr0 yr0Var = this.f150629j;
        return yr0Var == null || (!yr0Var.f161542f.f150064i && yr0Var.f161540d && ((!yr0Var.f161541e || yr0Var.f161537a.getBufferedPositionUs() == Long.MIN_VALUE) && this.f150629j.f161542f.f150060e != C16907C.TIME_UNSET && this.f150630k < 100));
    }
}
