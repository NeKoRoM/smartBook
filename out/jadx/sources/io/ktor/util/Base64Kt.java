package io.ktor.util;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.Input;
import io.ktor.utils.p391io.core.InputArraysKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okio.Utf8;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0002\u001a\u0011\u0010\n\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"", "f", "(Ljava/lang/String;)Ljava/lang/String;", "", "g", "([B)Ljava/lang/String;", "Lio/ktor/utils/io/core/ByteReadPacket;", "e", "(Lio/ktor/utils/io/core/ByteReadPacket;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "(Ljava/lang/String;)[B", "Lio/ktor/utils/io/core/Input;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/ByteReadPacket;)Lio/ktor/utils/io/core/Input;", "", "a", "[I", "BASE64_INVERSE_ALPHABET", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class Base64Kt {

    /* JADX INFO: renamed from: a */
    private static final int[] f169094a;

    static {
        int[] iArr = new int[256];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr[i3] = StringsKt.m158033j0("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", (char) i3, 0, false, 6, null);
        }
        f169094a = iArr;
    }

    /* JADX INFO: renamed from: b */
    public static final Input m148050b(ByteReadPacket byteReadPacket) {
        int i3;
        Intrinsics.m151744j(byteReadPacket, "<this>");
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            byte[] bArr = new byte[4];
            while (byteReadPacket.m148879Y() > 0) {
                int iM148897b = InputArraysKt.m148897b(byteReadPacket, bArr, 0, 0, 6, null);
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (i4 < 4) {
                    i5 |= ((byte) (((byte) f169094a[bArr[i4] & 255]) & Utf8.REPLACEMENT_BYTE)) << ((3 - i6) * 6);
                    i4++;
                    i6++;
                }
                int i7 = 4 - iM148897b;
                if (i7 <= 2) {
                    while (true) {
                        bytePacketBuilder.m148922K((byte) ((i5 >> (i3 * 8)) & 255));
                        i3 = i3 != i7 ? i3 - 1 : 2;
                    }
                }
            }
            return bytePacketBuilder.m148827r0();
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m148051c(String str) {
        String strSubstring;
        Intrinsics.m151744j(str, "<this>");
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            int iE0 = StringsKt.m158023e0(str);
            while (true) {
                if (-1 >= iE0) {
                    strSubstring = "";
                    break;
                }
                if (str.charAt(iE0) != '=') {
                    strSubstring = str.substring(0, iE0 + 1);
                    Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    break;
                }
                iE0--;
            }
            io.ktor.utils.p391io.core.StringsKt.m148974m(bytePacketBuilder, strSubstring, 0, 0, null, 14, null);
            return io.ktor.utils.p391io.core.StringsKt.m148964c(m148050b(bytePacketBuilder.m148827r0()));
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m148052d(String str) {
        Intrinsics.m151744j(str, "<this>");
        byte[] bArrM148051c = m148051c(str);
        return new String(bArrM148051c, 0, bArrM148051c.length, Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: e */
    public static final String m148053e(ByteReadPacket byteReadPacket) {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        return m148055g(io.ktor.utils.p391io.core.StringsKt.m148965d(byteReadPacket, 0, 1, null));
    }

    /* JADX INFO: renamed from: f */
    public static final String m148054f(String str) {
        Intrinsics.m151744j(str, "<this>");
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            io.ktor.utils.p391io.core.StringsKt.m148974m(bytePacketBuilder, str, 0, 0, null, 14, null);
            return m148053e(bytePacketBuilder.m148827r0());
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final String m148055g(byte[] bArr) {
        int i3;
        int i4;
        Intrinsics.m151744j(bArr, "<this>");
        int i5 = 3;
        char[] cArr = new char[((bArr.length * 8) / 6) + 3];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = i6 + 3;
            if (i8 > bArr.length) {
                break;
            }
            int i9 = (bArr[i6 + 2] & 255) | ((bArr[i6] & 255) << 16) | ((bArr[i6 + 1] & 255) << 8);
            int i10 = 3;
            while (-1 < i10) {
                cArr[i7] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((i9 >> (i10 * 6)) & 63);
                i10--;
                i7++;
            }
            i6 = i8;
        }
        int length = bArr.length - i6;
        if (length == 0) {
            return StringsKt.m157975u(cArr, 0, i7);
        }
        if (length == 1) {
            i3 = (bArr[i6] & 255) << 16;
        } else {
            i3 = ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6] & 255) << 16);
        }
        int i11 = ((3 - length) * 8) / 6;
        if (i11 <= 3) {
            while (true) {
                i4 = i7 + 1;
                cArr[i7] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((i3 >> (i5 * 6)) & 63);
                if (i5 == i11) {
                    break;
                }
                i5--;
                i7 = i4;
            }
            i7 = i4;
        }
        int i12 = 0;
        while (i12 < i11) {
            cArr[i7] = C13832nb.f102278T;
            i12++;
            i7++;
        }
        return StringsKt.m157975u(cArr, 0, i7);
    }
}
