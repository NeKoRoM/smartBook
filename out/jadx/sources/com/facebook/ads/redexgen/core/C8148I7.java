package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.I7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8148I7 extends IOException {
    public static byte[] A00;
    public static String[] A01 = {"Par4AxgKHuADzZajYCYNv8eTOybwGgE2", "HOlKa3VqrZNKzXakTySiImjoYLF1tZiN", "sTSFXoUHOi5oDtfYDlzbl5cXoLl4KFeB", "BEd4Yr8LrEpTvBWaPpQjQteHmdcbjxPt", "vX3nZ4LKyiX8ravoL0WOyW1E36Z0Tdtf", "vpWWQ4wUWg0aqGuW9hPs7ZH", "ICpSMLm3FgqRzKio0CYh0", "tdB"};

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[4].charAt(17) != '0') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[7] = "DyR";
            strArr[6] = "x1HJO6sm0oZLnlsePqFvX";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 89);
            i6++;
        }
    }

    public static void A01() {
        A00 = new byte[]{32, 44, 100, 101, 107, 100, 105, Ascii.DEL, 120, 49, 76, 110, 117, 115, 110, 117, 104, 101, 60, 104, 115, 115, 60, 112, 115, 107, 60, 71, 108, 110, 117, 115, 110, 117, 104, 101, 33, 111};
    }

    static {
        A01();
    }

    public C8148I7(int i3, int i4) {
        super(A00(10, 27, 69) + i3 + A00(0, 10, 85) + i4 + A00(37, 1, 107));
    }
}
