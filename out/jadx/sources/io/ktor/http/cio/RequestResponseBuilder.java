package io.ktor.http.cio;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.HttpMethod;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.InsufficientSpaceException;
import io.ktor.utils.p391io.core.StringsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lio/ktor/http/cio/RequestResponseBuilder;", "", "<init>", "()V", "Lio/ktor/http/HttpMethod;", "method", "", "uri", "version", "", "e", "(Lio/ktor/http/HttpMethod;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "name", "value", "c", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/core/ByteReadPacket;", "a", "()Lio/ktor/utils/io/core/ByteReadPacket;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/BytePacketBuilder;", "packet", "ktor-http-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RequestResponseBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BytePacketBuilder packet = new BytePacketBuilder(null, 1, null);

    /* JADX INFO: renamed from: a */
    public final ByteReadPacket m147413a() {
        return this.packet.m148827r0();
    }

    /* JADX INFO: renamed from: b */
    public final void m147414b() throws InsufficientSpaceException {
        this.packet.m148922K(Ascii.f52480CR);
        this.packet.m148922K((byte) 10);
    }

    /* JADX INFO: renamed from: c */
    public final void m147415c(CharSequence name, CharSequence value) throws InsufficientSpaceException {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        this.packet.append(name);
        this.packet.append(": ");
        this.packet.append(value);
        this.packet.m148922K(Ascii.f52480CR);
        this.packet.m148922K((byte) 10);
    }

    /* JADX INFO: renamed from: d */
    public final void m147416d() {
        this.packet.release();
    }

    /* JADX INFO: renamed from: e */
    public final void m147417e(HttpMethod method, CharSequence uri, CharSequence version) throws InsufficientSpaceException {
        Intrinsics.m151744j(method, "method");
        Intrinsics.m151744j(uri, "uri");
        Intrinsics.m151744j(version, "version");
        StringsKt.m148974m(this.packet, method.getValue(), 0, 0, null, 14, null);
        this.packet.m148922K((byte) 32);
        StringsKt.m148974m(this.packet, uri, 0, 0, null, 14, null);
        this.packet.m148922K((byte) 32);
        StringsKt.m148974m(this.packet, version, 0, 0, null, 14, null);
        this.packet.m148922K(Ascii.f52480CR);
        this.packet.m148922K((byte) 10);
    }
}
