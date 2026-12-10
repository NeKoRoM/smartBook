package io.ktor.client.plugins.cache.storage;

import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedHttpCall;
import io.ktor.client.plugins.cache.HttpCacheEntry;
import io.ktor.client.plugins.cache.HttpCacheEntryKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.StringsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\n*\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\u0010\u001a\u00020\n*\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0018\u001a\u00020\u0003*\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m150671d2 = {"Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "Lio/ktor/http/Url;", "url", "Lio/ktor/client/statement/HttpResponse;", "value", "Lio/ktor/client/plugins/cache/HttpCacheEntry;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;Lio/ktor/http/Url;Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", C13371cr.f99728n, "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "c", "(Lio/ktor/client/plugins/cache/storage/CacheStorage;Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "varyKeys", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/plugins/cache/storage/CacheStorage;Lio/ktor/client/statement/HttpResponse;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/HttpClient;", "client", "Lio/ktor/client/request/HttpRequest;", "request", "Lkotlin/coroutines/CoroutineContext;", "responseContext", "a", "(Lio/ktor/client/plugins/cache/storage/CachedResponseData;Lio/ktor/client/HttpClient;Lio/ktor/client/request/HttpRequest;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/client/statement/HttpResponse;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpCacheStorageKt {
    /* JADX INFO: renamed from: a */
    public static final HttpResponse m146572a(final CachedResponseData cachedResponseData, HttpClient client, HttpRequest request, final CoroutineContext responseContext) {
        Intrinsics.m151744j(cachedResponseData, "<this>");
        Intrinsics.m151744j(client, "client");
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(responseContext, "responseContext");
        return new SavedHttpCall(client, request, new HttpResponse(cachedResponseData, responseContext) { // from class: io.ktor.client.plugins.cache.storage.HttpCacheStorageKt$createResponse$response$1

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final HttpStatusCode status;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final HttpProtocolVersion version;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private final GMTDate requestTime;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            private final GMTDate responseTime;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            private final Headers headers;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            private final CoroutineContext coroutineContext;

            {
                this.status = cachedResponseData.getStatusCode();
                this.version = cachedResponseData.getVersion();
                this.requestTime = cachedResponseData.getRequestTime();
                this.responseTime = cachedResponseData.getResponseTime();
                this.headers = cachedResponseData.getHeaders();
                this.coroutineContext = responseContext;
            }

            @Override // io.ktor.http.HttpMessage
            /* JADX INFO: renamed from: a, reason: from getter */
            public Headers getHeaders() {
                return this.headers;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: b */
            public ByteReadChannel getContent() {
                throw new IllegalStateException("This is a fake response");
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: c, reason: from getter */
            public GMTDate getRequestTime() {
                return this.requestTime;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: d, reason: from getter */
            public GMTDate getResponseTime() {
                return this.responseTime;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: e, reason: from getter */
            public HttpStatusCode getStatus() {
                return this.status;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: f, reason: from getter */
            public HttpProtocolVersion getVersion() {
                return this.version;
            }

            @Override // kotlinx.coroutines.CoroutineScope
            public CoroutineContext getCoroutineContext() {
                return this.coroutineContext;
            }

            @Override // io.ktor.client.statement.HttpResponse
            /* JADX INFO: renamed from: w0 */
            public HttpClientCall getCall() {
                throw new IllegalStateException("This is a fake response");
            }
        }, cachedResponseData.getBody()).m146110f();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public static final Object m146573b(CacheStorage cacheStorage, HttpResponse httpResponse, Map map, Continuation continuation) {
        HttpCacheStorageKt$store$3 httpCacheStorageKt$store$3;
        HttpResponse httpResponse2;
        CacheStorage cacheStorage2;
        Map map2;
        Url url;
        if (continuation instanceof HttpCacheStorageKt$store$3) {
            httpCacheStorageKt$store$3 = (HttpCacheStorageKt$store$3) continuation;
            int i3 = httpCacheStorageKt$store$3.f167200q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCacheStorageKt$store$3.f167200q = i3 - Integer.MIN_VALUE;
            } else {
                httpCacheStorageKt$store$3 = new HttpCacheStorageKt$store$3(continuation);
            }
        } else {
            httpCacheStorageKt$store$3 = new HttpCacheStorageKt$store$3(continuation);
        }
        Object obj = httpCacheStorageKt$store$3.f167199p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCacheStorageKt$store$3.f167200q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Url url2 = httpResponse.getCall().m146109e().getUrl();
            ByteReadChannel content = httpResponse.getContent();
            httpCacheStorageKt$store$3.f167195l = cacheStorage;
            httpResponse2 = httpResponse;
            httpCacheStorageKt$store$3.f167196m = httpResponse2;
            httpCacheStorageKt$store$3.f167197n = map;
            httpCacheStorageKt$store$3.f167198o = url2;
            httpCacheStorageKt$store$3.f167200q = 1;
            Object objM148607a = ByteReadChannel.DefaultImpls.m148607a(content, 0L, httpCacheStorageKt$store$3, 1, null);
            if (objM148607a == objF) {
                return objF;
            }
            cacheStorage2 = cacheStorage;
            map2 = map;
            url = url2;
            obj = objM148607a;
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CachedResponseData cachedResponseData = (CachedResponseData) httpCacheStorageKt$store$3.f167195l;
                ResultKt.m150695b(obj);
                return cachedResponseData;
            }
            url = (Url) httpCacheStorageKt$store$3.f167198o;
            Map map3 = (Map) httpCacheStorageKt$store$3.f167197n;
            HttpResponse httpResponse3 = (HttpResponse) httpCacheStorageKt$store$3.f167196m;
            cacheStorage2 = (CacheStorage) httpCacheStorageKt$store$3.f167195l;
            ResultKt.m150695b(obj);
            map2 = map3;
            httpResponse2 = httpResponse3;
        }
        byte[] bArrM148965d = StringsKt.m148965d((ByteReadPacket) obj, 0, 1, null);
        HttpResponseKt.m146803d(httpResponse2);
        CachedResponseData cachedResponseData2 = new CachedResponseData(httpResponse2.getCall().m146109e().getUrl(), httpResponse2.getStatus(), httpResponse2.getRequestTime(), httpResponse2.getResponseTime(), httpResponse2.getVersion(), HttpCacheEntryKt.m146516c(httpResponse2, null, 1, null), httpResponse2.getHeaders(), map2, bArrM148965d);
        httpCacheStorageKt$store$3.f167195l = cachedResponseData2;
        httpCacheStorageKt$store$3.f167196m = null;
        httpCacheStorageKt$store$3.f167197n = null;
        httpCacheStorageKt$store$3.f167198o = null;
        httpCacheStorageKt$store$3.f167200q = 2;
        return cacheStorage2.mo146537a(url, cachedResponseData2, httpCacheStorageKt$store$3) == objF ? objF : cachedResponseData2;
    }

    /* JADX INFO: renamed from: c */
    public static final Object m146574c(CacheStorage cacheStorage, HttpResponse httpResponse, Continuation continuation) {
        return m146573b(cacheStorage, httpResponse, HttpCacheEntryKt.m146518e(httpResponse), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m146575d(HttpCacheStorage httpCacheStorage, Url url, HttpResponse httpResponse, Continuation continuation) {
        HttpCacheStorageKt$store$1 httpCacheStorageKt$store$1;
        if (continuation instanceof HttpCacheStorageKt$store$1) {
            httpCacheStorageKt$store$1 = (HttpCacheStorageKt$store$1) continuation;
            int i3 = httpCacheStorageKt$store$1.f167194o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCacheStorageKt$store$1.f167194o = i3 - Integer.MIN_VALUE;
            } else {
                httpCacheStorageKt$store$1 = new HttpCacheStorageKt$store$1(continuation);
            }
        } else {
            httpCacheStorageKt$store$1 = new HttpCacheStorageKt$store$1(continuation);
        }
        Object objM146514a = httpCacheStorageKt$store$1.f167193n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCacheStorageKt$store$1.f167194o;
        if (i4 == 0) {
            ResultKt.m150695b(objM146514a);
            httpCacheStorageKt$store$1.f167191l = httpCacheStorage;
            httpCacheStorageKt$store$1.f167192m = url;
            httpCacheStorageKt$store$1.f167194o = 1;
            objM146514a = HttpCacheEntryKt.m146514a(httpResponse, httpCacheStorageKt$store$1);
            if (objM146514a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            url = (Url) httpCacheStorageKt$store$1.f167192m;
            httpCacheStorage = (HttpCacheStorage) httpCacheStorageKt$store$1.f167191l;
            ResultKt.m150695b(objM146514a);
        }
        HttpCacheEntry httpCacheEntry = (HttpCacheEntry) objM146514a;
        httpCacheStorage.mo146554d(url, httpCacheEntry);
        return httpCacheEntry;
    }
}
