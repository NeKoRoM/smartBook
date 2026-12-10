package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.util.PoolsKt;
import io.ktor.utils.p391io.core.ByteBuffersKt;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J#\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J4\u0010\u001b\u001a\u00020\u00072#\u0010\u001a\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\u0017H\u0017¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R*\u0010*\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00170(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00100R\u001a\u00105\u001a\u00020\u000e8VX\u0097\u0004¢\u0006\f\u0012\u0004\b4\u0010\u000b\u001a\u0004\b2\u00103\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00066"}, m150671d2 = {"Lio/ktor/network/sockets/DatagramSendChannel;", "Lkotlinx/coroutines/channels/SendChannel;", "Lio/ktor/network/sockets/Datagram;", "Ljava/nio/ByteBuffer;", "buffer", "Lio/ktor/network/sockets/SocketAddress;", "address", "", "h", "(Ljava/nio/ByteBuffer;Lio/ktor/network/sockets/SocketAddress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "", "cause", "", "f", "(Ljava/lang/Throwable;)Z", "element", "Lkotlinx/coroutines/channels/ChannelResult;", "i", "(Lio/ktor/network/sockets/Datagram;)Ljava/lang/Object;", "g", "(Lio/ktor/network/sockets/Datagram;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "handler", "z", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/nio/channels/DatagramChannel;", "Ljava/nio/channels/DatagramChannel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/nio/channels/DatagramChannel;", "channel", "Lio/ktor/network/sockets/DatagramSocketImpl;", "c", "Lio/ktor/network/sockets/DatagramSocketImpl;", "e", "()Lio/ktor/network/sockets/DatagramSocketImpl;", "socket", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/atomicfu/AtomicRef;", "onCloseHandler", "Lkotlinx/atomicfu/AtomicBoolean;", "Lkotlinx/atomicfu/AtomicBoolean;", "closed", "closedCause", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "lock", "E", "()Z", "isClosedForSend$annotations", "isClosedForSend", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DatagramSendChannel implements SendChannel<Datagram> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DatagramChannel channel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DatagramSocketImpl socket;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AtomicRef onCloseHandler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AtomicBoolean closed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AtomicRef closedCause;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Mutex lock;

    /* JADX INFO: renamed from: b */
    private final void m147627b() {
        do {
            Function1 function1 = (Function1) this.onCloseHandler.getValue();
            if (function1 == DatagramSendChannelKt.f168552b) {
                return;
            }
            if (function1 != null) {
                if (!this.onCloseHandler.m158237a(function1, DatagramSendChannelKt.f168552b)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                function1.invoke(this.closedCause.getValue());
                return;
            }
        } while (!this.onCloseHandler.m158237a(null, DatagramSendChannelKt.f168551a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005f -> B:18:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h */
    public final java.lang.Object m147628h(java.nio.ByteBuffer r8, io.ktor.network.sockets.SocketAddress r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1 r0 = (io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1) r0
            int r1 = r0.f168550q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f168550q = r1
            goto L18
        L13:
            io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1 r0 = new io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f168548o
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f168550q
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r8 = r0.f168547n
            io.ktor.network.sockets.SocketAddress r8 = (io.ktor.network.sockets.SocketAddress) r8
            java.lang.Object r9 = r0.f168546m
            java.nio.ByteBuffer r9 = (java.nio.ByteBuffer) r9
            java.lang.Object r2 = r0.f168545l
            io.ktor.network.sockets.DatagramSendChannel r2 = (io.ktor.network.sockets.DatagramSendChannel) r2
            kotlin.ResultKt.m150695b(r10)
            r6 = r9
            r9 = r8
            r8 = r6
            goto L62
        L38:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L40:
            kotlin.ResultKt.m150695b(r10)
            r2 = r7
        L44:
            io.ktor.network.sockets.DatagramSocketImpl r10 = r2.socket
            io.ktor.network.selector.SelectInterest r4 = io.ktor.network.selector.SelectInterest.WRITE
            r10.mo147576e0(r4, r3)
            io.ktor.network.sockets.DatagramSocketImpl r10 = r2.socket
            io.ktor.network.selector.SelectorManager r10 = r10.getSelector()
            io.ktor.network.sockets.DatagramSocketImpl r5 = r2.socket
            r0.f168545l = r2
            r0.f168546m = r8
            r0.f168547n = r9
            r0.f168550q = r3
            java.lang.Object r10 = r10.mo147580U(r5, r4, r0)
            if (r10 != r1) goto L62
            return r1
        L62:
            java.nio.channels.DatagramChannel r10 = r2.channel
            java.net.SocketAddress r4 = io.ktor.network.sockets.JavaSocketAddressUtilsKt.m147652a(r9)
            int r10 = r10.send(r8, r4)
            if (r10 == 0) goto L44
            io.ktor.network.sockets.DatagramSocketImpl r8 = r2.socket
            io.ktor.network.selector.SelectInterest r9 = io.ktor.network.selector.SelectInterest.WRITE
            r10 = 0
            r8.mo147576e0(r9, r10)
            kotlin.Unit r8 = kotlin.Unit.f175455a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSendChannel.m147628h(java.nio.ByteBuffer, io.ktor.network.sockets.SocketAddress, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: E */
    public boolean mo147630E() {
        return this.socket.isClosed();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final DatagramChannel getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final DatagramSocketImpl getSocket() {
        return this.socket;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: f */
    public boolean mo147634f(Throwable cause) {
        if (!this.closed.m158214a(false, true)) {
            return false;
        }
        this.closedCause.m158240d(cause);
        if (!this.socket.isClosed()) {
            this.socket.close();
        }
        m147627b();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Object mo147631H(Datagram datagram, Continuation continuation) throws Throwable {
        DatagramSendChannel$send$1 datagramSendChannel$send$1;
        Mutex mutex;
        DatagramSendChannel datagramSendChannel;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof DatagramSendChannel$send$1) {
            datagramSendChannel$send$1 = (DatagramSendChannel$send$1) continuation;
            int i3 = datagramSendChannel$send$1.f168539q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                datagramSendChannel$send$1.f168539q = i3 - Integer.MIN_VALUE;
            } else {
                datagramSendChannel$send$1 = new DatagramSendChannel$send$1(this, continuation);
            }
        } else {
            datagramSendChannel$send$1 = new DatagramSendChannel$send$1(this, continuation);
        }
        Object obj = datagramSendChannel$send$1.f168537o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = datagramSendChannel$send$1.f168539q;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                mutex = this.lock;
                datagramSendChannel$send$1.f168534l = this;
                datagramSendChannel$send$1.f168535m = datagram;
                datagramSendChannel$send$1.f168536n = mutex;
                datagramSendChannel$send$1.f168539q = 1;
                if (mutex.mo159705d(null, datagramSendChannel$send$1) == objF) {
                    return objF;
                }
                datagramSendChannel = this;
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) datagramSendChannel$send$1.f168534l;
                    try {
                        ResultKt.m150695b(obj);
                        Unit unit = Unit.f175455a;
                        mutex2.mo159706e(null);
                        return Unit.f175455a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.mo159706e(null);
                        throw th;
                    }
                }
                Mutex mutex3 = (Mutex) datagramSendChannel$send$1.f168536n;
                Datagram datagram2 = (Datagram) datagramSendChannel$send$1.f168535m;
                datagramSendChannel = (DatagramSendChannel) datagramSendChannel$send$1.f168534l;
                ResultKt.m150695b(obj);
                mutex = mutex3;
                datagram = datagram2;
            }
            CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
            DatagramSendChannel$send$2$1 datagramSendChannel$send$2$1 = new DatagramSendChannel$send$2$1(datagram, datagramSendChannel, null);
            datagramSendChannel$send$1.f168534l = mutex;
            datagramSendChannel$send$1.f168535m = null;
            datagramSendChannel$send$1.f168536n = null;
            datagramSendChannel$send$1.f168539q = 2;
            if (kotlinx.coroutines.BuildersKt.m158288g(coroutineDispatcherM158454b, datagramSendChannel$send$2$1, datagramSendChannel$send$1) == objF) {
                return objF;
            }
            mutex2 = mutex;
            Unit unit2 = Unit.f175455a;
            mutex2.mo159706e(null);
            return Unit.f175455a;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.mo159706e(null);
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Object mo147629A(Datagram element) {
        Intrinsics.m151744j(element, "element");
        if (!Mutex.DefaultImpls.m159708b(this.lock, null, 1, null)) {
            return ChannelResult.INSTANCE.m158906b();
        }
        try {
            ObjectPool objectPoolM148021b = PoolsKt.m148021b();
            Object objMo147450E1 = objectPoolM148021b.mo147450E1();
            try {
                ByteBuffer byteBuffer = (ByteBuffer) objMo147450E1;
                ByteBuffersKt.m148814b(element.getPacket().m148832X0(), byteBuffer);
                boolean z2 = this.channel.send(byteBuffer, JavaSocketAddressUtilsKt.m147652a(element.getAddress())) == 0;
                Unit unit = Unit.f175455a;
                objectPoolM148021b.mo148996J0(objMo147450E1);
                Mutex.DefaultImpls.m159709c(this.lock, null, 1, null);
                if (z2) {
                    element.getPacket().release();
                }
                return ChannelResult.INSTANCE.m158907c(Unit.f175455a);
            } catch (Throwable th) {
                objectPoolM148021b.mo148996J0(objMo147450E1);
                throw th;
            }
        } catch (Throwable th2) {
            Mutex.DefaultImpls.m159709c(this.lock, null, 1, null);
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: z */
    public void mo147637z(Function1 handler) {
        Intrinsics.m151744j(handler, "handler");
        if (this.onCloseHandler.m158237a(null, handler)) {
            return;
        }
        if (this.onCloseHandler.getValue() != DatagramSendChannelKt.f168551a) {
            DatagramSendChannelKt.m147642e((Function1) this.onCloseHandler.getValue());
        } else {
            if (!this.onCloseHandler.m158237a(DatagramSendChannelKt.f168551a, DatagramSendChannelKt.f168552b)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            handler.invoke(this.closedCause.getValue());
        }
    }
}
