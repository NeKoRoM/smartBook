package io.ktor.client.engine.cio;

import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.DateKt;
import io.ktor.util.date.GMTDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.Endpoint$timeout$1", m151441f = "Endpoint.kt", m151442l = {46}, m151443m = "invokeSuspend")
final class Endpoint$timeout$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166632l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Endpoint f166633m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Endpoint$timeout$1(Endpoint endpoint, Continuation continuation) {
        super(2, continuation);
        this.f166633m = endpoint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Endpoint$timeout$1(this.f166633m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Endpoint$timeout$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long timestamp;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166632l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable unused) {
            }
        }
        do {
            timestamp = DateKt.m148203a((GMTDate) this.f166633m.lastActivity.getValue(), this.f166633m.maxEndpointIdleTime).getTimestamp() - DateJvmKt.m148200c(null, 1, null).getTimestamp();
            if (timestamp <= 0) {
                SendChannel.DefaultImpls.m158990a(this.f166633m.deliveryPoint, null, 1, null);
                this.f166633m.onDone.invoke();
                return Unit.f175455a;
            }
            this.f166632l = 1;
        } while (DelayKt.m158438b(timestamp, this) != objF);
        return objF;
    }
}
