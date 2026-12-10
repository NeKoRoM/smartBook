package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes14.dex */
final class j82 extends bx1 {

    /* JADX INFO: renamed from: b */
    private final ca1 f154100b;

    /* JADX INFO: renamed from: c */
    private final ca1 f154101c;

    /* JADX INFO: renamed from: d */
    private int f154102d;

    /* JADX INFO: renamed from: e */
    private boolean f154103e;

    /* JADX INFO: renamed from: f */
    private boolean f154104f;

    /* JADX INFO: renamed from: g */
    private int f154105g;

    public j82(ty1 ty1Var) {
        super(ty1Var);
        this.f154100b = new ca1(dz0.f151738a);
        this.f154101c = new ca1(4);
    }

    /* JADX INFO: renamed from: a */
    protected final boolean m137707a(long j3, ca1 ca1Var) throws ga1 {
        int iM134782t = ca1Var.m134782t();
        long jM134771i = (((long) ca1Var.m134771i()) * 1000) + j3;
        if (iM134782t == 0 && !this.f154103e) {
            ca1 ca1Var2 = new ca1(new byte[ca1Var.m134753a()]);
            ca1Var.m134758a(ca1Var2.m134762c(), 0, ca1Var.m134753a());
            C22244pg c22244pgM139790a = C22244pg.m139790a(ca1Var2);
            this.f154102d = c22244pgM139790a.f156709b;
            this.f150673a.mo136066a(new k80.C21912a().m138037e("video/avc").m138023a(c22244pgM139790a.f156713f).m138047o(c22244pgM139790a.f156710c).m138038f(c22244pgM139790a.f156711d).m138029b(c22244pgM139790a.f156712e).m138024a(c22244pgM139790a.f156708a).m138026a());
            this.f154103e = true;
            return false;
        }
        if (iM134782t != 1 || !this.f154103e) {
            return false;
        }
        int i3 = this.f154105g == 1 ? 1 : 0;
        if (!this.f154104f && i3 == 0) {
            return false;
        }
        byte[] bArrM134762c = this.f154101c.m134762c();
        bArrM134762c[0] = 0;
        bArrM134762c[1] = 0;
        bArrM134762c[2] = 0;
        int i4 = 4 - this.f154102d;
        int i5 = 0;
        while (ca1Var.m134753a() > 0) {
            ca1Var.m134758a(this.f154101c.m134762c(), i4, this.f154102d);
            this.f154101c.m134766e(0);
            int iM134786x = this.f154101c.m134786x();
            this.f154100b.m134766e(0);
            this.f150673a.mo136064a(4, this.f154100b);
            this.f150673a.mo136064a(iM134786x, ca1Var);
            i5 = i5 + 4 + iM134786x;
        }
        this.f150673a.mo136065a(jM134771i, i3, i5, 0, null);
        this.f154104f = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    protected final boolean m137708a(ca1 ca1Var) throws bx1.C21375a {
        int iM134782t = ca1Var.m134782t();
        int i3 = (iM134782t >> 4) & 15;
        int i4 = iM134782t & 15;
        if (i4 != 7) {
            throw new bx1.C21375a(C22550uc.m141386a("Video format not supported: ", i4));
        }
        this.f154105g = i3;
        return i3 != 5;
    }
}
