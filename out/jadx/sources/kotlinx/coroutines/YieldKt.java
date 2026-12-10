package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class YieldKt {
    /* JADX INFO: renamed from: a */
    public static final Object m158666a(Continuation continuation) {
        Object objF;
        CoroutineContext context = continuation.getContext();
        JobKt.m158533l(context);
        Continuation continuationC = IntrinsicsKt.m151429c(continuation);
        DispatchedContinuation dispatchedContinuation = continuationC instanceof DispatchedContinuation ? (DispatchedContinuation) continuationC : null;
        if (dispatchedContinuation == null) {
            objF = Unit.f175455a;
        } else {
            if (dispatchedContinuation.dispatcher.mo31394s0(context)) {
                dispatchedContinuation.m159400j(context, Unit.f175455a);
            } else {
                YieldContext yieldContext = new YieldContext();
                CoroutineContext coroutineContextPlus = context.plus(yieldContext);
                Unit unit = Unit.f175455a;
                dispatchedContinuation.m159400j(coroutineContextPlus, unit);
                objF = (!yieldContext.dispatcherWasUnconfined || DispatchedContinuationKt.m159408d(dispatchedContinuation)) ? IntrinsicsKt.m151432f() : unit;
            }
            objF = IntrinsicsKt.m151432f();
        }
        if (objF == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objF == IntrinsicsKt.m151432f() ? objF : Unit.f175455a;
    }
}
