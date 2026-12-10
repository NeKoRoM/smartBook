package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes2.dex */
public final class pv1 implements i40 {

    /* JADX INFO: renamed from: b */
    private final long f156983b;

    /* JADX INFO: renamed from: c */
    private final i40 f156984c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pv1$a */
    /* JADX INFO: loaded from: classes5.dex */
    final class C22275a implements lq1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ lq1 f156985a;

        C22275a(lq1 lq1Var) {
            this.f156985a = lq1Var;
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: b */
        public final lq1.C22016a mo133863b(long j3) {
            lq1.C22016a c22016aMo133863b = this.f156985a.mo133863b(j3);
            nq1 nq1Var = c22016aMo133863b.f155212a;
            long j4 = nq1Var.f155987a;
            long j5 = nq1Var.f155988b;
            long j6 = pv1.this.f156983b;
            nq1 nq1Var2 = new nq1(j4, j5 + j6);
            nq1 nq1Var3 = c22016aMo133863b.f155213b;
            return new lq1.C22016a(nq1Var2, new nq1(nq1Var3.f155987a, nq1Var3.f155988b + j6));
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: b */
        public final boolean mo133864b() {
            return this.f156985a.mo133864b();
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: c */
        public final long mo133865c() {
            return this.f156985a.mo133865c();
        }
    }

    public pv1(long j3, i40 i40Var) {
        this.f156983b = j3;
        this.f156984c = i40Var;
    }

    @Override // com.yandex.mobile.ads.impl.i40
    /* JADX INFO: renamed from: a */
    public final ty1 mo135627a(int i3, int i4) {
        return this.f156984c.mo135627a(i3, i4);
    }

    @Override // com.yandex.mobile.ads.impl.i40
    /* JADX INFO: renamed from: a */
    public final void mo135628a() {
        this.f156984c.mo135628a();
    }

    @Override // com.yandex.mobile.ads.impl.i40
    /* JADX INFO: renamed from: a */
    public final void mo135629a(lq1 lq1Var) {
        this.f156984c.mo135629a(new C22275a(lq1Var));
    }
}
