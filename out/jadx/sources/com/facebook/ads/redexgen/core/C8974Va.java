package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Va */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8974Va implements InterfaceC8488Ni {
    public static byte[] A01;
    public final /* synthetic */ C8972VY A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 66);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-17, -19, -33, -20, -39, -36, -17, -32, -32, -33, -20, -33, -34, -39, -35, -26, -29, -35, -27, -39, -29, -37, -36, -39, -33, -14, -18, -33, -20, -24, -37, -26, -39, -24, -37, -16, -29, -31, -37, -18, -29, -23, -24};
    }

    public C8974Va(C8972VY c8972vy) {
        this.A00 = c8972vy;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8488Ni
    public final void ABX() {
        this.A00.A0G();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8488Ni
    public final void ACs() {
        this.A00.A0H(A00(0, 43, 56));
    }
}
