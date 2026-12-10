package io.ktor.client.engine;

import io.ktor.client.request.HttpRequestData;
import java.io.Closeable;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u000b\u0010\u001d\u001a\u00020\u001c8BX\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m150671d2 = {"Lio/ktor/client/engine/HttpClientEngine;", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Lio/ktor/client/request/HttpRequestData;", "data", "Lio/ktor/client/request/HttpResponseData;", "Z1", "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestData", "", "checkExtensions", "(Lio/ktor/client/request/HttpRequestData;)V", "executeWithinCallContext", "(Lio/ktor/client/request/HttpRequestData;)Lio/ktor/client/request/HttpResponseData;", "Lkotlinx/coroutines/CoroutineDispatcher;", "g2", "()Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lio/ktor/client/engine/HttpClientEngineConfig;", "getConfig", "()Lio/ktor/client/engine/HttpClientEngineConfig;", "config", "", "Lio/ktor/client/engine/HttpClientEngineCapability;", "p0", "()Ljava/util/Set;", "supportedCapabilities", "", "closed", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface HttpClientEngine extends CoroutineScope, Closeable {

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m146140d(HttpClientEngine httpClientEngine, HttpRequestData httpRequestData) {
            for (HttpClientEngineCapability httpClientEngineCapability : httpRequestData.getRequiredCapabilities()) {
                if (!httpClientEngine.mo146136p0().contains(httpClientEngineCapability)) {
                    throw new IllegalArgumentException(("Engine doesn't support " + httpClientEngineCapability).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX INFO: renamed from: e */
        public static Object m146141e(HttpClientEngine httpClientEngine, HttpRequestData httpRequestData, Continuation continuation) {
            HttpClientEngine$executeWithinCallContext$1 httpClientEngine$executeWithinCallContext$1;
            if (continuation instanceof HttpClientEngine$executeWithinCallContext$1) {
                httpClientEngine$executeWithinCallContext$1 = (HttpClientEngine$executeWithinCallContext$1) continuation;
                int i3 = httpClientEngine$executeWithinCallContext$1.f166439o;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    httpClientEngine$executeWithinCallContext$1.f166439o = i3 - Integer.MIN_VALUE;
                } else {
                    httpClientEngine$executeWithinCallContext$1 = new HttpClientEngine$executeWithinCallContext$1(continuation);
                }
            } else {
                httpClientEngine$executeWithinCallContext$1 = new HttpClientEngine$executeWithinCallContext$1(continuation);
            }
            Object objM146154b = httpClientEngine$executeWithinCallContext$1.f166438n;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = httpClientEngine$executeWithinCallContext$1.f166439o;
            if (i4 != 0) {
                if (i4 == 1) {
                    httpRequestData = (HttpRequestData) httpClientEngine$executeWithinCallContext$1.f166437m;
                    httpClientEngine = (HttpClientEngine) httpClientEngine$executeWithinCallContext$1.f166436l;
                    ResultKt.m150695b(objM146154b);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(objM146154b);
                }
            }
            ResultKt.m150695b(objM146154b);
            Job executionContext = httpRequestData.getExecutionContext();
            httpClientEngine$executeWithinCallContext$1.f166436l = httpClientEngine;
            httpClientEngine$executeWithinCallContext$1.f166437m = httpRequestData;
            httpClientEngine$executeWithinCallContext$1.f166439o = 1;
            objM146154b = HttpClientEngineKt.m146154b(httpClientEngine, executionContext, httpClientEngine$executeWithinCallContext$1);
            if (objM146154b == objF) {
                return objF;
            }
            HttpClientEngine httpClientEngine2 = httpClientEngine;
            CoroutineContext coroutineContext = (CoroutineContext) objM146154b;
            Deferred deferredM158292b = BuildersKt__Builders_commonKt.m158292b(httpClientEngine2, coroutineContext.plus(new KtorCallContextElement(coroutineContext)), null, new HttpClientEngine$executeWithinCallContext$2(httpClientEngine2, httpRequestData, null), 2, null);
            httpClientEngine$executeWithinCallContext$1.f166436l = null;
            httpClientEngine$executeWithinCallContext$1.f166437m = null;
            httpClientEngine$executeWithinCallContext$1.f166439o = 2;
            objM146154b = deferredM158292b.mo158357d(httpClientEngine$executeWithinCallContext$1);
            return objM146154b == objF ? objF : objM146154b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static boolean m146142f(HttpClientEngine httpClientEngine) {
            Job job = (Job) httpClientEngine.getCoroutineContext().get(Job.INSTANCE);
            return !(job != null ? job.isActive() : false);
        }

        /* JADX INFO: renamed from: g */
        public static Set m146143g(HttpClientEngine httpClientEngine) {
            return SetsKt.m151242e();
        }
    }

    /* JADX INFO: renamed from: Z1 */
    Object mo146134Z1(HttpRequestData httpRequestData, Continuation continuation);

    /* JADX INFO: renamed from: g2 */
    CoroutineDispatcher mo146135g2();

    HttpClientEngineConfig getConfig();

    /* JADX INFO: renamed from: p0 */
    Set mo146136p0();
}
