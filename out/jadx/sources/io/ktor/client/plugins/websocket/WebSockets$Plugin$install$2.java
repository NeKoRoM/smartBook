package io.ktor.client.plugins.websocket;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.WebSocketSession;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<name for destructuring parameter 0>"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.websocket.WebSockets$Plugin$install$2", m151441f = "WebSockets.kt", m151442l = {197}, m151443m = "invokeSuspend")
final class WebSockets$Plugin$install$2 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f167361l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f167362m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f167363n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ WebSockets f167364o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ boolean f167365p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSockets$Plugin$install$2(WebSockets webSockets, boolean z2, Continuation continuation) {
        super(3, continuation);
        this.f167364o = webSockets;
        this.f167365p = z2;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, HttpResponseContainer httpResponseContainer, Continuation continuation) {
        WebSockets$Plugin$install$2 webSockets$Plugin$install$2 = new WebSockets$Plugin$install$2(this.f167364o, this.f167365p, continuation);
        webSockets$Plugin$install$2.f167362m = pipelineContext;
        webSockets$Plugin$install$2.f167363n = httpResponseContainer;
        return webSockets$Plugin$install$2.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object delegatingClientWebSocketSession;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f167361l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PipelineContext pipelineContext = (PipelineContext) this.f167362m;
            HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.f167363n;
            TypeInfo expectedType = httpResponseContainer.getExpectedType();
            Object response = httpResponseContainer.getResponse();
            if (!(response instanceof WebSocketSession)) {
                WebSocketsKt.m146661b().mo165246i("Skipping non-websocket response from " + ((HttpClientCall) pipelineContext.getContext()).m146109e().getUrl() + ": " + response);
                return Unit.f175455a;
            }
            WebSocketsKt.m146661b().mo165246i("Receive websocket session from " + ((HttpClientCall) pipelineContext.getContext()).m146109e().getUrl() + ": " + response);
            if (Intrinsics.m151739e(expectedType.getType(), Reflection.m151767b(DefaultClientWebSocketSession.class))) {
                DefaultClientWebSocketSession defaultClientWebSocketSession = new DefaultClientWebSocketSession((HttpClientCall) pipelineContext.getContext(), this.f167364o.m146651f((WebSocketSession) response));
                defaultClientWebSocketSession.mo146644z0(this.f167365p ? this.f167364o.m146649e((HttpClientCall) pipelineContext.getContext()) : CollectionsKt.m151042n());
                delegatingClientWebSocketSession = defaultClientWebSocketSession;
            } else {
                delegatingClientWebSocketSession = new DelegatingClientWebSocketSession((HttpClientCall) pipelineContext.getContext(), (WebSocketSession) response);
            }
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(expectedType, delegatingClientWebSocketSession);
            this.f167362m = null;
            this.f167361l = 1;
            if (pipelineContext.mo148233f(httpResponseContainer2, this) == objF) {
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
