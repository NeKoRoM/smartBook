package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.bits.Memory;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lio/ktor/utils/io/core/Buffer;", "other", "", "maxSize", "a", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;I)I", "c", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;)I", "writeSize", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/Buffer;I)V", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BufferAppendKt {
    /* JADX INFO: renamed from: a */
    public static final int m148778a(Buffer buffer, Buffer other, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(other, "other");
        int iMin = Math.min(other.getWritePosition() - other.getReadPosition(), i3);
        if (buffer.getLimit() - buffer.getWritePosition() <= iMin) {
            m148779b(buffer, iMin);
        }
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        buffer.getLimit();
        ByteBuffer memory2 = other.getMemory();
        int readPosition = other.getReadPosition();
        other.getWritePosition();
        Memory.m148712d(memory2, memory, readPosition, iMin, writePosition);
        other.m148757c(iMin);
        buffer.m148755a(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: b */
    private static final void m148779b(Buffer buffer, int i3) {
        if ((buffer.getLimit() - buffer.getWritePosition()) + (buffer.getCapacity() - buffer.getLimit()) < i3) {
            throw new IllegalArgumentException("Can't append buffer: not enough free space at the end");
        }
        if ((buffer.getWritePosition() + i3) - buffer.getLimit() > 0) {
            buffer.m148767m();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m148780c(Buffer buffer, Buffer other) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(other, "other");
        int writePosition = other.getWritePosition() - other.getReadPosition();
        int readPosition = buffer.getReadPosition();
        if (readPosition < writePosition) {
            throw new IllegalArgumentException("Not enough space in the beginning to prepend bytes");
        }
        int i3 = readPosition - writePosition;
        Memory.m148712d(other.getMemory(), buffer.getMemory(), other.getReadPosition(), writePosition, i3);
        other.m148757c(writePosition);
        buffer.m148769o(i3);
        return writePosition;
    }
}
