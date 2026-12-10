package io.ktor.client.plugins.api;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.api.TransformRequestBodyHook$install$1", m151441f = "KtorCallContexts.kt", m151442l = {80, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT}, m151443m = "invokeSuspend")
final class TransformRequestBodyHook$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166998l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166999m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function5 f167000n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TransformRequestBodyHook$install$1(Function5 function5, Continuation continuation) {
        super(3, continuation);
        this.f167000n = function5;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, Object obj, Continuation continuation) {
        TransformRequestBodyHook$install$1 transformRequestBodyHook$install$1 = new TransformRequestBodyHook$install$1(this.f167000n, continuation);
        transformRequestBodyHook$install$1.f166999m = pipelineContext;
        return transformRequestBodyHook$install$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PipelineContext pipelineContext;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166998l;
        if (i3 != 0) {
            if (i3 == 1) {
                pipelineContext = (PipelineContext) this.f166999m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        pipelineContext = (PipelineContext) this.f166999m;
        Function5 function5 = this.f167000n;
        TransformRequestBodyContext transformRequestBodyContext = new TransformRequestBodyContext();
        Object context = pipelineContext.getContext();
        Object subject = pipelineContext.getSubject();
        TypeInfo typeInfoM146723e = ((HttpRequestBuilder) pipelineContext.getContext()).m146723e();
        this.f166999m = pipelineContext;
        this.f166998l = 1;
        obj = function5.mo15299w(transformRequestBodyContext, context, subject, typeInfoM146723e, this);
        if (obj == objF) {
            return objF;
        }
        OutgoingContent outgoingContent = (OutgoingContent) obj;
        if (outgoingContent != null) {
            this.f166999m = null;
            this.f166998l = 2;
            if (pipelineContext.mo148233f(outgoingContent, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
