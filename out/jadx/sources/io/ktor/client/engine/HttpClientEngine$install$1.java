package io.ktor.client.engine;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.utils.ClientEventsKt;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfoJvmKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "content"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.engine.HttpClientEngine$install$1", m151441f = "HttpClientEngine.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "invokeSuspend")
final class HttpClientEngine$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166443l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166444m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f166445n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpClient f166446o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpClientEngine f166447p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpClientEngine$install$1(HttpClient httpClient, HttpClientEngine httpClientEngine, Continuation continuation) {
        super(3, continuation);
        this.f166446o = httpClient;
        this.f166447p = httpClientEngine;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, Object obj, Continuation continuation) {
        HttpClientEngine$install$1 httpClientEngine$install$1 = new HttpClientEngine$install$1(this.f166446o, this.f166447p, continuation);
        httpClientEngine$install$1.f166444m = pipelineContext;
        httpClientEngine$install$1.f166445n = obj;
        return httpClientEngine$install$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpRequestData httpRequestDataM146720b;
        PipelineContext pipelineContext;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166443l;
        if (i3 != 0) {
            if (i3 == 1) {
                httpRequestDataM146720b = (HttpRequestData) this.f166445n;
                pipelineContext = (PipelineContext) this.f166444m;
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
        PipelineContext pipelineContext2 = (PipelineContext) this.f166444m;
        Object obj2 = this.f166445n;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.m146734p((HttpRequestBuilder) pipelineContext2.getContext());
        if (obj2 == null) {
            httpRequestBuilder.m146728j(NullBody.f168315a);
            KType kTypeM151779n = Reflection.m151779n(Object.class);
            httpRequestBuilder.m146729k(TypeInfoJvmKt.m148283b(TypesJVMKt.m151954f(kTypeM151779n), Reflection.m151767b(Object.class), kTypeM151779n));
        } else if (obj2 instanceof OutgoingContent) {
            httpRequestBuilder.m146728j(obj2);
            httpRequestBuilder.m146729k(null);
        } else {
            httpRequestBuilder.m146728j(obj2);
            KType kTypeM151779n2 = Reflection.m151779n(Object.class);
            httpRequestBuilder.m146729k(TypeInfoJvmKt.m148283b(TypesJVMKt.m151954f(kTypeM151779n2), Reflection.m151767b(Object.class), kTypeM151779n2));
        }
        this.f166446o.getMonitor().m146834a(ClientEventsKt.m146826b(), httpRequestBuilder);
        httpRequestDataM146720b = httpRequestBuilder.m146720b();
        httpRequestDataM146720b.getAttributes().mo148038a(HttpClientEngineKt.m146155c(), this.f166446o.getConfig());
        HttpClientEngineKt.m146156d(httpRequestDataM146720b);
        HttpClientEngine.DefaultImpls.m146140d(this.f166447p, httpRequestDataM146720b);
        HttpClientEngine httpClientEngine = this.f166447p;
        this.f166444m = pipelineContext2;
        this.f166445n = httpRequestDataM146720b;
        this.f166443l = 1;
        Object objM146141e = HttpClientEngine.DefaultImpls.m146141e(httpClientEngine, httpRequestDataM146720b, this);
        if (objM146141e == objF) {
            return objF;
        }
        pipelineContext = pipelineContext2;
        obj = objM146141e;
        HttpClientCall httpClientCall = new HttpClientCall(this.f166446o, httpRequestDataM146720b, (HttpResponseData) obj);
        final HttpResponse httpResponseM146110f = httpClientCall.m146110f();
        this.f166446o.getMonitor().m146834a(ClientEventsKt.m146829e(), httpResponseM146110f);
        Job jobM158535n = JobKt.m158535n(httpResponseM146110f.getCoroutineContext());
        final HttpClient httpClient = this.f166446o;
        jobM158535n.mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.client.engine.HttpClientEngine$install$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                invoke((Throwable) obj3);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                if (th != null) {
                    httpClient.getMonitor().m146834a(ClientEventsKt.m146827c(), httpResponseM146110f);
                }
            }
        });
        this.f166444m = null;
        this.f166445n = null;
        this.f166443l = 2;
        if (pipelineContext.mo148233f(httpClientCall, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
