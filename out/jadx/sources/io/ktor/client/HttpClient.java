package io.ktor.client;

import androidx.core.app.NotificationCompat;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.client.utils.ClientEventsKt;
import io.ktor.client.utils.HttpResponseReceiveFail;
import io.ktor.events.Events;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.pipeline.PipelineContext;
import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.atomicfu.AtomicBoolean;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010%\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b!\u0010)R\u0017\u0010/\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u00104\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0017\u0010:\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010@\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010E\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b\u0019\u0010DR \u0010K\u001a\b\u0012\u0004\u0012\u00020G0F8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b\u0010\u0010J\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006L"}, m150671d2 = {"Lio/ktor/client/HttpClient;", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Lio/ktor/client/request/HttpRequestBuilder;", "builder", "Lio/ktor/client/call/HttpClientCall;", "a", "(Lio/ktor/client/request/HttpRequestBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "", "toString", "()Ljava/lang/String;", "Lio/ktor/client/engine/HttpClientEngine;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/client/engine/HttpClientEngine;", "c", "()Lio/ktor/client/engine/HttpClientEngine;", "engine", "", "Z", "manageEngine", "Lkotlinx/atomicfu/AtomicBoolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/atomicfu/AtomicBoolean;", "closed", "Lkotlinx/coroutines/CompletableJob;", "f", "Lkotlinx/coroutines/CompletableJob;", "clientJob", "Lkotlin/coroutines/CoroutineContext;", "g", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/client/request/HttpRequestPipeline;", "h", "Lio/ktor/client/request/HttpRequestPipeline;", "()Lio/ktor/client/request/HttpRequestPipeline;", "requestPipeline", "Lio/ktor/client/statement/HttpResponsePipeline;", "i", "Lio/ktor/client/statement/HttpResponsePipeline;", "()Lio/ktor/client/statement/HttpResponsePipeline;", "responsePipeline", "Lio/ktor/client/request/HttpSendPipeline;", "j", "Lio/ktor/client/request/HttpSendPipeline;", "()Lio/ktor/client/request/HttpSendPipeline;", "sendPipeline", "Lio/ktor/client/statement/HttpReceivePipeline;", CampaignEx.JSON_KEY_AD_K, "Lio/ktor/client/statement/HttpReceivePipeline;", "e", "()Lio/ktor/client/statement/HttpReceivePipeline;", "receivePipeline", "Lio/ktor/util/Attributes;", "l", "Lio/ktor/util/Attributes;", "Q", "()Lio/ktor/util/Attributes;", "attributes", "Lio/ktor/events/Events;", "m", "Lio/ktor/events/Events;", "()Lio/ktor/events/Events;", "monitor", "Lio/ktor/client/HttpClientConfig;", "Lio/ktor/client/engine/HttpClientEngineConfig;", C13832nb.f102296q, "Lio/ktor/client/HttpClientConfig;", "()Lio/ktor/client/HttpClientConfig;", "config", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpClient implements CoroutineScope, Closeable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HttpClientEngine engine;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean manageEngine;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AtomicBoolean closed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CompletableJob clientJob;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final HttpRequestPipeline requestPipeline;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final HttpResponsePipeline responsePipeline;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final HttpSendPipeline sendPipeline;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final HttpReceivePipeline receivePipeline;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Attributes attributes;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Events monitor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final HttpClientConfig config;

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m150671d2 = {"<anonymous>", "", "it", "", "invoke"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    final class C247021 extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: g */
        final /* synthetic */ HttpClient f166364g;

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.f175455a;
        }

        public final void invoke(Throwable th) {
            if (th != null) {
                CoroutineScopeKt.m158412f(this.f166364g.getEngine(), null, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$2 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", NotificationCompat.CATEGORY_CALL}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "io.ktor.client.HttpClient$2", m151441f = "HttpClient.kt", m151442l = {144, 146}, m151443m = "invokeSuspend")
    final class C247032 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f166365l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f166366m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f166367n;

        C247032(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PipelineContext pipelineContext, Object obj, Continuation continuation) {
            C247032 c247032 = HttpClient.this.new C247032(continuation);
            c247032.f166366m = pipelineContext;
            c247032.f166367n = obj;
            return c247032.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            PipelineContext pipelineContext;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f166365l;
            if (i3 != 0) {
                if (i3 == 1) {
                    obj2 = this.f166367n;
                    pipelineContext = (PipelineContext) this.f166366m;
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
            PipelineContext pipelineContext2 = (PipelineContext) this.f166366m;
            obj2 = this.f166367n;
            if (!(obj2 instanceof HttpClientCall)) {
                throw new IllegalStateException(("Error: HttpClientCall expected, but found " + obj2 + '(' + Reflection.m151767b(obj2.getClass()) + ").").toString());
            }
            HttpReceivePipeline receivePipeline = HttpClient.this.getReceivePipeline();
            Unit unit = Unit.f175455a;
            HttpResponse httpResponseM146110f = ((HttpClientCall) obj2).m146110f();
            this.f166366m = pipelineContext2;
            this.f166367n = obj2;
            this.f166365l = 1;
            Object objM148257d = receivePipeline.m148257d(unit, httpResponseM146110f, this);
            if (objM148257d == objF) {
                return objF;
            }
            pipelineContext = pipelineContext2;
            obj = objM148257d;
            ((HttpClientCall) obj2).m146114m((HttpResponse) obj);
            this.f166366m = null;
            this.f166367n = null;
            this.f166365l = 2;
            if (pipelineContext.mo148233f(obj2, this) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.HttpClient$4 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "it"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "io.ktor.client.HttpClient$4", m151441f = "HttpClient.kt", m151442l = {177}, m151443m = "invokeSuspend")
    final class C247044 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f166370l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f166371m;

        C247044(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(PipelineContext pipelineContext, HttpResponseContainer httpResponseContainer, Continuation continuation) {
            C247044 c247044 = HttpClient.this.new C247044(continuation);
            c247044.f166371m = pipelineContext;
            return c247044.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            PipelineContext pipelineContext;
            Throwable th;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f166370l;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pipelineContext = (PipelineContext) this.f166371m;
                try {
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                } catch (Throwable th2) {
                    th = th2;
                    HttpClient.this.getMonitor().m146834a(ClientEventsKt.m146828d(), new HttpResponseReceiveFail(((HttpClientCall) pipelineContext.getContext()).m146110f(), th));
                    throw th;
                }
            }
            ResultKt.m150695b(obj);
            PipelineContext pipelineContext2 = (PipelineContext) this.f166371m;
            try {
                this.f166371m = pipelineContext2;
                this.f166370l = 1;
                if (pipelineContext2.mo148232e(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            } catch (Throwable th3) {
                pipelineContext = pipelineContext2;
                th = th3;
                HttpClient.this.getMonitor().m146834a(ClientEventsKt.m146828d(), new HttpResponseReceiveFail(((HttpClientCall) pipelineContext.getContext()).m146110f(), th));
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final Attributes getAttributes() {
        return this.attributes;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m146081a(HttpRequestBuilder httpRequestBuilder, Continuation continuation) {
        HttpClient$execute$1 httpClient$execute$1;
        if (continuation instanceof HttpClient$execute$1) {
            httpClient$execute$1 = (HttpClient$execute$1) continuation;
            int i3 = httpClient$execute$1.f166375n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpClient$execute$1.f166375n = i3 - Integer.MIN_VALUE;
            } else {
                httpClient$execute$1 = new HttpClient$execute$1(this, continuation);
            }
        } else {
            httpClient$execute$1 = new HttpClient$execute$1(this, continuation);
        }
        Object objM148257d = httpClient$execute$1.f166373l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpClient$execute$1.f166375n;
        if (i4 == 0) {
            ResultKt.m150695b(objM148257d);
            this.monitor.m146834a(ClientEventsKt.m146825a(), httpRequestBuilder);
            HttpRequestPipeline httpRequestPipeline = this.requestPipeline;
            Object objM146722d = httpRequestBuilder.getBody();
            httpClient$execute$1.f166375n = 1;
            objM148257d = httpRequestPipeline.m148257d(httpRequestBuilder, objM146722d, httpClient$execute$1);
            if (objM148257d == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM148257d);
        }
        Intrinsics.m151742h(objM148257d, "null cannot be cast to non-null type io.ktor.client.call.HttpClientCall");
        return (HttpClientCall) objM148257d;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HttpClientConfig getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final HttpClientEngine getEngine() {
        return this.engine;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed.m158214a(false, true)) {
            Attributes attributes = (Attributes) this.attributes.mo148043f(HttpClientPluginKt.m146315a());
            for (AttributeKey attributeKey : attributes.mo148039b()) {
                Intrinsics.m151742h(attributeKey, "null cannot be cast to non-null type io.ktor.util.AttributeKey<kotlin.Any>");
                Object objMo148043f = attributes.mo148043f(attributeKey);
                if (objMo148043f instanceof Closeable) {
                    ((Closeable) objMo148043f).close();
                }
            }
            this.clientJob.mo158363b();
            if (this.manageEngine) {
                this.engine.close();
            }
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Events getMonitor() {
        return this.monitor;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final HttpReceivePipeline getReceivePipeline() {
        return this.receivePipeline;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final HttpRequestPipeline getRequestPipeline() {
        return this.requestPipeline;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final HttpResponsePipeline getResponsePipeline() {
        return this.responsePipeline;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final HttpSendPipeline getSendPipeline() {
        return this.sendPipeline;
    }

    public String toString() {
        return "HttpClient[" + this.engine + ']';
    }
}
