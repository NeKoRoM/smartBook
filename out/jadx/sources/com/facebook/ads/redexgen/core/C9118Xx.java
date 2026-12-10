package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xx */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9118Xx implements InterfaceC7865DB {
    public static byte[] A03;
    public InterfaceC7801C9 A00;
    public C8157IG A01;
    public boolean A02;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 48);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{39, 54, 54, 42, 47, 37, 39, 50, 47, 41, 40, 105, 62, 107, 53, 37, 50, 35, 117, 115};
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7865DB
    public final void A4n(C8145I4 c8145i4) {
        if (!this.A02) {
            if (this.A01.A05() == C16907C.TIME_UNSET) {
                return;
            }
            this.A00.A69(Format.A02(null, A00(0, 20, 118), this.A01.A05()));
            this.A02 = true;
        }
        int iA04 = c8145i4.A04();
        this.A00.AFv(c8145i4, iA04);
        this.A00.AFw(this.A01.A04(), 1, iA04, 0, null);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7865DB
    public final void A9F(C8157IG c8157ig, InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        this.A01 = c8157ig;
        c7871dh.A05();
        this.A00 = interfaceC7791Bz.AHA(c7871dh.A03(), 4);
        this.A00.A69(Format.A0B(c7871dh.A04(), A00(0, 20, 118), null, -1, null));
    }
}
