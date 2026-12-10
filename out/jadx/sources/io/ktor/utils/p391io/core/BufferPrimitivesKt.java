package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.bits.MemoryJvmKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u000e\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a-\u0010\u001c\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001f\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u001d\u001a#\u0010!\u001a\u00020\u0004*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"\u001a!\u0010$\u001a\u00020\u0011*\u00020\u00002\u0006\u0010#\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%¨\u0006&"}, m150671d2 = {"Lio/ktor/utils/io/core/Buffer;", "", "g", "(Lio/ktor/utils/io/core/Buffer;)S", "", "e", "(Lio/ktor/utils/io/core/Buffer;)I", "", "f", "(Lio/ktor/utils/io/core/Buffer;)J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/Buffer;)F", "", "a", "(Lio/ktor/utils/io/core/Buffer;)D", "value", "", "l", "(Lio/ktor/utils/io/core/Buffer;S)V", "j", "(Lio/ktor/utils/io/core/Buffer;I)V", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/utils/io/core/Buffer;J)V", "", "destination", "offset", "length", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/core/Buffer;[BII)V", "source", "i", "dst", "c", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;I)I", "src", "h", "(Lio/ktor/utils/io/core/Buffer;Lio/ktor/utils/io/core/Buffer;I)V", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BufferPrimitivesKt {
    /* JADX INFO: renamed from: a */
    public static final double m148791a(Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= 8) {
            Double dValueOf = Double.valueOf(memory.getDouble(readPosition));
            buffer.m148757c(8);
            return dValueOf.doubleValue();
        }
        throw new EOFException("Not enough bytes to read a long floating point number of size 8.");
    }

    /* JADX INFO: renamed from: b */
    public static final float m148792b(Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= 4) {
            Float fValueOf = Float.valueOf(memory.getFloat(readPosition));
            buffer.m148757c(4);
            return fValueOf.floatValue();
        }
        throw new EOFException("Not enough bytes to read a floating point number of size 4.");
    }

    /* JADX INFO: renamed from: c */
    public static final int m148793c(Buffer buffer, Buffer dst, int i3) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(dst, "dst");
        if (i3 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i3 > dst.getLimit() - dst.getWritePosition()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= i3) {
            Memory.m148712d(memory, dst.getMemory(), readPosition, i3, dst.getWritePosition());
            dst.m148755a(i3);
            Unit unit = Unit.f175455a;
            buffer.m148757c(i3);
            return i3;
        }
        throw new EOFException("Not enough bytes to read a buffer content of size " + i3 + '.');
    }

    /* JADX INFO: renamed from: d */
    public static final void m148794d(Buffer buffer, byte[] destination, int i3, int i4) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(destination, "destination");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= i4) {
            MemoryJvmKt.m148722b(memory, destination, readPosition, i4, i3);
            Unit unit = Unit.f175455a;
            buffer.m148757c(i4);
        } else {
            throw new EOFException("Not enough bytes to read a byte array of size " + i4 + '.');
        }
    }

    /* JADX INFO: renamed from: e */
    public static final int m148795e(Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= 4) {
            Integer numValueOf = Integer.valueOf(memory.getInt(readPosition));
            buffer.m148757c(4);
            return numValueOf.intValue();
        }
        throw new EOFException("Not enough bytes to read a regular integer of size 4.");
    }

    /* JADX INFO: renamed from: f */
    public static final long m148796f(Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= 8) {
            Long lValueOf = Long.valueOf(memory.getLong(readPosition));
            buffer.m148757c(8);
            return lValueOf.longValue();
        }
        throw new EOFException("Not enough bytes to read a long integer of size 8.");
    }

    /* JADX INFO: renamed from: g */
    public static final short m148797g(Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        ByteBuffer memory = buffer.getMemory();
        int readPosition = buffer.getReadPosition();
        if (buffer.getWritePosition() - readPosition >= 2) {
            Short shValueOf = Short.valueOf(memory.getShort(readPosition));
            buffer.m148757c(2);
            return shValueOf.shortValue();
        }
        throw new EOFException("Not enough bytes to read a short integer of size 2.");
    }

    /* JADX INFO: renamed from: h */
    public static final void m148798h(Buffer buffer, Buffer src, int i3) throws InsufficientSpaceException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(src, "src");
        if (i3 < 0) {
            throw new IllegalArgumentException(("length shouldn't be negative: " + i3).toString());
        }
        if (i3 > src.getWritePosition() - src.getReadPosition()) {
            throw new IllegalArgumentException(("length shouldn't be greater than the source read remaining: " + i3 + " > " + (src.getWritePosition() - src.getReadPosition())).toString());
        }
        if (i3 > buffer.getLimit() - buffer.getWritePosition()) {
            throw new IllegalArgumentException(("length shouldn't be greater than the destination write remaining space: " + i3 + " > " + (buffer.getLimit() - buffer.getWritePosition())).toString());
        }
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < i3) {
            throw new InsufficientSpaceException("buffer readable content", i3, limit);
        }
        Memory.m148712d(src.getMemory(), memory, src.getReadPosition(), i3, writePosition);
        src.m148757c(i3);
        buffer.m148755a(i3);
    }

    /* JADX INFO: renamed from: i */
    public static final void m148799i(Buffer buffer, byte[] source, int i3, int i4) throws InsufficientSpaceException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(source, "source");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < i4) {
            throw new InsufficientSpaceException("byte array", i4, limit);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(source, i3, i4).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.m151743i(byteBufferOrder, "wrap(this, offset, lengt…der(ByteOrder.BIG_ENDIAN)");
        Memory.m148712d(Memory.m148711c(byteBufferOrder), memory, 0, i4, writePosition);
        buffer.m148755a(i4);
    }

    /* JADX INFO: renamed from: j */
    public static final void m148800j(Buffer buffer, int i3) throws InsufficientSpaceException {
        Intrinsics.m151744j(buffer, "<this>");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 4) {
            throw new InsufficientSpaceException("regular integer", 4, limit);
        }
        memory.putInt(writePosition, i3);
        buffer.m148755a(4);
    }

    /* JADX INFO: renamed from: k */
    public static final void m148801k(Buffer buffer, long j3) throws InsufficientSpaceException {
        Intrinsics.m151744j(buffer, "<this>");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 8) {
            throw new InsufficientSpaceException("long integer", 8, limit);
        }
        memory.putLong(writePosition, j3);
        buffer.m148755a(8);
    }

    /* JADX INFO: renamed from: l */
    public static final void m148802l(Buffer buffer, short s2) throws InsufficientSpaceException {
        Intrinsics.m151744j(buffer, "<this>");
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < 2) {
            throw new InsufficientSpaceException("short integer", 2, limit);
        }
        memory.putShort(writePosition, s2);
        buffer.m148755a(2);
    }
}
