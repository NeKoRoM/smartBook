package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gm */
/* JADX INFO: loaded from: classes11.dex */
final class C21679gm {

    /* JADX INFO: renamed from: a */
    protected final ty1 f152840a;

    /* JADX INFO: renamed from: b */
    private final int f152841b;

    /* JADX INFO: renamed from: c */
    private final int f152842c;

    /* JADX INFO: renamed from: d */
    private final long f152843d;

    /* JADX INFO: renamed from: e */
    private final int f152844e;

    /* JADX INFO: renamed from: f */
    private int f152845f;

    /* JADX INFO: renamed from: g */
    private int f152846g;

    /* JADX INFO: renamed from: h */
    private int f152847h;

    /* JADX INFO: renamed from: i */
    private int f152848i;

    /* JADX INFO: renamed from: j */
    private int f152849j;

    /* JADX INFO: renamed from: k */
    private long[] f152850k;

    /* JADX INFO: renamed from: l */
    private int[] f152851l;

    public C21679gm(int i3, int i4, long j3, int i5, ty1 ty1Var) {
        boolean z2 = true;
        if (i4 != 1 && i4 != 2) {
            z2 = false;
        }
        C21988le.m138531a(z2);
        this.f152843d = j3;
        this.f152844e = i5;
        this.f152840a = ty1Var;
        this.f152841b = m136749a(i3, i4 == 2 ? 1667497984 : 1651965952);
        this.f152842c = i4 == 2 ? m136749a(i3, 1650720768) : -1;
        this.f152850k = new long[512];
        this.f152851l = new int[512];
    }

    /* JADX INFO: renamed from: a */
    private static int m136749a(int i3, int i4) {
        return (((i3 % 10) + 48) << 8) | ((i3 / 10) + 48) | i4;
    }

    /* JADX INFO: renamed from: a */
    public final void m136750a() {
        this.f152850k = Arrays.copyOf(this.f152850k, this.f152849j);
        this.f152851l = Arrays.copyOf(this.f152851l, this.f152849j);
    }

    /* JADX INFO: renamed from: a */
    public final void m136751a(long j3) {
        if (this.f152849j == this.f152851l.length) {
            long[] jArr = this.f152850k;
            this.f152850k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f152851l;
            this.f152851l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f152850k;
        int i3 = this.f152849j;
        jArr2[i3] = j3;
        this.f152851l[i3] = this.f152848i;
        this.f152849j = i3 + 1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m136752a(int i3) {
        return this.f152841b == i3 || this.f152842c == i3;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m136753a(C21435cx c21435cx) throws IOException {
        int i3 = this.f152846g;
        int iMo136067b = i3 - this.f152840a.mo136067b(c21435cx, i3, false);
        this.f152846g = iMo136067b;
        boolean z2 = iMo136067b == 0;
        if (z2) {
            if (this.f152845f > 0) {
                ty1 ty1Var = this.f152840a;
                int i4 = this.f152847h;
                ty1Var.mo136065a((this.f152843d * ((long) i4)) / ((long) this.f152844e), Arrays.binarySearch(this.f152851l, i4) >= 0 ? 1 : 0, this.f152845f, 0, null);
            }
            this.f152847h++;
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public final lq1.C22016a m136754b(long j3) {
        long j4 = 1;
        int i3 = (int) (j3 / ((this.f152843d * j4) / ((long) this.f152844e)));
        int iM141284a = u12.m141284a(this.f152851l, i3, true, true);
        int[] iArr = this.f152851l;
        int i4 = iArr[iM141284a];
        if (i4 == i3) {
            nq1 nq1Var = new nq1(((this.f152843d * j4) / ((long) this.f152844e)) * ((long) i4), this.f152850k[iM141284a]);
            return new lq1.C22016a(nq1Var, nq1Var);
        }
        long j5 = i4;
        long j6 = (this.f152843d * j4) / ((long) this.f152844e);
        long[] jArr = this.f152850k;
        nq1 nq1Var2 = new nq1(j5 * j6, jArr[iM141284a]);
        int i5 = iM141284a + 1;
        return i5 < jArr.length ? new lq1.C22016a(nq1Var2, new nq1(j6 * ((long) iArr[i5]), jArr[i5])) : new lq1.C22016a(nq1Var2, nq1Var2);
    }

    /* JADX INFO: renamed from: b */
    public final void m136755b() {
        this.f152848i++;
    }

    /* JADX INFO: renamed from: b */
    public final void m136756b(int i3) {
        this.f152845f = i3;
        this.f152846g = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m136757c(long j3) {
        if (this.f152849j == 0) {
            this.f152847h = 0;
        } else {
            this.f152847h = this.f152851l[u12.m141308b(this.f152850k, j3, true)];
        }
    }
}
