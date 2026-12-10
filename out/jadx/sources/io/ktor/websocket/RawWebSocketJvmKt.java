package io.ktor.websocket;

import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "", "maxFrameSize", "", "masking", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/websocket/WebSocketSession;", "a", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JZLkotlin/coroutines/CoroutineContext;)Lio/ktor/websocket/WebSocketSession;", "ktor-websockets"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RawWebSocketJvmKt {
    /* JADX INFO: renamed from: a */
    public static final WebSocketSession m149283a(ByteReadChannel input, ByteWriteChannel output, long j3, boolean z2, CoroutineContext coroutineContext) {
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(output, "output");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        return new RawWebSocketJvm(input, output, j3, z2, coroutineContext, null, 32, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ WebSocketSession m149284b(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j3, boolean z2, CoroutineContext coroutineContext, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            j3 = 2147483647L;
        }
        return m149283a(byteReadChannel, byteWriteChannel, j3, (i3 & 8) != 0 ? false : z2, coroutineContext);
    }
}
