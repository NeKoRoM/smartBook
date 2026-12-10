package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000e\u001a\u00020\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m150671d2 = {"Lio/ktor/websocket/WebSocketSession;", "Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/websocket/Frame;", "frame", "", "y0", "(Lio/ktor/websocket/Frame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "J", "()J", "h0", "(J)V", "maxFrameSize", "Lkotlinx/coroutines/channels/ReceiveChannel;", "h", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "Lkotlinx/coroutines/channels/SendChannel;", "l", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface WebSocketSession extends CoroutineScope {

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static Object m149336a(WebSocketSession webSocketSession, Frame frame, Continuation continuation) {
            Object objMo147631H = webSocketSession.mo146641l().mo147631H(frame, continuation);
            return objMo147631H == IntrinsicsKt.m151432f() ? objMo147631H : Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: J */
    long mo146638J();

    /* JADX INFO: renamed from: h */
    ReceiveChannel mo146639h();

    /* JADX INFO: renamed from: h0 */
    void mo146640h0(long j3);

    /* JADX INFO: renamed from: l */
    SendChannel mo146641l();

    /* JADX INFO: renamed from: u */
    Object mo146642u(Continuation continuation);

    /* JADX INFO: renamed from: y0 */
    Object mo146643y0(Frame frame, Continuation continuation);
}
