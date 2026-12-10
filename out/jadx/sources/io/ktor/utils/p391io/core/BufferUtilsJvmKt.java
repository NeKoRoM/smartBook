package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.bits.MemoryJvmKt;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000f\u001a\u00020\b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Ljava/nio/ByteBuffer;", "buffer", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "a", "(Ljava/nio/ByteBuffer;Lio/ktor/utils/io/pool/ObjectPool;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "child", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Ljava/nio/ByteBuffer;)V", "Lio/ktor/utils/io/core/Buffer;", "dst", "", "length", "c", "(Lio/ktor/utils/io/core/Buffer;Ljava/nio/ByteBuffer;I)V", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BufferUtilsJvmKt {
    /* JADX INFO: renamed from: a */
    public static final ChunkBuffer m148803a(ByteBuffer buffer, ObjectPool objectPool) {
        Intrinsics.m151744j(buffer, "buffer");
        Memory.Companion companion = Memory.INSTANCE;
        ByteBuffer byteBufferOrder = buffer.slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.m151743i(byteBufferOrder, "buffer.slice().order(ByteOrder.BIG_ENDIAN)");
        return new ChunkBuffer(Memory.m148711c(byteBufferOrder), null, objectPool, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ChunkBuffer m148804b(ByteBuffer byteBuffer, ObjectPool objectPool, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            objectPool = null;
        }
        return m148803a(byteBuffer, objectPool);
    }

    /* JADX INFO: renamed from: c */
    public static final void m148805c(Buffer buffer, ByteBuffer dst, int i3) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(dst, "dst");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition < i3) {
            throw new EOFException("Not enough bytes to read a buffer content of size " + i3 + '.');
        }
        int iLimit = dst.limit();
        try {
            dst.limit(dst.position() + i3);
            MemoryJvmKt.m148721a(memory, dst, readPosition);
            dst.limit(iLimit);
            Unit unit = Unit.f175455a;
            buffer.m148757c(i3);
        } catch (Throwable th) {
            dst.limit(iLimit);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m148806d(ChunkBuffer chunkBuffer, ByteBuffer child) {
        Intrinsics.m151744j(chunkBuffer, "<this>");
        Intrinsics.m151744j(child, "child");
        chunkBuffer.m148775u(child.limit());
        chunkBuffer.m148756b(child.position());
    }
}
