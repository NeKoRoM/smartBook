package io.ktor.client.plugins;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpCallValidator$Companion$install$1", m151441f = "HttpCallValidator.kt", m151442l = {WebSocketProtocol.PAYLOAD_SHORT, TsExtractor.TS_STREAM_TYPE_AC3}, m151443m = "invokeSuspend")
final class HttpCallValidator$Companion$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166758l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166759m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166760n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpCallValidator f166761o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCallValidator$Companion$install$1(HttpCallValidator httpCallValidator, Continuation continuation) {
        super(3, continuation);
        this.f166761o = httpCallValidator;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, Object obj, Continuation continuation) {
        HttpCallValidator$Companion$install$1 httpCallValidator$Companion$install$1 = new HttpCallValidator$Companion$install$1(this.f166761o, continuation);
        httpCallValidator$Companion$install$1.f166759m = pipelineContext;
        httpCallValidator$Companion$install$1.f166760n = obj;
        return httpCallValidator$Companion$install$1.invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [io.ktor.util.pipeline.PipelineContext] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = this.f166758l;
        try {
            if (r2 == 0) {
                ResultKt.m150695b(obj);
                PipelineContext pipelineContext = (PipelineContext) this.f166759m;
                Object obj2 = this.f166760n;
                Attributes attributes = ((HttpRequestBuilder) pipelineContext.getContext()).getAttributes();
                AttributeKey attributeKeyM146313c = HttpCallValidatorKt.m146313c();
                final HttpCallValidator httpCallValidator = this.f166761o;
                attributes.mo148044g(attributeKeyM146313c, new Function0<Boolean>() { // from class: io.ktor.client.plugins.HttpCallValidator$Companion$install$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(httpCallValidator.expectSuccess);
                    }
                });
                this.f166759m = pipelineContext;
                this.f166758l = 1;
                Object objMo148233f = pipelineContext.mo148233f(obj2, this);
                r2 = pipelineContext;
                if (objMo148233f == objF) {
                    return objF;
                }
            } else {
                if (r2 != 1) {
                    if (r2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th = (Throwable) this.f166759m;
                    ResultKt.m150695b(obj);
                    throw th;
                }
                PipelineContext pipelineContext2 = (PipelineContext) this.f166759m;
                ResultKt.m150695b(obj);
                r2 = pipelineContext2;
            }
            return Unit.f175455a;
        } catch (Throwable th2) {
            Throwable thM146831a = ExceptionUtilsJvmKt.m146831a(th2);
            HttpCallValidator httpCallValidator2 = this.f166761o;
            HttpCallValidatorKt$HttpRequest$1 httpCallValidatorKt$HttpRequest$1M146311a = HttpCallValidatorKt.m146311a((HttpRequestBuilder) r2.getContext());
            this.f166759m = thM146831a;
            this.f166758l = 2;
            if (httpCallValidator2.m146299e(thM146831a, httpCallValidatorKt$HttpRequest$1M146311a, this) == objF) {
                return objF;
            }
            throw thM146831a;
        }
    }
}
