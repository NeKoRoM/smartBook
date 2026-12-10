package io.ktor.client.plugins;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.core.ByteReadPacket;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<name for destructuring parameter 0>"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpPlainText$Plugin$install$2", m151441f = "HttpPlainText.kt", m151442l = {133, TsExtractor.TS_STREAM_TYPE_E_AC3}, m151443m = "invokeSuspend")
final class HttpPlainText$Plugin$install$2 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166806l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166807m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166808n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpPlainText f166809o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpPlainText$Plugin$install$2(HttpPlainText httpPlainText, Continuation continuation) {
        super(3, continuation);
        this.f166809o = httpPlainText;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, HttpResponseContainer httpResponseContainer, Continuation continuation) {
        HttpPlainText$Plugin$install$2 httpPlainText$Plugin$install$2 = new HttpPlainText$Plugin$install$2(this.f166809o, continuation);
        httpPlainText$Plugin$install$2.f166807m = pipelineContext;
        httpPlainText$Plugin$install$2.f166808n = httpResponseContainer;
        return httpPlainText$Plugin$install$2.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PipelineContext pipelineContext;
        TypeInfo typeInfo;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166806l;
        if (i3 != 0) {
            if (i3 == 1) {
                typeInfo = (TypeInfo) this.f166808n;
                pipelineContext = (PipelineContext) this.f166807m;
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
        PipelineContext pipelineContext2 = (PipelineContext) this.f166807m;
        HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.f166808n;
        TypeInfo expectedType = httpResponseContainer.getExpectedType();
        Object response = httpResponseContainer.getResponse();
        if (!Intrinsics.m151739e(expectedType.getType(), Reflection.m151767b(String.class)) || !(response instanceof ByteReadChannel)) {
            return Unit.f175455a;
        }
        this.f166807m = pipelineContext2;
        this.f166808n = expectedType;
        this.f166806l = 1;
        Object objM148607a = ByteReadChannel.DefaultImpls.m148607a((ByteReadChannel) response, 0L, this, 1, null);
        if (objM148607a == objF) {
            return objF;
        }
        pipelineContext = pipelineContext2;
        obj = objM148607a;
        typeInfo = expectedType;
        HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(typeInfo, this.f166809o.m146322d((HttpClientCall) pipelineContext.getContext(), (ByteReadPacket) obj));
        this.f166807m = null;
        this.f166808n = null;
        this.f166806l = 2;
        if (pipelineContext.mo148233f(httpResponseContainer2, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
