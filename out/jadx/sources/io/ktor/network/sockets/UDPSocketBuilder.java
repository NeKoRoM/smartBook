package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bR\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, m150671d2 = {"Lio/ktor/network/sockets/UDPSocketBuilder;", "Lio/ktor/network/sockets/Configurable;", "Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;", "a", "Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;", "e", "(Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;)V", "options", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UDPSocketBuilder implements Configurable<UDPSocketBuilder, SocketOptions.UDPSocketOptions> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private SocketOptions.UDPSocketOptions options;

    @Override // io.ktor.network.sockets.Configurable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public UDPSocketBuilder mo147617b(Function1 function1) {
        return (UDPSocketBuilder) Configurable.DefaultImpls.m147618a(this, function1);
    }

    @Override // io.ktor.network.sockets.Configurable
    /* JADX INFO: renamed from: d, reason: from getter */
    public SocketOptions.UDPSocketOptions getOptions() {
        return this.options;
    }

    @Override // io.ktor.network.sockets.Configurable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo147616a(SocketOptions.UDPSocketOptions uDPSocketOptions) {
        Intrinsics.m151744j(uDPSocketOptions, "<set-?>");
        this.options = uDPSocketOptions;
    }
}
