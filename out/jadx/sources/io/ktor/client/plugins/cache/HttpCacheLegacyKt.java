package io.ktor.client.plugins.cache;

import com.json.C12918ad;
import com.json.C13371cr;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.date.GMTDate;
import io.ktor.util.pipeline.PipelineContext;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a;\u0010\n\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0080@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u000e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0012\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\f*\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0018\u001a\u0004\u0018\u00010\f*\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001aA\u0010\"\u001a\u0004\u0018\u00010!*\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#\u001a%\u0010%\u001a\u0004\u0018\u00010!*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, m150671d2 = {"Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "Lio/ktor/client/plugins/cache/HttpCache;", C12918ad.f95393E, "Lio/ktor/http/content/OutgoingContent;", "content", "Lio/ktor/client/HttpClient;", "scope", "", "g", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/client/plugins/cache/HttpCache;Lio/ktor/http/content/OutgoingContent;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/statement/HttpResponse;", C13371cr.f99728n, "f", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/client/statement/HttpResponse;Lio/ktor/client/plugins/cache/HttpCache;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/call/HttpClientCall;", "cachedCall", "h", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/client/call/HttpClientCall;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/plugins/cache/HttpCache;Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/request/HttpRequest;", "request", "c", "(Lio/ktor/client/plugins/cache/HttpCache;Lio/ktor/client/request/HttpRequest;Lio/ktor/client/statement/HttpResponse;)Lio/ktor/client/statement/HttpResponse;", "Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", C14170v8.a.f103995j, "", "", "varyKeys", "Lio/ktor/http/Url;", "url", "Lio/ktor/client/plugins/cache/HttpCacheEntry;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/client/plugins/cache/HttpCache;Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;Ljava/util/Map;Lio/ktor/http/Url;Lio/ktor/client/request/HttpRequest;)Lio/ktor/client/plugins/cache/HttpCacheEntry;", "context", "e", "(Lio/ktor/client/plugins/cache/HttpCache;Lio/ktor/client/request/HttpRequestBuilder;Lio/ktor/http/content/OutgoingContent;)Lio/ktor/client/plugins/cache/HttpCacheEntry;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpCacheLegacyKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m146525b(HttpCache httpCache, HttpResponse httpResponse, Continuation continuation) {
        HttpCacheLegacyKt$cacheResponse$1 httpCacheLegacyKt$cacheResponse$1;
        if (continuation instanceof HttpCacheLegacyKt$cacheResponse$1) {
            httpCacheLegacyKt$cacheResponse$1 = (HttpCacheLegacyKt$cacheResponse$1) continuation;
            int i3 = httpCacheLegacyKt$cacheResponse$1.f167065m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCacheLegacyKt$cacheResponse$1.f167065m = i3 - Integer.MIN_VALUE;
            } else {
                httpCacheLegacyKt$cacheResponse$1 = new HttpCacheLegacyKt$cacheResponse$1(continuation);
            }
        } else {
            httpCacheLegacyKt$cacheResponse$1 = new HttpCacheLegacyKt$cacheResponse$1(continuation);
        }
        Object objM146575d = httpCacheLegacyKt$cacheResponse$1.f167064l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCacheLegacyKt$cacheResponse$1.f167065m;
        if (i4 == 0) {
            ResultKt.m150695b(objM146575d);
            HttpRequest httpRequestM146109e = httpResponse.getCall().m146109e();
            List listM147028a = HttpMessagePropertiesKt.m147028a(httpResponse);
            List listM147028a2 = HttpMessagePropertiesKt.m147028a(httpRequestM146109e);
            CacheControl cacheControl = CacheControl.f167006a;
            HttpCacheStorage privateStorage = listM147028a.contains(cacheControl.m146476e()) ? httpCache.getPrivateStorage() : httpCache.getPublicStorage();
            if (listM147028a.contains(cacheControl.m146474c()) || listM147028a2.contains(cacheControl.m146474c())) {
                return httpResponse;
            }
            Url url = httpRequestM146109e.getUrl();
            httpCacheLegacyKt$cacheResponse$1.f167065m = 1;
            objM146575d = HttpCacheStorageKt.m146575d(privateStorage, url, httpResponse, httpCacheLegacyKt$cacheResponse$1);
            if (objM146575d == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM146575d);
        }
        return ((HttpCacheEntry) objM146575d).m146513f();
    }

    /* JADX INFO: renamed from: c */
    private static final HttpResponse m146526c(HttpCache httpCache, HttpRequest httpRequest, HttpResponse httpResponse) {
        Url url = httpResponse.getCall().m146109e().getUrl();
        HttpCacheStorage privateStorage = HttpMessagePropertiesKt.m147028a(httpResponse).contains(CacheControl.f167006a.m146476e()) ? httpCache.getPrivateStorage() : httpCache.getPublicStorage();
        Map mapM146518e = HttpCacheEntryKt.m146518e(httpResponse);
        HttpCacheEntry httpCacheEntryM146527d = m146527d(httpCache, privateStorage, mapM146518e, url, httpRequest);
        if (httpCacheEntryM146527d == null) {
            return null;
        }
        if (mapM146518e.isEmpty()) {
            mapM146518e = httpCacheEntryM146527d.getVaryKeys();
        }
        privateStorage.mo146554d(url, new HttpCacheEntry(HttpCacheEntryKt.m146516c(httpResponse, null, 1, null), mapM146518e, httpCacheEntryM146527d.getCom.ironsource.cr.n java.lang.String(), httpCacheEntryM146527d.getBody()));
        return httpCacheEntryM146527d.m146513f();
    }

    /* JADX INFO: renamed from: d */
    private static final HttpCacheEntry m146527d(HttpCache httpCache, HttpCacheStorage httpCacheStorage, Map map, Url url, HttpRequest httpRequest) {
        Object next;
        Map.Entry entry;
        String str;
        if (!map.isEmpty()) {
            return httpCacheStorage.mo146552b(url, map);
        }
        Function1 function1M146522c = HttpCacheKt.m146522c(httpRequest.getContent(), new HttpCacheLegacyKt$findResponse$requestHeaders$1(httpRequest.getHeaders()), new HttpCacheLegacyKt$findResponse$requestHeaders$2(httpRequest.getHeaders()));
        Iterator it = CollectionsKt.m151116d1(httpCacheStorage.mo146553c(url), new Comparator() { // from class: io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(((HttpCacheEntry) obj2).getCom.ironsource.cr.n java.lang.String().getResponseTime(), ((HttpCacheEntry) obj).getCom.ironsource.cr.n java.lang.String().getResponseTime());
            }
        }).iterator();
        while (it.hasNext()) {
            next = it.next();
            Map varyKeys = ((HttpCacheEntry) next).getVaryKeys();
            if (!varyKeys.isEmpty()) {
                Iterator it2 = varyKeys.entrySet().iterator();
                do {
                    if (it2.hasNext()) {
                        entry = (Map.Entry) it2.next();
                        str = (String) entry.getKey();
                    }
                } while (Intrinsics.m151739e(function1M146522c.invoke(str), (String) entry.getValue()));
            }
            return (HttpCacheEntry) next;
        }
        next = null;
        return (HttpCacheEntry) next;
    }

    /* JADX INFO: renamed from: e */
    private static final HttpCacheEntry m146528e(HttpCache httpCache, HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent) {
        Url urlM147249c = URLUtilsKt.m147249c(httpRequestBuilder.getUrl());
        Function1 function1M146522c = HttpCacheKt.m146522c(outgoingContent, new HttpCacheLegacyKt$findResponse$lookup$1(httpRequestBuilder.getHeaders()), new HttpCacheLegacyKt$findResponse$lookup$2(httpRequestBuilder.getHeaders()));
        for (HttpCacheEntry httpCacheEntry : SetsKt.m151249l(httpCache.getPrivateStorage().mo146553c(urlM147249c), httpCache.getPublicStorage().mo146553c(urlM147249c))) {
            Map varyKeys = httpCacheEntry.getVaryKeys();
            if (!varyKeys.isEmpty() && !varyKeys.isEmpty()) {
                for (Map.Entry entry : varyKeys.entrySet()) {
                    String str = (String) entry.getKey();
                    if (!Intrinsics.m151739e(function1M146522c.invoke(str), (String) entry.getValue())) {
                    }
                }
            }
            return httpCacheEntry;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m146529f(PipelineContext pipelineContext, HttpResponse httpResponse, HttpCache httpCache, HttpClient httpClient, Continuation continuation) {
        HttpCacheLegacyKt$interceptReceiveLegacy$1 httpCacheLegacyKt$interceptReceiveLegacy$1;
        if (continuation instanceof HttpCacheLegacyKt$interceptReceiveLegacy$1) {
            httpCacheLegacyKt$interceptReceiveLegacy$1 = (HttpCacheLegacyKt$interceptReceiveLegacy$1) continuation;
            int i3 = httpCacheLegacyKt$interceptReceiveLegacy$1.f167068n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCacheLegacyKt$interceptReceiveLegacy$1.f167068n = i3 - Integer.MIN_VALUE;
            } else {
                httpCacheLegacyKt$interceptReceiveLegacy$1 = new HttpCacheLegacyKt$interceptReceiveLegacy$1(continuation);
            }
        } else {
            httpCacheLegacyKt$interceptReceiveLegacy$1 = new HttpCacheLegacyKt$interceptReceiveLegacy$1(continuation);
        }
        Object objM146525b = httpCacheLegacyKt$interceptReceiveLegacy$1.f167067m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCacheLegacyKt$interceptReceiveLegacy$1.f167068n;
        if (i4 == 0) {
            ResultKt.m150695b(objM146525b);
            if (!HttpStatusCodeKt.m147156b(httpResponse.getStatus())) {
                if (!Intrinsics.m151739e(httpResponse.getStatus(), HttpStatusCode.INSTANCE.m147154z())) {
                    return Unit.f175455a;
                }
                HttpResponseKt.m146803d(httpResponse);
                HttpResponse httpResponseM146526c = m146526c(httpCache, httpResponse.getCall().m146109e(), httpResponse);
                if (httpResponseM146526c == null) {
                    throw new InvalidCacheStateException(httpResponse.getCall().m146109e().getUrl());
                }
                httpClient.getMonitor().m146834a(HttpCache.INSTANCE.m146492d(), httpResponseM146526c);
                httpCacheLegacyKt$interceptReceiveLegacy$1.f167068n = 3;
                if (pipelineContext.mo148233f(httpResponseM146526c, httpCacheLegacyKt$interceptReceiveLegacy$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
            httpCacheLegacyKt$interceptReceiveLegacy$1.f167066l = pipelineContext;
            httpCacheLegacyKt$interceptReceiveLegacy$1.f167068n = 1;
            objM146525b = m146525b(httpCache, httpResponse, httpCacheLegacyKt$interceptReceiveLegacy$1);
            if (objM146525b == objF) {
                return objF;
            }
            httpCacheLegacyKt$interceptReceiveLegacy$1.f167066l = null;
            httpCacheLegacyKt$interceptReceiveLegacy$1.f167068n = 2;
            if (pipelineContext.mo148233f((HttpResponse) objM146525b, httpCacheLegacyKt$interceptReceiveLegacy$1) == objF) {
                return objF;
            }
        } else if (i4 == 1) {
            pipelineContext = (PipelineContext) httpCacheLegacyKt$interceptReceiveLegacy$1.f167066l;
            ResultKt.m150695b(objM146525b);
            httpCacheLegacyKt$interceptReceiveLegacy$1.f167066l = null;
            httpCacheLegacyKt$interceptReceiveLegacy$1.f167068n = 2;
            if (pipelineContext.mo148233f((HttpResponse) objM146525b, httpCacheLegacyKt$interceptReceiveLegacy$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM146525b);
                return Unit.f175455a;
            }
            ResultKt.m150695b(objM146525b);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: g */
    public static final Object m146530g(PipelineContext pipelineContext, HttpCache httpCache, OutgoingContent outgoingContent, HttpClient httpClient, Continuation continuation) {
        Object objM146496h;
        HttpCacheEntry httpCacheEntryM146528e = m146528e(httpCache, (HttpRequestBuilder) pipelineContext.getContext(), outgoingContent);
        if (httpCacheEntryM146528e == null) {
            return (HttpHeaderValueParserKt.m146981b(((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().m148149j(HttpHeaders.f167841a.m147005f())).contains(CacheControl.f167006a.m146475d()) && (objM146496h = HttpCache.INSTANCE.m146496h(pipelineContext, httpClient, continuation)) == IntrinsicsKt.m151432f()) ? objM146496h : Unit.f175455a;
        }
        HttpClientCall call = httpCacheEntryM146528e.m146513f().getCall();
        ValidateStatus validateStatusM146517d = HttpCacheEntryKt.m146517d(httpCacheEntryM146528e.getExpires(), httpCacheEntryM146528e.getCom.ironsource.cr.n java.lang.String().getHeaders(), ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders());
        if (validateStatusM146517d == ValidateStatus.ShouldNotValidate) {
            Object objM146495g = HttpCache.INSTANCE.m146495g(pipelineContext, httpClient, call, continuation);
            return objM146495g == IntrinsicsKt.m151432f() ? objM146495g : Unit.f175455a;
        }
        if (validateStatusM146517d == ValidateStatus.ShouldWarn) {
            Object objM146531h = m146531h(pipelineContext, call, httpClient, continuation);
            return objM146531h == IntrinsicsKt.m151432f() ? objM146531h : Unit.f175455a;
        }
        Headers responseHeaders = httpCacheEntryM146528e.getResponseHeaders();
        HttpHeaders httpHeaders = HttpHeaders.f167841a;
        String str = responseHeaders.get(httpHeaders.m147013n());
        if (str != null) {
            UtilsKt.m146772b((HttpMessageBuilder) pipelineContext.getContext(), httpHeaders.m147017r(), str);
        }
        String str2 = httpCacheEntryM146528e.getResponseHeaders().get(httpHeaders.m147019t());
        if (str2 != null) {
            UtilsKt.m146772b((HttpMessageBuilder) pipelineContext.getContext(), httpHeaders.m147016q(), str2);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: h */
    private static final Object m146531h(PipelineContext pipelineContext, HttpClientCall httpClientCall, HttpClient httpClient, Continuation continuation) {
        HttpRequestData httpRequestDataM146720b = ((HttpRequestBuilder) pipelineContext.getContext()).m146720b();
        HttpStatusCode status = httpClientCall.m146110f().getStatus();
        GMTDate requestTime = httpClientCall.m146110f().getRequestTime();
        Headers.Companion companion = Headers.INSTANCE;
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        headersBuilder.mo147283e(httpClientCall.m146110f().getHeaders());
        headersBuilder.mo147284f(HttpHeaders.f167841a.m146999H(), "110");
        Unit unit = Unit.f175455a;
        HttpClientCall httpClientCall2 = new HttpClientCall(httpClient, httpRequestDataM146720b, new HttpResponseData(status, requestTime, headersBuilder.m146979p(), httpClientCall.m146110f().getVersion(), httpClientCall.m146110f().getContent(), httpClientCall.m146110f().getCoroutineContext()));
        pipelineContext.mo148230b();
        httpClient.getMonitor().m146834a(HttpCache.INSTANCE.m146492d(), httpClientCall2.m146110f());
        Object objMo148233f = pipelineContext.mo148233f(httpClientCall2, continuation);
        return objMo148233f == IntrinsicsKt.m151432f() ? objMo148233f : Unit.f175455a;
    }
}
