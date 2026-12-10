package io.ktor.utils.p391io.core;

import io.ktor.utils.p391io.bits.MemoryJvmKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/utils/io/core/Buffer;", "Ljava/nio/ByteBuffer;", "source", "", "a", "(Lio/ktor/utils/io/core/Buffer;Ljava/nio/ByteBuffer;)V", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BufferPrimitivesJvmKt {
    /* JADX INFO: renamed from: a */
    public static final void m148790a(Buffer buffer, ByteBuffer source) throws InsufficientSpaceException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(source, "source");
        int iRemaining = source.remaining();
        ByteBuffer memory = buffer.getMemory();
        int writePosition = buffer.getWritePosition();
        int limit = buffer.getLimit() - writePosition;
        if (limit < iRemaining) {
            throw new InsufficientSpaceException("buffer content", iRemaining, limit);
        }
        MemoryJvmKt.m148723c(source, memory, writePosition);
        buffer.m148755a(iRemaining);
    }
}
