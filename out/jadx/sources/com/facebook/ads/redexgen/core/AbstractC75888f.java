package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8f */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC75888f {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{6, 6, 19, 7, -7, 6, 10, -3, -9, -7, 19, -7, Ascii.f52482FF, 8, 6, -11, 7, -5, -5, 8, -4, -18, -5, -1, -14, -20, -18, 8, -4, -19, -12, 8, -1, -18, -5, -4, -14, -8, -9};
    }

    public static String A01(C9236Zr c9236Zr) {
        return AbstractC8279KJ.A00(c9236Zr).getString(A00(0, 17, 75), null);
    }

    public static String A02(C9236Zr c9236Zr) {
        return AbstractC8279KJ.A00(c9236Zr).getString(A00(17, 22, 64), null);
    }

    public static void A04(C9236Zr c9236Zr) {
        AbstractC8279KJ.A00(c9236Zr).edit().remove(A00(17, 22, 64)).apply();
    }

    public static void A05(C9236Zr c9236Zr, String str, String str2) {
        AbstractC8279KJ.A00(c9236Zr).edit().putString(A00(17, 22, 64), str).putString(A00(0, 17, 75), str2).apply();
    }
}
