package io.ktor.websocket.internals;

import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.StringsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "", "data", "", "a", "(Lio/ktor/utils/io/core/ByteReadPacket;[B)Z", "ktor-websockets"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BytePacketUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m149351a(ByteReadPacket byteReadPacket, byte[] data) {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        Intrinsics.m151744j(data, "data");
        ByteReadPacket byteReadPacketM148832X0 = byteReadPacket.m148832X0();
        byteReadPacketM148832X0.m148885i(byteReadPacketM148832X0.m148879Y() - ((long) data.length));
        return Arrays.equals(StringsKt.m148965d(byteReadPacketM148832X0, 0, 1, null), data);
    }
}
