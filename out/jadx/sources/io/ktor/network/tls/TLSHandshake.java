package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.ByteReadPacket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lio/ktor/network/tls/TLSHandshake;", "", "<init>", "()V", "Lio/ktor/network/tls/TLSHandshakeType;", "a", "Lio/ktor/network/tls/TLSHandshakeType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/network/tls/TLSHandshakeType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/network/tls/TLSHandshakeType;)V", "type", "Lio/ktor/utils/io/core/ByteReadPacket;", "Lio/ktor/utils/io/core/ByteReadPacket;", "()Lio/ktor/utils/io/core/ByteReadPacket;", "c", "(Lio/ktor/utils/io/core/ByteReadPacket;)V", "packet", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TLSHandshake {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private TLSHandshakeType type = TLSHandshakeType.HelloRequest;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ByteReadPacket packet = ByteReadPacket.INSTANCE.m148836a();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ByteReadPacket getPacket() {
        return this.packet;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TLSHandshakeType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: c */
    public final void m147929c(ByteReadPacket byteReadPacket) {
        Intrinsics.m151744j(byteReadPacket, "<set-?>");
        this.packet = byteReadPacket;
    }

    /* JADX INFO: renamed from: d */
    public final void m147930d(TLSHandshakeType tLSHandshakeType) {
        Intrinsics.m151744j(tLSHandshakeType, "<set-?>");
        this.type = tLSHandshakeType;
    }
}
