package io.ktor.utils.p391io.core;

import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/utils/io/core/Output;", "Ljava/nio/ByteBuffer;", "bb", "", "a", "(Lio/ktor/utils/io/core/Output;Ljava/nio/ByteBuffer;)V", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class OutputArraysJVMKt {
    /* JADX INFO: renamed from: a */
    public static final void m148940a(Output output, ByteBuffer bb) {
        Intrinsics.m151744j(output, "<this>");
        Intrinsics.m151744j(bb, "bb");
        int iLimit = bb.limit();
        ChunkBuffer chunkBufferM149032d = UnsafeKt.m149032d(output, 1, null);
        while (true) {
            try {
                bb.limit(bb.position() + Math.min(bb.remaining(), chunkBufferM149032d.getLimit() - chunkBufferM149032d.getWritePosition()));
                BufferPrimitivesJvmKt.m148790a(chunkBufferM149032d, bb);
                bb.limit(iLimit);
                if (!bb.hasRemaining()) {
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
}
