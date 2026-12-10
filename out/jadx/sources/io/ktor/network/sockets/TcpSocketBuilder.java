package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.selector.SelectorManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0019\b\u0002\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0012\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m150671d2 = {"Lio/ktor/network/sockets/TcpSocketBuilder;", "Lio/ktor/network/sockets/Configurable;", "Lio/ktor/network/sockets/SocketOptions;", "Lio/ktor/network/selector/SelectorManager;", "selector", "options", "<init>", "(Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketOptions;)V", "Lio/ktor/network/sockets/SocketAddress;", "remoteAddress", "Lkotlin/Function1;", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "", "Lkotlin/ExtensionFunctionType;", "configure", "Lio/ktor/network/sockets/Socket;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/network/sockets/SocketAddress;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lio/ktor/network/selector/SelectorManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/network/sockets/SocketOptions;", "getOptions", "()Lio/ktor/network/sockets/SocketOptions;", "(Lio/ktor/network/sockets/SocketOptions;)V", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TcpSocketBuilder implements Configurable<TcpSocketBuilder, SocketOptions> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SelectorManager selector;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private SocketOptions options;

    public TcpSocketBuilder(SelectorManager selector, SocketOptions options) {
        Intrinsics.m151744j(selector, "selector");
        Intrinsics.m151744j(options, "options");
        this.selector = selector;
        this.options = options;
    }

    @Override // io.ktor.network.sockets.Configurable
    /* JADX INFO: renamed from: a */
    public void mo147616a(SocketOptions socketOptions) {
        Intrinsics.m151744j(socketOptions, "<set-?>");
        this.options = socketOptions;
    }

    @Override // io.ktor.network.sockets.Configurable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public TcpSocketBuilder mo147617b(Function1 function1) {
        return (TcpSocketBuilder) Configurable.DefaultImpls.m147618a(this, function1);
    }

    /* JADX INFO: renamed from: d */
    public final Object m147717d(SocketAddress socketAddress, Function1 function1, Continuation continuation) {
        SelectorManager selectorManager = this.selector;
        SocketOptions.TCPClientSocketOptions tCPClientSocketOptionsM147696k = getOptions().m147689g().m147696k();
        function1.invoke(tCPClientSocketOptionsM147696k);
        return ConnectUtilsJvmKt.m147619a(selectorManager, socketAddress, tCPClientSocketOptionsM147696k, continuation);
    }

    @Override // io.ktor.network.sockets.Configurable
    public SocketOptions getOptions() {
        return this.options;
    }
}
