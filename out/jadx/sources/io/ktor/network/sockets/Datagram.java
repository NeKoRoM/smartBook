package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.ByteReadPacket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lio/ktor/network/sockets/Datagram;", "", "Lio/ktor/utils/io/core/ByteReadPacket;", "packet", "Lio/ktor/network/sockets/SocketAddress;", "address", "<init>", "(Lio/ktor/utils/io/core/ByteReadPacket;Lio/ktor/network/sockets/SocketAddress;)V", "a", "Lio/ktor/utils/io/core/ByteReadPacket;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/network/sockets/SocketAddress;", "()Lio/ktor/network/sockets/SocketAddress;", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class Datagram {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ByteReadPacket packet;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SocketAddress address;

    public Datagram(ByteReadPacket packet, SocketAddress address) {
        Intrinsics.m151744j(packet, "packet");
        Intrinsics.m151744j(address, "address");
        this.packet = packet;
        this.address = address;
        if (packet.m148879Y() <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            return;
        }
        throw new IllegalArgumentException(("Datagram size limit exceeded: " + packet.m148879Y() + " of possible 65535").toString());
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SocketAddress getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ByteReadPacket getPacket() {
        return this.packet;
    }
}
