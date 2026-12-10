package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tx */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8874Tx extends AbstractRunnableC8294KY {
    public static byte[] A01;
    public final /* synthetic */ C7676A6 A00;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 122);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-20, -1, -6, -5, 5, -74, Ascii.f52480CR, -9, 9, -74, 4, -5, Ascii.f52482FF, -5, 8, -74, 6, 8, -5, 6, -9, 8, -5, -6};
    }

    public C8874Tx(C7676A6 c7676a6) {
        this.A00 = c7676a6;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (!this.A00.A0S) {
            this.A00.A0X.AE0(A00(0, 24, 28));
        }
    }
}
