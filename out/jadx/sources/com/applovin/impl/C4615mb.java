package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.mb */
/* JADX INFO: loaded from: classes8.dex */
final class C4615mb implements InterfaceC4586lj {

    /* JADX INFO: renamed from: a */
    private final long f56282a;

    /* JADX INFO: renamed from: b */
    private final C4871qc f56283b;

    /* JADX INFO: renamed from: c */
    private final C4871qc f56284c;

    /* JADX INFO: renamed from: d */
    private long f56285d;

    public C4615mb(long j3, long j4, long j5) {
        this.f56285d = j3;
        this.f56282a = j5;
        C4871qc c4871qc = new C4871qc();
        this.f56283b = c4871qc;
        C4871qc c4871qc2 = new C4871qc();
        this.f56284c = c4871qc2;
        c4871qc.m50835a(0L);
        c4871qc2.m50835a(j4);
    }

    @Override // com.applovin.impl.InterfaceC4586lj
    /* JADX INFO: renamed from: a */
    public long mo47396a(long j3) {
        return this.f56283b.m50834a(AbstractC5288xp.m53916a(this.f56284c, j3, true, true));
    }

    /* JADX INFO: renamed from: a */
    public void m49684a(long j3, long j4) {
        if (m49685c(j3)) {
            return;
        }
        this.f56283b.m50835a(j3);
        this.f56284c.m50835a(j4);
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public InterfaceC4476ij.a mo47397b(long j3) {
        int iM53916a = AbstractC5288xp.m53916a(this.f56283b, j3, true, true);
        C4549kj c4549kj = new C4549kj(this.f56283b.m50834a(iM53916a), this.f56284c.m50834a(iM53916a));
        if (c4549kj.f55886a == j3 || iM53916a == this.f56283b.m50833a() - 1) {
            return new InterfaceC4476ij.a(c4549kj);
        }
        int i3 = iM53916a + 1;
        return new InterfaceC4476ij.a(c4549kj, new C4549kj(this.f56283b.m50834a(i3), this.f56284c.m50834a(i3)));
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public boolean mo47398b() {
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4586lj
    /* JADX INFO: renamed from: c */
    public long mo47399c() {
        return this.f56282a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m49685c(long j3) {
        C4871qc c4871qc = this.f56283b;
        return j3 - c4871qc.m50834a(c4871qc.m50833a() - 1) < 100000;
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: d */
    public long mo47400d() {
        return this.f56285d;
    }

    /* JADX INFO: renamed from: d */
    void m49686d(long j3) {
        this.f56285d = j3;
    }
}
