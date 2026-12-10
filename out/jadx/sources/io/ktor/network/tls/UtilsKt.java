package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\"\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\b"}, m150671d2 = {"Lio/ktor/network/tls/Digest;", "a", "()Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/network/tls/TLSHandshake;", "record", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/BytePacketBuilder;Lio/ktor/network/tls/TLSHandshake;)V", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final BytePacketBuilder m147957a() {
        return Digest.m147779c(new BytePacketBuilder(null, 1, null));
    }

    /* JADX INFO: renamed from: b */
    public static final void m147958b(BytePacketBuilder plusAssign, TLSHandshake record) {
        Intrinsics.m151744j(plusAssign, "$this$plusAssign");
        Intrinsics.m151744j(record, "record");
        if (record.getType() == TLSHandshakeType.HelloRequest) {
            throw new IllegalStateException("Check failed.");
        }
        BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
        try {
            RenderKt.m147843q(bytePacketBuilder, record.getType(), (int) record.getPacket().m148879Y());
            if (record.getPacket().m148879Y() > 0) {
                bytePacketBuilder.m148924Y(record.getPacket().m148832X0());
            }
            Digest.m147784j(plusAssign, bytePacketBuilder.m148827r0());
        } catch (Throwable th) {
            bytePacketBuilder.release();
            throw th;
        }
    }
}
