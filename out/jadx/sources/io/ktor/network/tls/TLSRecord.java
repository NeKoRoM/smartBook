package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.ByteReadPacket;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lio/ktor/network/tls/TLSRecord;", "", "Lio/ktor/network/tls/TLSRecordType;", "type", "Lio/ktor/network/tls/TLSVersion;", "version", "Lio/ktor/utils/io/core/ByteReadPacket;", "packet", "<init>", "(Lio/ktor/network/tls/TLSRecordType;Lio/ktor/network/tls/TLSVersion;Lio/ktor/utils/io/core/ByteReadPacket;)V", "a", "Lio/ktor/network/tls/TLSRecordType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/network/tls/TLSRecordType;", "Lio/ktor/network/tls/TLSVersion;", "c", "()Lio/ktor/network/tls/TLSVersion;", "Lio/ktor/utils/io/core/ByteReadPacket;", "()Lio/ktor/utils/io/core/ByteReadPacket;", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TLSRecord {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TLSRecordType type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TLSVersion version;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ByteReadPacket packet;

    public TLSRecord(TLSRecordType type, TLSVersion version, ByteReadPacket packet) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(packet, "packet");
        this.type = type;
        this.version = version;
        this.packet = packet;
    }

    public /* synthetic */ TLSRecord(TLSRecordType tLSRecordType, TLSVersion tLSVersion, ByteReadPacket byteReadPacket, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? TLSRecordType.Handshake : tLSRecordType, (i3 & 2) != 0 ? TLSVersion.TLS12 : tLSVersion, (i3 & 4) != 0 ? ByteReadPacket.INSTANCE.m148836a() : byteReadPacket);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ByteReadPacket getPacket() {
        return this.packet;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TLSRecordType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TLSVersion getVersion() {
        return this.version;
    }
}
