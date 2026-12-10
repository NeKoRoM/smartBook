package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ea */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7933Ea implements InterfaceC9157Ya {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public C7933Ea(long j3, long j4, C7795C3 c7795c3) {
        this.A04 = j4;
        this.A01 = c7795c3.A02;
        this.A00 = c7795c3.A00;
        if (j3 == -1) {
            this.A02 = -1L;
            this.A03 = C16907C.TIME_UNSET;
        } else {
            this.A02 = j3 - j4;
            this.A03 = A8W(j3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final long A7F() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final C7797C5 A8H(long j3) {
        if (this.A02 == -1) {
            return new C7797C5(new C7799C7(0L, this.A04));
        }
        long j4 = (((long) this.A00) * j3) / 8000000;
        long positionOffset = this.A01;
        long j5 = j4 / positionOffset;
        long positionOffset2 = this.A01;
        long jA0E = AbstractC8161IK.A0E(j5 * positionOffset2, 0L, this.A02 - ((long) this.A01));
        long j6 = this.A04 + jA0E;
        long jA8W = A8W(j6);
        C7799C7 seekPoint = new C7799C7(jA8W, j6);
        if (jA8W >= j3 || jA0E == this.A02 - ((long) this.A01)) {
            return new C7797C5(seekPoint);
        }
        long seekTimeUs = ((long) this.A01) + j6;
        long seekPosition = A8W(seekTimeUs);
        return new C7797C5(seekPoint, new C7799C7(seekPosition, seekTimeUs));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9157Ya
    public final long A8W(long j3) {
        return ((Math.max(0L, j3 - this.A04) * 1000000) * 8) / ((long) this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final boolean A9h() {
        return this.A02 != -1;
    }
}
