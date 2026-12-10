package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class UDPSocketBuilder$connect$1 extends Lambda implements Function1<SocketOptions.UDPSocketOptions, Unit> {

    /* JADX INFO: renamed from: g */
    public static final UDPSocketBuilder$connect$1 f168635g = new UDPSocketBuilder$connect$1();

    UDPSocketBuilder$connect$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m147734b(SocketOptions.UDPSocketOptions uDPSocketOptions) {
        Intrinsics.m151744j(uDPSocketOptions, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m147734b((SocketOptions.UDPSocketOptions) obj);
        return Unit.f175455a;
    }
}
