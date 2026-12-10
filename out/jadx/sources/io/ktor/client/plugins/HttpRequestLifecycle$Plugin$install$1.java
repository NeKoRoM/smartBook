package io.ktor.client.plugins;

import io.appmetrica.analytics.impl.C24020c9;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.HttpRequestLifecycle$Plugin$install$1", m151441f = "HttpRequestLifecycle.kt", m151442l = {C24020c9.f164483J}, m151443m = "invokeSuspend")
final class HttpRequestLifecycle$Plugin$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166837l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166838m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ HttpClient f166839n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpRequestLifecycle$Plugin$install$1(HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.f166839n = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, Object obj, Continuation continuation) {
        HttpRequestLifecycle$Plugin$install$1 httpRequestLifecycle$Plugin$install$1 = new HttpRequestLifecycle$Plugin$install$1(this.f166839n, continuation);
        httpRequestLifecycle$Plugin$install$1.f166838m = pipelineContext;
        return httpRequestLifecycle$Plugin$install$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CompletableJob completableJob;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166837l;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            completableJob = (CompletableJob) this.f166838m;
            try {
                ResultKt.m150695b(obj);
                completableJob.mo158363b();
                return Unit.f175455a;
            } catch (Throwable th) {
                th = th;
                try {
                    completableJob.mo158364e(th);
                    throw th;
                } catch (Throwable th2) {
                    completableJob.mo158363b();
                    throw th2;
                }
            }
        }
        ResultKt.m150695b(obj);
        PipelineContext pipelineContext = (PipelineContext) this.f166838m;
        CompletableJob completableJobM158646a = SupervisorKt.m158646a(((HttpRequestBuilder) pipelineContext.getContext()).getExecutionContext());
        CoroutineContext.Element element = this.f166839n.getCoroutineContext().get(Job.INSTANCE);
        Intrinsics.m151741g(element);
        HttpRequestLifecycleKt.m146351b(completableJobM158646a, (Job) element);
        try {
            ((HttpRequestBuilder) pipelineContext.getContext()).m146731m(completableJobM158646a);
            this.f166838m = completableJobM158646a;
            this.f166837l = 1;
            if (pipelineContext.mo148232e(this) == objF) {
                return objF;
            }
            completableJob = completableJobM158646a;
            completableJob.mo158363b();
            return Unit.f175455a;
        } catch (Throwable th3) {
            th = th3;
            completableJob = completableJobM158646a;
            completableJob.mo158364e(th);
            throw th;
        }
    }
}
