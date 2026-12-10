package io.ktor.client.plugins.websocket;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.call.HttpClientCall;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketSession;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0096Aø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0096Aø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00178\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010 \u001a\u00020\u001b8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0!8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, m150671d2 = {"Lio/ktor/client/plugins/websocket/DelegatingClientWebSocketSession;", "Lio/ktor/client/plugins/websocket/ClientWebSocketSession;", "Lio/ktor/websocket/WebSocketSession;", "Lio/ktor/client/call/HttpClientCall;", NotificationCompat.CATEGORY_CALL, "session", "<init>", "(Lio/ktor/client/call/HttpClientCall;Lio/ktor/websocket/WebSocketSession;)V", "", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/websocket/Frame;", "frame", "y0", "(Lio/ktor/websocket/Frame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/client/call/HttpClientCall;", "getCall", "()Lio/ktor/client/call/HttpClientCall;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlinx/coroutines/channels/ReceiveChannel;", "h", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "", "J", "()J", "h0", "(J)V", "maxFrameSize", "Lkotlinx/coroutines/channels/SendChannel;", "l", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DelegatingClientWebSocketSession implements ClientWebSocketSession, WebSocketSession {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HttpClientCall call;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ WebSocketSession f167342c;

    public DelegatingClientWebSocketSession(HttpClientCall call, WebSocketSession session) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(session, "session");
        this.call = call;
        this.f167342c = session;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: J */
    public long getMaxFrameSize() {
        return this.f167342c.getMaxFrameSize();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.f167342c.getCoroutineContext();
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: h */
    public ReceiveChannel mo146639h() {
        return this.f167342c.mo146639h();
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: h0 */
    public void mo146640h0(long j3) {
        this.f167342c.mo146640h0(j3);
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: l */
    public SendChannel mo146641l() {
        return this.f167342c.mo146641l();
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: u */
    public Object mo146642u(Continuation continuation) {
        return this.f167342c.mo146642u(continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: y0 */
    public Object mo146643y0(Frame frame, Continuation continuation) {
        return this.f167342c.mo146643y0(frame, continuation);
    }
}
