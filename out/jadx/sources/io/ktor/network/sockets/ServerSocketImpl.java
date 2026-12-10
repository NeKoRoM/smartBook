package io.ktor.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.network.selector.InterestSuspensionsMap;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectableBase;
import io.ktor.network.selector.SelectorManager;
import java.io.IOException;
import java.net.SocketOption;
import java.net.StandardSocketOptions;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002J\u0013\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020\f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, m150671d2 = {"Lio/ktor/network/sockets/ServerSocketImpl;", "Lio/ktor/network/sockets/ServerSocket;", "Lio/ktor/network/selector/Selectable;", "Lio/ktor/network/sockets/Socket;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/nio/channels/SocketChannel;", "nioChannel", "c", "(Ljava/nio/channels/SocketChannel;)Lio/ktor/network/sockets/Socket;", "Lio/ktor/network/selector/SelectInterest;", "interest", "", "state", "", "e0", "(Lio/ktor/network/selector/SelectInterest;Z)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "dispose", "Ljava/nio/channels/ServerSocketChannel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/nio/channels/ServerSocketChannel;", "e", "()Ljava/nio/channels/ServerSocketChannel;", "channel", "Lio/ktor/network/selector/SelectorManager;", "Lio/ktor/network/selector/SelectorManager;", "getSelector", "()Lio/ktor/network/selector/SelectorManager;", "selector", "Lkotlinx/coroutines/CompletableJob;", "f", "Lkotlinx/coroutines/CompletableJob;", "h", "()Lkotlinx/coroutines/CompletableJob;", "socketContext", "", "f1", "()I", "interestedOps", "isClosed", "()Z", "Lio/ktor/network/selector/InterestSuspensionsMap;", "R0", "()Lio/ktor/network/selector/InterestSuspensionsMap;", "suspensions", "Lio/ktor/network/sockets/SocketAddress;", "g", "()Lio/ktor/network/sockets/SocketAddress;", "localAddress", "ktor-network"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ServerSocketImpl implements ServerSocket, Selectable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ServerSocketChannel channel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SelectorManager selector;

    /* JADX INFO: renamed from: d */
    private final /* synthetic */ SelectableBase f168584d;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CompletableJob socketContext;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m147671a(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.network.sockets.ServerSocketImpl$acceptSuspend$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.network.sockets.ServerSocketImpl$acceptSuspend$1 r0 = (io.ktor.network.sockets.ServerSocketImpl$acceptSuspend$1) r0
            int r1 = r0.f168589o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f168589o = r1
            goto L18
        L13:
            io.ktor.network.sockets.ServerSocketImpl$acceptSuspend$1 r0 = new io.ktor.network.sockets.ServerSocketImpl$acceptSuspend$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f168587m
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f168589o
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r2 = r0.f168586l
            io.ktor.network.sockets.ServerSocketImpl r2 = (io.ktor.network.sockets.ServerSocketImpl) r2
            kotlin.ResultKt.m150695b(r6)
            goto L4b
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            kotlin.ResultKt.m150695b(r6)
            r2 = r5
        L39:
            io.ktor.network.selector.SelectInterest r6 = io.ktor.network.selector.SelectInterest.ACCEPT
            r2.mo147576e0(r6, r3)
            io.ktor.network.selector.SelectorManager r4 = r2.selector
            r0.f168586l = r2
            r0.f168589o = r3
            java.lang.Object r6 = r4.mo147580U(r2, r6, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            java.nio.channels.ServerSocketChannel r6 = r2.getChannel()
            java.nio.channels.SocketChannel r6 = r6.accept()
            if (r6 == 0) goto L39
            io.ktor.network.sockets.Socket r6 = r2.m147672c(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.ServerSocketImpl.m147671a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    private final Socket m147672c(SocketChannel nioChannel) throws IOException {
        mo147576e0(SelectInterest.ACCEPT, false);
        nioChannel.configureBlocking(false);
        if (m147675g() instanceof InetSocketAddress) {
            if (JavaSocketOptionsKt.m147655b()) {
                nioChannel.setOption((SocketOption<Boolean>) ((SocketOption<Object>) StandardSocketOptions.TCP_NODELAY), Boolean.TRUE);
            } else {
                nioChannel.socket().setTcpNoDelay(true);
            }
        }
        return new SocketImpl(nioChannel, this.selector, null, 4, null);
    }

    @Override // io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: R0 */
    public InterestSuspensionsMap getSuspensions() {
        return this.f168584d.getSuspensions();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            try {
                getChannel().close();
                this.selector.mo147533T(this);
                mo147597I0().mo158363b();
            } catch (Throwable th) {
                this.selector.mo147533T(this);
                throw th;
            }
        } catch (Throwable th2) {
            mo147597I0().mo158364e(th2);
        }
    }

    @Override // io.ktor.network.sockets.ASocket, kotlinx.coroutines.DisposableHandle
    public void dispose() {
        ServerSocket.DefaultImpls.m147670a(this);
    }

    @Override // io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: e, reason: from getter */
    public ServerSocketChannel getChannel() {
        return this.channel;
    }

    @Override // io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: e0 */
    public void mo147576e0(SelectInterest interest, boolean state) {
        Intrinsics.m151744j(interest, "interest");
        this.f168584d.mo147576e0(interest, state);
    }

    @Override // io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: f1 */
    public int mo147577f1() {
        return this.f168584d.mo147577f1();
    }

    /* JADX INFO: renamed from: g */
    public SocketAddress m147675g() {
        java.net.SocketAddress localAddress = JavaSocketOptionsKt.m147655b() ? getChannel().getLocalAddress() : getChannel().socket().getLocalSocketAddress();
        Intrinsics.m151743i(localAddress, "localAddress");
        return JavaSocketAddressUtilsKt.m147653b(localAddress);
    }

    @Override // io.ktor.network.sockets.ASocket
    /* JADX INFO: renamed from: h, reason: from getter and merged with bridge method [inline-methods] */
    public CompletableJob mo147597I0() {
        return this.socketContext;
    }

    @Override // io.ktor.network.selector.Selectable
    public boolean isClosed() {
        return this.f168584d.isClosed();
    }
}
