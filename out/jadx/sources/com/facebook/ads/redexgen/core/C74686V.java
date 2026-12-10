package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6V */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74686V {
    public static byte[] A00;
    public static String[] A01 = {"OKQe8hXRO9IjIcE", "fZKFXGCnlijKRnd4C4GIjN8U9jomZ", "zd2g3FUlSdy4niS", "DQ1eYrU0vgUbRV2buV2T3UhVrDT8jNOj", "Q6rIf3Izbhrm2WD", "9gkLXGbOvBYKsW5YBwzKkub2Nn3K8ZPa", "2O7yMssiHcBFdM45gqp1TjJS", "Fkq1E5"};

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[3].charAt(10) == 'G') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[2] = "GMwx2CjIRojg5Fd";
            strArr[4] = "kdR397QSXvrHcnb";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 100);
            i6++;
        }
    }

    public static void A02() {
        A00 = new byte[]{74, 92, 119, 77, 80, 92, 90, 73, 91, Ascii.CAN, Ascii.DC4, Ascii.SYN, 85, Ascii.f52484GS, Ascii.SUB, Ascii.CAN, Ascii.f52488RS, Ascii.f52481EM, Ascii.DC4, Ascii.DC4, Ascii.DLE, 85, Ascii.SUB, Ascii.f52492US, 8, 85, Ascii.DC2, Ascii.NAK, Ascii.f52489SI, Ascii.f52488RS, 9, Ascii.NAK, Ascii.SUB, Ascii.ETB, 85, Ascii.f52481EM, Ascii.f52489SI, Ascii.f52488RS, 3, Ascii.f52489SI, 9, Ascii.SUB, 8};
    }

    static {
        A02();
    }

    public static SharedPreferences A00(C75317j c75317j) {
        return c75317j.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(9, 34, 31), c75317j), 0);
    }

    public final String A03(C75317j c75317j) {
        return A00(c75317j).getString(A01(0, 9, 76), null);
    }

    public final void A04(C75317j c75317j, String str) {
        SharedPreferences btSP = A00(c75317j);
        btSP.edit().putString(A01(0, 9, 76), str).apply();
    }
}
