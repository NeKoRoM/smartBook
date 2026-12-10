package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.UB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8888UB extends AbstractRunnableC8294KY {
    public static byte[] A02;
    public final /* synthetic */ C8597PT A00;
    public final /* synthetic */ C76339O A01;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-103, -52, -67, -67, -68, -55, -64, -59, -66, 119, -64, -59, -69, -68, -67, -64, -59, -64, -53, -68, -61, -48};
    }

    public C8888UB(C8597PT c8597pt, C76339O c76339o) {
        this.A00 = c8597pt;
        this.A01 = c76339o;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (this.A00.A0D.getState() == EnumC8735Rh.A02 && this.A00.A0D.getCurrentPositionInMillis() == A00()) {
            this.A00.A0I(A00(0, 22, 47));
        }
    }
}
