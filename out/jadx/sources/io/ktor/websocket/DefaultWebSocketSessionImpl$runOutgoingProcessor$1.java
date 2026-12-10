package io.ktor.websocket;

import io.ktor.util.cio.ChannelIOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1", m151441f = "DefaultWebSocketSession.kt", m151442l = {229, 239, 239, 239, 239, 239, 236, 239, 239}, m151443m = "invokeSuspend")
final class DefaultWebSocketSessionImpl$runOutgoingProcessor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f170415l;

    /* JADX INFO: renamed from: m */
    int f170416m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DefaultWebSocketSessionImpl f170417n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultWebSocketSessionImpl$runOutgoingProcessor$1(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, Continuation continuation) {
        super(2, continuation);
        this.f170417n = defaultWebSocketSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultWebSocketSessionImpl$runOutgoingProcessor$1(this.f170417n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DefaultWebSocketSessionImpl$runOutgoingProcessor$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        WebSocketSession webSocketSession;
        Object objF = IntrinsicsKt.m151432f();
        try {
            try {
                switch (this.f170416m) {
                    case 0:
                        ResultKt.m150695b(obj);
                        DefaultWebSocketSessionImpl defaultWebSocketSessionImpl = this.f170417n;
                        this.f170416m = 1;
                        if (defaultWebSocketSessionImpl.m149216o(this) == objF) {
                            return objF;
                        }
                        ReceiveChannel.DefaultImpls.m158988a(this.f170417n.outgoingToBeProcessed, null, 1, null);
                        webSocketSession = this.f170417n.raw;
                        this.f170416m = 2;
                        if (WebSocketSessionKt.m149338b(webSocketSession, null, this, 1, null) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    case 1:
                        ResultKt.m150695b(obj);
                        ReceiveChannel.DefaultImpls.m158988a(this.f170417n.outgoingToBeProcessed, null, 1, null);
                        webSocketSession = this.f170417n.raw;
                        this.f170416m = 2;
                        if (WebSocketSessionKt.m149338b(webSocketSession, null, this, 1, null) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 8:
                        ResultKt.m150695b(obj);
                        return Unit.f175455a;
                    case 7:
                        ResultKt.m150695b(obj);
                        ReceiveChannel.DefaultImpls.m158988a(this.f170417n.outgoingToBeProcessed, null, 1, null);
                        WebSocketSession webSocketSession2 = this.f170417n.raw;
                        this.f170416m = 8;
                        if (WebSocketSessionKt.m149338b(webSocketSession2, null, this, 1, null) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    case 9:
                        Throwable th = (Throwable) this.f170415l;
                        ResultKt.m150695b(obj);
                        throw th;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (ChannelIOException unused) {
                ReceiveChannel.DefaultImpls.m158988a(this.f170417n.outgoingToBeProcessed, null, 1, null);
                WebSocketSession webSocketSession3 = this.f170417n.raw;
                this.f170416m = 6;
                if (WebSocketSessionKt.m149338b(webSocketSession3, null, this, 1, null) == objF) {
                    return objF;
                }
            } catch (CancellationException unused2) {
                ReceiveChannel.DefaultImpls.m158988a(this.f170417n.outgoingToBeProcessed, null, 1, null);
                WebSocketSession webSocketSession4 = this.f170417n.raw;
                this.f170416m = 5;
                if (WebSocketSessionKt.m149338b(webSocketSession4, null, this, 1, null) == objF) {
                    return objF;
                }
            } catch (ClosedReceiveChannelException unused3) {
                ReceiveChannel.DefaultImpls.m158988a(this.f170417n.outgoingToBeProcessed, null, 1, null);
                WebSocketSession webSocketSession5 = this.f170417n.raw;
                this.f170416m = 4;
                if (WebSocketSessionKt.m149338b(webSocketSession5, null, this, 1, null) == objF) {
                    return objF;
                }
            } catch (ClosedSendChannelException unused4) {
                ReceiveChannel.DefaultImpls.m158988a(this.f170417n.outgoingToBeProcessed, null, 1, null);
                WebSocketSession webSocketSession6 = this.f170417n.raw;
                this.f170416m = 3;
                if (WebSocketSessionKt.m149338b(webSocketSession6, null, this, 1, null) == objF) {
                    return objF;
                }
            } catch (Throwable th2) {
                this.f170417n.outgoingToBeProcessed.mo158823c(ExceptionsKt.m158499a("Failed to send frame", th2));
                WebSocketSession webSocketSession7 = this.f170417n.raw;
                this.f170416m = 7;
                if (WebSocketSessionKt.m149339c(webSocketSession7, th2, this) == objF) {
                    return objF;
                }
            }
        } catch (Throwable th3) {
            ReceiveChannel.DefaultImpls.m158988a(this.f170417n.outgoingToBeProcessed, null, 1, null);
            WebSocketSession webSocketSession8 = this.f170417n.raw;
            this.f170415l = th3;
            this.f170416m = 9;
            if (WebSocketSessionKt.m149338b(webSocketSession8, null, this, 1, null) == objF) {
                return objF;
            }
            throw th3;
        }
    }
}
