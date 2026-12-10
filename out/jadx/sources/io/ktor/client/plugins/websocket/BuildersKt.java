package io.ktor.client.plugins.websocket;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLProtocol;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.util.reflect.TypeInfoJvmKt;
import io.ktor.websocket.WebSocketSessionKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aY\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m150671d2 = {"Lio/ktor/client/HttpClient;", "Lkotlin/Function1;", "Lio/ktor/client/request/HttpRequestBuilder;", "", "Lkotlin/ExtensionFunctionType;", "request", "Lkotlin/Function2;", "Lio/ktor/client/plugins/websocket/DefaultClientWebSocketSession;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Lio/ktor/client/HttpClient;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BuildersKt {
    /* JADX WARN: Code duplicated, block: B:47:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f1 A[Catch: all -> 0x0055, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0055, blocks: (B:21:0x0050, B:68:0x0138, B:26:0x0062, B:58:0x0114, B:55:0x0104, B:65:0x0128, B:34:0x008c, B:50:0x00f1, B:69:0x0139, B:70:0x0140), top: B:81:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0102 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0103  */
    /* JADX WARN: Code duplicated, block: B:57:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0123 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0137 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0139 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:21:0x0050, B:68:0x0138, B:26:0x0062, B:58:0x0114, B:55:0x0104, B:65:0x0128, B:34:0x008c, B:50:0x00f1, B:69:0x0139, B:70:0x0140), top: B:81:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r10v1, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r10v15, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r8v12, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r9v14, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v5, types: [io.ktor.client.statement.HttpResponse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public static final Object m146619a(HttpClient httpClient, Function1 function1, Function2 function2, Continuation continuation) throws Throwable {
        BuildersKt$webSocket$1 buildersKt$webSocket$1;
        HttpStatement httpStatement;
        ?? r10;
        HttpStatement httpStatement2;
        ?? r8;
        ?? r9;
        DefaultClientWebSocketSession defaultClientWebSocketSession;
        DefaultClientWebSocketSession defaultClientWebSocketSession2;
        HttpStatement httpStatement3;
        ?? r11;
        ?? r12;
        ?? r13;
        if (continuation instanceof BuildersKt$webSocket$1) {
            buildersKt$webSocket$1 = (BuildersKt$webSocket$1) continuation;
            int i3 = buildersKt$webSocket$1.f167302p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                buildersKt$webSocket$1.f167302p = i3 - Integer.MIN_VALUE;
            } else {
                buildersKt$webSocket$1 = new BuildersKt$webSocket$1(continuation);
            }
        } else {
            buildersKt$webSocket$1 = new BuildersKt$webSocket$1(continuation);
        }
        Object objM146814d = buildersKt$webSocket$1.f167301o;
        Object objF = IntrinsicsKt.m151432f();
        try {
            try {
                switch (buildersKt$webSocket$1.f167302p) {
                    case 0:
                        ResultKt.m150695b(objM146814d);
                        HttpClientPluginKt.m146316b(httpClient, WebSockets.INSTANCE);
                        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                        httpRequestBuilder.m146735q(new Function2<URLBuilder, URLBuilder, Unit>() { // from class: io.ktor.client.plugins.websocket.BuildersKt$webSocket$session$1$1
                            /* JADX INFO: renamed from: b */
                            public final void m146625b(URLBuilder url, URLBuilder it) {
                                Intrinsics.m151744j(url, "$this$url");
                                Intrinsics.m151744j(it, "it");
                                url.m147207y(URLProtocol.INSTANCE.m147243d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m146625b((URLBuilder) obj, (URLBuilder) obj2);
                                return Unit.f175455a;
                            }
                        });
                        function1.invoke(httpRequestBuilder);
                        HttpStatement httpStatement4 = new HttpStatement(httpRequestBuilder, httpClient);
                        buildersKt$webSocket$1.f167298l = function2;
                        buildersKt$webSocket$1.f167299m = httpStatement4;
                        buildersKt$webSocket$1.f167302p = 1;
                        objM146814d = httpStatement4.m146814d(buildersKt$webSocket$1);
                        if (objM146814d == objF) {
                            return objF;
                        }
                        httpStatement = httpStatement4;
                        r10 = function2;
                        function1 = (HttpResponse) objM146814d;
                        try {
                            HttpClientCall call = function1.getCall();
                            KType kTypeM151779n = Reflection.m151779n(DefaultClientWebSocketSession.class);
                            TypeInfo typeInfoM148283b = TypeInfoJvmKt.m148283b(TypesJVMKt.m151954f(kTypeM151779n), Reflection.m151767b(DefaultClientWebSocketSession.class), kTypeM151779n);
                            buildersKt$webSocket$1.f167298l = r10;
                            buildersKt$webSocket$1.f167299m = httpStatement;
                            buildersKt$webSocket$1.f167300n = function1;
                            buildersKt$webSocket$1.f167302p = 2;
                            objM146814d = call.m146106b(typeInfoM148283b, buildersKt$webSocket$1);
                            if (objM146814d == objF) {
                                return objF;
                            }
                            ?? r7 = r10;
                            httpStatement2 = httpStatement;
                            r8 = r7;
                            r9 = function1;
                            if (objM146814d == null) {
                                throw new NullPointerException("null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession");
                            }
                            defaultClientWebSocketSession = (DefaultClientWebSocketSession) objM146814d;
                            try {
                                buildersKt$webSocket$1.f167298l = httpStatement2;
                                buildersKt$webSocket$1.f167299m = r9;
                                buildersKt$webSocket$1.f167300n = defaultClientWebSocketSession;
                                buildersKt$webSocket$1.f167302p = 3;
                                if (r8.invoke(defaultClientWebSocketSession, buildersKt$webSocket$1) == objF) {
                                    return objF;
                                }
                                defaultClientWebSocketSession2 = defaultClientWebSocketSession;
                                r11 = r9;
                                httpStatement3 = httpStatement2;
                                buildersKt$webSocket$1.f167298l = httpStatement3;
                                buildersKt$webSocket$1.f167299m = r11;
                                buildersKt$webSocket$1.f167300n = null;
                                buildersKt$webSocket$1.f167302p = 4;
                                r13 = r11;
                                r12 = httpStatement3;
                                if (WebSocketSessionKt.m149338b(defaultClientWebSocketSession2, null, buildersKt$webSocket$1, 1, null) == objF) {
                                    return objF;
                                }
                                buildersKt$webSocket$1.f167298l = Unit.f175455a;
                                buildersKt$webSocket$1.f167299m = null;
                                buildersKt$webSocket$1.f167302p = 6;
                                if (r12.m146812b(r13, buildersKt$webSocket$1) == objF) {
                                    return objF;
                                }
                                return Unit.f175455a;
                            } catch (Throwable th) {
                                th = th;
                                buildersKt$webSocket$1.f167298l = httpStatement2;
                                buildersKt$webSocket$1.f167299m = r9;
                                buildersKt$webSocket$1.f167300n = th;
                                buildersKt$webSocket$1.f167302p = 5;
                                if (WebSocketSessionKt.m149338b(defaultClientWebSocketSession, null, buildersKt$webSocket$1, 1, null) == objF) {
                                    return objF;
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            function2 = httpStatement;
                            th = th2;
                            buildersKt$webSocket$1.f167298l = th;
                            buildersKt$webSocket$1.f167299m = null;
                            buildersKt$webSocket$1.f167300n = null;
                            buildersKt$webSocket$1.f167302p = 7;
                            if (function2.m146812b(function1, buildersKt$webSocket$1) == objF) {
                                return objF;
                            }
                            throw th;
                        }
                    case 1:
                        httpStatement = (HttpStatement) buildersKt$webSocket$1.f167299m;
                        Function2 function3 = (Function2) buildersKt$webSocket$1.f167298l;
                        ResultKt.m150695b(objM146814d);
                        r10 = function3;
                        function1 = (HttpResponse) objM146814d;
                        HttpClientCall call2 = function1.getCall();
                        KType kTypeM151779n2 = Reflection.m151779n(DefaultClientWebSocketSession.class);
                        TypeInfo typeInfoM148283b2 = TypeInfoJvmKt.m148283b(TypesJVMKt.m151954f(kTypeM151779n2), Reflection.m151767b(DefaultClientWebSocketSession.class), kTypeM151779n2);
                        buildersKt$webSocket$1.f167298l = r10;
                        buildersKt$webSocket$1.f167299m = httpStatement;
                        buildersKt$webSocket$1.f167300n = function1;
                        buildersKt$webSocket$1.f167302p = 2;
                        objM146814d = call2.m146106b(typeInfoM148283b2, buildersKt$webSocket$1);
                        if (objM146814d == objF) {
                            return objF;
                        }
                        ?? r14 = r10;
                        httpStatement2 = httpStatement;
                        r8 = r14;
                        r9 = function1;
                        if (objM146814d == null) {
                            throw new NullPointerException("null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession");
                        }
                        defaultClientWebSocketSession = (DefaultClientWebSocketSession) objM146814d;
                        buildersKt$webSocket$1.f167298l = httpStatement2;
                        buildersKt$webSocket$1.f167299m = r9;
                        buildersKt$webSocket$1.f167300n = defaultClientWebSocketSession;
                        buildersKt$webSocket$1.f167302p = 3;
                        if (r8.invoke(defaultClientWebSocketSession, buildersKt$webSocket$1) == objF) {
                            return objF;
                        }
                        defaultClientWebSocketSession2 = defaultClientWebSocketSession;
                        r11 = r9;
                        httpStatement3 = httpStatement2;
                        buildersKt$webSocket$1.f167298l = httpStatement3;
                        buildersKt$webSocket$1.f167299m = r11;
                        buildersKt$webSocket$1.f167300n = null;
                        buildersKt$webSocket$1.f167302p = 4;
                        r13 = r11;
                        r12 = httpStatement3;
                        if (WebSocketSessionKt.m149338b(defaultClientWebSocketSession2, null, buildersKt$webSocket$1, 1, null) == objF) {
                            return objF;
                        }
                        buildersKt$webSocket$1.f167298l = Unit.f175455a;
                        buildersKt$webSocket$1.f167299m = null;
                        buildersKt$webSocket$1.f167302p = 6;
                        if (r12.m146812b(r13, buildersKt$webSocket$1) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    case 2:
                        HttpResponse httpResponse = (HttpResponse) buildersKt$webSocket$1.f167300n;
                        HttpStatement httpStatement5 = (HttpStatement) buildersKt$webSocket$1.f167299m;
                        Function2 function4 = (Function2) buildersKt$webSocket$1.f167298l;
                        ResultKt.m150695b(objM146814d);
                        r8 = function4;
                        r9 = httpResponse;
                        httpStatement2 = httpStatement5;
                        if (objM146814d == null) {
                            throw new NullPointerException("null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession");
                        }
                        defaultClientWebSocketSession = (DefaultClientWebSocketSession) objM146814d;
                        buildersKt$webSocket$1.f167298l = httpStatement2;
                        buildersKt$webSocket$1.f167299m = r9;
                        buildersKt$webSocket$1.f167300n = defaultClientWebSocketSession;
                        buildersKt$webSocket$1.f167302p = 3;
                        if (r8.invoke(defaultClientWebSocketSession, buildersKt$webSocket$1) == objF) {
                            return objF;
                        }
                        defaultClientWebSocketSession2 = defaultClientWebSocketSession;
                        r11 = r9;
                        httpStatement3 = httpStatement2;
                        buildersKt$webSocket$1.f167298l = httpStatement3;
                        buildersKt$webSocket$1.f167299m = r11;
                        buildersKt$webSocket$1.f167300n = null;
                        buildersKt$webSocket$1.f167302p = 4;
                        r13 = r11;
                        r12 = httpStatement3;
                        if (WebSocketSessionKt.m149338b(defaultClientWebSocketSession2, null, buildersKt$webSocket$1, 1, null) == objF) {
                            return objF;
                        }
                        buildersKt$webSocket$1.f167298l = Unit.f175455a;
                        buildersKt$webSocket$1.f167299m = null;
                        buildersKt$webSocket$1.f167302p = 6;
                        if (r12.m146812b(r13, buildersKt$webSocket$1) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    case 3:
                        defaultClientWebSocketSession2 = (DefaultClientWebSocketSession) buildersKt$webSocket$1.f167300n;
                        r9 = (HttpResponse) buildersKt$webSocket$1.f167299m;
                        httpStatement2 = (HttpStatement) buildersKt$webSocket$1.f167298l;
                        try {
                            ResultKt.m150695b(objM146814d);
                            r11 = r9;
                            httpStatement3 = httpStatement2;
                            buildersKt$webSocket$1.f167298l = httpStatement3;
                            buildersKt$webSocket$1.f167299m = r11;
                            buildersKt$webSocket$1.f167300n = null;
                            buildersKt$webSocket$1.f167302p = 4;
                            r13 = r11;
                            r12 = httpStatement3;
                            if (WebSocketSessionKt.m149338b(defaultClientWebSocketSession2, null, buildersKt$webSocket$1, 1, null) == objF) {
                                return objF;
                            }
                            buildersKt$webSocket$1.f167298l = Unit.f175455a;
                            buildersKt$webSocket$1.f167299m = null;
                            buildersKt$webSocket$1.f167302p = 6;
                            if (r12.m146812b(r13, buildersKt$webSocket$1) == objF) {
                                return objF;
                            }
                            return Unit.f175455a;
                        } catch (Throwable th3) {
                            defaultClientWebSocketSession = defaultClientWebSocketSession2;
                            th = th3;
                            buildersKt$webSocket$1.f167298l = httpStatement2;
                            buildersKt$webSocket$1.f167299m = r9;
                            buildersKt$webSocket$1.f167300n = th;
                            buildersKt$webSocket$1.f167302p = 5;
                            if (WebSocketSessionKt.m149338b(defaultClientWebSocketSession, null, buildersKt$webSocket$1, 1, null) == objF) {
                                return objF;
                            }
                            throw th;
                        }
                    case 4:
                        HttpResponse httpResponse2 = (HttpResponse) buildersKt$webSocket$1.f167299m;
                        HttpStatement httpStatement6 = (HttpStatement) buildersKt$webSocket$1.f167298l;
                        ResultKt.m150695b(objM146814d);
                        r13 = httpResponse2;
                        r12 = httpStatement6;
                        buildersKt$webSocket$1.f167298l = Unit.f175455a;
                        buildersKt$webSocket$1.f167299m = null;
                        buildersKt$webSocket$1.f167302p = 6;
                        if (r12.m146812b(r13, buildersKt$webSocket$1) == objF) {
                            return objF;
                        }
                        return Unit.f175455a;
                    case 5:
                        th = (Throwable) buildersKt$webSocket$1.f167300n;
                        ResultKt.m150695b(objM146814d);
                        throw th;
                    case 6:
                        ResultKt.m150695b(objM146814d);
                        return Unit.f175455a;
                    case 7:
                        th = (Throwable) buildersKt$webSocket$1.f167298l;
                        ResultKt.m150695b(objM146814d);
                        throw th;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (CancellationException e3) {
            throw ExceptionUtilsJvmKt.m146831a(e3);
        }
    }
}
