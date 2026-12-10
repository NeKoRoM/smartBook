package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.selector.SelectorManager;
import java.io.Closeable;
import java.lang.reflect.InvocationTargetException;
import java.net.StandardProtocolFamily;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.SelectorProvider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b*\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/network/selector/SelectorManager;", "selector", "Lio/ktor/network/sockets/SocketAddress;", "remoteAddress", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "socketOptions", "Lio/ktor/network/sockets/Socket;", "a", "(Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketAddress;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/nio/channels/spi/SelectorProvider;", "address", "Ljava/nio/channels/SocketChannel;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/channels/spi/SelectorProvider;Lio/ktor/network/sockets/SocketAddress;)Ljava/nio/channels/SocketChannel;", "ktor-network"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ConnectUtilsJvmKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m147619a(SelectorManager selectorManager, SocketAddress socketAddress, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, Continuation continuation) throws Throwable {
        ConnectUtilsJvmKt$connect$1 connectUtilsJvmKt$connect$1;
        Closeable closeable;
        if (continuation instanceof ConnectUtilsJvmKt$connect$1) {
            connectUtilsJvmKt$connect$1 = (ConnectUtilsJvmKt$connect$1) continuation;
            int i3 = connectUtilsJvmKt$connect$1.f168522o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                connectUtilsJvmKt$connect$1.f168522o = i3 - Integer.MIN_VALUE;
            } else {
                connectUtilsJvmKt$connect$1 = new ConnectUtilsJvmKt$connect$1(continuation);
            }
        } else {
            connectUtilsJvmKt$connect$1 = new ConnectUtilsJvmKt$connect$1(continuation);
        }
        Object obj = connectUtilsJvmKt$connect$1.f168521n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = connectUtilsJvmKt$connect$1.f168522o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            SocketChannel connect$lambda$2 = m147620b(selectorManager.getProvider(), socketAddress);
            try {
                if (socketAddress instanceof InetSocketAddress) {
                    Intrinsics.m151743i(connect$lambda$2, "connect$lambda$2");
                    JavaSocketOptionsKt.m147654a(connect$lambda$2, tCPClientSocketOptions);
                }
                Intrinsics.m151743i(connect$lambda$2, "connect$lambda$2");
                JavaSocketOptionsKt.m147656c(connect$lambda$2);
                SocketImpl socketImpl = new SocketImpl(connect$lambda$2, selectorManager, tCPClientSocketOptions);
                java.net.SocketAddress socketAddressM147652a = JavaSocketAddressUtilsKt.m147652a(socketAddress);
                connectUtilsJvmKt$connect$1.f168519l = connect$lambda$2;
                connectUtilsJvmKt$connect$1.f168520m = socketImpl;
                connectUtilsJvmKt$connect$1.f168522o = 1;
                return socketImpl.m147681s(socketAddressM147652a, connectUtilsJvmKt$connect$1) == objF ? objF : socketImpl;
            } catch (Throwable th) {
                th = th;
                closeable = connect$lambda$2;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            SocketImpl socketImpl2 = (SocketImpl) connectUtilsJvmKt$connect$1.f168520m;
            closeable = (Closeable) connectUtilsJvmKt$connect$1.f168519l;
            try {
                ResultKt.m150695b(obj);
                return socketImpl2;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        closeable.close();
        throw th;
    }

    /* JADX INFO: renamed from: b */
    public static final SocketChannel m147620b(SelectorProvider selectorProvider, SocketAddress address) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.m151744j(selectorProvider, "<this>");
        Intrinsics.m151744j(address, "address");
        if (address instanceof InetSocketAddress) {
            return selectorProvider.openSocketChannel();
        }
        if (!(address instanceof UnixSocketAddress)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objInvoke = SelectorProvider.class.getMethod("openSocketChannel", AbstractC24732c.m147737a()).invoke(selectorProvider, StandardProtocolFamily.valueOf("UNIX"));
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type java.nio.channels.SocketChannel");
        return (SocketChannel) objInvoke;
    }
}
