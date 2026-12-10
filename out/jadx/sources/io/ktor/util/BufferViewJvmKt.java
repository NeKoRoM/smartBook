package io.ktor.util;

import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.internal.jvm.ErrorsKt;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Ljava/nio/channels/ReadableByteChannel;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "buffer", "", "a", "(Ljava/nio/channels/ReadableByteChannel;Lio/ktor/utils/io/core/internal/ChunkBuffer;)I", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BufferViewJvmKt {
    /* JADX INFO: renamed from: a */
    public static final int m148056a(ReadableByteChannel readableByteChannel, ChunkBuffer buffer) throws IOException {
        Intrinsics.m151744j(readableByteChannel, "<this>");
        Intrinsics.m151744j(buffer, "buffer");
        if (buffer.getLimit() - buffer.getWritePosition() == 0) {
            return 0;
        }
        int limit = buffer.getLimit() - buffer.getWritePosition();
        if (1 > limit) {
            throw new IllegalArgumentException(("size 1 is greater than buffer's remaining capacity " + limit).toString());
        }
        ByteBuffer byteBufferDuplicate = buffer.getMemory().duplicate();
        Intrinsics.m151741g(byteBufferDuplicate);
        int writePosition = buffer.getWritePosition();
        byteBufferDuplicate.limit(buffer.getLimit());
        byteBufferDuplicate.position(writePosition);
        int i3 = readableByteChannel.read(byteBufferDuplicate);
        int iPosition = byteBufferDuplicate.position() - writePosition;
        if (iPosition < 0 || iPosition > limit) {
            ErrorsKt.m149129a(iPosition, 1);
            throw new KotlinNothingValueException();
        }
        buffer.m148755a(iPosition);
        return i3;
    }
}
