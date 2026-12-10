package io.ktor.client.engine.cio;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lio/ktor/client/engine/cio/RequestTask;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.cio.ConnectionPipeline$pipelineContext$1$task$1", m151441f = "ConnectionPipeline.kt", m151442l = {44}, m151443m = "invokeSuspend")
final class ConnectionPipeline$pipelineContext$1$task$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RequestTask>, Object> {

    /* JADX INFO: renamed from: l */
    int f166549l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Channel f166550m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConnectionPipeline$pipelineContext$1$task$1(Channel channel, Continuation continuation) {
        super(2, continuation);
        this.f166550m = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConnectionPipeline$pipelineContext$1$task$1(this.f166550m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ConnectionPipeline$pipelineContext$1$task$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166549l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Channel channel = this.f166550m;
            this.f166549l = 1;
            obj = channel.mo158816G(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
