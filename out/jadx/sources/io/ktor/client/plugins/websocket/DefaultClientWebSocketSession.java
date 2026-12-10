package io.ktor.client.plugins.websocket;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.call.HttpClientCall;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.Frame;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0096Aø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0096Aø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0012\u001a\u00020\b2\u0012\b\u0002\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fH\u0097\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010%\u001a\u00020 8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0&8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, m150671d2 = {"Lio/ktor/client/plugins/websocket/DefaultClientWebSocketSession;", "Lio/ktor/client/plugins/websocket/ClientWebSocketSession;", "Lio/ktor/websocket/DefaultWebSocketSession;", "Lio/ktor/client/call/HttpClientCall;", NotificationCompat.CATEGORY_CALL, "delegate", "<init>", "(Lio/ktor/client/call/HttpClientCall;Lio/ktor/websocket/DefaultWebSocketSession;)V", "", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/websocket/Frame;", "frame", "y0", "(Lio/ktor/websocket/Frame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lio/ktor/websocket/WebSocketExtension;", "negotiatedExtensions", "z0", "(Ljava/util/List;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/client/call/HttpClientCall;", "getCall", "()Lio/ktor/client/call/HttpClientCall;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlinx/coroutines/channels/ReceiveChannel;", "h", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "", "J", "()J", "h0", "(J)V", "maxFrameSize", "Lkotlinx/coroutines/channels/SendChannel;", "l", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DefaultClientWebSocketSession implements ClientWebSocketSession, DefaultWebSocketSession {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HttpClientCall call;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ DefaultWebSocketSession f167340c;

    public DefaultClientWebSocketSession(HttpClientCall call, DefaultWebSocketSession delegate) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(delegate, "delegate");
        this.call = call;
        this.f167340c = delegate;
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: J */
    public long getMaxFrameSize() {
        return this.f167340c.getMaxFrameSize();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.f167340c.getCoroutineContext();
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: h */
    public ReceiveChannel mo146639h() {
        return this.f167340c.mo146639h();
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: h0 */
    public void mo146640h0(long j3) {
        this.f167340c.mo146640h0(j3);
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: l */
    public SendChannel mo146641l() {
        return this.f167340c.mo146641l();
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: u */
    public Object mo146642u(Continuation continuation) {
        return this.f167340c.mo146642u(continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    /* JADX INFO: renamed from: y0 */
    public Object mo146643y0(Frame frame, Continuation continuation) {
        return this.f167340c.mo146643y0(frame, continuation);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    /* JADX INFO: renamed from: z0 */
    public void mo146644z0(List negotiatedExtensions) {
        Intrinsics.m151744j(negotiatedExtensions, "negotiatedExtensions");
        this.f167340c.mo146644z0(negotiatedExtensions);
    }
}
