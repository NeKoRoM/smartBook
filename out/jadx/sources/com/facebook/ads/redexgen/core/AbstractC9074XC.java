package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9074XC implements InterfaceC8064Gl {
    public int A00;
    public final long[] A01;
    public final Format[] A02;
    public final int A03;
    public final TrackGroup A04;
    public final int[] A05;

    public AbstractC9074XC(TrackGroup trackGroup, int... iArr) {
        AbstractC8120Hf.A04(iArr.length > 0);
        this.A04 = (TrackGroup) AbstractC8120Hf.A01(trackGroup);
        this.A03 = iArr.length;
        this.A02 = new Format[this.A03];
        for (int i3 = 0; i3 < i; i3++) {
            Format[] formatArr = this.A02;
            int i4 = iArr[i3];
            formatArr[i3] = trackGroup.A01(i4);
        }
        Arrays.sort(this.A02, new C8054GZ());
        this.A05 = new int[this.A03];
        for (int i5 = 0; i5 < i; i5++) {
            int[] iArr2 = this.A05;
            int i6 = trackGroup.A00(this.A02[i5]);
            iArr2[i5] = i6;
        }
        int i7 = this.A03;
        this.A01 = new long[i7];
    }

    public final boolean A00(int i3, long j3) {
        return this.A01[i3] > j3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8064Gl
    public void A5q() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8064Gl
    public final Format A7U(int i3) {
        return this.A02[i3];
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8064Gl
    public final int A7a(int i3) {
        return this.A05[i3];
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8064Gl
    public final Format A8I() {
        return this.A02[A8J()];
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8064Gl
    public final TrackGroup A8Y() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8064Gl
    public void AD5(float f3) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC9074XC abstractC9074XC = (AbstractC9074XC) obj;
        return this.A04 == abstractC9074XC.A04 && Arrays.equals(this.A05, abstractC9074XC.A05);
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            this.A00 = (System.identityHashCode(this.A04) * 31) + Arrays.hashCode(this.A05);
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8064Gl
    public final int length() {
        return this.A05.length;
    }
}
