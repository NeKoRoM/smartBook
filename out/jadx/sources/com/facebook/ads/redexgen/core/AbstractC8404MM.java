package com.facebook.ads.redexgen.core;

import android.app.Activity;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.MM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8404MM {
    public static byte[] A00;
    public static String[] A01 = {"fNLd7n7EkFNgLvt4vtbAtkfYXAQTEPRW", "T28d5tP6PdXMoXHWEuFSx", "qUncBokoif621v1GQ7gcKknRgizXPQsv", "IkdBxGtQCWxg3d0UA", "tTLCQWoYBdse5ixamGS9HTw2k7WXO8kY", "MyXxcbJBNTQUhn8S7mcX9rM3djOk", "ymwmgwOSW636xClV84tW2WEHiZAMdx7v", "xCAHRx5Y4"};

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = bArrCopyOfRange[i6];
            String[] strArr = A01;
            if (strArr[7].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            A01[0] = "dZQs1GEaNPWr5rijC2ubsciPbAft3PPF";
            bArrCopyOfRange[i6] = (byte) ((b3 - i5) - 117);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ascii.f52489SI, Ascii.f52480CR, Ascii.SYN, Ascii.f52480CR, Ascii.SUB, 17, Ascii.f52493VT};
    }

    static {
        A01();
    }

    public static void A02(Activity activity, int i3, C9237Zs c9237Zs) {
        try {
            activity.setRequestedOrientation(i3);
        } catch (IllegalStateException e3) {
            c9237Zs.A07().AAS(A00(0, 7, 51), AbstractC75628E.A0H, new C75638F(e3));
        }
    }
}
