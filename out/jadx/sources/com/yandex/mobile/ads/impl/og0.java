package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes4.dex */
final class og0 implements oq1 {

    /* JADX INFO: renamed from: a */
    private final long f156302a;

    /* JADX INFO: renamed from: b */
    private final qo0 f156303b;

    /* JADX INFO: renamed from: c */
    private final qo0 f156304c;

    /* JADX INFO: renamed from: d */
    private long f156305d;

    public og0(long j3, long j4, long j5) {
        this.f156305d = j3;
        this.f156302a = j5;
        qo0 qo0Var = new qo0();
        this.f156303b = qo0Var;
        qo0 qo0Var2 = new qo0();
        this.f156304c = qo0Var2;
        qo0Var.m140106a(0L);
        qo0Var2.m140106a(j4);
    }

    @Override // com.yandex.mobile.ads.impl.oq1
    /* JADX INFO: renamed from: a */
    public final long mo135682a() {
        return this.f156302a;
    }

    @Override // com.yandex.mobile.ads.impl.oq1
    /* JADX INFO: renamed from: a */
    public final long mo135683a(long j3) {
        return this.f156303b.m140105a(u12.m141281a(this.f156304c, j3));
    }

    /* JADX INFO: renamed from: a */
    public final void m139430a(long j3, long j4) {
        if (m139431c(j3)) {
            return;
        }
        this.f156303b.m140106a(j3);
        this.f156304c.m140106a(j4);
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final lq1.C22016a mo133863b(long j3) {
        int iM141281a = u12.m141281a(this.f156303b, j3);
        long jM140105a = this.f156303b.m140105a(iM141281a);
        nq1 nq1Var = new nq1(jM140105a, this.f156304c.m140105a(iM141281a));
        if (jM140105a == j3 || iM141281a == this.f156303b.m140104a() - 1) {
            return new lq1.C22016a(nq1Var, nq1Var);
        }
        int i3 = iM141281a + 1;
        return new lq1.C22016a(nq1Var, new nq1(this.f156303b.m140105a(i3), this.f156304c.m140105a(i3)));
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final boolean mo133864b() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: c */
    public final long mo133865c() {
        return this.f156305d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m139431c(long j3) {
        qo0 qo0Var = this.f156303b;
        return j3 - qo0Var.m140105a(qo0Var.m140104a() - 1) < 100000;
    }

    /* JADX INFO: renamed from: d */
    final void m139432d(long j3) {
        this.f156305d = j3;
    }
}
