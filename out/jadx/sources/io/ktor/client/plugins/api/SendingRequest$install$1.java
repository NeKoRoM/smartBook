package io.ktor.client.plugins.api;

import com.json.C13864o6;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.api.SendingRequest$install$1", m151441f = "CommonHooks.kt", m151442l = {C13864o6.f102389f}, m151443m = "invokeSuspend")
final class SendingRequest$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166990l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166991m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function3 f166992n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SendingRequest$install$1(Function3 function3, Continuation continuation) {
        super(3, continuation);
        this.f166992n = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, Object obj, Continuation continuation) {
        SendingRequest$install$1 sendingRequest$install$1 = new SendingRequest$install$1(this.f166992n, continuation);
        sendingRequest$install$1.f166991m = pipelineContext;
        return sendingRequest$install$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166990l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PipelineContext pipelineContext = (PipelineContext) this.f166991m;
            Function3 function3 = this.f166992n;
            Object context = pipelineContext.getContext();
            Object subject = pipelineContext.getSubject();
            Intrinsics.m151742h(subject, "null cannot be cast to non-null type io.ktor.http.content.OutgoingContent");
            this.f166990l = 1;
            if (function3.invoke(context, (OutgoingContent) subject, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
