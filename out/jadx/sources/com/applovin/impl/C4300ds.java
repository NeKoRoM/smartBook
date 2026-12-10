package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.ds */
/* JADX INFO: loaded from: classes9.dex */
final class C4300ds implements InterfaceC4586lj {

    /* JADX INFO: renamed from: a */
    private final long f54045a;

    /* JADX INFO: renamed from: b */
    private final int f54046b;

    /* JADX INFO: renamed from: c */
    private final long f54047c;

    /* JADX INFO: renamed from: d */
    private final long f54048d;

    /* JADX INFO: renamed from: e */
    private final long f54049e;

    /* JADX INFO: renamed from: f */
    private final long[] f54050f;

    private C4300ds(long j3, int i3, long j4) {
        this(j3, i3, j4, -1L, null);
    }

    private C4300ds(long j3, int i3, long j4, long j5, long[] jArr) {
        this.f54045a = j3;
        this.f54046b = i3;
        this.f54047c = j4;
        this.f54050f = jArr;
        this.f54048d = j5;
        this.f54049e = j5 != -1 ? j3 + j5 : -1L;
    }

    /* JADX INFO: renamed from: a */
    private long m47394a(int i3) {
        return (this.f54047c * ((long) i3)) / 100;
    }

    /* JADX INFO: renamed from: a */
    public static C4300ds m47395a(long j3, long j4, AbstractC5093sf.a aVar, C4177ah c4177ah) {
        int iM46072A;
        int i3 = aVar.f58708g;
        int i4 = aVar.f58705d;
        int iM46098j = c4177ah.m46098j();
        if ((iM46098j & 1) != 1 || (iM46072A = c4177ah.m46072A()) == 0) {
            return null;
        }
        long jM53977c = AbstractC5288xp.m53977c(iM46072A, ((long) i3) * 1000000, i4);
        if ((iM46098j & 6) != 6) {
            return new C4300ds(j4, aVar.f58704c, jM53977c);
        }
        long jM46113y = c4177ah.m46113y();
        long[] jArr = new long[100];
        for (int i5 = 0; i5 < 100; i5++) {
            jArr[i5] = c4177ah.m46111w();
        }
        if (j3 != -1) {
            long j5 = j4 + jM46113y;
            if (j3 != j5) {
                AbstractC4791oc.m50452d("XingSeeker", "XING data size mismatch: " + j3 + ", " + j5);
            }
        }
        return new C4300ds(j4, aVar.f58704c, jM53977c, jM46113y, jArr);
    }

    @Override // com.applovin.impl.InterfaceC4586lj
    /* JADX INFO: renamed from: a */
    public long mo47396a(long j3) {
        long j4 = j3 - this.f54045a;
        if (!mo47398b() || j4 <= this.f54046b) {
            return 0L;
        }
        long[] jArr = (long[]) AbstractC4198b1.m46368b(this.f54050f);
        double d3 = (j4 * 256.0d) / this.f54048d;
        int iM53961b = AbstractC5288xp.m53961b(jArr, (long) d3, true, true);
        long jM47394a = m47394a(iM53961b);
        long j5 = jArr[iM53961b];
        int i3 = iM53961b + 1;
        long jM47394a2 = m47394a(i3);
        long j6 = iM53961b == 99 ? 256L : jArr[i3];
        return jM47394a + Math.round((j5 == j6 ? 0.0d : (d3 - j5) / (j6 - j5)) * (jM47394a2 - jM47394a));
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public InterfaceC4476ij.a mo47397b(long j3) {
        if (!mo47398b()) {
            return new InterfaceC4476ij.a(new C4549kj(0L, this.f54045a + ((long) this.f54046b)));
        }
        long jM53964b = AbstractC5288xp.m53964b(j3, 0L, this.f54047c);
        double d3 = (jM53964b * 100.0d) / this.f54047c;
        double d4 = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 100.0d) {
                d4 = 256.0d;
            } else {
                int i3 = (int) d3;
                long[] jArr = (long[]) AbstractC4198b1.m46368b(this.f54050f);
                double d5 = jArr[i3];
                d4 = d5 + ((d3 - ((double) i3)) * ((i3 == 99 ? 256.0d : jArr[i3 + 1]) - d5));
            }
        }
        return new InterfaceC4476ij.a(new C4549kj(jM53964b, this.f54045a + AbstractC5288xp.m53964b(Math.round((d4 / 256.0d) * this.f54048d), this.f54046b, this.f54048d - 1)));
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public boolean mo47398b() {
        return this.f54050f != null;
    }

    @Override // com.applovin.impl.InterfaceC4586lj
    /* JADX INFO: renamed from: c */
    public long mo47399c() {
        return this.f54049e;
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: d */
    public long mo47400d() {
        return this.f54047c;
    }
}
