package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tb */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8852Tb extends AbstractRunnableC8294KY {
    public static byte[] A01;
    public final /* synthetic */ C76459a A00;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{Ascii.f52493VT, 52, 57, 56, 50, 125, 51, 56, 43, 56, 47, 125, 46, 41, 60, 47, 41, 56, 57, 125, 45, 49, 60, 36, 52, 51, 58};
    }

    public C8852Tb(C76459a c76459a) {
        this.A00 = c76459a;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (!this.A00.A0E) {
            this.A00.A0M(A00(0, 27, 77));
        }
    }
}
