package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wy */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9060Wy extends C8088H9 {
    public static byte[] A01;
    public static String[] A02 = {"oXD3w3tUVJHNPl", "GdV70Wcz8", "", "DzmyP9XSV", "ggRTYYsXaYFY6DcFpfUTDxKOGTV0t8hM", "gCu8mLRj1GKWx9K1TPcxrUR4JUG", "r1pVudNzCyG", "yxqMOZmEiVbhC7e6Vd9eEudE3"};
    public final String A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            int i7 = (bArrCopyOfRange[i6] ^ i5) ^ 46;
            if (A02[6].length() == 27) {
                throw new RuntimeException();
            }
            A02[6] = "lZqD6G";
            bArrCopyOfRange[i6] = (byte) i7;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{53, Ascii.DC2, 10, Ascii.f52484GS, Ascii.DLE, Ascii.NAK, Ascii.CAN, 92, Ascii.f52492US, 19, Ascii.DC2, 8, Ascii.f52481EM, Ascii.DC2, 8, 92, 8, 5, Ascii.f52482FF, Ascii.f52481EM, 70, 92};
    }

    static {
        A01();
    }

    public C9060Wy(String str, C8082H3 c8082h3) {
        super(A00(0, 22, 82) + str, c8082h3, 1);
        this.A00 = str;
    }
}
