package io.ktor.client.plugins.cache;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.UtilsKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.content.OutgoingContent;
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
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "content"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.HttpCache$Companion$install$1", m151441f = "HttpCache.kt", m151442l = {128, 132, 136, 146, 151}, m151443m = "invokeSuspend")
final class HttpCache$Companion$install$1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f167020l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f167021m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f167022n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpCache f167023o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ HttpClient f167024p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCache$Companion$install$1(HttpCache httpCache, HttpClient httpClient, Continuation continuation) {
        super(3, continuation);
        this.f167023o = httpCache;
        this.f167024p = httpClient;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PipelineContext pipelineContext, Object obj, Continuation continuation) {
        HttpCache$Companion$install$1 httpCache$Companion$install$1 = new HttpCache$Companion$install$1(this.f167023o, this.f167024p, continuation);
        httpCache$Companion$install$1.f167021m = pipelineContext;
        httpCache$Companion$install$1.f167022n = obj;
        return httpCache$Companion$install$1.invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0134  */
    /* JADX WARN: Code duplicated, block: B:54:0x0138  */
    /* JADX WARN: Code duplicated, block: B:56:0x0151 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0155  */
    /* JADX WARN: Code duplicated, block: B:61:0x0165  */
    /* JADX WARN: Code duplicated, block: B:64:0x0180  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PipelineContext pipelineContext;
        PipelineContext pipelineContext2;
        CachedResponseData cachedResponseData;
        ValidateStatus validateStatusM146517d;
        HttpHeaders httpHeaders;
        String str;
        String str2;
        HttpCache.Companion companion;
        HttpClient httpClient;
        Job executionContext;
        HttpClientCall call;
        HttpCache.Companion companion2;
        HttpClient httpClient2;
        HttpCache.Companion companion3;
        HttpClient httpClient3;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f167020l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                }
                if (i3 == 4) {
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                }
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            }
            pipelineContext = (PipelineContext) this.f167021m;
            ResultKt.m150695b(obj);
            pipelineContext2 = pipelineContext;
            cachedResponseData = (CachedResponseData) obj;
            if (cachedResponseData == null) {
                if (HttpHeaderValueParserKt.m146981b(((HttpRequestBuilder) pipelineContext2.getContext()).getHeaders().m148149j(HttpHeaders.f167841a.m147005f())).contains(CacheControl.f167006a.m146475d())) {
                    companion3 = HttpCache.INSTANCE;
                    httpClient3 = this.f167024p;
                    this.f167021m = null;
                    this.f167020l = 3;
                    if (companion3.m146496h(pipelineContext2, httpClient3, this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            }
            validateStatusM146517d = HttpCacheEntryKt.m146517d(cachedResponseData.getExpires(), cachedResponseData.getHeaders(), ((HttpRequestBuilder) pipelineContext2.getContext()).getHeaders());
            if (validateStatusM146517d == ValidateStatus.ShouldNotValidate) {
                call = HttpCacheStorageKt.m146572a(cachedResponseData, this.f167024p, new RequestForCache(((HttpRequestBuilder) pipelineContext2.getContext()).m146720b()), ((HttpRequestBuilder) pipelineContext2.getContext()).getExecutionContext()).getCall();
                companion2 = HttpCache.INSTANCE;
                httpClient2 = this.f167024p;
                this.f167021m = null;
                this.f167020l = 4;
                if (companion2.m146495g(pipelineContext2, httpClient2, call, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
            if (validateStatusM146517d == ValidateStatus.ShouldWarn) {
                companion = HttpCache.INSTANCE;
                httpClient = this.f167024p;
                executionContext = ((HttpRequestBuilder) pipelineContext2.getContext()).getExecutionContext();
                this.f167021m = null;
                this.f167020l = 5;
                if (companion.m146491i(pipelineContext2, cachedResponseData, httpClient, executionContext, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
            Headers headers = cachedResponseData.getHeaders();
            httpHeaders = HttpHeaders.f167841a;
            str = headers.get(httpHeaders.m147013n());
            if (str != null) {
                UtilsKt.m146772b((HttpMessageBuilder) pipelineContext2.getContext(), httpHeaders.m147017r(), str);
            }
            str2 = cachedResponseData.getHeaders().get(httpHeaders.m147019t());
            if (str2 != null) {
                UtilsKt.m146772b((HttpMessageBuilder) pipelineContext2.getContext(), httpHeaders.m147016q(), str2);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        pipelineContext = (PipelineContext) this.f167021m;
        Object obj2 = this.f167022n;
        if (!(obj2 instanceof OutgoingContent.NoContent)) {
            return Unit.f175455a;
        }
        if (!Intrinsics.m151739e(((HttpRequestBuilder) pipelineContext.getContext()).getMethod(), HttpMethod.INSTANCE.m147041b()) || !HttpCacheKt.m146521b(((HttpRequestBuilder) pipelineContext.getContext()).getUrl().getProtocol())) {
            return Unit.f175455a;
        }
        if (this.f167023o.useOldStorage) {
            HttpClient httpClient4 = this.f167024p;
            this.f167021m = null;
            this.f167020l = 1;
            if (HttpCacheLegacyKt.m146530g(pipelineContext, this.f167023o, (OutgoingContent) obj2, httpClient4, this) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
        this.f167021m = pipelineContext;
        this.f167020l = 2;
        obj = this.f167023o.m146487k((HttpRequestBuilder) pipelineContext.getContext(), (OutgoingContent) obj2, this);
        if (obj == objF) {
            return objF;
        }
        pipelineContext2 = pipelineContext;
        cachedResponseData = (CachedResponseData) obj;
        if (cachedResponseData == null) {
            if (HttpHeaderValueParserKt.m146981b(((HttpRequestBuilder) pipelineContext2.getContext()).getHeaders().m148149j(HttpHeaders.f167841a.m147005f())).contains(CacheControl.f167006a.m146475d())) {
                companion3 = HttpCache.INSTANCE;
                httpClient3 = this.f167024p;
                this.f167021m = null;
                this.f167020l = 3;
                if (companion3.m146496h(pipelineContext2, httpClient3, this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
        validateStatusM146517d = HttpCacheEntryKt.m146517d(cachedResponseData.getExpires(), cachedResponseData.getHeaders(), ((HttpRequestBuilder) pipelineContext2.getContext()).getHeaders());
        if (validateStatusM146517d == ValidateStatus.ShouldNotValidate) {
            call = HttpCacheStorageKt.m146572a(cachedResponseData, this.f167024p, new RequestForCache(((HttpRequestBuilder) pipelineContext2.getContext()).m146720b()), ((HttpRequestBuilder) pipelineContext2.getContext()).getExecutionContext()).getCall();
            companion2 = HttpCache.INSTANCE;
            httpClient2 = this.f167024p;
            this.f167021m = null;
            this.f167020l = 4;
            if (companion2.m146495g(pipelineContext2, httpClient2, call, this) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
        if (validateStatusM146517d == ValidateStatus.ShouldWarn) {
            companion = HttpCache.INSTANCE;
            httpClient = this.f167024p;
            executionContext = ((HttpRequestBuilder) pipelineContext2.getContext()).getExecutionContext();
            this.f167021m = null;
            this.f167020l = 5;
            if (companion.m146491i(pipelineContext2, cachedResponseData, httpClient, executionContext, this) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
        Headers headers2 = cachedResponseData.getHeaders();
        httpHeaders = HttpHeaders.f167841a;
        str = headers2.get(httpHeaders.m147013n());
        if (str != null) {
            UtilsKt.m146772b((HttpMessageBuilder) pipelineContext2.getContext(), httpHeaders.m147017r(), str);
        }
        str2 = cachedResponseData.getHeaders().get(httpHeaders.m147019t());
        if (str2 != null) {
            UtilsKt.m146772b((HttpMessageBuilder) pipelineContext2.getContext(), httpHeaders.m147016q(), str2);
        }
        return Unit.f175455a;
    }
}
