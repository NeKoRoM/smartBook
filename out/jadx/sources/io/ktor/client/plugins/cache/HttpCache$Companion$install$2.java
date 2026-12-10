package io.ktor.client.plugins.cache;

import com.json.C13371cr;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponse;", C13371cr.f99728n}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.HttpCache$Companion$install$2", m151441f = "HttpCache.kt", m151442l = {167, 172, 176, 183, 187}, m151443m = "invokeSuspend")
final class HttpCache$Companion$install$2 extends SuspendLambda implements Function3<PipelineContext<HttpResponse, Unit>, HttpResponse, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f167025l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f167026m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f167027n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpCache f167028o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpClient f167029p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCache$Companion$install$2(HttpCache httpCache, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.f167028o = httpCache;
        this.f167029p = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, HttpResponse httpResponse, Continuation continuation) {
        HttpCache$Companion$install$2 httpCache$Companion$install$2 = new HttpCache$Companion$install$2(this.f167028o, this.f167029p, continuation);
        httpCache$Companion$install$2.f167026m = pipelineContext;
        httpCache$Companion$install$2.f167027n = httpResponse;
        return httpCache$Companion$install$2.invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0113  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PipelineContext pipelineContext;
        HttpResponse httpResponse;
        PipelineContext pipelineContext2;
        Object objM146485i;
        PipelineContext pipelineContext3;
        CachedResponseData cachedResponseData;
        HttpResponse httpResponseM146572a;
        HttpResponse httpResponse2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f167025l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            pipelineContext = (PipelineContext) this.f167026m;
            httpResponse = (HttpResponse) this.f167027n;
            if (!Intrinsics.m151739e(httpResponse.getCall().m146109e().getMethod(), HttpMethod.INSTANCE.m147041b())) {
                return Unit.f175455a;
            }
            if (this.f167028o.useOldStorage) {
                HttpCache httpCache = this.f167028o;
                HttpClient httpClient = this.f167029p;
                this.f167026m = null;
                this.f167025l = 1;
                if (HttpCacheLegacyKt.m146529f(pipelineContext, httpResponse, httpCache, httpClient, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
            if (HttpStatusCodeKt.m147156b(httpResponse.getStatus())) {
                HttpCache httpCache2 = this.f167028o;
                this.f167026m = pipelineContext;
                this.f167027n = httpResponse;
                this.f167025l = 2;
                Object objM146484h = httpCache2.m146484h(httpResponse, this);
                if (objM146484h == objF) {
                    return objF;
                }
                pipelineContext2 = pipelineContext;
                obj = objM146484h;
                cachedResponseData = (CachedResponseData) obj;
                if (cachedResponseData != null) {
                    httpResponseM146572a = HttpCacheStorageKt.m146572a(cachedResponseData, this.f167029p, HttpResponseKt.m146804e(httpResponse), httpResponse.getCoroutineContext());
                    this.f167026m = null;
                    this.f167027n = null;
                    this.f167025l = 3;
                    if (pipelineContext2.mo148233f(httpResponseM146572a, this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                pipelineContext = pipelineContext2;
                if (Intrinsics.m151739e(httpResponse.getStatus(), HttpStatusCode.INSTANCE.m147154z())) {
                    HttpResponseKt.m146803d(httpResponse);
                    HttpCache httpCache3 = this.f167028o;
                    HttpRequest httpRequestM146109e = httpResponse.getCall().m146109e();
                    this.f167026m = pipelineContext;
                    this.f167027n = httpResponse;
                    this.f167025l = 4;
                    objM146485i = httpCache3.m146485i(httpRequestM146109e, httpResponse, this);
                    if (objM146485i == objF) {
                        return objF;
                    }
                    pipelineContext3 = pipelineContext;
                    obj = objM146485i;
                    httpResponse2 = (HttpResponse) obj;
                    if (httpResponse2 != null) {
                        throw new InvalidCacheStateException(httpResponse.getCall().m146109e().getUrl());
                    }
                    this.f167029p.getMonitor().m146834a(HttpCache.INSTANCE.m146492d(), httpResponse2);
                    this.f167026m = null;
                    this.f167027n = null;
                    this.f167025l = 5;
                    if (pipelineContext3.mo148233f(httpResponse2, this) == objF) {
                        return objF;
                    }
                }
            } else if (Intrinsics.m151739e(httpResponse.getStatus(), HttpStatusCode.INSTANCE.m147154z())) {
                HttpResponseKt.m146803d(httpResponse);
                HttpCache httpCache4 = this.f167028o;
                HttpRequest httpRequestM146109e2 = httpResponse.getCall().m146109e();
                this.f167026m = pipelineContext;
                this.f167027n = httpResponse;
                this.f167025l = 4;
                objM146485i = httpCache4.m146485i(httpRequestM146109e2, httpResponse, this);
                if (objM146485i == objF) {
                    return objF;
                }
                pipelineContext3 = pipelineContext;
                obj = objM146485i;
                httpResponse2 = (HttpResponse) obj;
                if (httpResponse2 != null) {
                    throw new InvalidCacheStateException(httpResponse.getCall().m146109e().getUrl());
                }
                this.f167029p.getMonitor().m146834a(HttpCache.INSTANCE.m146492d(), httpResponse2);
                this.f167026m = null;
                this.f167027n = null;
                this.f167025l = 5;
                if (pipelineContext3.mo148233f(httpResponse2, this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            }
            if (i3 == 2) {
                httpResponse = (HttpResponse) this.f167027n;
                pipelineContext2 = (PipelineContext) this.f167026m;
                ResultKt.m150695b(obj);
                cachedResponseData = (CachedResponseData) obj;
                if (cachedResponseData != null) {
                    httpResponseM146572a = HttpCacheStorageKt.m146572a(cachedResponseData, this.f167029p, HttpResponseKt.m146804e(httpResponse), httpResponse.getCoroutineContext());
                    this.f167026m = null;
                    this.f167027n = null;
                    this.f167025l = 3;
                    if (pipelineContext2.mo148233f(httpResponseM146572a, this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
                pipelineContext = pipelineContext2;
                if (Intrinsics.m151739e(httpResponse.getStatus(), HttpStatusCode.INSTANCE.m147154z())) {
                    HttpResponseKt.m146803d(httpResponse);
                    HttpCache httpCache5 = this.f167028o;
                    HttpRequest httpRequestM146109e3 = httpResponse.getCall().m146109e();
                    this.f167026m = pipelineContext;
                    this.f167027n = httpResponse;
                    this.f167025l = 4;
                    objM146485i = httpCache5.m146485i(httpRequestM146109e3, httpResponse, this);
                    if (objM146485i == objF) {
                        return objF;
                    }
                    pipelineContext3 = pipelineContext;
                    obj = objM146485i;
                    httpResponse2 = (HttpResponse) obj;
                    if (httpResponse2 != null) {
                        throw new InvalidCacheStateException(httpResponse.getCall().m146109e().getUrl());
                    }
                    this.f167029p.getMonitor().m146834a(HttpCache.INSTANCE.m146492d(), httpResponse2);
                    this.f167026m = null;
                    this.f167027n = null;
                    this.f167025l = 5;
                    if (pipelineContext3.mo148233f(httpResponse2, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i3 == 3) {
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                }
                if (i3 == 4) {
                    httpResponse = (HttpResponse) this.f167027n;
                    pipelineContext3 = (PipelineContext) this.f167026m;
                    ResultKt.m150695b(obj);
                    httpResponse2 = (HttpResponse) obj;
                    if (httpResponse2 != null) {
                        throw new InvalidCacheStateException(httpResponse.getCall().m146109e().getUrl());
                    }
                    this.f167029p.getMonitor().m146834a(HttpCache.INSTANCE.m146492d(), httpResponse2);
                    this.f167026m = null;
                    this.f167027n = null;
                    this.f167025l = 5;
                    if (pipelineContext3.mo148233f(httpResponse2, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
            }
        }
        return Unit.f175455a;
    }
}
