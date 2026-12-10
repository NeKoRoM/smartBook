package com.bytedance.sdk.component.p114Sg.YFl.p115Sg;

import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public final class NjR {
    public static final Charset YFl = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: Sg */
    public static int m56838Sg(String str, int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            char cCharAt = str.charAt(i5);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i5 + 1;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: Sg */
    private static boolean m56839Sg(String str) {
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                return true;
            }
        }
        return false;
    }

    public static int YFl(char c3) {
        if (c3 >= '0' && c3 <= '9') {
            return c3 - '0';
        }
        if (c3 >= 'a' && c3 <= 'f') {
            return c3 - 'W';
        }
        if (c3 < 'A' || c3 > 'F') {
            return -1;
        }
        return c3 - '7';
    }

    public static int YFl(String str, int i3, int i4) {
        while (i3 < i4) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i3;
            }
            i3++;
        }
        return i4;
    }

    public static int YFl(String str, int i3, int i4, char c3) {
        while (i3 < i4) {
            if (str.charAt(i3) == c3) {
                return i3;
            }
            i3++;
        }
        return i4;
    }

    public static int YFl(String str, int i3, int i4, String str2) {
        while (i3 < i4) {
            if (str2.indexOf(str.charAt(i3)) != -1) {
                return i3;
            }
            i3++;
        }
        return i4;
    }

    public static String YFl(String str) {
        if (!str.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty() || m56839Sg(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressM56840tN = (str.startsWith(C14170v8.i.f104246d) && str.endsWith(C14170v8.i.f104248e)) ? m56840tN(str, 1, str.length() - 1) : m56840tN(str, 0, str.length());
        if (inetAddressM56840tN == null) {
            return null;
        }
        byte[] address = inetAddressM56840tN.getAddress();
        if (address.length == 16) {
            return YFl(address);
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + "'");
    }

    private static String YFl(byte[] bArr) {
        int i3 = -1;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i5 < bArr.length) {
            int i7 = i5;
            while (i7 < 16 && bArr[i7] == 0 && bArr[i7 + 1] == 0) {
                i7 += 2;
            }
            int i8 = i7 - i5;
            if (i8 > i6 && i8 >= 4) {
                i3 = i5;
                i6 = i8;
            }
            i5 = i7 + 2;
        }
        YFl yFl = new YFl();
        while (i4 < bArr.length) {
            if (i4 == i3) {
                yFl.m56842Sg(58);
                i4 += i6;
                if (i4 == 16) {
                    yFl.m56842Sg(58);
                }
            } else {
                if (i4 > 0) {
                    yFl.m56842Sg(58);
                }
                yFl.m56843Sg(((bArr[i4] & 255) << 8) | (bArr[i4 + 1] & 255));
                i4 += 2;
            }
        }
        return yFl.m56846tN();
    }

    public static void YFl(long j3, long j4, long j5) {
        if ((j4 | j5) < 0 || j4 > j3 || j3 - j4 < j5) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    private static boolean YFl(String str, int i3, int i4, byte[] bArr, int i5) {
        int i6 = i5;
        while (i3 < i4) {
            if (i6 == bArr.length) {
                return false;
            }
            if (i6 != i5) {
                if (str.charAt(i3) != '.') {
                    return false;
                }
                i3++;
            }
            int i7 = i3;
            int i8 = 0;
            while (i7 < i4) {
                char cCharAt = str.charAt(i7);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                if ((i8 == 0 && i3 != i7) || (i8 = ((i8 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i7++;
            }
            if (i7 - i3 == 0) {
                return false;
            }
            bArr[i6] = (byte) i8;
            i6++;
            i3 = i7;
        }
        return i6 == i5 + 4;
    }

    public static boolean YFl(byte[] bArr, int i3, byte[] bArr2, int i4, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (bArr[i6 + i3] != bArr2[i6 + i4]) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x004f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059 A[LOOP:1: B:30:0x004d->B:33:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x005f A[EDGE_INSN: B:58:0x005f->B:34:0x005f BREAK  A[LOOP:1: B:30:0x004d->B:33:0x0059], SYNTHETIC] */
    /* JADX INFO: renamed from: tN */
    private static InetAddress m56840tN(String str, int i3, int i4) {
        int i5;
        int i6;
        int iYFl;
        byte[] bArr = new byte[16];
        int i7 = 0;
        int i8 = -1;
        int i9 = -1;
        while (i3 < i4) {
            if (i7 == 16) {
                return null;
            }
            int i10 = i3 + 2;
            if (i10 <= i4 && str.regionMatches(i3, "::", 0, 2)) {
                if (i8 != -1) {
                    return null;
                }
                i7 += 2;
                i8 = i7;
                if (i10 == i4) {
                    break;
                }
                i9 = i10;
                i3 = i9;
                i5 = 0;
                while (i3 < i4) {
                    iYFl = YFl(str.charAt(i3));
                    if (iYFl != -1) {
                        break;
                        break;
                    }
                    i5 = (i5 << 4) + iYFl;
                    i3++;
                }
                i6 = i3 - i9;
                if (i6 != 0) {
                }
                return null;
            }
            if (i7 != 0) {
                if (!str.regionMatches(i3, StringUtils.PROCESS_POSTFIX_DELIMITER, 0, 1)) {
                    if (!str.regionMatches(i3, ".", 0, 1) || !YFl(str, i9, i4, bArr, i7 - 2)) {
                        return null;
                    }
                    i7 += 2;
                    break;
                }
                i3++;
            }
            i9 = i3;
            i3 = i9;
            i5 = 0;
            while (i3 < i4) {
                iYFl = YFl(str.charAt(i3));
                if (iYFl != -1) {
                    break;
                }
                i5 = (i5 << 4) + iYFl;
                i3++;
            }
            i6 = i3 - i9;
            if (i6 != 0 || i6 > 4) {
                return null;
            }
            int i11 = i7 + 1;
            bArr[i7] = (byte) ((i5 >>> 8) & 255);
            i7 += 2;
            bArr[i11] = (byte) (i5 & 255);
        }
        if (i7 != 16) {
            if (i8 == -1) {
                return null;
            }
            int i12 = i7 - i8;
            System.arraycopy(bArr, i8, bArr, 16 - i12, i12);
            Arrays.fill(bArr, i8, (16 - i7) + i8, (byte) 0);
        }
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException unused) {
            throw new AssertionError();
        }
    }
}
