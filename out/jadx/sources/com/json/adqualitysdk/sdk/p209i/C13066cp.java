package com.json.adqualitysdk.sdk.p209i;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cp */
/* JADX INFO: loaded from: classes7.dex */
public final class C13066cp {

    /* JADX INFO: renamed from: ﻛ */
    private static int f97609 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static int f97610;

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f97611 = {'E', 137, 134, 'm', 'X', 191, 209, 212};

    /* JADX INFO: renamed from: ｋ */
    private static String m92182(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f97611, i3, cArr, 0, i4);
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

    /* JADX INFO: renamed from: ｋ */
    public static void m92183(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(m92182("\u0000\u0001\u0000\u0000", false, new int[]{0, 4, 55, 0}).intern());
        sb.append(str);
        C13270l.m93310(sb.toString(), str2);
        int i3 = f97609 + 63;
        f97610 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 86 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public static void m92184(String str, String str2, Throwable th) {
        f97609 = (f97610 + 89) % 128;
        m92185(str, str2, th);
        f97609 = (f97610 + 69) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static void m92185(String str, String str2, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(m92182("\u0001\u0001\u0000\u0001", true, new int[]{4, 4, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 0}).intern());
        sb.append(str);
        C13262jw.m93193(sb.toString(), str2, Integer.toHexString(str2.hashCode()), th, (JSONObject) null, false);
        f97609 = (f97610 + 117) % 128;
    }
}
