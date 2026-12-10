package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6i */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74816i {
    public static int A00;
    public static int A01;
    public static int A02;
    public static int A03;
    public static int A04;
    public static int A05;
    public static int A06;
    public static int A07;
    public static byte[] A08;
    public static final String A09;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A08 = new byte[]{-47, -17, -15, -10, -13, -82, -14, -9, 1, -7, -82, -12, -17, -9, -6, 3, 0, -13, -68, -72, -42, -40, -35, -38, -107, -39, -34, -24, -32, -107, -24, -22, -40, -40, -38, -24, -24, -93, -7, Ascii.ETB, Ascii.f52481EM, Ascii.f52488RS, Ascii.ESC, -42, Ascii.SUB, 37, 45, 36, 34, 37, Ascii.ETB, Ascii.SUB, -42, Ascii.f52483FS, Ascii.ETB, Ascii.f52492US, 34, 43, 40, Ascii.ESC, -28, -80, -50, -48, -43, -46, -115, -43, -42, -31, -101, -63, -33, -31, -26, -29, -98, -21, -25, -15, -15, -84, 19, Ascii.SYN, 17, Ascii.NAK, 36, Ascii.ETB, 19, 38, Ascii.ESC, 40, Ascii.ETB, 17, 37, Ascii.ESC, 44, Ascii.ETB, 17, Ascii.DC4, 43, 38, Ascii.ETB, 37, -33, -30, -35, -31, -16, -29, -33, -14, -25, -12, -29, -35, -14, -9, -18, -29, Ascii.f52484GS, 32, Ascii.ESC, 34, 43, 46, 41, Ascii.f52484GS, 48, Ascii.ESC, 48, 53, 44, 33, -10, -7, -12, 7, -6, 6, 10, -6, 8, 9, -12, -2, -7, 67, 86, 86, 71, 79, 82, 86, Ascii.f52488RS, Ascii.f52483FS, Ascii.f52488RS, 35, 32, Utf8.REPLACEMENT_BYTE, 61, Utf8.REPLACEMENT_BYTE, 68, 65, 59, Utf8.REPLACEMENT_BYTE, 75, 74, 80, 65, 84, 80, -35, -40, -32, -29, -20, -23, -36, -42, -23, -36, -40, -22, -26, -27, Ascii.ETB, Ascii.ESC, Ascii.f52489SI, Ascii.NAK, 19, Ascii.f52483FS, Ascii.f52492US, 17, Ascii.DC4, Ascii.f52489SI, 36, Ascii.f52481EM, Ascii.f52484GS, Ascii.NAK, 70, 67, 61};
    }

    static {
        A01();
        A09 = C74816i.class.getSimpleName();
        A05 = AbstractC75628E.A0o;
        A06 = AbstractC75628E.A0s;
        A02 = AbstractC75628E.A0l;
        A01 = AbstractC75628E.A0k;
        A03 = AbstractC75628E.A0m;
        A00 = AbstractC75628E.A0i;
        A04 = AbstractC75628E.A0n;
        A07 = AbstractC75628E.A0t;
    }

    public static void A02(C75317j c75317j, C74716Y c74716y, int i3, String str, long j3) {
        if (!A06(c75317j)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 85), c74716y.A01);
            jSONObject.put(A00(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 13, 46), c74716y.A02);
            if (j3 > 0) {
                jSONObject.put(A00(191, 9, 73), C8376Lu.A06(System.currentTimeMillis() - j3));
            }
            C75638F c75638f = new C75638F(str);
            c75638f.A07(jSONObject);
            c75638f.A05(1);
            c75317j.A07().AA1(A00(154, 5, 84), i3, c75638f);
        } catch (Throwable deLogException) {
            c75317j.A07().A3y(deLogException);
        }
    }

    public static void A03(C75317j c75317j, C74766d c74766d, String str, int i3, String str2, Long l2, Long l3) {
        if (A06(c75317j)) {
            A05(c75317j, c74766d.A05, c74766d.A06, c74766d.A07, A00(186, 5, 71), str, i3, str2, l2, l3, null);
        }
    }

    public static void A04(C75317j c75317j, C74806h c74806h, boolean z2) {
        if (!A06(c75317j)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 85), c74806h.A01);
            jSONObject.put(A00(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 13, 46), c74806h.A03);
            jSONObject.put(A00(104, 16, 23), c74806h.A02);
            jSONObject.put(A00(159, 13, 117), c74806h.A00);
            if (C8187Im.A2I(c75317j)) {
                jSONObject.put(A00(200, 3, 106), c74806h.A04);
            }
            String strA00 = z2 ? A00(61, 10, 6) : A00(71, 11, 23);
            int i3 = z2 ? A05 : A06;
            C75638F c75638f = new C75638F(strA00);
            c75638f.A07(jSONObject);
            c75638f.A05(1);
            c75317j.A07().AA1(A00(154, 5, 84), i3, c75638f);
        } catch (Throwable th) {
            c75317j.A07().A3y(th);
        }
    }

    public static void A05(C75317j c75317j, String str, String str2, String str3, String str4, String str5, int i3, String str6, Long l2, Long l3, Integer num) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 85), str);
            jSONObject.put(A00(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 13, 46), str2);
            jSONObject.put(A00(104, 16, 23), str4);
            if (str6 != null) {
                jSONObject.put(A00(172, 14, 16), str6);
            }
            if (l2 != null) {
                jSONObject.put(A00(82, 22, 75), String.valueOf(l2));
            }
            if (l3 != null) {
                jSONObject.put(A00(191, 9, 73), String.valueOf(l3));
            }
            if (num != null) {
                jSONObject.put(A00(147, 7, 123), String.valueOf(num));
            }
            jSONObject.put(A00(159, 13, 117), str5);
            if (C8187Im.A2I(c75317j)) {
                jSONObject.put(A00(200, 3, 106), str3);
            }
            String strA00 = A00(19, 19, 14);
            if (i3 == A03) {
                strA00 = A00(38, 23, 79);
            } else if (i3 == A01) {
                strA00 = A00(0, 19, 39);
            }
            C75638F c75638f = new C75638F(strA00);
            c75638f.A07(jSONObject);
            c75638f.A05(1);
            c75317j.A07().AA1(A00(154, 5, 84), i3, c75638f);
        } catch (Throwable th) {
            c75317j.A07().A3y(th);
        }
    }

    public static boolean A06(C75317j c75317j) {
        int iA06;
        if (c75317j.A04().A9O()) {
            iA06 = 1;
        } else {
            iA06 = AbstractC8189Io.A06(c75317j);
        }
        if (iA06 == 0) {
            return false;
        }
        return iA06 <= 0 || c75317j.A08().A00() <= 1.0d / ((double) iA06);
    }
}
