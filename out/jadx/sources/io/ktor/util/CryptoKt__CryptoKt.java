package io.ktor.util;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.StringsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\"\u0014\u0010\f\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"", "bytes", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([B)Ljava/lang/String;", "", "size", "a", "(I)[B", "", "[C", "digits", "NONCE_SIZE_IN_BYTES", "I", "ktor-utils"}, m150672k = 5, m150673mv = {1, 7, 1}, m150675xi = 48, m150676xs = "io/ktor/util/CryptoKt")
final /* synthetic */ class CryptoKt__CryptoKt {

    /* JADX INFO: renamed from: a */
    private static final char[] f169137a = CharsetKt.m148077b("0123456789abcdef");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final byte[] m148091a(int i3) {
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, 0 == true ? 1 : 0);
        while (bytePacketBuilder.m148828s0() < i3) {
            try {
                StringsKt.m148974m(bytePacketBuilder, CryptoKt.m148083a(), 0, 0, null, 14, null);
            } catch (Throwable th) {
                bytePacketBuilder.release();
                throw th;
            }
        }
        return StringsKt.m148963b(bytePacketBuilder.m148827r0(), i3);
    }

    /* JADX INFO: renamed from: b */
    public static final String m148092b(byte[] bytes) {
        Intrinsics.m151744j(bytes, "bytes");
        char[] cArr = new char[bytes.length * 2];
        char[] cArr2 = f169137a;
        int i3 = 0;
        for (byte b3 : bytes) {
            int i4 = i3 + 1;
            cArr[i3] = cArr2[(b3 & 255) >> 4];
            i3 += 2;
            cArr[i4] = cArr2[b3 & Ascii.f52489SI];
        }
        return kotlin.text.StringsKt.m157974t(cArr);
    }
}
