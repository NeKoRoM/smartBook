package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GX */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8052GX {
    public static byte[] A00;
    public static final Pattern A01;
    public static final Pattern A02;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{43, Ascii.ETB, 99, 94, 86, 67, 69, 82, 67, 66, 6, 113, 99, 100, 112, 114, 114, 8, 6, 97, 73, 82, 6, Ascii.f52489SI, 58, 45, 60, 58, 49, 43, 62, 56, 58, 44, Ascii.DEL, 50, 42, 44, 43, Ascii.DEL, 58, 49, 59, Ascii.DEL, 40, 54, 43, 55, Ascii.DEL, 122, 35, 81, 37, 53, 52, 47, 62, 83, 83, 91, 7, 114, 82, 85, 81, 82, 68, 95, 97, -48, -124, -128, 0, 104, 122, 125, 105, 107, 107, Ascii.ETB, Ascii.ETB, Ascii.f52492US, 67, 54, Ascii.SYN, 17, Ascii.NAK, Ascii.SYN, 0, Ascii.ESC};
    }

    static {
        A03();
        A01 = Pattern.compile(A02(52, 16, 42));
        A02 = Pattern.compile(A02(68, 22, InterfaceC13347c3.d.b.f99517h));
    }

    public static float A00(String str) throws NumberFormatException {
        if (str.endsWith(A02(0, 1, 95))) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException(A02(23, 27, 14));
    }

    public static long A01(String str) throws NumberFormatException {
        long j3 = 0;
        String[] strArrA0m = AbstractC8161IK.A0m(str, A02(50, 2, 46));
        for (String str2 : AbstractC8161IK.A0l(strArrA0m[0], A02(1, 1, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES))) {
            long value = Long.parseLong(str2);
            j3 = (60 * j3) + value;
        }
        long j4 = j3 * 1000;
        if (strArrA0m.length == 2) {
            long value2 = Long.parseLong(strArrA0m[1]);
            j4 += value2;
        }
        return 1000 * j4;
    }

    public static void A04(C8145I4 c8145i4) throws C8013Fu {
        String strA0P = c8145i4.A0P();
        if (strA0P != null && A02.matcher(strA0P).matches()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        String line = A02(2, 21, 119);
        throw new C8013Fu(sb.append(line).append(strA0P).toString());
    }
}
