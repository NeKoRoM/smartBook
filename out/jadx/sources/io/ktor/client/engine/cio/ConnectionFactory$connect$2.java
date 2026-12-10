package io.ktor.client.engine.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.sockets.SocketOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class ConnectionFactory$connect$2 extends Lambda implements Function1<SocketOptions.TCPClientSocketOptions, Unit> {

    /* JADX INFO: renamed from: g */
    public static final ConnectionFactory$connect$2 f166534g = new ConnectionFactory$connect$2();

    ConnectionFactory$connect$2() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m146188b(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        Intrinsics.m151744j(tCPClientSocketOptions, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146188b((SocketOptions.TCPClientSocketOptions) obj);
        return Unit.f175455a;
    }
}
