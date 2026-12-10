package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tw */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8873Tw extends AbstractRunnableC8294KY {
    public static byte[] A02;
    public final /* synthetic */ C7676A6 A00;
    public final /* synthetic */ C76339O A01;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{98, 85, 70, 70, 69, 82, 73, 78, 71, 0, 73, 78, 68, 69, 70, 73, 78, 73, 84, 69, 76, 89};
    }

    public C8873Tw(C7676A6 c7676a6, C76339O c76339o) {
        this.A00 = c7676a6;
        this.A01 = c76339o;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (this.A00.A0Z.getState() == EnumC8735Rh.A02 && this.A00.A0Z.getCurrentPositionInMillis() == A00()) {
            this.A00.A0X.AE0(A00(0, 22, 86));
        }
    }
}
