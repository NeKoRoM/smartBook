package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\r\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0010\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000fø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0012"}, m150671d2 = {"Lio/ktor/utils/io/core/Output;", "", "src", "", "offset", "length", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/Output;[BII)V", "Lio/ktor/utils/io/core/Buffer;", "a", "(Lio/ktor/utils/io/core/Output;Lio/ktor/utils/io/core/Buffer;I)V", "Lio/ktor/utils/io/bits/Memory;", "e", "(Lio/ktor/utils/io/core/Output;Ljava/nio/ByteBuffer;II)V", "", "f", "(Lio/ktor/utils/io/core/Output;Ljava/nio/ByteBuffer;JJ)V", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OutputKt {
    /* JADX INFO: renamed from: a */
    public static final void m148941a(Output output, Buffer src, int i3) {
        Intrinsics.m151744j(output, "<this>");
        Intrinsics.m151744j(src, "src");
        ChunkBuffer chunkBufferM149032d = UnsafeKt.m149032d(output, 1, null);
        while (true) {
            try {
                int iMin = Math.min(i3, chunkBufferM149032d.getLimit() - chunkBufferM149032d.getWritePosition());
                BufferPrimitivesKt.m148798h(chunkBufferM149032d, src, iMin);
                i3 -= iMin;
                if (i3 <= 0) {
                    output.m148927b();
                    return;
                }
                chunkBufferM149032d = UnsafeKt.m149032d(output, 1, chunkBufferM149032d);
            } catch (Throwable th) {
                output.m148927b();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m148942b(Output output, byte[] src, int i3, int i4) {
        Intrinsics.m151744j(output, "<this>");
        Intrinsics.m151744j(src, "src");
        ChunkBuffer chunkBufferM149032d = UnsafeKt.m149032d(output, 1, null);
        while (true) {
            try {
                int iMin = Math.min(i4, chunkBufferM149032d.getLimit() - chunkBufferM149032d.getWritePosition());
                BufferPrimitivesKt.m148799i(chunkBufferM149032d, src, i3, iMin);
                i3 += iMin;
                i4 -= iMin;
                if (i4 <= 0) {
                    output.m148927b();
                    return;
                }
                chunkBufferM149032d = UnsafeKt.m149032d(output, 1, chunkBufferM149032d);
            } catch (Throwable th) {
                output.m148927b();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m148943c(Output output, Buffer buffer, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = buffer.getWritePosition() - buffer.getReadPosition();
        }
        m148941a(output, buffer, i3);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m148944d(Output output, byte[] bArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = bArr.length - i3;
        }
        m148942b(output, bArr, i3, i4);
    }

    /* JADX INFO: renamed from: e */
    public static final void m148945e(Output writeFully, ByteBuffer src, int i3, int i4) {
        Intrinsics.m151744j(writeFully, "$this$writeFully");
        Intrinsics.m151744j(src, "src");
        m148946f(writeFully, src, i3, i4);
    }

    /* JADX INFO: renamed from: f */
    public static final void m148946f(Output writeFully, ByteBuffer src, long j3, long j4) {
        Intrinsics.m151744j(writeFully, "$this$writeFully");
        Intrinsics.m151744j(src, "src");
        ChunkBuffer chunkBufferM149032d = UnsafeKt.m149032d(writeFully, 1, null);
        long j5 = j3;
        long j6 = j4;
        while (true) {
            try {
                long jMin = Math.min(j6, chunkBufferM149032d.getLimit() - chunkBufferM149032d.getWritePosition());
                Memory.m148713e(src, chunkBufferM149032d.getMemory(), j5, jMin, chunkBufferM149032d.getWritePosition());
                chunkBufferM149032d.m148755a((int) jMin);
                long j7 = j5 + jMin;
                j6 -= jMin;
                if (j6 <= 0) {
                    writeFully.m148927b();
                    return;
                } else {
                    chunkBufferM149032d = UnsafeKt.m149032d(writeFully, 1, chunkBufferM149032d);
                    j5 = j7;
                }
            } catch (Throwable th) {
                writeFully.m148927b();
                throw th;
            }
        }
    }
}
