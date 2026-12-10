package io.ktor.utils.p391io.charsets;

import com.applovin.sdk.AppLovinMediationProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.Buffer;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.Input;
import io.ktor.utils.p391io.core.Output;
import io.ktor.utils.p391io.core.internal.CharArraySequence;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\u001a1\u0010\b\u001a\u00020\u0007*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\u000e\u001a\u00020\r*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0015\u001a\u00020\u0014*\u00060\u0010j\u0002`\u00112\u0006\u0010\u0003\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u0018\u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0012H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a7\u0010 \u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b \u0010!¨\u0006\""}, m150671d2 = {"Ljava/nio/charset/CharsetEncoder;", "Lio/ktor/utils/io/charsets/CharsetEncoder;", "", "input", "", "fromIndex", "toIndex", "Lio/ktor/utils/io/core/ByteReadPacket;", "c", "(Ljava/nio/charset/CharsetEncoder;Ljava/lang/CharSequence;II)Lio/ktor/utils/io/core/ByteReadPacket;", "", "Lio/ktor/utils/io/core/Output;", "dst", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/nio/charset/CharsetEncoder;[CIILio/ktor/utils/io/core/Output;)V", "Ljava/nio/charset/CharsetDecoder;", "Lio/ktor/utils/io/charsets/CharsetDecoder;", "Lio/ktor/utils/io/core/Input;", AppLovinMediationProvider.MAX, "", "a", "(Ljava/nio/charset/CharsetDecoder;Lio/ktor/utils/io/core/Input;I)Ljava/lang/String;", "Lio/ktor/utils/io/core/Buffer;", "f", "(Ljava/nio/charset/CharsetEncoder;[CIILio/ktor/utils/io/core/Buffer;)I", "", "i", "(Lio/ktor/utils/io/core/Input;)J", "g", "(Ljava/nio/charset/CharsetEncoder;Lio/ktor/utils/io/core/Output;)I", "destination", "h", "(Ljava/nio/charset/CharsetEncoder;Lio/ktor/utils/io/core/Output;Ljava/lang/CharSequence;II)I", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EncodingKt {
    /* JADX INFO: renamed from: a */
    public static final String m148735a(CharsetDecoder charsetDecoder, Input input, int i3) {
        Intrinsics.m151744j(charsetDecoder, "<this>");
        Intrinsics.m151744j(input, "input");
        StringBuilder sb = new StringBuilder((int) Math.min(i3, m148743i(input)));
        CharsetJVMKt.m148725a(charsetDecoder, input, sb, i3);
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m148736b(CharsetDecoder charsetDecoder, Input input, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return m148735a(charsetDecoder, input, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final ByteReadPacket m148737c(CharsetEncoder charsetEncoder, CharSequence input, int i3, int i4) {
        Intrinsics.m151744j(charsetEncoder, "<this>");
        Intrinsics.m151744j(input, "input");
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, 0 == true ? 1 : 0);
        try {
            m148742h(charsetEncoder, bytePacketBuilder, input, i3, i4);
            return bytePacketBuilder.m148827r0();
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m148738d(CharsetEncoder charsetEncoder, char[] input, int i3, int i4, Output dst) {
        int i5;
        Intrinsics.m151744j(charsetEncoder, "<this>");
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(dst, "dst");
        if (i3 >= i4) {
            return;
        }
        ChunkBuffer chunkBufferM149032d = UnsafeKt.m149032d(dst, 1, null);
        while (true) {
            try {
                int iM148740f = m148740f(charsetEncoder, input, i3, i4, chunkBufferM149032d);
                if (iM148740f < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                i3 += iM148740f;
                if (i3 >= i4) {
                    i5 = 0;
                } else {
                    i5 = iM148740f == 0 ? 8 : 1;
                }
                if (i5 <= 0) {
                    dst.m148927b();
                    m148741g(charsetEncoder, dst);
                    return;
                }
                chunkBufferM149032d = UnsafeKt.m149032d(dst, i5, chunkBufferM149032d);
            } catch (Throwable th) {
                dst.m148927b();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ ByteReadPacket m148739e(CharsetEncoder charsetEncoder, CharSequence charSequence, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = charSequence.length();
        }
        return m148737c(charsetEncoder, charSequence, i3, i4);
    }

    /* JADX INFO: renamed from: f */
    public static final int m148740f(CharsetEncoder charsetEncoder, char[] input, int i3, int i4, Buffer dst) {
        Intrinsics.m151744j(charsetEncoder, "<this>");
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(dst, "dst");
        int i5 = i4 - i3;
        return CharsetJVMKt.m148730f(charsetEncoder, new CharArraySequence(input, i3, i5), 0, i5, dst);
    }

    /* JADX INFO: renamed from: g */
    private static final int m148741g(CharsetEncoder charsetEncoder, Output output) {
        ChunkBuffer chunkBufferM149032d = UnsafeKt.m149032d(output, 1, null);
        int i3 = 1;
        int limit = 0;
        while (true) {
            try {
                int limit2 = chunkBufferM149032d.getLimit() - chunkBufferM149032d.getWritePosition();
                i3 = CharsetJVMKt.m148729e(charsetEncoder, chunkBufferM149032d) ? 0 : i3 + 1;
                limit += limit2 - (chunkBufferM149032d.getLimit() - chunkBufferM149032d.getWritePosition());
                if (i3 <= 0) {
                    output.m148927b();
                    return limit;
                }
                chunkBufferM149032d = UnsafeKt.m149032d(output, 1, chunkBufferM149032d);
            } catch (Throwable th) {
                output.m148927b();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static final int m148742h(CharsetEncoder charsetEncoder, Output destination, CharSequence input, int i3, int i4) {
        int i5;
        Intrinsics.m151744j(charsetEncoder, "<this>");
        Intrinsics.m151744j(destination, "destination");
        Intrinsics.m151744j(input, "input");
        if (i3 >= i4) {
            return 0;
        }
        ChunkBuffer chunkBufferM149032d = UnsafeKt.m149032d(destination, 1, null);
        int limit = 0;
        while (true) {
            try {
                int limit2 = chunkBufferM149032d.getLimit() - chunkBufferM149032d.getWritePosition();
                int iM148730f = CharsetJVMKt.m148730f(charsetEncoder, input, i3, i4, chunkBufferM149032d);
                if (iM148730f < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                i3 += iM148730f;
                limit += limit2 - (chunkBufferM149032d.getLimit() - chunkBufferM149032d.getWritePosition());
                if (i3 >= i4) {
                    i5 = 0;
                } else {
                    i5 = iM148730f == 0 ? 8 : 1;
                }
                if (i5 <= 0) {
                    destination.m148927b();
                    return limit + m148741g(charsetEncoder, destination);
                }
                chunkBufferM149032d = UnsafeKt.m149032d(destination, i5, chunkBufferM149032d);
            } catch (Throwable th) {
                destination.m148927b();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final long m148743i(Input input) {
        Intrinsics.m151744j(input, "<this>");
        return input instanceof ByteReadPacket ? input.m148879Y() : Math.max(input.m148879Y(), 16L);
    }
}
