package io.ktor.client.plugins.cache;

import com.json.C12918ad;
import com.json.C13371cr;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.cache.storage.CacheStorage;
import io.ktor.client.plugins.cache.storage.CachedResponseData;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.plugins.cache.storage.HttpCacheStorageKt;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpResponseData;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.events.EventDefinition;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.AttributeKey;
import io.ktor.util.KtorDsl;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.Phase;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.p391io.ByteChannelCtorKt;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 12\u00020\u0001:\u000223B1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010!\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0082@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b'\u0010(\u001a\u0004\b%\u0010&R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010$\u0012\u0004\b+\u0010(\u001a\u0004\b*\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, m150671d2 = {"Lio/ktor/client/plugins/cache/HttpCache;", "", "Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "publicStorage", "privateStorage", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "publicStorageNew", "privateStorageNew", "", "useOldStorage", "<init>", "(Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;Lio/ktor/client/plugins/cache/storage/CacheStorage;Lio/ktor/client/plugins/cache/storage/CacheStorage;Z)V", "Lio/ktor/client/statement/HttpResponse;", C13371cr.f99728n, "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "h", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/request/HttpRequest;", "request", "i", "(Lio/ktor/client/request/HttpRequest;Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C14170v8.a.f103995j, "", "", "varyKeys", "Lio/ktor/http/Url;", "url", "j", "(Lio/ktor/client/plugins/cache/storage/CacheStorage;Ljava/util/Map;Lio/ktor/http/Url;Lio/ktor/client/request/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/request/HttpRequestBuilder;", "context", "Lio/ktor/http/content/OutgoingContent;", "content", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/client/request/HttpRequestBuilder;Lio/ktor/http/content/OutgoingContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "m", "()Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "getPublicStorage$annotations", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "l", "getPrivateStorage$annotations", "c", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Z", "f", "Companion", "Config", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpCache {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    private static final AttributeKey f167013g = new AttributeKey("HttpCache");

    /* JADX INFO: renamed from: h */
    private static final EventDefinition f167014h = new EventDefinition();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final HttpCacheStorage publicStorage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HttpCacheStorage privateStorage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CacheStorage publicStorageNew;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CacheStorage privateStorageNew;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean useOldStorage;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0010\u001a\u00020\u000f*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0015\u001a\u00020\u00032\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u0012¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001c\u001a\u00020\u000f*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010\u001e\u001a\u00020\u000f*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, m150671d2 = {"Lio/ktor/client/plugins/cache/HttpCache$Companion;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/cache/HttpCache$Config;", "Lio/ktor/client/plugins/cache/HttpCache;", "<init>", "()V", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "cachedResponse", "Lio/ktor/client/HttpClient;", "scope", "Lkotlin/coroutines/CoroutineContext;", "callContext", "", "i", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/client/plugins/cache/storage/CachedResponseData;Lio/ktor/client/HttpClient;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "f", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/plugins/cache/HttpCache;", C12918ad.f95393E, "e", "(Lio/ktor/client/plugins/cache/HttpCache;Lio/ktor/client/HttpClient;)V", "Lio/ktor/client/call/HttpClientCall;", "cachedCall", "g", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/client/HttpClient;Lio/ktor/client/call/HttpClientCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/util/AttributeKey;", C14170v8.h.f104159W, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "Lio/ktor/events/EventDefinition;", "Lio/ktor/client/statement/HttpResponse;", "HttpResponseFromCache", "Lio/ktor/events/EventDefinition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lio/ktor/events/EventDefinition;", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion implements HttpClientPlugin<Config, HttpCache> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public final Object m146491i(PipelineContext pipelineContext, CachedResponseData cachedResponseData, HttpClient httpClient, CoroutineContext coroutineContext, Continuation continuation) {
            HttpRequestData httpRequestDataM146720b = ((HttpRequestBuilder) pipelineContext.getContext()).m146720b();
            HttpStatusCode statusCode = cachedResponseData.getStatusCode();
            GMTDate requestTime = cachedResponseData.getRequestTime();
            Headers.Companion companion = Headers.INSTANCE;
            HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
            headersBuilder.mo147283e(cachedResponseData.getHeaders());
            headersBuilder.mo147284f(HttpHeaders.f167841a.m146999H(), "110");
            Unit unit = Unit.f175455a;
            HttpClientCall httpClientCall = new HttpClientCall(httpClient, httpRequestDataM146720b, new HttpResponseData(statusCode, requestTime, headersBuilder.m146979p(), cachedResponseData.getVersion(), ByteChannelCtorKt.m148486a(cachedResponseData.getBody()), coroutineContext));
            pipelineContext.mo148230b();
            httpClient.getMonitor().m146834a(m146492d(), httpClientCall.m146110f());
            Object objMo148233f = pipelineContext.mo148233f(httpClientCall, continuation);
            return objMo148233f == IntrinsicsKt.m151432f() ? objMo148233f : Unit.f175455a;
        }

        /* JADX INFO: renamed from: d */
        public final EventDefinition m146492d() {
            return HttpCache.f167014h;
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo146260b(HttpCache plugin, HttpClient scope) throws InvalidPhaseException {
            Intrinsics.m151744j(plugin, "plugin");
            Intrinsics.m151744j(scope, "scope");
            Phase phase = new Phase("Cache");
            scope.getSendPipeline().m148258j(HttpSendPipeline.INSTANCE.m146769a(), phase);
            scope.getSendPipeline().m148260l(phase, new HttpCache$Companion$install$1(plugin, scope, null));
            scope.getReceivePipeline().m148260l(HttpReceivePipeline.INSTANCE.m146796b(), new HttpCache$Companion$install$2(plugin, scope, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public HttpCache mo146259a(Function1 block) {
            Intrinsics.m151744j(block, "block");
            Config config = new Config();
            block.invoke(config);
            return new HttpCache(config.getPublicStorage(), config.getPrivateStorage(), config.getPublicStorageNew(), config.getPrivateStorageNew(), config.getUseOldStorage(), null);
        }

        /* JADX INFO: renamed from: g */
        public final Object m146495g(PipelineContext pipelineContext, HttpClient httpClient, HttpClientCall httpClientCall, Continuation continuation) {
            pipelineContext.mo148230b();
            httpClient.getMonitor().m146834a(m146492d(), httpClientCall.m146110f());
            Object objMo148233f = pipelineContext.mo148233f(httpClientCall, continuation);
            return objMo148233f == IntrinsicsKt.m151432f() ? objMo148233f : Unit.f175455a;
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey getKey() {
            return HttpCache.f167013g;
        }

        /* JADX INFO: renamed from: h */
        public final Object m146496h(PipelineContext pipelineContext, HttpClient httpClient, Continuation continuation) {
            pipelineContext.mo148230b();
            HttpRequestData httpRequestDataM146720b = ((HttpRequestBuilder) pipelineContext.getContext()).m146720b();
            Object objMo148233f = pipelineContext.mo148233f(new HttpClientCall(httpClient, httpRequestDataM146720b, new HttpResponseData(HttpStatusCode.INSTANCE.m147139k(), DateJvmKt.m148200c(null, 1, null), Headers.INSTANCE.m146973a(), HttpProtocolVersion.INSTANCE.m147046b(), ByteChannelCtorKt.m148486a(new byte[0]), httpRequestDataM146720b.getExecutionContext())), continuation);
            return objMo148233f == IntrinsicsKt.m151432f() ? objMo148233f : Unit.f175455a;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @KtorDsl
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u0016\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R0\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0019\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u0010\u0010\u001a\"\u0004\b\u001b\u0010\u001cR0\u0010!\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u0019\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u0005\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006\""}, m150671d2 = {"Lio/ktor/client/plugins/cache/HttpCache$Config;", "", "<init>", "()V", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "a", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lio/ktor/client/plugins/cache/storage/CacheStorage;", "setPublicStorageNew$ktor_client_core", "(Lio/ktor/client/plugins/cache/storage/CacheStorage;)V", "publicStorageNew", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "setPrivateStorageNew$ktor_client_core", "privateStorageNew", "", "c", "Z", "e", "()Z", "setUseOldStorage$ktor_client_core", "(Z)V", "useOldStorage", "Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "value", "Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "()Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;", "setPublicStorage", "(Lio/ktor/client/plugins/cache/storage/HttpCacheStorage;)V", "getPublicStorage$annotations", "publicStorage", "setPrivateStorage", "getPrivateStorage$annotations", "privateStorage", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Config {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private CacheStorage publicStorageNew;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private CacheStorage privateStorageNew;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean useOldStorage;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private HttpCacheStorage publicStorage;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private HttpCacheStorage privateStorage;

        public Config() {
            CacheStorage.Companion companion = CacheStorage.INSTANCE;
            this.publicStorageNew = (CacheStorage) companion.m146540a().invoke();
            this.privateStorageNew = (CacheStorage) companion.m146540a().invoke();
            HttpCacheStorage.Companion companion2 = HttpCacheStorage.INSTANCE;
            this.publicStorage = (HttpCacheStorage) companion2.m146570a().invoke();
            this.privateStorage = (HttpCacheStorage) companion2.m146570a().invoke();
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final HttpCacheStorage getPrivateStorage() {
            return this.privateStorage;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final CacheStorage getPrivateStorageNew() {
            return this.privateStorageNew;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final HttpCacheStorage getPublicStorage() {
            return this.publicStorage;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final CacheStorage getPublicStorageNew() {
            return this.publicStorageNew;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getUseOldStorage() {
            return this.useOldStorage;
        }
    }

    private HttpCache(HttpCacheStorage httpCacheStorage, HttpCacheStorage httpCacheStorage2, CacheStorage cacheStorage, CacheStorage cacheStorage2, boolean z2) {
        this.publicStorage = httpCacheStorage;
        this.privateStorage = httpCacheStorage2;
        this.publicStorageNew = cacheStorage;
        this.privateStorageNew = cacheStorage2;
        this.useOldStorage = z2;
    }

    public /* synthetic */ HttpCache(HttpCacheStorage httpCacheStorage, HttpCacheStorage httpCacheStorage2, CacheStorage cacheStorage, CacheStorage cacheStorage2, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpCacheStorage, httpCacheStorage2, cacheStorage, cacheStorage2, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final Object m146484h(HttpResponse httpResponse, Continuation continuation) {
        HttpRequest httpRequestM146109e = httpResponse.getCall().m146109e();
        List listM147028a = HttpMessagePropertiesKt.m147028a(httpResponse);
        List listM147028a2 = HttpMessagePropertiesKt.m147028a(httpRequestM146109e);
        CacheControl cacheControl = CacheControl.f167006a;
        CacheStorage cacheStorage = listM147028a.contains(cacheControl.m146476e()) ? this.privateStorageNew : this.publicStorageNew;
        if (listM147028a.contains(cacheControl.m146474c()) || listM147028a2.contains(cacheControl.m146474c())) {
            return null;
        }
        return HttpCacheStorageKt.m146574c(cacheStorage, httpResponse, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m146485i(HttpRequest httpRequest, HttpResponse httpResponse, Continuation continuation) {
        HttpCache$findAndRefresh$1 httpCache$findAndRefresh$1;
        HttpRequest httpRequest2;
        Map varyKeys;
        HttpResponse httpResponse2;
        CacheStorage cacheStorage;
        CachedResponseData cachedResponseData;
        HttpResponse httpResponse3;
        HttpRequest httpRequest3;
        if (continuation instanceof HttpCache$findAndRefresh$1) {
            httpCache$findAndRefresh$1 = (HttpCache$findAndRefresh$1) continuation;
            int i3 = httpCache$findAndRefresh$1.f167041r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCache$findAndRefresh$1.f167041r = i3 - Integer.MIN_VALUE;
            } else {
                httpCache$findAndRefresh$1 = new HttpCache$findAndRefresh$1(this, continuation);
            }
        } else {
            httpCache$findAndRefresh$1 = new HttpCache$findAndRefresh$1(this, continuation);
        }
        Object obj = httpCache$findAndRefresh$1.f167039p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCache$findAndRefresh$1.f167041r;
        if (i4 != 0) {
            if (i4 == 1) {
                varyKeys = (Map) httpCache$findAndRefresh$1.f167038o;
                cacheStorage = (CacheStorage) httpCache$findAndRefresh$1.f167037n;
                httpResponse2 = (HttpResponse) httpCache$findAndRefresh$1.f167036m;
                httpRequest2 = (HttpRequest) httpCache$findAndRefresh$1.f167035l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cachedResponseData = (CachedResponseData) httpCache$findAndRefresh$1.f167037n;
                httpResponse3 = (HttpResponse) httpCache$findAndRefresh$1.f167036m;
                httpRequest3 = (HttpRequest) httpCache$findAndRefresh$1.f167035l;
                ResultKt.m150695b(obj);
            }
            return HttpCacheStorageKt.m146572a(cachedResponseData, httpRequest3.getCall().getClient(), httpRequest3, httpResponse3.getCoroutineContext());
        }
        ResultKt.m150695b(obj);
        Url url = httpResponse.getCall().m146109e().getUrl();
        CacheStorage cacheStorage2 = HttpMessagePropertiesKt.m147028a(httpResponse).contains(CacheControl.f167006a.m146476e()) ? this.privateStorageNew : this.publicStorageNew;
        Map mapM146518e = HttpCacheEntryKt.m146518e(httpResponse);
        httpCache$findAndRefresh$1.f167035l = httpRequest;
        httpCache$findAndRefresh$1.f167036m = httpResponse;
        httpCache$findAndRefresh$1.f167037n = cacheStorage2;
        httpCache$findAndRefresh$1.f167038o = mapM146518e;
        httpCache$findAndRefresh$1.f167041r = 1;
        Object objM146486j = m146486j(cacheStorage2, mapM146518e, url, httpRequest, httpCache$findAndRefresh$1);
        if (objM146486j == objF) {
            return objF;
        }
        httpRequest2 = httpRequest;
        varyKeys = mapM146518e;
        httpResponse2 = httpResponse;
        cacheStorage = cacheStorage2;
        obj = objM146486j;
        CachedResponseData cachedResponseData2 = (CachedResponseData) obj;
        if (cachedResponseData2 == null) {
            return null;
        }
        if (varyKeys.isEmpty()) {
            varyKeys = cachedResponseData2.getVaryKeys();
        }
        Url url2 = httpRequest2.getUrl();
        CachedResponseData cachedResponseDataM146542a = cachedResponseData2.m146542a(varyKeys, HttpCacheEntryKt.m146516c(httpResponse2, null, 1, null));
        httpCache$findAndRefresh$1.f167035l = httpRequest2;
        httpCache$findAndRefresh$1.f167036m = httpResponse2;
        httpCache$findAndRefresh$1.f167037n = cachedResponseData2;
        httpCache$findAndRefresh$1.f167038o = null;
        httpCache$findAndRefresh$1.f167041r = 2;
        if (cacheStorage.mo146537a(url2, cachedResponseDataM146542a, httpCache$findAndRefresh$1) == objF) {
            return objF;
        }
        cachedResponseData = cachedResponseData2;
        httpResponse3 = httpResponse2;
        httpRequest3 = httpRequest2;
        return HttpCacheStorageKt.m146572a(cachedResponseData, httpRequest3.getCall().getClient(), httpRequest3, httpResponse3.getCoroutineContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m146486j(CacheStorage cacheStorage, Map map, Url url, HttpRequest httpRequest, Continuation continuation) {
        HttpCache$findResponse$1 httpCache$findResponse$1;
        Function1 function1;
        Iterator it;
        Object next;
        Map varyKeys;
        Iterator it2;
        Map.Entry entry;
        if (continuation instanceof HttpCache$findResponse$1) {
            httpCache$findResponse$1 = (HttpCache$findResponse$1) continuation;
            int i3 = httpCache$findResponse$1.f167045o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCache$findResponse$1.f167045o = i3 - Integer.MIN_VALUE;
            } else {
                httpCache$findResponse$1 = new HttpCache$findResponse$1(this, continuation);
            }
        } else {
            httpCache$findResponse$1 = new HttpCache$findResponse$1(this, continuation);
        }
        Object objMo146539c = httpCache$findResponse$1.f167043m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCache$findResponse$1.f167045o;
        if (i4 != 0) {
            if (i4 == 1) {
                ResultKt.m150695b(objMo146539c);
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) httpCache$findResponse$1.f167042l;
            ResultKt.m150695b(objMo146539c);
            it = CollectionsKt.m151116d1((Iterable) objMo146539c, new Comparator() { // from class: io.ktor.client.plugins.cache.HttpCache$findResponse$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ComparisonsKt.m151394d(((CachedResponseData) obj2).getResponseTime(), ((CachedResponseData) obj).getResponseTime());
                }
            }).iterator();
            while (it.hasNext()) {
                next = it.next();
                varyKeys = ((CachedResponseData) next).getVaryKeys();
                if (varyKeys.isEmpty()) {
                    it2 = varyKeys.entrySet().iterator();
                    do {
                        if (it2.hasNext()) {
                            entry = (Map.Entry) it2.next();
                        }
                    } while (Intrinsics.m151739e(function1.invoke((String) entry.getKey()), (String) entry.getValue()));
                }
                return (CachedResponseData) next;
            }
            next = null;
            return (CachedResponseData) next;
        }
        ResultKt.m150695b(objMo146539c);
        if (!map.isEmpty()) {
            httpCache$findResponse$1.f167045o = 1;
            objMo146539c = cacheStorage.mo146538b(url, map, httpCache$findResponse$1);
            return objMo146539c == objF ? objF : objMo146539c;
        }
        Function1 function1M146522c = HttpCacheKt.m146522c(httpRequest.getContent(), new HttpCache$findResponse$requestHeaders$1(httpRequest.getHeaders()), new HttpCache$findResponse$requestHeaders$2(httpRequest.getHeaders()));
        httpCache$findResponse$1.f167042l = function1M146522c;
        httpCache$findResponse$1.f167045o = 2;
        objMo146539c = cacheStorage.mo146539c(url, httpCache$findResponse$1);
        if (objMo146539c == objF) {
            return objF;
        }
        function1 = function1M146522c;
        it = CollectionsKt.m151116d1((Iterable) objMo146539c, new Comparator() { // from class: io.ktor.client.plugins.cache.HttpCache$findResponse$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(((CachedResponseData) obj2).getResponseTime(), ((CachedResponseData) obj).getResponseTime());
            }
        }).iterator();
        while (it.hasNext()) {
            next = it.next();
            varyKeys = ((CachedResponseData) next).getVaryKeys();
            if (varyKeys.isEmpty()) {
                it2 = varyKeys.entrySet().iterator();
                do {
                    if (it2.hasNext()) {
                        entry = (Map.Entry) it2.next();
                    }
                } while (Intrinsics.m151739e(function1.invoke((String) entry.getKey()), (String) entry.getValue()));
            }
            return (CachedResponseData) next;
        }
        next = null;
        return (CachedResponseData) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m146487k(HttpRequestBuilder httpRequestBuilder, OutgoingContent outgoingContent, Continuation continuation) {
        HttpCache$findResponse$4 httpCache$findResponse$4;
        Function1 function1M146522c;
        HttpCache httpCache;
        Url url;
        Function1 function1;
        Set set;
        Map varyKeys;
        if (continuation instanceof HttpCache$findResponse$4) {
            httpCache$findResponse$4 = (HttpCache$findResponse$4) continuation;
            int i3 = httpCache$findResponse$4.f167051q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCache$findResponse$4.f167051q = i3 - Integer.MIN_VALUE;
            } else {
                httpCache$findResponse$4 = new HttpCache$findResponse$4(this, continuation);
            }
        } else {
            httpCache$findResponse$4 = new HttpCache$findResponse$4(this, continuation);
        }
        Object obj = httpCache$findResponse$4.f167049o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCache$findResponse$4.f167051q;
        if (i4 != 0) {
            if (i4 == 1) {
                function1M146522c = (Function1) httpCache$findResponse$4.f167048n;
                url = (Url) httpCache$findResponse$4.f167047m;
                httpCache = (HttpCache) httpCache$findResponse$4.f167046l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                set = (Set) httpCache$findResponse$4.f167047m;
                function1 = (Function1) httpCache$findResponse$4.f167046l;
                ResultKt.m150695b(obj);
            }
            for (CachedResponseData cachedResponseData : SetsKt.m151249l(set, (Iterable) obj)) {
                varyKeys = cachedResponseData.getVaryKeys();
                if (varyKeys.isEmpty() && !varyKeys.isEmpty()) {
                    for (Map.Entry entry : varyKeys.entrySet()) {
                        String str = (String) entry.getKey();
                        if (!Intrinsics.m151739e(function1.invoke(str), (String) entry.getValue())) {
                        }
                    }
                }
                return cachedResponseData;
            }
            return null;
        }
        ResultKt.m150695b(obj);
        Url urlM147249c = URLUtilsKt.m147249c(httpRequestBuilder.getUrl());
        function1M146522c = HttpCacheKt.m146522c(outgoingContent, new HttpCache$findResponse$lookup$1(httpRequestBuilder.getHeaders()), new HttpCache$findResponse$lookup$2(httpRequestBuilder.getHeaders()));
        CacheStorage cacheStorage = this.privateStorageNew;
        httpCache$findResponse$4.f167046l = this;
        httpCache$findResponse$4.f167047m = urlM147249c;
        httpCache$findResponse$4.f167048n = function1M146522c;
        httpCache$findResponse$4.f167051q = 1;
        Object objMo146539c = cacheStorage.mo146539c(urlM147249c, httpCache$findResponse$4);
        if (objMo146539c == objF) {
            return objF;
        }
        httpCache = this;
        obj = objMo146539c;
        url = urlM147249c;
        Set set2 = (Set) obj;
        CacheStorage cacheStorage2 = httpCache.publicStorageNew;
        httpCache$findResponse$4.f167046l = function1M146522c;
        httpCache$findResponse$4.f167047m = set2;
        httpCache$findResponse$4.f167048n = null;
        httpCache$findResponse$4.f167051q = 2;
        Object objMo146539c2 = cacheStorage2.mo146539c(url, httpCache$findResponse$4);
        if (objMo146539c2 == objF) {
            return objF;
        }
        function1 = function1M146522c;
        set = set2;
        obj = objMo146539c2;
        while (r9.hasNext()) {
            varyKeys = cachedResponseData.getVaryKeys();
            if (varyKeys.isEmpty()) {
            }
            return cachedResponseData;
        }
        return null;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final HttpCacheStorage getPrivateStorage() {
        return this.privateStorage;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final HttpCacheStorage getPublicStorage() {
        return this.publicStorage;
    }
}
