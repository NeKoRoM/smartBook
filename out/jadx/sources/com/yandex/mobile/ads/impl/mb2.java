package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes11.dex */
final class mb2 implements lq1 {

    /* JADX INFO: renamed from: a */
    private final kb2 f155436a;

    /* JADX INFO: renamed from: b */
    private final int f155437b;

    /* JADX INFO: renamed from: c */
    private final long f155438c;

    /* JADX INFO: renamed from: d */
    private final long f155439d;

    /* JADX INFO: renamed from: e */
    private final long f155440e;

    public mb2(kb2 kb2Var, int i3, long j3, long j4) {
        this.f155436a = kb2Var;
        this.f155437b = i3;
        this.f155438c = j3;
        long j5 = (j4 - j3) / ((long) kb2Var.f154575d);
        this.f155439d = j5;
        this.f155440e = m138826c(j5);
    }

    /* JADX INFO: renamed from: c */
    private long m138826c(long j3) {
        return u12.m141287a(j3 * ((long) this.f155437b), 1000000L, this.f155436a.f154574c);
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final lq1.C22016a mo133863b(long j3) {
        long j4 = (((long) this.f155436a.f154574c) * j3) / (((long) this.f155437b) * 1000000);
        long j5 = this.f155439d - 1;
        int i3 = u12.f159069a;
        long jMax = Math.max(0L, Math.min(j4, j5));
        long j6 = (((long) this.f155436a.f154575d) * jMax) + this.f155438c;
        long jM138826c = m138826c(jMax);
        nq1 nq1Var = new nq1(jM138826c, j6);
        if (jM138826c >= j3 || jMax == this.f155439d - 1) {
            return new lq1.C22016a(nq1Var, nq1Var);
        }
        long j7 = jMax + 1;
        return new lq1.C22016a(nq1Var, new nq1(m138826c(j7), (((long) this.f155436a.f154575d) * j7) + this.f155438c));
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final boolean mo133864b() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: c */
    public final long mo133865c() {
        return this.f155440e;
    }
}
