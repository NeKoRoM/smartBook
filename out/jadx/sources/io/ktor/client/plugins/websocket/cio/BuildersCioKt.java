package io.ktor.client.plugins.websocket.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.websocket.ClientWebSocketSession;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLProtocol;
import io.ktor.websocket.WebSocketSessionKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a`\u0010\u000e\u001a\u00020\r*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0019\b\u0002\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0089\u0001\u0010\u0014\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0019\b\u0002\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b2'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011¢\u0006\u0002\b\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/client/HttpClient;", "Lio/ktor/http/HttpMethod;", "method", "", "host", "", "port", "path", "Lkotlin/Function1;", "Lio/ktor/client/request/HttpRequestBuilder;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lio/ktor/client/plugins/websocket/ClientWebSocketSession;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/HttpClient;Lio/ktor/http/HttpMethod;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "request", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "a", "(Lio/ktor/client/HttpClient;Lio/ktor/http/HttpMethod;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-client-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BuildersCioKt {
    /* JADX WARN: Code duplicated, block: B:31:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [io.ktor.websocket.WebSocketSession] */
    /* JADX WARN: Type inference failed for: r2v10, types: [io.ktor.websocket.WebSocketSession] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.ktor.websocket.WebSocketSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3, types: [io.ktor.websocket.WebSocketSession] */
    /* JADX INFO: renamed from: a */
    public static final Object m146662a(HttpClient httpClient, HttpMethod httpMethod, String str, final Integer num, String str2, final Function1 function1, Function2 function2, Continuation continuation) throws Throwable {
        BuildersCioKt$webSocketRaw$1 buildersCioKt$webSocketRaw$1;
        ?? r2;
        Function2 function3;
        Object objInvoke;
        if (continuation instanceof BuildersCioKt$webSocketRaw$1) {
            buildersCioKt$webSocketRaw$1 = (BuildersCioKt$webSocketRaw$1) continuation;
            int i3 = buildersCioKt$webSocketRaw$1.f167370n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                buildersCioKt$webSocketRaw$1.f167370n = i3 - Integer.MIN_VALUE;
            } else {
                buildersCioKt$webSocketRaw$1 = new BuildersCioKt$webSocketRaw$1(continuation);
            }
        } else {
            buildersCioKt$webSocketRaw$1 = new BuildersCioKt$webSocketRaw$1(continuation);
        }
        Object objM146663b = buildersCioKt$webSocketRaw$1.f167369m;
        Object objF = IntrinsicsKt.m151432f();
        ?? r3 = buildersCioKt$webSocketRaw$1.f167370n;
        try {
            try {
                switch (r3) {
                    case 0:
                        ResultKt.m150695b(objM146663b);
                        Function1<HttpRequestBuilder, Unit> function4 = new Function1<HttpRequestBuilder, Unit>() { // from class: io.ktor.client.plugins.websocket.cio.BuildersCioKt$webSocketRaw$session$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m146665b(HttpRequestBuilder webSocketRawSession) {
                                Intrinsics.m151744j(webSocketRawSession, "$this$webSocketRawSession");
                                webSocketRawSession.getUrl().m147207y(URLProtocol.INSTANCE.m147243d());
                                if (num != null) {
                                    webSocketRawSession.getUrl().m147206x(num.intValue());
                                }
                                function1.invoke(webSocketRawSession);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m146665b((HttpRequestBuilder) obj);
                                return Unit.f175455a;
                            }
                        };
                        Function2 function5 = function2;
                        buildersCioKt$webSocketRaw$1.f167368l = function5;
                        buildersCioKt$webSocketRaw$1.f167370n = 1;
                        objM146663b = m146663b(httpClient, httpMethod, str, num, str2, function4, buildersCioKt$webSocketRaw$1);
                        function3 = function5;
                        if (objM146663b == objF) {
                            return objF;
                        }
                        ClientWebSocketSession clientWebSocketSession = (ClientWebSocketSession) objM146663b;
                        buildersCioKt$webSocketRaw$1.f167368l = clientWebSocketSession;
                        buildersCioKt$webSocketRaw$1.f167370n = 2;
                        objInvoke = function3.invoke(clientWebSocketSession, buildersCioKt$webSocketRaw$1);
                        r3 = clientWebSocketSession;
                        if (objInvoke == objF) {
                            return objF;
                        }
                        buildersCioKt$webSocketRaw$1.f167368l = null;
                        buildersCioKt$webSocketRaw$1.f167370n = 3;
                        if (WebSocketSessionKt.m149338b(r3, null, buildersCioKt$webSocketRaw$1, 1, null) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    case 1:
                        Function2 function6 = (Function2) buildersCioKt$webSocketRaw$1.f167368l;
                        ResultKt.m150695b(objM146663b);
                        function3 = function6;
                        ClientWebSocketSession clientWebSocketSession2 = (ClientWebSocketSession) objM146663b;
                        buildersCioKt$webSocketRaw$1.f167368l = clientWebSocketSession2;
                        buildersCioKt$webSocketRaw$1.f167370n = 2;
                        objInvoke = function3.invoke(clientWebSocketSession2, buildersCioKt$webSocketRaw$1);
                        r3 = clientWebSocketSession2;
                        if (objInvoke == objF) {
                            return objF;
                        }
                        buildersCioKt$webSocketRaw$1.f167368l = null;
                        buildersCioKt$webSocketRaw$1.f167370n = 3;
                        if (WebSocketSessionKt.m149338b(r3, null, buildersCioKt$webSocketRaw$1, 1, null) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    case 2:
                        ClientWebSocketSession clientWebSocketSession3 = (ClientWebSocketSession) buildersCioKt$webSocketRaw$1.f167368l;
                        ResultKt.m150695b(objM146663b);
                        r3 = clientWebSocketSession3;
                        buildersCioKt$webSocketRaw$1.f167368l = null;
                        buildersCioKt$webSocketRaw$1.f167370n = 3;
                        if (WebSocketSessionKt.m149338b(r3, null, buildersCioKt$webSocketRaw$1, 1, null) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    case 3:
                    case 5:
                        ResultKt.m150695b(objM146663b);
                        return Unit.f175455a;
                    case 4:
                        ClientWebSocketSession clientWebSocketSession4 = (ClientWebSocketSession) buildersCioKt$webSocketRaw$1.f167368l;
                        ResultKt.m150695b(objM146663b);
                        r2 = clientWebSocketSession4;
                        buildersCioKt$webSocketRaw$1.f167368l = null;
                        buildersCioKt$webSocketRaw$1.f167370n = 5;
                        if (WebSocketSessionKt.m149338b(r2, null, buildersCioKt$webSocketRaw$1, 1, null) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    case 6:
                        Throwable th = (Throwable) buildersCioKt$webSocketRaw$1.f167368l;
                        ResultKt.m150695b(objM146663b);
                        throw th;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                buildersCioKt$webSocketRaw$1.f167368l = r3;
                buildersCioKt$webSocketRaw$1.f167370n = 4;
                Object objM149339c = WebSocketSessionKt.m149339c(r3, th2, buildersCioKt$webSocketRaw$1);
                r2 = r3;
                if (objM149339c == objF) {
                    return objF;
                }
            }
        } catch (Throwable th3) {
            buildersCioKt$webSocketRaw$1.f167368l = th3;
            buildersCioKt$webSocketRaw$1.f167370n = 6;
            if (WebSocketSessionKt.m149338b(r3, null, buildersCioKt$webSocketRaw$1, 1, null) == objF) {
                return objF;
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object m146663b(HttpClient httpClient, HttpMethod httpMethod, String str, Integer num, String str2, Function1 function1, Continuation continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        httpRequestBuilder.m146732n(httpMethod);
        HttpRequestKt.m146747c(httpRequestBuilder, "ws", str, num, str2, null, 16, null);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        CompletableDeferred completableDeferredM158361b = CompletableDeferredKt.m158361b(null, 1, null);
        BuildersKt__Builders_commonKt.m158294d(httpClient, null, null, new BuildersCioKt$webSocketRawSession$3(httpStatement, completableDeferredM158361b, null), 3, null);
        return completableDeferredM158361b.mo158357d(continuation);
    }
}
