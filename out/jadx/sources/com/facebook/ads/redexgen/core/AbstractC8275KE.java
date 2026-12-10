package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8275KE {
    public static byte[] A00;
    public static final AtomicReference<String> A01;
    public static final AtomicReference<String> A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A00 = new byte[]{Ascii.f52492US, 34, 59, 52, 62, 52, 56, 62, 52, 57, 61, 52, 52, 58, 52, 61, 60, 34, 111, 120, 106, 126, Ascii.f52493VT, 69, 64, 74, 83, 123, 72, 75, 67, 67, 77, 74, 67, Ascii.f52493VT, 114, 60, 57, 51, 42, 2, 46, 36, 51, 62, 111, 44, 109, 102, 119, 116, 108, 113, 104, 92, 98, 103, 112, 92, 96, 108, 110, 110, 108, 109, 37, 57, 57, 61, 62, 119, 98, 98, 42, Utf8.REPLACEMENT_BYTE, 44, 61, 37, 104, 62, 99, 43, 44, 46, 40, 47, 34, 34, 38, 99, 46, 34, 32, 81, 77, 77, 73, 74, 3, Ascii.SYN, Ascii.SYN, 78, 78, 78, Ascii.f52483FS, 74, Ascii.ETB, 95, 88, 90, 92, 91, 86, 86, 82, Ascii.ETB, 90, 86, 84, Ascii.f52490SO, Ascii.f52490SO, Ascii.f52490SO};
    }

    static {
        A09();
        A01 = new AtomicReference<>();
        A02 = new AtomicReference<>();
    }

    public static String A01(C75317j c75317j) {
        return A05(c75317j) + A00(47, 19, 53);
    }

    public static String A02(C75317j c75317j) {
        String loggingEndpointPrefix = C8187Im.A0V(c75317j);
        StringBuilder sbAppend = new StringBuilder().append(A07(c75317j, loggingEndpointPrefix));
        String loggingEndpointPrefix2 = A00(22, 14, 18);
        return sbAppend.append(loggingEndpointPrefix2).toString();
    }

    public static String A03(C75317j c75317j) {
        return A05(c75317j) + A00(1, 21, 59);
    }

    public static String A04(C75317j c75317j) {
        String syncEndpointPrefix = C8187Im.A0W(c75317j);
        StringBuilder sbAppend = new StringBuilder().append(A07(c75317j, syncEndpointPrefix));
        String syncEndpointPrefix2 = A00(36, 11, 107);
        return sbAppend.append(syncEndpointPrefix2).toString();
    }

    public static String A05(C75317j c75317j) {
        String str = A01.get();
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String urlOverride = A00(66, 28, 123);
        return A06(c75317j, urlOverride);
    }

    public static String A06(C75317j c75317j, String str) {
        String string;
        String strA8d = c75317j.A04().A8d();
        Locale locale = Locale.US;
        if (TextUtils.isEmpty(strA8d)) {
            string = A00(0, 0, 61);
        } else {
            StringBuilder sb = new StringBuilder();
            String prefix = A00(0, 1, 7);
            string = sb.append(prefix).append(strA8d).toString();
        }
        String prefix2 = String.format(locale, str, string);
        return prefix2;
    }

    public static String A07(C75317j c75317j, String str) {
        String str2 = A02.get();
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String urlOverride = A00(94, 26, 15);
        return A08(A06(c75317j, urlOverride), str);
    }

    public static String A08(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str.replace(A00(120, 3, 79), str2);
    }
}
