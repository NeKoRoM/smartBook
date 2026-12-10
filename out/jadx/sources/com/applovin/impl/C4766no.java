package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.no */
/* JADX INFO: loaded from: classes14.dex */
final class C4766no {

    /* JADX INFO: renamed from: a */
    public C4536k6 f56990a;

    /* JADX INFO: renamed from: b */
    public long f56991b;

    /* JADX INFO: renamed from: c */
    public long f56992c;

    /* JADX INFO: renamed from: d */
    public long f56993d;

    /* JADX INFO: renamed from: e */
    public int f56994e;

    /* JADX INFO: renamed from: f */
    public int f56995f;

    /* JADX INFO: renamed from: m */
    public boolean f57002m;

    /* JADX INFO: renamed from: o */
    public C4729mo f57004o;

    /* JADX INFO: renamed from: q */
    public boolean f57006q;

    /* JADX INFO: renamed from: r */
    public long f57007r;

    /* JADX INFO: renamed from: s */
    public boolean f57008s;

    /* JADX INFO: renamed from: g */
    public long[] f56996g = new long[0];

    /* JADX INFO: renamed from: h */
    public int[] f56997h = new int[0];

    /* JADX INFO: renamed from: i */
    public int[] f56998i = new int[0];

    /* JADX INFO: renamed from: j */
    public int[] f56999j = new int[0];

    /* JADX INFO: renamed from: k */
    public long[] f57000k = new long[0];

    /* JADX INFO: renamed from: l */
    public boolean[] f57001l = new boolean[0];

    /* JADX INFO: renamed from: n */
    public boolean[] f57003n = new boolean[0];

    /* JADX INFO: renamed from: p */
    public final C4177ah f57005p = new C4177ah();

    /* JADX INFO: renamed from: a */
    public long m50311a(int i3) {
        return this.f57000k[i3] + ((long) this.f56999j[i3]);
    }

    /* JADX INFO: renamed from: a */
    public void m50312a() {
        this.f56994e = 0;
        this.f57007r = 0L;
        this.f57008s = false;
        this.f57002m = false;
        this.f57006q = false;
        this.f57004o = null;
    }

    /* JADX INFO: renamed from: a */
    public void m50313a(int i3, int i4) {
        this.f56994e = i3;
        this.f56995f = i4;
        if (this.f56997h.length < i3) {
            this.f56996g = new long[i3];
            this.f56997h = new int[i3];
        }
        if (this.f56998i.length < i4) {
            int i5 = (i4 * 125) / 100;
            this.f56998i = new int[i5];
            this.f56999j = new int[i5];
            this.f57000k = new long[i5];
            this.f57001l = new boolean[i5];
            this.f57003n = new boolean[i5];
        }
    }

    /* JADX INFO: renamed from: a */
    public void m50314a(C4177ah c4177ah) {
        c4177ah.m46083a(this.f57005p.m46087c(), 0, this.f57005p.m46090e());
        this.f57005p.m46093f(0);
        this.f57006q = false;
    }

    /* JADX INFO: renamed from: a */
    public void m50315a(InterfaceC4538k8 interfaceC4538k8) {
        interfaceC4538k8.mo45813d(this.f57005p.m46087c(), 0, this.f57005p.m46090e());
        this.f57005p.m46093f(0);
        this.f57006q = false;
    }

    /* JADX INFO: renamed from: b */
    public void m50316b(int i3) {
        this.f57005p.m46089d(i3);
        this.f57002m = true;
        this.f57006q = true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m50317c(int i3) {
        return this.f57002m && this.f57003n[i3];
    }
}
