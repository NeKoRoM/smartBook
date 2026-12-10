package io.ktor.network.tls;

import io.ktor.network.sockets.Socket;
import io.ktor.network.sockets.SocketsKt;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Lio/ktor/network/sockets/Socket;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/network/tls/TLSConfig;", "config", "a", "(Lio/ktor/network/sockets/Socket;Lkotlin/coroutines/CoroutineContext;Lio/ktor/network/tls/TLSConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TLSKt {
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public static final Object m147935a(Socket socket, CoroutineContext coroutineContext, TLSConfig tLSConfig, Continuation continuation) throws Throwable {
        TLSKt$tls$1 tLSKt$tls$1;
        ByteWriteChannel byteWriteChannelM147714e;
        Socket socket2;
        ByteWriteChannel byteWriteChannel;
        Throwable th;
        ByteReadChannel byteReadChannel;
        if (continuation instanceof TLSKt$tls$1) {
            tLSKt$tls$1 = (TLSKt$tls$1) continuation;
            int i3 = tLSKt$tls$1.f168894p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tLSKt$tls$1.f168894p = i3 - Integer.MIN_VALUE;
            } else {
                tLSKt$tls$1 = new TLSKt$tls$1(continuation);
            }
        } else {
            tLSKt$tls$1 = new TLSKt$tls$1(continuation);
        }
        TLSKt$tls$1 tLSKt$tls$2 = tLSKt$tls$1;
        Object obj = tLSKt$tls$2.f168893o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = tLSKt$tls$2.f168894p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            ByteReadChannel byteReadChannelM147712c = SocketsKt.m147712c(socket);
            byteWriteChannelM147714e = SocketsKt.m147714e(socket, false, 1, null);
            try {
                tLSKt$tls$2.f168890l = socket;
                tLSKt$tls$2.f168891m = byteReadChannelM147712c;
                tLSKt$tls$2.f168892n = byteWriteChannelM147714e;
                tLSKt$tls$2.f168894p = 1;
                Object objM147904a = TLSClientSessionJvmKt.m147904a(socket, byteReadChannelM147712c, byteWriteChannelM147714e, tLSConfig, coroutineContext, tLSKt$tls$2);
                if (objM147904a == objF) {
                    return objF;
                }
                obj = objM147904a;
                byteReadChannel = byteReadChannelM147712c;
                return (Socket) obj;
            } catch (Throwable th2) {
                socket2 = socket;
                byteWriteChannel = byteWriteChannelM147714e;
                th = th2;
                byteReadChannel = byteReadChannelM147712c;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteWriteChannel = (ByteWriteChannel) tLSKt$tls$2.f168892n;
            byteReadChannel = (ByteReadChannel) tLSKt$tls$2.f168891m;
            socket2 = (Socket) tLSKt$tls$2.f168890l;
            try {
                ResultKt.m150695b(obj);
                byteWriteChannelM147714e = byteWriteChannel;
                socket = socket2;
                try {
                    return (Socket) obj;
                } catch (Throwable th3) {
                    th = th3;
                    socket2 = socket;
                    byteWriteChannel = byteWriteChannelM147714e;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        byteReadChannel.mo148462m(th);
        byteWriteChannel.mo148451f(th);
        socket2.close();
        throw th;
    }
}
