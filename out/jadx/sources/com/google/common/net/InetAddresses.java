package com.google.common.net;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.CharMatcher;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class InetAddresses {

    /* JADX INFO: renamed from: a */
    private static final CharMatcher f87914a = CharMatcher.m79189k('.');

    /* JADX INFO: renamed from: b */
    private static final CharMatcher f87915b = CharMatcher.m79189k(':');

    /* JADX INFO: renamed from: c */
    private static final Inet4Address f87916c = (Inet4Address) m81602c("127.0.0.1");

    /* JADX INFO: renamed from: d */
    private static final Inet4Address f87917d = (Inet4Address) m81602c("0.0.0.0");

    public static final class TeredoInfo {
    }

    /* JADX INFO: renamed from: a */
    private static InetAddress m81600a(byte[] bArr) {
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException e3) {
            throw new AssertionError(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m81601b(String str) {
        int iLastIndexOf = str.lastIndexOf(58) + 1;
        String strSubstring = str.substring(0, iLastIndexOf);
        byte[] bArrM81607h = m81607h(str.substring(iLastIndexOf));
        if (bArrM81607h == null) {
            return null;
        }
        String hexString = Integer.toHexString(((bArrM81607h[0] & 255) << 8) | (bArrM81607h[1] & 255));
        String hexString2 = Integer.toHexString((bArrM81607h[3] & 255) | ((bArrM81607h[2] & 255) << 8));
        StringBuilder sb = new StringBuilder(String.valueOf(strSubstring).length() + 1 + String.valueOf(hexString).length() + String.valueOf(hexString2).length());
        sb.append(strSubstring);
        sb.append(hexString);
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(hexString2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static InetAddress m81602c(String str) {
        byte[] bArrM81604e = m81604e(str);
        if (bArrM81604e != null) {
            return m81600a(bArrM81604e);
        }
        throw m81603d("'%s' is not an IP string literal.", str);
    }

    /* JADX INFO: renamed from: d */
    private static IllegalArgumentException m81603d(String str, Object... objArr) {
        return new IllegalArgumentException(String.format(Locale.ROOT, str, objArr));
    }

    /* JADX INFO: renamed from: e */
    private static byte[] m81604e(String str) {
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (i3 >= str.length()) {
                i3 = -1;
                break;
            }
            char cCharAt = str.charAt(i3);
            if (cCharAt == '.') {
                z2 = true;
            } else if (cCharAt == ':') {
                if (z2) {
                    return null;
                }
                z3 = true;
            } else {
                if (cCharAt == '%') {
                    break;
                }
                if (Character.digit(cCharAt, 16) == -1) {
                    return null;
                }
            }
            i3++;
        }
        if (!z3) {
            if (z2 && i3 == -1) {
                return m81607h(str);
            }
            return null;
        }
        if (z2 && (str = m81601b(str)) == null) {
            return null;
        }
        if (i3 != -1) {
            str = str.substring(0, i3);
        }
        return m81608i(str);
    }

    /* JADX INFO: renamed from: f */
    private static short m81605f(String str, int i3, int i4) {
        int i5 = i4 - i3;
        if (i5 <= 0 || i5 > 4) {
            throw new NumberFormatException();
        }
        int iDigit = 0;
        while (i3 < i4) {
            iDigit = (iDigit << 4) | Character.digit(str.charAt(i3), 16);
            i3++;
        }
        return (short) iDigit;
    }

    /* JADX INFO: renamed from: g */
    private static byte m81606g(String str, int i3, int i4) {
        int i5 = i4 - i3;
        if (i5 <= 0 || i5 > 3) {
            throw new NumberFormatException();
        }
        if (i5 > 1 && str.charAt(i3) == '0') {
            throw new NumberFormatException();
        }
        int i6 = 0;
        while (i3 < i4) {
            int i7 = i6 * 10;
            int iDigit = Character.digit(str.charAt(i3), 10);
            if (iDigit < 0) {
                throw new NumberFormatException();
            }
            i6 = i7 + iDigit;
            i3++;
        }
        if (i6 <= 255) {
            return (byte) i6;
        }
        throw new NumberFormatException();
    }

    /* JADX INFO: renamed from: h */
    private static byte[] m81607h(String str) {
        if (f87914a.mo79199g(str) + 1 != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            int iIndexOf = str.indexOf(46, i3);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            try {
                bArr[i4] = m81606g(str, i3, iIndexOf);
                i3 = iIndexOf + 1;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: i */
    private static byte[] m81608i(String str) {
        int iMo79199g = f87915b.mo79199g(str);
        if (iMo79199g >= 2 && iMo79199g <= 8) {
            int i3 = 1;
            int i4 = iMo79199g + 1;
            int i5 = 8 - i4;
            boolean z2 = false;
            for (int i6 = 0; i6 < str.length() - 1; i6++) {
                if (str.charAt(i6) == ':' && str.charAt(i6 + 1) == ':') {
                    if (z2) {
                        return null;
                    }
                    int i7 = i5 + 1;
                    if (i6 == 0) {
                        i7 = i5 + 2;
                    }
                    if (i6 == str.length() - 2) {
                        i7++;
                    }
                    i5 = i7;
                    z2 = true;
                }
            }
            if (str.charAt(0) == ':' && str.charAt(1) != ':') {
                return null;
            }
            if (str.charAt(str.length() - 1) == ':' && str.charAt(str.length() - 2) != ':') {
                return null;
            }
            if (z2 && i5 <= 0) {
                return null;
            }
            if (!z2 && i4 != 8) {
                return null;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            try {
                if (str.charAt(0) != ':') {
                    i3 = 0;
                }
                while (i3 < str.length()) {
                    int iIndexOf = str.indexOf(58, i3);
                    if (iIndexOf == -1) {
                        iIndexOf = str.length();
                    }
                    if (str.charAt(i3) == ':') {
                        for (int i8 = 0; i8 < i5; i8++) {
                            byteBufferAllocate.putShort((short) 0);
                        }
                    } else {
                        byteBufferAllocate.putShort(m81605f(str, i3, iIndexOf));
                    }
                    i3 = iIndexOf + 1;
                }
                return byteBufferAllocate.array();
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }
}
