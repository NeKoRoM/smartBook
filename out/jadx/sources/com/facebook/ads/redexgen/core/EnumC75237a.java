package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7a */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC75237a {
    A03,
    A04,
    A0I,
    A0B,
    A0D,
    A05,
    A0A,
    A07,
    A0L,
    A0E,
    A0F,
    A02,
    A06,
    A08,
    A0J,
    A0M,
    A0H,
    A09,
    A0G,
    A0K,
    A0C;

    public static byte[] A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{1, Ascii.DC2, Ascii.DC2, 1, Ascii.f52481EM, -77, -64, -64, -67, -74, -78, -65, -13, 10, 5, -10, -56, -51, -58, -41, -70, -69, -71, -62, -73, -56, -69, -70, -3, 8, Ascii.f52490SO, -5, 5, -2, -80, -67, -67, -70, -67, -77, -58, -77, -79, -61, -62, -81, -80, -70, -77, -7, -1, 2, -12, 7, -80, -75, -69, -18, -13, -7, -22, -9, -8, -22, -24, -7, -18, -12, -13, -97, -94, -95, -102, Ascii.NAK, Ascii.SYN, Ascii.NAK, Ascii.f52482FF, -28, -21, -30, -30, 10, Ascii.f52489SI, 3, 0, Ascii.f52480CR, -85, -100, -98, -90, -100, -94, -96, -82, -93, -86, -83, -81, -44, -39, -48, -59, -42, -63, -46, -2, -9, -14, -8, -9, Ascii.SYN, Ascii.f52489SI, 9, 4, 9, -5, -2, -10, -11, -13, 4, -10};
    }

    static {
        A01();
    }
}
