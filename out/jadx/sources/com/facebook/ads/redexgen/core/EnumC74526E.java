package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6E */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC74526E {
    A08,
    A04,
    A02,
    A06,
    A07,
    A05,
    A03,
    A09;

    public static byte[] A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 122);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{10, Ascii.f52489SI, Ascii.CAN, Ascii.f52493VT, 9, Ascii.SUB, -32, -51, -32, -6, -17, -32, -18, -17, 57, 53, 39, 52, -54, -53, -37, -61, -55, -49, 41, Ascii.f52483FS, Ascii.f52484GS, 35, Ascii.f52483FS, Ascii.SUB, 43, 32, 38, 37, 39, Ascii.f52481EM, 38, 42, Ascii.f52484GS, Ascii.ETB, Ascii.f52481EM, Ascii.f52483FS, 17, 10, Ascii.ESC, Ascii.f52490SO, Ascii.f52480CR, 40, Ascii.f52481EM, Ascii.ESC, Ascii.f52490SO, Ascii.f52489SI, Ascii.f52483FS, Ascii.f52492US, Ascii.DLE, Ascii.f52488RS, Ascii.f52492US};
    }

    static {
        A01();
    }
}
