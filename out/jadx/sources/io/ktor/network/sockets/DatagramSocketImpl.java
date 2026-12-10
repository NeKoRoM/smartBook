package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.util.PoolsKt;
import io.ktor.utils.p391io.core.BytePacketBuilder;
import io.ktor.utils.p391io.core.OutputArraysJVMKt;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0013\u0010\u0006\u001a\u00020\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0082Pø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00188\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001b\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m150671d2 = {"Lio/ktor/network/sockets/DatagramSocketImpl;", "Lio/ktor/network/sockets/BoundDatagramSocket;", "Lio/ktor/network/sockets/ConnectedDatagramSocket;", "Lio/ktor/network/sockets/NIOSocketImpl;", "Ljava/nio/channels/DatagramChannel;", "Lio/ktor/network/sockets/Datagram;", "w", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/nio/ByteBuffer;", "buffer", "x", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "o", "Ljava/nio/channels/DatagramChannel;", "v", "()Ljava/nio/channels/DatagramChannel;", "channel", "Lkotlinx/coroutines/channels/SendChannel;", TtmlNode.TAG_P, "Lkotlinx/coroutines/channels/SendChannel;", "sender", "Lkotlinx/coroutines/channels/ReceiveChannel;", CampaignEx.JSON_KEY_AD_Q, "Lkotlinx/coroutines/channels/ReceiveChannel;", "getReceiver$annotations", "receiver", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DatagramSocketImpl extends NIOSocketImpl<DatagramChannel> implements BoundDatagramSocket, ConnectedDatagramSocket {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final DatagramChannel channel;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final SendChannel sender;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final ReceiveChannel receiver;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final Object m147646w(Continuation continuation) {
        ByteBuffer byteBuffer = (ByteBuffer) PoolsKt.m148021b().mo147450E1();
        try {
            java.net.SocketAddress socketAddressReceive = getChannel().receive(byteBuffer);
            if (socketAddressReceive == null) {
                return m147647x(byteBuffer, continuation);
            }
            mo147576e0(SelectInterest.READ, false);
            byteBuffer.flip();
            BytePacketBuilder bytePacketBuilder = new BytePacketBuilder(null, 1, null);
            try {
                OutputArraysJVMKt.m148940a(bytePacketBuilder, byteBuffer);
                Datagram datagram = new Datagram(bytePacketBuilder.m148827r0(), JavaSocketAddressUtilsKt.m147653b(socketAddressReceive));
                PoolsKt.m148021b().mo148996J0(byteBuffer);
                return datagram;
            } catch (Throwable th) {
                bytePacketBuilder.release();
                throw th;
            }
        } catch (Throwable th2) {
            PoolsKt.m148021b().mo148996J0(byteBuffer);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0050 -> B:33:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: x */
    public final java.lang.Object m147647x(java.nio.ByteBuffer r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1 r0 = (io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1) r0
            int r1 = r0.f168562p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f168562p = r1
            goto L18
        L13:
            io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1 r0 = new io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f168560n
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f168562p
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.f168559m
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            java.lang.Object r2 = r0.f168558l
            io.ktor.network.sockets.DatagramSocketImpl r2 = (io.ktor.network.sockets.DatagramSocketImpl) r2
            kotlin.ResultKt.m150695b(r7)
            goto L53
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.m150695b(r7)
            r2 = r5
        L3d:
            io.ktor.network.selector.SelectInterest r7 = io.ktor.network.selector.SelectInterest.READ
            r2.mo147576e0(r7, r3)
            io.ktor.network.selector.SelectorManager r4 = r2.getSelector()
            r0.f168558l = r2
            r0.f168559m = r6
            r0.f168562p = r3
            java.lang.Object r7 = r4.mo147580U(r2, r7, r0)
            if (r7 != r1) goto L53
            return r1
        L53:
            java.nio.channels.DatagramChannel r7 = r2.getChannel()     // Catch: java.lang.Throwable -> L8a
            java.net.SocketAddress r7 = r7.receive(r6)     // Catch: java.lang.Throwable -> L8a
            if (r7 != 0) goto L5e
            goto L3d
        L5e:
            io.ktor.network.selector.SelectInterest r0 = io.ktor.network.selector.SelectInterest.READ
            r1 = 0
            r2.mo147576e0(r0, r1)
            r6.flip()
            io.ktor.utils.io.core.BytePacketBuilder r0 = new io.ktor.utils.io.core.BytePacketBuilder
            r1 = 0
            r0.<init>(r1, r3, r1)
            io.ktor.utils.p391io.core.OutputArraysJVMKt.m148940a(r0, r6)     // Catch: java.lang.Throwable -> L85
            io.ktor.utils.io.core.ByteReadPacket r0 = r0.m148827r0()     // Catch: java.lang.Throwable -> L85
            io.ktor.network.sockets.SocketAddress r7 = io.ktor.network.sockets.JavaSocketAddressUtilsKt.m147653b(r7)
            io.ktor.network.sockets.Datagram r1 = new io.ktor.network.sockets.Datagram
            r1.<init>(r0, r7)
            io.ktor.utils.io.pool.ObjectPool r7 = io.ktor.network.util.PoolsKt.m148021b()
            r7.mo148996J0(r6)
            return r1
        L85:
            r6 = move-exception
            r0.release()
            throw r6
        L8a:
            r7 = move-exception
            io.ktor.utils.io.pool.ObjectPool r0 = io.ktor.network.util.PoolsKt.m148021b()
            r0.mo148996J0(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSocketImpl.m147647x(java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.network.sockets.NIOSocketImpl, io.ktor.network.selector.SelectableBase, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ReceiveChannel.DefaultImpls.m158988a(this.receiver, null, 1, null);
        super.close();
        SendChannel.DefaultImpls.m158990a(this.sender, null, 1, null);
    }

    @Override // io.ktor.network.sockets.NIOSocketImpl, io.ktor.network.selector.SelectableBase, io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: v, reason: from getter */
    public DatagramChannel getChannel() {
        return this.channel;
    }
}
