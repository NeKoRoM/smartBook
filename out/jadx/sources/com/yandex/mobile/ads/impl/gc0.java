package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class gc0 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final String m136639a(@NotNull String str) {
        Intrinsics.m151744j(str, "<this>");
        int i3 = 0;
        int i4 = -1;
        if (!StringsKt.m158007W(str, StringUtils.PROCESS_POSTFIX_DELIMITER, false, 2, null)) {
            try {
                String ascii = IDN.toASCII(str);
                Intrinsics.m151743i(ascii, "toASCII(...)");
                Locale US = Locale.US;
                Intrinsics.m151743i(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                while (i3 < length) {
                    char cCharAt = lowerCase.charAt(i3);
                    if (Intrinsics.m151746l(cCharAt, 31) <= 0 || Intrinsics.m151746l(cCharAt, 127) >= 0 || StringsKt.m158033j0(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                        return null;
                    }
                    i3++;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressM136640a = (StringsKt.m157971R(str, C14170v8.i.f104246d, false, 2, null) && StringsKt.m157980z(str, C14170v8.i.f104248e, false, 2, null)) ? m136640a(1, str.length() - 1, str) : m136640a(0, str.length(), str);
        if (inetAddressM136640a == null) {
            return null;
        }
        byte[] address = inetAddressM136640a.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressM136640a.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + "'");
        }
        Intrinsics.m151741g(address);
        int i5 = 0;
        int i6 = 0;
        while (i5 < address.length) {
            int i7 = i5;
            while (i7 < 16 && address[i7] == 0 && address[i7 + 1] == 0) {
                i7 += 2;
            }
            int i8 = i7 - i5;
            if (i8 > i6 && i8 >= 4) {
                i4 = i5;
                i6 = i8;
            }
            i5 = i7 + 2;
        }
        Buffer buffer = new Buffer();
        while (i3 < address.length) {
            if (i3 == i4) {
                buffer.writeByte(58);
                i3 += i6;
                if (i3 == 16) {
                    buffer.writeByte(58);
                }
            } else {
                if (i3 > 0) {
                    buffer.writeByte(58);
                }
                byte b3 = address[i3];
                byte[] bArr = v12.f159682a;
                buffer.writeHexadecimalUnsignedLong(((b3 & 255) << 8) | (address[i3 + 1] & 255));
                i3 += 2;
            }
        }
        return buffer.readUtf8();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7 A[LOOP:2: B:25:0x0066->B:50:0x00a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5 A[LOOP:1: B:56:0x00b9->B:59:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x00cb A[EDGE_INSN: B:81:0x00cb->B:60:0x00cb BREAK  A[LOOP:1: B:56:0x00b9->B:59:0x00c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00b6 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private static final InetAddress m136640a(int i3, int i4, String str) {
        int i5;
        int i6;
        char cCharAt;
        int i7;
        int i8;
        int iM141822a;
        byte[] bArr = new byte[16];
        int i9 = 0;
        int i10 = -1;
        int i11 = -1;
        int i12 = i3;
        while (i12 < i4) {
            if (i9 == 16) {
                return null;
            }
            int i13 = i12 + 2;
            if (i13 <= i4 && StringsKt.m157970Q(str, "::", i12, false, 4, null)) {
                if (i10 != -1) {
                    return null;
                }
                i9 += 2;
                if (i13 == i4) {
                    i10 = i9;
                    break;
                }
                i11 = i13;
                i10 = i9;
                i12 = i11;
                i7 = 0;
                while (i12 < i4) {
                    iM141822a = v12.m141822a(str.charAt(i12));
                    if (iM141822a != -1) {
                        break;
                        break;
                    }
                    i7 = (i7 << 4) + iM141822a;
                    i12++;
                }
                i8 = i12 - i11;
                if (i8 != 0) {
                }
                return null;
            }
            if (i9 != 0) {
                if (!StringsKt.m157970Q(str, StringUtils.PROCESS_POSTFIX_DELIMITER, i12, false, 4, null)) {
                    if (StringsKt.m157970Q(str, ".", i12, false, 4, null)) {
                        int i14 = i9 - 2;
                        int i15 = i14;
                        while (i11 < i4) {
                            if (i15 != 16) {
                                if (i15 == i14) {
                                    i5 = i11;
                                    i6 = 0;
                                    while (i5 < i4) {
                                        cCharAt = str.charAt(i5);
                                        if (Intrinsics.m151746l(cCharAt, 48) < 0 || Intrinsics.m151746l(cCharAt, 57) > 0) {
                                            break;
                                        }
                                        if ((i6 != 0 || i11 == i5) && (i6 = ((i6 * 10) + cCharAt) - 48) <= 255) {
                                            i5++;
                                        }
                                    }
                                    if (i5 - i11 == 0) {
                                        bArr[i15] = (byte) i6;
                                        i11 = i5;
                                        i15++;
                                    }
                                } else if (str.charAt(i11) == '.') {
                                    i11++;
                                    i5 = i11;
                                    i6 = 0;
                                    while (i5 < i4) {
                                        cCharAt = str.charAt(i5);
                                        if (Intrinsics.m151746l(cCharAt, 48) < 0) {
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    if (i5 - i11 == 0) {
                                        bArr[i15] = (byte) i6;
                                        i11 = i5;
                                        i15++;
                                    }
                                }
                            }
                        }
                        if (i15 == i9 + 2) {
                            i9 += 2;
                            break;
                        }
                    }
                    return null;
                }
                i12++;
            }
            i11 = i12;
            i12 = i11;
            i7 = 0;
            while (i12 < i4) {
                iM141822a = v12.m141822a(str.charAt(i12));
                if (iM141822a != -1) {
                    break;
                }
                i7 = (i7 << 4) + iM141822a;
                i12++;
            }
            i8 = i12 - i11;
            if (i8 != 0 || i8 > 4) {
                return null;
            }
            int i16 = i9 + 1;
            bArr[i9] = (byte) ((i7 >>> 8) & 255);
            i9 += 2;
            bArr[i16] = (byte) (i7 & 255);
        }
        if (i9 != 16) {
            if (i10 == -1) {
                return null;
            }
            int i17 = i9 - i10;
            System.arraycopy(bArr, i10, bArr, 16 - i17, i17);
            Arrays.fill(bArr, i10, (16 - i9) + i10, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }
}
