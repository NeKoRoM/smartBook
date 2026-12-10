package io.ktor.network.util;

import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.YieldKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.util.Timeout$initTimeoutJob$1", m151441f = "Utils.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA, 59, C13864o6.f102389f}, m151443m = "invokeSuspend")
final class Timeout$initTimeoutJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f169069l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Timeout f169070m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Timeout$initTimeoutJob$1(Timeout timeout, Continuation continuation) {
        super(2, continuation);
        this.f169070m = timeout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Timeout$initTimeoutJob$1(this.f169070m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Timeout$initTimeoutJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0099 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long value;
        Function1 function1;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f169069l;
        try {
            if (i3 == 0 || i3 == 1) {
                ResultKt.m150695b(obj);
                do {
                    if (!this.f169070m.isStarted.m158215b()) {
                        this.f169070m.lastActivityTime.m158236d(((Number) this.f169070m.clock.invoke()).longValue());
                    }
                    value = (this.f169070m.lastActivityTime.getValue() + this.f169070m.timeoutMs) - ((Number) this.f169070m.clock.invoke()).longValue();
                    if (value > 0 || !this.f169070m.isStarted.m158215b()) {
                        this.f169069l = 1;
                    } else {
                        this.f169069l = 2;
                        if (YieldKt.m158666a(this) == objF) {
                            return objF;
                        }
                        function1 = this.f169070m.onTimeout;
                        this.f169069l = 3;
                        if (function1.invoke(this) == objF) {
                            return objF;
                        }
                    }
                } while (DelayKt.m158438b(value, this) != objF);
                return objF;
            }
            if (i3 == 2) {
                ResultKt.m150695b(obj);
                function1 = this.f169070m.onTimeout;
                this.f169069l = 3;
                if (function1.invoke(this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        } catch (Throwable unused) {
        }
        return Unit.f175455a;
    }
}
