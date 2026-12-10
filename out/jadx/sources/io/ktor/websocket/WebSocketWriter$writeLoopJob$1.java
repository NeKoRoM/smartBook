package io.ktor.websocket;

import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.WebSocketWriter$writeLoopJob$1", m151441f = "WebSocketWriter.kt", m151442l = {40}, m151443m = "invokeSuspend")
final class WebSocketWriter$writeLoopJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f170642l;

    /* JADX INFO: renamed from: m */
    Object f170643m;

    /* JADX INFO: renamed from: n */
    int f170644n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ WebSocketWriter f170645o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketWriter$writeLoopJob$1(WebSocketWriter webSocketWriter, Continuation continuation) {
        super(2, continuation);
        this.f170645o = webSocketWriter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WebSocketWriter$writeLoopJob$1(this.f170645o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WebSocketWriter$writeLoopJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ObjectPool pool;
        Object obj2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f170644n;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            pool = this.f170645o.getPool();
            WebSocketWriter webSocketWriter = this.f170645o;
            Object objMo147450E1 = pool.mo147450E1();
            try {
                this.f170642l = pool;
                this.f170643m = objMo147450E1;
                this.f170644n = 1;
                if (webSocketWriter.m149344g((ByteBuffer) objMo147450E1, this) == objF) {
                    return objF;
                }
                obj2 = objMo147450E1;
            } catch (Throwable th) {
                th = th;
                obj2 = objMo147450E1;
                pool.mo148996J0(obj2);
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f170643m;
            pool = (ObjectPool) this.f170642l;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th2) {
                th = th2;
                pool.mo148996J0(obj2);
                throw th;
            }
        }
        Unit unit = Unit.f175455a;
        pool.mo148996J0(obj2);
        return Unit.f175455a;
    }
}
