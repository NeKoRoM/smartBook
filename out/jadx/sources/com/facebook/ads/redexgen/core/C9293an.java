package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.an */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9293an implements InterfaceC732348 {
    public static byte[] A01;
    public final /* synthetic */ C7980FL A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-10, 0, -9};
    }

    public C9293an(C7980FL c7980fl) {
        this.A00 = c7980fl;
    }

    private final void A02(C732449 c732449) {
        throw new NullPointerException(A00(0, 3, 40));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC732348
    public final void ABl(C732449 c732449) {
        A02(c732449);
        throw null;
    }
}
