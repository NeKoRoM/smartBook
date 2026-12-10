package com.fasterxml.jackson.core.p195io;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes7.dex */
public final class NumberInput {

    /* JADX INFO: renamed from: a */
    static final String f69655a = String.valueOf(Long.MIN_VALUE).substring(1);

    /* JADX INFO: renamed from: b */
    static final String f69656b = String.valueOf(Long.MAX_VALUE);

    /* JADX INFO: renamed from: a */
    public static boolean m62290a(String str, boolean z2) {
        String str2 = z2 ? f69655a : f69656b;
        int length = str2.length();
        int length2 = str.length();
        if (length2 < length) {
            return true;
        }
        if (length2 > length) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            int iCharAt = str.charAt(i3) - str2.charAt(i3);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m62291b(char[] cArr, int i3, int i4, boolean z2) {
        String str = z2 ? f69655a : f69656b;
        int length = str.length();
        if (i4 < length) {
            return true;
        }
        if (i4 > length) {
            return false;
        }
        for (int i5 = 0; i5 < length; i5++) {
            int iCharAt = cArr[i3 + i5] - str.charAt(i5);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static int m62292c(String str, int i3) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return i3;
        }
        int i4 = 0;
        char cCharAt = strTrim.charAt(0);
        if (cCharAt == '+') {
            strTrim = strTrim.substring(1);
            length = strTrim.length();
        } else if (cCharAt == '-') {
            i4 = 1;
        }
        while (i4 < length) {
            char cCharAt2 = strTrim.charAt(i4);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (int) m62297h(strTrim);
                } catch (NumberFormatException unused) {
                    return i3;
                }
            }
            i4++;
        }
        try {
            return Integer.parseInt(strTrim);
        } catch (NumberFormatException unused2) {
            return i3;
        }
    }

    /* JADX INFO: renamed from: d */
    public static long m62293d(String str, long j3) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return j3;
        }
        int i3 = 0;
        char cCharAt = strTrim.charAt(0);
        if (cCharAt == '+') {
            strTrim = strTrim.substring(1);
            length = strTrim.length();
        } else if (cCharAt == '-') {
            i3 = 1;
        }
        while (i3 < length) {
            char cCharAt2 = strTrim.charAt(i3);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (long) m62297h(strTrim);
                } catch (NumberFormatException unused) {
                    return j3;
                }
            }
            i3++;
        }
        try {
            return Long.parseLong(strTrim);
        } catch (NumberFormatException unused2) {
            return j3;
        }
    }

    /* JADX INFO: renamed from: e */
    public static BigDecimal m62294e(String str) {
        return BigDecimalParser.m62217b(str);
    }

    /* JADX INFO: renamed from: f */
    public static BigDecimal m62295f(char[] cArr) {
        return BigDecimalParser.m62218c(cArr);
    }

    /* JADX INFO: renamed from: g */
    public static BigDecimal m62296g(char[] cArr, int i3, int i4) {
        return BigDecimalParser.m62219d(cArr, i3, i4);
    }

    /* JADX INFO: renamed from: h */
    public static double m62297h(String str) {
        if ("2.2250738585072012e-308".equals(str)) {
            return Double.MIN_VALUE;
        }
        return Double.parseDouble(str);
    }

    /* JADX INFO: renamed from: i */
    public static int m62298i(String str) {
        char cCharAt = str.charAt(0);
        int length = str.length();
        int i3 = 1;
        boolean z2 = cCharAt == '-';
        if (z2) {
            if (length == 1 || length > 10) {
                return Integer.parseInt(str);
            }
            cCharAt = str.charAt(1);
            i3 = 2;
        } else if (length > 9) {
            return Integer.parseInt(str);
        }
        if (cCharAt > '9' || cCharAt < '0') {
            return Integer.parseInt(str);
        }
        int i4 = cCharAt - '0';
        if (i3 < length) {
            int i5 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                return Integer.parseInt(str);
            }
            i4 = (i4 * 10) + (cCharAt2 - '0');
            if (i5 < length) {
                int i6 = i3 + 2;
                char cCharAt3 = str.charAt(i5);
                if (cCharAt3 > '9' || cCharAt3 < '0') {
                    return Integer.parseInt(str);
                }
                i4 = (i4 * 10) + (cCharAt3 - '0');
                if (i6 < length) {
                    while (true) {
                        int i7 = i6 + 1;
                        char cCharAt4 = str.charAt(i6);
                        if (cCharAt4 > '9' || cCharAt4 < '0') {
                            break;
                        }
                        i4 = (i4 * 10) + (cCharAt4 - '0');
                        if (i7 < length) {
                            i6 = i7;
                        }
                    }
                    return Integer.parseInt(str);
                }
            }
        }
        return z2 ? -i4 : i4;
    }

    /* JADX INFO: renamed from: j */
    public static int m62299j(char[] cArr, int i3, int i4) {
        int i5 = cArr[(i3 + i4) - 1] - '0';
        switch (i4) {
            case 9:
                i5 += (cArr[i3] - '0') * 100000000;
                i3++;
            case 8:
                i5 += (cArr[i3] - '0') * 10000000;
                i3++;
            case 7:
                i5 += (cArr[i3] - '0') * 1000000;
                i3++;
            case 6:
                i5 += (cArr[i3] - '0') * DefaultOggSeeker.MATCH_BYTE_RANGE;
                i3++;
            case 5:
                i5 += (cArr[i3] - '0') * 10000;
                i3++;
            case 4:
                i5 += (cArr[i3] - '0') * 1000;
                i3++;
            case 3:
                i5 += (cArr[i3] - '0') * 100;
                i3++;
            case 2:
                return i5 + ((cArr[i3] - '0') * 10);
            default:
                return i5;
        }
    }

    /* JADX INFO: renamed from: k */
    public static long m62300k(String str) {
        return str.length() <= 9 ? m62298i(str) : Long.parseLong(str);
    }

    /* JADX INFO: renamed from: l */
    public static long m62301l(char[] cArr, int i3, int i4) {
        int i5 = i4 - 9;
        return (((long) m62299j(cArr, i3, i5)) * C16907C.NANOS_PER_SECOND) + ((long) m62299j(cArr, i3 + i5, 9));
    }
}
