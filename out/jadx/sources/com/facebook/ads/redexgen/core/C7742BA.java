package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.BA */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7742BA extends AbstractC8799Sj {
    public static byte[] A01;
    public final /* synthetic */ C8597PT A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 95);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{107, 103, 101, 120, 100, 109, 124, 109, 108};
    }

    public C7742BA(C8597PT c8597pt) {
        this.A00 = c8597pt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A03(C76369R c76369r) {
        this.A00.A07();
        this.A00.A0B.AE1(A00(0, 9, 87), this.A00.A04(this.A00.A0D.getDuration()));
    }
}
