package okhttp3.internal;

import com.json.C14170v8;
import com.unity3d.services.core.network.core.OkHttp3Client;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002\u001a\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u0003¨\u0006\u000f"}, m150671d2 = {"decodeIpv4Suffix", "", "input", "", "pos", "", "limit", "address", "", "addressOffset", "decodeIpv6", "Ljava/net/InetAddress;", "inet6AddressToAscii", "containsInvalidHostnameAsciiCodes", "toCanonicalHost", OkHttp3Client.NETWORK_CLIENT_OKHTTP}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class HostnamesKt {
    private static final boolean containsInvalidHostnameAsciiCodes(String str) {
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (Intrinsics.m151746l(cCharAt, 31) <= 0 || Intrinsics.m151746l(cCharAt, 127) >= 0 || StringsKt.m158033j0(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }

    private static final boolean decodeIpv4Suffix(String str, int i3, int i4, byte[] bArr, int i5) {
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
                if (Intrinsics.m151746l(cCharAt, 48) < 0 || Intrinsics.m151746l(cCharAt, 57) > 0) {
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

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075 A[LOOP:1: B:30:0x0069->B:33:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x007b A[EDGE_INSN: B:54:0x007b->B:34:0x007b BREAK  A[LOOP:1: B:30:0x0069->B:33:0x0075], SYNTHETIC] */
    private static final InetAddress decodeIpv6(String str, int i3, int i4) {
        int i5;
        int i6;
        int hexDigit;
        byte[] bArr = new byte[16];
        int i7 = i3;
        int i8 = 0;
        int i9 = -1;
        int i10 = -1;
        while (i7 < i4) {
            if (i8 == 16) {
                return null;
            }
            int i11 = i7 + 2;
            if (i11 <= i4 && StringsKt.m157970Q(str, "::", i7, false, 4, null)) {
                if (i9 != -1) {
                    return null;
                }
                i8 += 2;
                if (i11 == i4) {
                    i9 = i8;
                    break;
                }
                i10 = i11;
                i9 = i8;
                i7 = i10;
                i5 = 0;
                while (i7 < i4) {
                    hexDigit = Util.parseHexDigit(str.charAt(i7));
                    if (hexDigit != -1) {
                        break;
                        break;
                    }
                    i5 = (i5 << 4) + hexDigit;
                    i7++;
                }
                i6 = i7 - i10;
                if (i6 != 0) {
                }
                return null;
            }
            if (i8 != 0) {
                if (!StringsKt.m157970Q(str, StringUtils.PROCESS_POSTFIX_DELIMITER, i7, false, 4, null)) {
                    if (!StringsKt.m157970Q(str, ".", i7, false, 4, null) || !decodeIpv4Suffix(str, i10, i4, bArr, i8 - 2)) {
                        return null;
                    }
                    i8 += 2;
                    break;
                }
                i7++;
            }
            i10 = i7;
            i7 = i10;
            i5 = 0;
            while (i7 < i4) {
                hexDigit = Util.parseHexDigit(str.charAt(i7));
                if (hexDigit != -1) {
                    break;
                }
                i5 = (i5 << 4) + hexDigit;
                i7++;
            }
            i6 = i7 - i10;
            if (i6 != 0 || i6 > 4) {
                return null;
            }
            int i12 = i8 + 1;
            bArr[i8] = (byte) ((i5 >>> 8) & 255);
            i8 += 2;
            bArr[i12] = (byte) (i5 & 255);
        }
        if (i8 != 16) {
            if (i9 == -1) {
                return null;
            }
            int i13 = i8 - i9;
            System.arraycopy(bArr, i9, bArr, 16 - i13, i13);
            Arrays.fill(bArr, i9, (16 - i8) + i9, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    private static final String inet6AddressToAscii(byte[] bArr) {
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
        Buffer buffer = new Buffer();
        while (i4 < bArr.length) {
            if (i4 == i3) {
                buffer.writeByte(58);
                i4 += i6;
                if (i4 == 16) {
                    buffer.writeByte(58);
                }
            } else {
                if (i4 > 0) {
                    buffer.writeByte(58);
                }
                buffer.writeHexadecimalUnsignedLong((Util.and(bArr[i4], 255) << 8) | Util.and(bArr[i4 + 1], 255));
                i4 += 2;
            }
        }
        return buffer.readUtf8();
    }

    @Nullable
    public static final String toCanonicalHost(@NotNull String str) {
        Intrinsics.m151744j(str, "<this>");
        if (!StringsKt.m158007W(str, StringUtils.PROCESS_POSTFIX_DELIMITER, false, 2, null)) {
            try {
                String ascii = IDN.toASCII(str);
                Intrinsics.m151743i(ascii, "toASCII(host)");
                Locale US = Locale.US;
                Intrinsics.m151743i(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0 || containsInvalidHostnameAsciiCodes(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressDecodeIpv6 = (StringsKt.m157971R(str, C14170v8.i.f104246d, false, 2, null) && StringsKt.m157980z(str, C14170v8.i.f104248e, false, 2, null)) ? decodeIpv6(str, 1, str.length() - 1) : decodeIpv6(str, 0, str.length());
        if (inetAddressDecodeIpv6 == null) {
            return null;
        }
        byte[] address = inetAddressDecodeIpv6.getAddress();
        if (address.length == 16) {
            Intrinsics.m151743i(address, "address");
            return inet6AddressToAscii(address);
        }
        if (address.length == 4) {
            return inetAddressDecodeIpv6.getHostAddress();
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }
}
