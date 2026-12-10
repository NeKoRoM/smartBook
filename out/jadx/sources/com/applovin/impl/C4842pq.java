package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.pq */
/* JADX INFO: loaded from: classes5.dex */
final class C4842pq implements InterfaceC4586lj {

    /* JADX INFO: renamed from: a */
    private final long[] f57412a;

    /* JADX INFO: renamed from: b */
    private final long[] f57413b;

    /* JADX INFO: renamed from: c */
    private final long f57414c;

    /* JADX INFO: renamed from: d */
    private final long f57415d;

    private C4842pq(long[] jArr, long[] jArr2, long j3, long j4) {
        this.f57412a = jArr;
        this.f57413b = jArr2;
        this.f57414c = j3;
        this.f57415d = j4;
    }

    /* JADX INFO: renamed from: a */
    public static C4842pq m50725a(long j3, long j4, AbstractC5093sf.a aVar, C4177ah c4177ah) {
        int iM46111w;
        c4177ah.m46095g(10);
        int iM46098j = c4177ah.m46098j();
        if (iM46098j <= 0) {
            return null;
        }
        int i3 = aVar.f58705d;
        long jM53977c = AbstractC5288xp.m53977c(iM46098j, ((long) (i3 >= 32000 ? 1152 : 576)) * 1000000, i3);
        int iM46074C = c4177ah.m46074C();
        int iM46074C2 = c4177ah.m46074C();
        int iM46074C3 = c4177ah.m46074C();
        c4177ah.m46095g(2);
        long j5 = j4 + ((long) aVar.f58704c);
        long[] jArr = new long[iM46074C];
        long[] jArr2 = new long[iM46074C];
        int i4 = 0;
        long j6 = j4;
        while (i4 < iM46074C) {
            int i5 = iM46074C2;
            long j7 = j5;
            jArr[i4] = (((long) i4) * jM53977c) / ((long) iM46074C);
            jArr2[i4] = Math.max(j6, j7);
            if (iM46074C3 == 1) {
                iM46111w = c4177ah.m46111w();
            } else if (iM46074C3 == 2) {
                iM46111w = c4177ah.m46074C();
            } else if (iM46074C3 == 3) {
                iM46111w = c4177ah.m46114z();
            } else {
                if (iM46074C3 != 4) {
                    return null;
                }
                iM46111w = c4177ah.m46072A();
            }
            j6 += (long) (iM46111w * i5);
            i4++;
            j5 = j7;
            iM46074C2 = i5;
        }
        if (j3 != -1 && j3 != j6) {
            AbstractC4791oc.m50452d("VbriSeeker", "VBRI data size mismatch: " + j3 + ", " + j6);
        }
        return new C4842pq(jArr, jArr2, jM53977c, j6);
    }

    @Override // com.applovin.impl.InterfaceC4586lj
    /* JADX INFO: renamed from: a */
    public long mo47396a(long j3) {
        return this.f57412a[AbstractC5288xp.m53961b(this.f57413b, j3, true, true)];
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public InterfaceC4476ij.a mo47397b(long j3) {
        int iM53961b = AbstractC5288xp.m53961b(this.f57412a, j3, true, true);
        C4549kj c4549kj = new C4549kj(this.f57412a[iM53961b], this.f57413b[iM53961b]);
        if (c4549kj.f55886a >= j3 || iM53961b == this.f57412a.length - 1) {
            return new InterfaceC4476ij.a(c4549kj);
        }
        int i3 = iM53961b + 1;
        return new InterfaceC4476ij.a(c4549kj, new C4549kj(this.f57412a[i3], this.f57413b[i3]));
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public boolean mo47398b() {
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4586lj
    /* JADX INFO: renamed from: c */
    public long mo47399c() {
        return this.f57415d;
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: d */
    public long mo47400d() {
        return this.f57414c;
    }
}
