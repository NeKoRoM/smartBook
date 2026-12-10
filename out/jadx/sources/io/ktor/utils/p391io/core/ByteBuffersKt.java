package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a$\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0003H\u0082\u0010¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "Ljava/nio/ByteBuffer;", "dst", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/ByteReadPacket;Ljava/nio/ByteBuffer;)I", "c", "bb", "copied", "a", "(Lio/ktor/utils/io/core/ByteReadPacket;Ljava/nio/ByteBuffer;I)I", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteBuffersKt {
    /* JADX INFO: renamed from: a */
    private static final int m148813a(ByteReadPacket byteReadPacket, ByteBuffer byteBuffer, int i3) throws EOFException {
        ChunkBuffer chunkBufferM148886k0;
        while (byteBuffer.hasRemaining() && (chunkBufferM148886k0 = byteReadPacket.m148886k0(1)) != null) {
            int iRemaining = byteBuffer.remaining();
            int writePosition = chunkBufferM148886k0.getWritePosition() - chunkBufferM148886k0.getReadPosition();
            if (iRemaining < writePosition) {
                BufferUtilsJvmKt.m148805c(chunkBufferM148886k0, byteBuffer, iRemaining);
                byteReadPacket.m148870H0(chunkBufferM148886k0.getReadPosition());
                return i3 + iRemaining;
            }
            BufferUtilsJvmKt.m148805c(chunkBufferM148886k0, byteBuffer, writePosition);
            byteReadPacket.m148869G0(chunkBufferM148886k0);
            i3 += writePosition;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static final int m148814b(ByteReadPacket byteReadPacket, ByteBuffer dst) {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        Intrinsics.m151744j(dst, "dst");
        return m148813a(byteReadPacket, dst, 0);
    }

    /* JADX INFO: renamed from: c */
    public static final int m148815c(ByteReadPacket byteReadPacket, ByteBuffer dst) throws EOFException {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        Intrinsics.m151744j(dst, "dst");
        int iM148813a = m148813a(byteReadPacket, dst, 0);
        if (!dst.hasRemaining()) {
            return iM148813a;
        }
        throw new EOFException("Not enough data in packet to fill buffer: " + dst.remaining() + " more bytes required");
    }
}
