package io.ktor.client.plugins.observer;

import com.json.C13371cr;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.ktor.client.HttpClient;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.ByteChannelsKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteReadChannelKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponse;", C13371cr.f99728n}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.observer.ResponseObserver$Plugin$install$1", m151441f = "ResponseObserver.kt", m151442l = {68, 80}, m151443m = "invokeSuspend")
final class ResponseObserver$Plugin$install$1 extends SuspendLambda implements Function3<PipelineContext<HttpResponse, Unit>, HttpResponse, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f167286l;

    /* JADX INFO: renamed from: m */
    Object f167287m;

    /* JADX INFO: renamed from: n */
    int f167288n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f167289o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f167290p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ResponseObserver f167291q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ HttpClient f167292r;

    /* JADX INFO: renamed from: io.ktor.client.plugins.observer.ResponseObserver$Plugin$install$1$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "io.ktor.client.plugins.observer.ResponseObserver$Plugin$install$1$1", m151441f = "ResponseObserver.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS, 76}, m151443m = "invokeSuspend")
    static final class C247191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f167293l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ ResponseObserver f167294m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ HttpResponse f167295n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C247191(ResponseObserver responseObserver, HttpResponse httpResponse, Continuation continuation) {
            super(2, continuation);
            this.f167294m = responseObserver;
            this.f167295n = httpResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C247191(this.f167294m, this.f167295n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C247191) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f167293l;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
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
                Function2 function2 = this.f167294m.responseHandler;
                HttpResponse httpResponse = this.f167295n;
                this.f167293l = 1;
                if (function2.invoke(httpResponse, this) == objF) {
                    return objF;
                }
            } catch (Throwable unused) {
            }
            ByteReadChannel content = this.f167295n.getContent();
            if (!content.mo148439U()) {
                this.f167293l = 2;
                if (ByteReadChannelKt.m148617e(content, this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResponseObserver$Plugin$install$1(ResponseObserver responseObserver, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.f167291q = responseObserver;
        this.f167292r = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, HttpResponse httpResponse, Continuation continuation) {
        ResponseObserver$Plugin$install$1 responseObserver$Plugin$install$1 = new ResponseObserver$Plugin$install$1(this.f167291q, this.f167292r, continuation);
        responseObserver$Plugin$install$1.f167289o = pipelineContext;
        responseObserver$Plugin$install$1.f167290p = httpResponse;
        return responseObserver$Plugin$install$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpResponse httpResponse;
        PipelineContext pipelineContext;
        HttpResponse httpResponse2;
        CoroutineScope coroutineScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f167288n;
        if (i3 != 0) {
            if (i3 == 1) {
                CoroutineScope coroutineScope2 = (CoroutineScope) this.f167287m;
                HttpResponse httpResponse3 = (HttpResponse) this.f167286l;
                HttpResponse httpResponse4 = (HttpResponse) this.f167290p;
                PipelineContext pipelineContext2 = (PipelineContext) this.f167289o;
                ResultKt.m150695b(obj);
                httpResponse = httpResponse4;
                pipelineContext = pipelineContext2;
                coroutineScope = coroutineScope2;
                httpResponse2 = httpResponse3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        PipelineContext pipelineContext3 = (PipelineContext) this.f167289o;
        HttpResponse httpResponse5 = (HttpResponse) this.f167290p;
        Function1 function1 = this.f167291q.filter;
        if (function1 != null && !((Boolean) function1.invoke(httpResponse5.getCall())).booleanValue()) {
            return Unit.f175455a;
        }
        Pair pairM148057a = ByteChannelsKt.m148057a(httpResponse5.getContent(), httpResponse5);
        ByteReadChannel byteReadChannel = (ByteReadChannel) pairM148057a.getFirst();
        HttpResponse httpResponseM146110f = DelegatedCallKt.m146605a(httpResponse5.getCall(), (ByteReadChannel) pairM148057a.getSecond()).m146110f();
        HttpResponse httpResponseM146110f2 = DelegatedCallKt.m146605a(httpResponse5.getCall(), byteReadChannel).m146110f();
        HttpClient httpClient = this.f167292r;
        this.f167289o = pipelineContext3;
        this.f167290p = httpResponseM146110f;
        this.f167286l = httpResponseM146110f2;
        this.f167287m = httpClient;
        this.f167288n = 1;
        Object objM146617a = ResponseObserverContextJvmKt.m146617a(this);
        if (objM146617a == objF) {
            return objF;
        }
        httpResponse = httpResponseM146110f;
        pipelineContext = pipelineContext3;
        httpResponse2 = httpResponseM146110f2;
        obj = objM146617a;
        coroutineScope = httpClient;
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, (CoroutineContext) obj, null, new C247191(this.f167291q, httpResponse2, null), 2, null);
        this.f167289o = null;
        this.f167290p = null;
        this.f167286l = null;
        this.f167287m = null;
        this.f167288n = 2;
        if (pipelineContext.mo148233f(httpResponse, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
