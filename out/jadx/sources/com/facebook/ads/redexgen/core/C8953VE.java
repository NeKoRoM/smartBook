package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8953VE implements InterfaceC8336LG {
    public static byte[] A01;
    public final /* synthetic */ C8949VA A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 116);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{69, 81, 80, 75, 71, 72, 77, 71, 79};
    }

    public C8953VE(C8949VA c8949va) {
        this.A00 = c8949va;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8336LG
    public final void ABb() {
        if (!this.A00.A0C && !this.A00.A0B) {
            this.A00.A0U(false, A00(0, 9, 80));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8336LG
    public final void ADF(float f3) {
    }
}
