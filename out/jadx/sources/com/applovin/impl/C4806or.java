package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.or */
/* JADX INFO: loaded from: classes5.dex */
final class C4806or implements InterfaceC4476ij {

    /* JADX INFO: renamed from: a */
    private final C4732mr f57307a;

    /* JADX INFO: renamed from: b */
    private final int f57308b;

    /* JADX INFO: renamed from: c */
    private final long f57309c;

    /* JADX INFO: renamed from: d */
    private final long f57310d;

    /* JADX INFO: renamed from: e */
    private final long f57311e;

    public C4806or(C4732mr c4732mr, int i3, long j3, long j4) {
        this.f57307a = c4732mr;
        this.f57308b = i3;
        this.f57309c = j3;
        long j5 = (j4 - j3) / ((long) c4732mr.f56818e);
        this.f57310d = j5;
        this.f57311e = m50617c(j5);
    }

    /* JADX INFO: renamed from: c */
    private long m50617c(long j3) {
        return AbstractC5288xp.m53977c(j3 * ((long) this.f57308b), 1000000L, this.f57307a.f56816c);
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public InterfaceC4476ij.a mo47397b(long j3) {
        long jM53964b = AbstractC5288xp.m53964b((((long) this.f57307a.f56816c) * j3) / (((long) this.f57308b) * 1000000), 0L, this.f57310d - 1);
        long j4 = this.f57309c + (((long) this.f57307a.f56818e) * jM53964b);
        long jM50617c = m50617c(jM53964b);
        C4549kj c4549kj = new C4549kj(jM50617c, j4);
        if (jM50617c >= j3 || jM53964b == this.f57310d - 1) {
            return new InterfaceC4476ij.a(c4549kj);
        }
        long j5 = jM53964b + 1;
        return new InterfaceC4476ij.a(c4549kj, new C4549kj(m50617c(j5), this.f57309c + (((long) this.f57307a.f56818e) * j5)));
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public boolean mo47398b() {
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: d */
    public long mo47400d() {
        return this.f57311e;
    }
}
