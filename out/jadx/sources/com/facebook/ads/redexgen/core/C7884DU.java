package com.facebook.ads.redexgen.core;

import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.DU */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7884DU extends Exception {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 4);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-67, -40, -32, -29, -36, -37, -105, -21, -26, -105, -24, -20, -36, -23, -16, -105, -20, -27, -37, -36, -23, -29, -16, -32, -27, -34, -105, -28, -36, -37, -32, -40, -105, -38, -26, -37, -36, -38, -22};
    }

    public C7884DU(Throwable th) {
        super(A00(0, 39, BuildConfig.API_LEVEL), th);
    }
}
