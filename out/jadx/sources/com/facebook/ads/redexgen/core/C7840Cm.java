package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cm */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7840Cm {
    public final int A00;
    public final int A01;
    public final long A02;
    public final C7837Cj A03;
    public final int[] A04;
    public final int[] A05;
    public final long[] A06;
    public final long[] A07;

    public C7840Cm(C7837Cj c7837Cj, long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j3) {
        AbstractC8120Hf.A03(iArr.length == jArr2.length);
        AbstractC8120Hf.A03(jArr.length == jArr2.length);
        AbstractC8120Hf.A03(iArr2.length == jArr2.length);
        this.A03 = c7837Cj;
        this.A06 = jArr;
        this.A05 = iArr;
        this.A00 = i3;
        this.A07 = jArr2;
        this.A04 = iArr2;
        this.A02 = j3;
        this.A01 = jArr.length;
    }

    public final int A00(long j3) {
        for (int i3 = AbstractC8161IK.A0B(this.A07, j3, true, false); i3 >= 0; i3--) {
            int startIndex = this.A04[i3];
            if ((startIndex & 1) != 0) {
                return i3;
            }
        }
        return -1;
    }

    public final int A01(long j3) {
        for (int i3 = AbstractC8161IK.A0A(this.A07, j3, true, false); i3 < startIndex; i3++) {
            int startIndex = this.A04[i3];
            if ((startIndex & 1) != 0) {
                return i3;
            }
        }
        return -1;
    }
}
