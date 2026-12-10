package io.ktor.client.engine.cio;

import io.ktor.client.plugins.HttpRequestTimeoutException;
import io.ktor.client.request.HttpRequestData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.EndpointKt$setupTimeout$timeoutJob$1", m151441f = "Endpoint.kt", m151442l = {251}, m151443m = "invokeSuspend")
final class EndpointKt$setupTimeout$timeoutJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166642l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ long f166643m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CoroutineContext f166644n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpRequestData f166645o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EndpointKt$setupTimeout$timeoutJob$1(long j3, CoroutineContext coroutineContext, HttpRequestData httpRequestData, Continuation continuation) {
        super(2, continuation);
        this.f166643m = j3;
        this.f166644n = coroutineContext;
        this.f166645o = httpRequestData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EndpointKt$setupTimeout$timeoutJob$1(this.f166643m, this.f166644n, this.f166645o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EndpointKt$setupTimeout$timeoutJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166642l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            long j3 = this.f166643m;
            this.f166642l = 1;
            if (DelayKt.m158438b(j3, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        JobKt.m158525d(JobKt.m158535n(this.f166644n), "Request is timed out", new HttpRequestTimeoutException(this.f166645o));
        return Unit.f175455a;
    }
}
