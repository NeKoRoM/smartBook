package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
final class e02 {

    /* JADX INFO: renamed from: d */
    private boolean f151780d;

    /* JADX INFO: renamed from: e */
    private boolean f151781e;

    /* JADX INFO: renamed from: f */
    private boolean f151782f;

    /* JADX INFO: renamed from: a */
    private final int f151777a = 112800;

    /* JADX INFO: renamed from: b */
    private final jy1 f151778b = new jy1(0);

    /* JADX INFO: renamed from: g */
    private long f151783g = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: h */
    private long f151784h = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: i */
    private long f151785i = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: c */
    private final ca1 f151779c = new ca1();

    e02() {
    }

    /* JADX INFO: renamed from: a */
    public final int m135622a(C21435cx c21435cx, od1 od1Var, int i3) throws IOException {
        if (i3 <= 0) {
            this.f151779c.m134757a(u12.f159074f);
            this.f151780d = true;
            c21435cx.mo135108c();
            return 0;
        }
        boolean z2 = this.f151782f;
        long j3 = C16907C.TIME_UNSET;
        if (!z2) {
            long jMo135102b = c21435cx.mo135102b();
            int iMin = (int) Math.min(this.f151777a, jMo135102b);
            long j4 = jMo135102b - ((long) iMin);
            if (c21435cx.mo135097a() != j4) {
                od1Var.f156251a = j4;
                return 1;
            }
            this.f151779c.m134761c(iMin);
            c21435cx.mo135108c();
            c21435cx.mo135105b(this.f151779c.m134762c(), 0, iMin, false);
            ca1 ca1Var = this.f151779c;
            int iM134763d = ca1Var.m134763d();
            int iM134765e = ca1Var.m134765e();
            for (int i4 = iM134765e - 188; i4 >= iM134763d; i4--) {
                byte[] bArrM134762c = ca1Var.m134762c();
                int i5 = 0;
                for (int i6 = -4; i6 <= 4; i6++) {
                    int i7 = (i6 * 188) + i4;
                    if (i7 >= iM134763d && i7 < iM134765e && bArrM134762c[i7] == 71) {
                        i5++;
                        if (i5 == 5) {
                            long jM136871a = h02.m136871a(i4, i3, ca1Var);
                            if (jM136871a == C16907C.TIME_UNSET) {
                                break;
                            }
                            j3 = jM136871a;
                            break;
                        }
                    } else {
                        i5 = 0;
                    }
                }
            }
            this.f151784h = j3;
            this.f151782f = true;
            return 0;
        }
        if (this.f151784h == C16907C.TIME_UNSET) {
            this.f151779c.m134757a(u12.f159074f);
            this.f151780d = true;
            c21435cx.mo135108c();
            return 0;
        }
        if (this.f151781e) {
            long j5 = this.f151783g;
            if (j5 == C16907C.TIME_UNSET) {
                this.f151779c.m134757a(u12.f159074f);
                this.f151780d = true;
                c21435cx.mo135108c();
                return 0;
            }
            long jM137878b = this.f151778b.m137878b(this.f151784h) - this.f151778b.m137878b(j5);
            this.f151785i = jM137878b;
            if (jM137878b < 0) {
                oo0.m139506d("TsDurationReader", "Invalid duration: " + this.f151785i + ". Using TIME_UNSET instead.");
                this.f151785i = C16907C.TIME_UNSET;
            }
            this.f151779c.m134757a(u12.f159074f);
            this.f151780d = true;
            c21435cx.mo135108c();
            return 0;
        }
        int iMin2 = (int) Math.min(this.f151777a, c21435cx.mo135102b());
        long j6 = 0;
        if (c21435cx.mo135097a() != j6) {
            od1Var.f156251a = j6;
            return 1;
        }
        this.f151779c.m134761c(iMin2);
        c21435cx.mo135108c();
        c21435cx.mo135105b(this.f151779c.m134762c(), 0, iMin2, false);
        ca1 ca1Var2 = this.f151779c;
        int iM134765e2 = ca1Var2.m134765e();
        for (int iM134763d2 = ca1Var2.m134763d(); iM134763d2 < iM134765e2; iM134763d2++) {
            if (ca1Var2.m134762c()[iM134763d2] == 71) {
                long jM136871a2 = h02.m136871a(iM134763d2, i3, ca1Var2);
                if (jM136871a2 != C16907C.TIME_UNSET) {
                    j3 = jM136871a2;
                    break;
                }
            }
        }
        this.f151783g = j3;
        this.f151781e = true;
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final long m135623a() {
        return this.f151785i;
    }

    /* JADX INFO: renamed from: b */
    public final jy1 m135624b() {
        return this.f151778b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m135625c() {
        return this.f151780d;
    }
}
