package com.json.adqualitysdk.sdk.p209i;

import java.io.UnsupportedEncodingException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jv */
/* JADX INFO: loaded from: classes11.dex */
public final class C13261jv {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98974 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98975;

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f98976 = {260, 229, 220, 189, 224, 211, 238, 235, 275, 225, 256, 238, 213, 266, 223, 201, 238, 257, 211, 212, 267, 223, 194, 232, 207, 263, 238, 267, 234, 271, 210, 207, 274, 208, 22, '9', 'M', 'T', 'F', 'X', 5, 'g', 210, 189, 190, 215, 209, 193, 199, 209, ';', 140, 163, 161, 161, 135, '^'};

    /* JADX INFO: renamed from: ﻛ */
    private static String m93183(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (C13158g.f98230) {
            try {
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = iArr[2];
                int i6 = iArr[3];
                char[] cArr = new char[i4];
                System.arraycopy(f98976, i3, cArr, 0, i4);
                if (bArr != null) {
                    char[] cArr2 = new char[i4];
                    C13158g.f98229 = 0;
                    char c3 = 0;
                    while (true) {
                        int i7 = C13158g.f98229;
                        if (i7 >= i4) {
                            break;
                        }
                        if (bArr[i7] == 1) {
                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                        } else {
                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                        }
                        c3 = cArr2[i7];
                        C13158g.f98229 = i7 + 1;
                    }
                    cArr = cArr2;
                }
                if (i6 > 0) {
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                    int i8 = i4 - i6;
                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C13158g.f98229 = 0;
                    while (true) {
                        int i9 = C13158g.f98229;
                        if (i9 >= i4) {
                            break;
                        }
                        cArr4[i9] = cArr[(i4 - i9) - 1];
                        C13158g.f98229 = i9 + 1;
                    }
                    cArr = cArr4;
                }
                if (i5 > 0) {
                    C13158g.f98229 = 0;
                    while (true) {
                        int i10 = C13158g.f98229;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        C13158g.f98229 = i10 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ */
    public static String m93184(String str) {
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(m93183(null, true, new int[]{0, 34, 156, 3}).intern().getBytes(m93183("\u0001\u0001\u0000\u0001\u0001", true, new int[]{34, 5, 0, 4}).intern()), mac.getAlgorithm()));
            String strM92863 = C13210hy.m92863(mac.doFinal(str.replaceAll(m93183("\u0000", true, new int[]{39, 1, 144, 0}).intern(), "").replaceAll(m93183("\u0000", false, new int[]{40, 1, 0, 0}).intern(), "").getBytes(m93183("\u0001\u0001\u0000\u0001\u0001", true, new int[]{34, 5, 0, 4}).intern())));
            f98975 = (f98974 + 75) % 128;
            return strM92863;
        } catch (Exception e3) {
            String strIntern = m93183("\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001", false, new int[]{41, 9, 99, 2}).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93183("\u0000\u0001\u0000\u0001\u0001\u0000\u0000", false, new int[]{50, 7, 49, 0}).intern());
            sb.append(e3.getLocalizedMessage());
            C13270l.m93301(strIntern, sb.toString());
            return null;
        }
    }
}
