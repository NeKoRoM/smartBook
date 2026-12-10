package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.D2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7856D2 extends AbstractC9074XC {
    public float A00;
    public int A01;
    public int A02;
    public long A03;
    public final float A04;
    public final float A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final InterfaceC8073Gu A0A;
    public final InterfaceC8123Hi A0B;

    public C7856D2(TrackGroup trackGroup, int[] iArr, InterfaceC8073Gu interfaceC8073Gu, long j3, long j4, long j5, float f3, float f4, long j6, InterfaceC8123Hi interfaceC8123Hi) {
        super(trackGroup, iArr);
        this.A0A = interfaceC8073Gu;
        this.A07 = j3 * 1000;
        this.A06 = j4 * 1000;
        this.A08 = 1000 * j5;
        this.A04 = f3;
        this.A05 = f4;
        this.A09 = j6;
        this.A0B = interfaceC8123Hi;
        this.A00 = 1.0f;
        this.A01 = 1;
        this.A03 = C16907C.TIME_UNSET;
        this.A02 = A00(Long.MIN_VALUE);
    }

    private int A00(long j3) {
        long jA6V = (long) (this.A0A.A6V() * this.A04);
        int i3 = 0;
        for (int i4 = 0; i4 < super.A03; i4++) {
            if (j3 == Long.MIN_VALUE || !A00(i4, j3)) {
                if (Math.round(A7U(i4).A04 * this.A00) <= jA6V) {
                    return i4;
                }
                i3 = i4;
            }
        }
        return i3;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9074XC, com.facebook.ads.redexgen.core.InterfaceC8064Gl
    public final void A5q() {
        this.A03 = C16907C.TIME_UNSET;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8064Gl
    public final int A8J() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9074XC, com.facebook.ads.redexgen.core.InterfaceC8064Gl
    public final void AD5(float f3) {
        this.A00 = f3;
    }
}
