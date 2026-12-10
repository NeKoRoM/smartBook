package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ha */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8115Ha {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{36, 55, 46, Ascii.f52488RS, 43, 36, 45, -41, -22, -31, -47, -28, -41, -42, -37, -28};
    }

    public static long A00(InterfaceC8114HZ interfaceC8114HZ) {
        return interfaceC8114HZ.A6B(A02(0, 7, 127), -1L);
    }

    public static Uri A01(InterfaceC8114HZ interfaceC8114HZ) {
        String strA6D = interfaceC8114HZ.A6D(A02(7, 9, 50), null);
        if (strA6D == null) {
            return null;
        }
        return Uri.parse(strA6D);
    }

    public static void A04(C8116Hb c8116Hb) {
        c8116Hb.A01(A02(7, 9, 50));
    }

    public static void A05(C8116Hb c8116Hb, long j3) {
        c8116Hb.A02(A02(0, 7, 127), j3);
    }

    public static void A06(C8116Hb c8116Hb, Uri uri) {
        c8116Hb.A03(A02(7, 9, 50), uri.toString());
    }
}
