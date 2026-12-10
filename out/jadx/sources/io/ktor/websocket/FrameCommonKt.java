package io.ktor.websocket;

import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.Input;
import io.ktor.utils.p391io.core.InputPrimitivesKt;
import io.ktor.utils.p391io.core.OutputKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lio/ktor/websocket/Frame$Close;", "Lio/ktor/websocket/CloseReason;", "a", "(Lio/ktor/websocket/Frame$Close;)Lio/ktor/websocket/CloseReason;", "ktor-websockets"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class FrameCommonKt {
    /* JADX INFO: renamed from: a */
    public static final CloseReason m149242a(Frame.Close close) {
        Intrinsics.m151744j(close, "<this>");
        if (close.getData().length < 2) {
            return null;
        }
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            OutputKt.m148944d(bytePacketBuilder, close.getData(), 0, 0, 6, null);
            ByteReadPacket byteReadPacketM148827r0 = bytePacketBuilder.m148827r0();
            return new CloseReason(InputPrimitivesKt.m148912i(byteReadPacketM148827r0), Input.m148850D0(byteReadPacketM148827r0, 0, 0, 3, null));
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }
}
