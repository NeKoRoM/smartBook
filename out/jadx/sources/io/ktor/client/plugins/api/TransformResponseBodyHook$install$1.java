package io.ktor.client.plugins.api;

import com.json.InterfaceC13347c3;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.http.content.NullBody;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p391io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "it"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.api.TransformResponseBodyHook$install$1", m151441f = "KtorCallContexts.kt", m151442l = {104, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "invokeSuspend")
final class TransformResponseBodyHook$install$1 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f167002l;

    /* JADX INFO: renamed from: m */
    int f167003m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f167004n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function5 f167005o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TransformResponseBodyHook$install$1(Function5 function5, Continuation continuation) {
        super(3, continuation);
        this.f167005o = function5;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, HttpResponseContainer httpResponseContainer, Continuation continuation) {
        TransformResponseBodyHook$install$1 transformResponseBodyHook$install$1 = new TransformResponseBodyHook$install$1(this.f167005o, continuation);
        transformResponseBodyHook$install$1.f167004n = pipelineContext;
        return transformResponseBodyHook$install$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PipelineContext pipelineContext;
        TypeInfo typeInfo;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f167003m;
        if (i3 != 0) {
            if (i3 == 1) {
                typeInfo = (TypeInfo) this.f167002l;
                pipelineContext = (PipelineContext) this.f167004n;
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
        PipelineContext pipelineContext2 = (PipelineContext) this.f167004n;
        HttpResponseContainer httpResponseContainer = (HttpResponseContainer) pipelineContext2.getSubject();
        TypeInfo expectedType = httpResponseContainer.getExpectedType();
        Object response = httpResponseContainer.getResponse();
        if (!(response instanceof ByteReadChannel)) {
            return Unit.f175455a;
        }
        Function5 function5 = this.f167005o;
        TransformResponseBodyContext transformResponseBodyContext = new TransformResponseBodyContext();
        HttpResponse httpResponseM146110f = ((HttpClientCall) pipelineContext2.getContext()).m146110f();
        this.f167004n = pipelineContext2;
        this.f167002l = expectedType;
        this.f167003m = 1;
        Object objMo15299w = function5.mo15299w(transformResponseBodyContext, httpResponseM146110f, response, expectedType, this);
        if (objMo15299w == objF) {
            return objF;
        }
        pipelineContext = pipelineContext2;
        obj = objMo15299w;
        typeInfo = expectedType;
        if (obj == null) {
            return Unit.f175455a;
        }
        if (!(obj instanceof NullBody) && !typeInfo.getType().mo151713G(obj)) {
            throw new IllegalStateException("transformResponseBody returned " + obj + " but expected value of type " + typeInfo);
        }
        HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(typeInfo, obj);
        this.f167004n = null;
        this.f167002l = null;
        this.f167003m = 2;
        if (pipelineContext.mo148233f(httpResponseContainer2, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
