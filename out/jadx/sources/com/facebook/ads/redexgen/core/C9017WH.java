package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WH */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9017WH extends AbstractC71210q {
    public static byte[] A01;
    public final /* synthetic */ C9007W7 A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 30);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{95, 112, 101, 120, 103, 116, 49, 112, 117, 98, 49, 124, 112, Ascii.DEL, 112, 118, 116, 99, 49, 101, 121, 116, 120, 99, 49, 126, 102, Ascii.DEL, 49, 120, 124, 97, 99, 116, 98, 98, 120, 126, Ascii.DEL, 98, Utf8.REPLACEMENT_BYTE};
    }

    public C9017WH(C9007W7 c9007w7) {
        this.A00 = c9007w7;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0B(C9396cU c9396cU) {
        this.A00.A1V(c9396cU);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0C() {
        if (this.A00.A0G != null) {
            this.A00.A0G.AB2();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0D() {
        throw new IllegalStateException(A00(0, 41, 15));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0F(InterfaceC71200p interfaceC71200p) {
        if (this.A00.A0A != null) {
            this.A00.A0A.A0L();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71210q
    public final void A0G(C8242Jg c8242Jg) {
        this.A00.A11().A0E().A38(C8376Lu.A01(this.A00.A00), c8242Jg.A03().getErrorCode(), c8242Jg.A04());
        if (this.A00.A0G != null) {
            this.A00.A0G.ABs(c8242Jg);
        }
    }
}
