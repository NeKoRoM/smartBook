package io.ktor.utils.p391io.core;

import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/ByteReadPacket;", "a", "(Lio/ktor/utils/io/core/BytePacketBuilder;)Lio/ktor/utils/io/core/ByteReadPacket;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PreviewKt {
    /* JADX INFO: renamed from: a */
    public static final ByteReadPacket m148956a(BytePacketBuilder bytePacketBuilder) {
        Intrinsics.m151744j(bytePacketBuilder, "<this>");
        ChunkBuffer chunkBufferM148932q = bytePacketBuilder.m148932q();
        return chunkBufferM148932q == ChunkBuffer.INSTANCE.m148993a() ? ByteReadPacket.INSTANCE.m148836a() : new ByteReadPacket(BuffersKt.m148807a(chunkBufferM148932q), bytePacketBuilder.m148829w0());
    }
}
