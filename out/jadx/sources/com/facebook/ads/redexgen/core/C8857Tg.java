package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tg */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8857Tg extends AbstractRunnableC8294KY {
    public static byte[] A01;
    public final /* synthetic */ C76459a A00;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{103, 88, 85, 84, 94, 17, 70, 80, 66, 17, 95, 84, 71, 84, 67, 17, 65, 67, 84, 65, 80, 67, 84, 85};
    }

    public C8857Tg(C76459a c76459a) {
        this.A00 = c76459a;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (!this.A00.A0D) {
            this.A00.A0M(A00(0, 24, 24));
        }
    }
}
