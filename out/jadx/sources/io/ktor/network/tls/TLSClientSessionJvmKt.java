package io.ktor.network.tls;

import io.ktor.network.sockets.Socket;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0080@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m150671d2 = {"Lio/ktor/network/sockets/Socket;", "socket", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "Lio/ktor/network/tls/TLSConfig;", "config", "Lkotlin/coroutines/CoroutineContext;", "context", "a", "(Lio/ktor/network/sockets/Socket;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/network/tls/TLSConfig;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TLSClientSessionJvmKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m147904a(Socket socket, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, TLSConfig tLSConfig, CoroutineContext coroutineContext, Continuation continuation) throws TLSException {
        TLSClientSessionJvmKt$openTLSSession$1 tLSClientSessionJvmKt$openTLSSession$1;
        Socket socket2;
        TLSClientHandshake tLSClientHandshake;
        if (continuation instanceof TLSClientSessionJvmKt$openTLSSession$1) {
            tLSClientSessionJvmKt$openTLSSession$1 = (TLSClientSessionJvmKt$openTLSSession$1) continuation;
            int i3 = tLSClientSessionJvmKt$openTLSSession$1.f168858p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tLSClientSessionJvmKt$openTLSSession$1.f168858p = i3 - Integer.MIN_VALUE;
            } else {
                tLSClientSessionJvmKt$openTLSSession$1 = new TLSClientSessionJvmKt$openTLSSession$1(continuation);
            }
        } else {
            tLSClientSessionJvmKt$openTLSSession$1 = new TLSClientSessionJvmKt$openTLSSession$1(continuation);
        }
        Object obj = tLSClientSessionJvmKt$openTLSSession$1.f168857o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = tLSClientSessionJvmKt$openTLSSession$1.f168858p;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                TLSClientHandshake tLSClientHandshake2 = new TLSClientHandshake(byteReadChannel, byteWriteChannel, tLSConfig, coroutineContext);
                tLSClientSessionJvmKt$openTLSSession$1.f168854l = socket;
                tLSClientSessionJvmKt$openTLSSession$1.f168855m = coroutineContext;
                tLSClientSessionJvmKt$openTLSSession$1.f168856n = tLSClientHandshake2;
                tLSClientSessionJvmKt$openTLSSession$1.f168858p = 1;
                if (tLSClientHandshake2.m147890z(tLSClientSessionJvmKt$openTLSSession$1) == objF) {
                    return objF;
                }
                socket2 = socket;
                tLSClientHandshake = tLSClientHandshake2;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tLSClientHandshake = (TLSClientHandshake) tLSClientSessionJvmKt$openTLSSession$1.f168856n;
                coroutineContext = (CoroutineContext) tLSClientSessionJvmKt$openTLSSession$1.f168855m;
                socket2 = (Socket) tLSClientSessionJvmKt$openTLSSession$1.f168854l;
                ResultKt.m150695b(obj);
            }
            return new TLSSocket(tLSClientHandshake.getInput(), tLSClientHandshake.getOutput(), socket2, coroutineContext);
        } catch (ClosedSendChannelException e3) {
            throw new TLSException("Negotiation failed due to EOS", e3);
        }
    }
}
