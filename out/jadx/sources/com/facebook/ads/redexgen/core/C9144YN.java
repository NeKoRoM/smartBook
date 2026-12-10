package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9144YN implements InterfaceC7844Cq, InterfaceC7798C6 {
    public long A00 = -1;
    public long A01 = -1;
    public long[] A02;
    public long[] A03;
    public final /* synthetic */ C9143YM A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final C7797C5 A8H(long j3) {
        int iA0B = AbstractC8161IK.A0B(this.A02, this.A04.A04(j3), true, true);
        long jA03 = this.A04.A03(this.A02[iA0B]);
        C7799C7 c7799c7 = new C7799C7(jA03, this.A00 + this.A03[iA0B]);
        return (jA03 >= j3 || iA0B == this.A02.length - 1) ? new C7797C5(c7799c7) : new C7797C5(c7799c7, new C7799C7(this.A04.A03(this.A02[iA0B + 1]), this.A00 + this.A03[iA0B + 1]));
    }

    public C9144YN(C9143YM c9143ym) {
        this.A04 = c9143ym;
    }

    public final void A00(long j3) {
        this.A00 = j3;
    }

    public final void A01(C8145I4 c8145i4) {
        c8145i4.A0Z(1);
        int length = c8145i4.A0G();
        int i3 = length / 18;
        this.A02 = new long[i3];
        this.A03 = new long[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            this.A02[i4] = c8145i4.A0L();
            this.A03[i4] = c8145i4.A0L();
            c8145i4.A0Z(2);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7844Cq
    public final InterfaceC7798C6 A58() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final long A7F() {
        return this.A04.A01.A01();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final boolean A9h() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7844Cq
    public final long AEl(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (this.A01 < 0) {
            return -1L;
        }
        long result = -(this.A01 + 2);
        this.A01 = -1L;
        return result;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7844Cq
    public final long AGy(long j3) {
        long jA04 = this.A04.A04(j3);
        long granule = this.A02[AbstractC8161IK.A0B(this.A02, jA04, true, true)];
        this.A01 = granule;
        return jA04;
    }
}
