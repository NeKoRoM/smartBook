package io.ktor.websocket;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Ljava/nio/ByteBuffer;", "other", "", "a", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)V", "ktor-websockets"}, m150672k = 5, m150673mv = {1, 7, 1}, m150675xi = 48, m150676xs = "io/ktor/websocket/UtilsKt")
final /* synthetic */ class UtilsKt__UtilsJvmKt {
    /* JADX INFO: renamed from: a */
    public static final void m149301a(ByteBuffer byteBuffer, ByteBuffer other) {
        Intrinsics.m151744j(byteBuffer, "<this>");
        Intrinsics.m151744j(other, "other");
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        ByteBuffer byteBufferSlice2 = other.slice();
        int iRemaining = byteBufferSlice2.remaining();
        int iRemaining2 = byteBufferSlice.remaining();
        for (int i3 = 0; i3 < iRemaining2; i3++) {
            byteBufferSlice.put(i3, (byte) (byteBufferSlice.get(i3) ^ byteBufferSlice2.get(i3 % iRemaining)));
        }
    }
}
