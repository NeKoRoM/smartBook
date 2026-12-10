package io.ktor.websocket;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, m150671d2 = {"Lio/ktor/websocket/WebSocketSession;", "Lio/ktor/websocket/CloseReason;", "reason", "", "a", "(Lio/ktor/websocket/WebSocketSession;Lio/ktor/websocket/CloseReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "cause", "c", "(Lio/ktor/websocket/WebSocketSession;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-websockets"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WebSocketSessionKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m149337a(WebSocketSession webSocketSession, CloseReason closeReason, Continuation continuation) {
        WebSocketSessionKt$close$1 webSocketSessionKt$close$1;
        if (continuation instanceof WebSocketSessionKt$close$1) {
            webSocketSessionKt$close$1 = (WebSocketSessionKt$close$1) continuation;
            int i3 = webSocketSessionKt$close$1.f170614n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                webSocketSessionKt$close$1.f170614n = i3 - Integer.MIN_VALUE;
            } else {
                webSocketSessionKt$close$1 = new WebSocketSessionKt$close$1(continuation);
            }
        } else {
            webSocketSessionKt$close$1 = new WebSocketSessionKt$close$1(continuation);
        }
        Object obj = webSocketSessionKt$close$1.f170613m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = webSocketSessionKt$close$1.f170614n;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    webSocketSession = (WebSocketSession) webSocketSessionKt$close$1.f170612l;
                    ResultKt.m150695b(obj);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            Frame.Close close = new Frame.Close(closeReason);
            webSocketSessionKt$close$1.f170612l = webSocketSession;
            webSocketSessionKt$close$1.f170614n = 1;
            if (webSocketSession.mo146643y0(close, webSocketSessionKt$close$1) == objF) {
                return objF;
            }
            webSocketSessionKt$close$1.f170612l = null;
            webSocketSessionKt$close$1.f170614n = 2;
            if (webSocketSession.mo146642u(webSocketSessionKt$close$1) == objF) {
                return objF;
            }
        } catch (Throwable unused) {
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m149338b(WebSocketSession webSocketSession, CloseReason closeReason, Continuation continuation, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            closeReason = new CloseReason(CloseReason.Codes.NORMAL, "");
        }
        return m149337a(webSocketSession, closeReason, continuation);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m149339c(WebSocketSession webSocketSession, Throwable th, Continuation continuation) {
        Object objM149337a = m149337a(webSocketSession, th instanceof CancellationException ? new CloseReason(CloseReason.Codes.NORMAL, "") : new CloseReason(CloseReason.Codes.INTERNAL_ERROR, th.toString()), continuation);
        return objM149337a == IntrinsicsKt.m151432f() ? objM149337a : Unit.f175455a;
    }
}
