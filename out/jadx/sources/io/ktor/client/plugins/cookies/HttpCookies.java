package io.ktor.client.plugins.cookies;

import com.json.C12918ad;
import com.json.C13371cr;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.Cookie;
import io.ktor.http.CookieKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.Url;
import io.ktor.util.AttributeKey;
import io.ktor.util.KtorDsl;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 &2\u00060\u0001j\u0002`\u0002:\u0002'(BC\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012-\u0010\u000b\u001a)\u0012%\u0012#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n0\u0005ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR>\u0010\u000b\u001a)\u0012%\u0012#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n0\u00058\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0015\u0010#\u0012\u0004\b$\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, m150671d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Lio/ktor/client/plugins/cookies/CookiesStorage;", C14170v8.a.f103995j, "", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "defaults", "<init>", "(Lio/ktor/client/plugins/cookies/CookiesStorage;Ljava/util/List;)V", "Lio/ktor/http/Url;", IronSourceConstants.REQUEST_URL, "Lio/ktor/http/Cookie;", "P0", "(Lio/ktor/http/Url;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/request/HttpRequestBuilder;", "builder", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/client/request/HttpRequestBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Lio/ktor/client/statement/HttpResponse;", C13371cr.f99728n, "e", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/client/plugins/cookies/CookiesStorage;", "c", "Ljava/util/List;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "getInitializer$annotations", "initializer", "f", "Companion", "Config", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpCookies implements Closeable {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    private static final AttributeKey f167228g = new AttributeKey("HttpCookies");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CookiesStorage storage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List defaults;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Job initializer;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies$Companion;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/cookies/HttpCookies$Config;", "Lio/ktor/client/plugins/cookies/HttpCookies;", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/plugins/cookies/HttpCookies;", C12918ad.f95393E, "Lio/ktor/client/HttpClient;", "scope", "c", "(Lio/ktor/client/plugins/cookies/HttpCookies;Lio/ktor/client/HttpClient;)V", "Lio/ktor/util/AttributeKey;", C14170v8.h.f104159W, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion implements HttpClientPlugin<Config, HttpCookies> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo146260b(HttpCookies plugin, HttpClient scope) {
            Intrinsics.m151744j(plugin, "plugin");
            Intrinsics.m151744j(scope, "scope");
            scope.getRequestPipeline().m148260l(HttpRequestPipeline.INSTANCE.m146759d(), new HttpCookies$Companion$install$1(plugin, null));
            scope.getSendPipeline().m148260l(HttpSendPipeline.INSTANCE.m146769a(), new HttpCookies$Companion$install$2(plugin, null));
            scope.getReceivePipeline().m148260l(HttpReceivePipeline.INSTANCE.m146796b(), new HttpCookies$Companion$install$3(plugin, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public HttpCookies mo146259a(Function1 block) {
            Intrinsics.m151744j(block, "block");
            Config config = new Config();
            block.invoke(config);
            return config.m146599a();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey getKey() {
            return HttpCookies.f167228g;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @KtorDsl
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R>\u0010\u000e\u001a)\u0012%\u0012#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0002\b\f0\u00078\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\"\u0010\u0015\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies$Config;", "", "<init>", "()V", "Lio/ktor/client/plugins/cookies/HttpCookies;", "a", "()Lio/ktor/client/plugins/cookies/HttpCookies;", "", "Lkotlin/Function2;", "Lio/ktor/client/plugins/cookies/CookiesStorage;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "Ljava/util/List;", "defaults", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/client/plugins/cookies/CookiesStorage;", "getStorage", "()Lio/ktor/client/plugins/cookies/CookiesStorage;", "setStorage", "(Lio/ktor/client/plugins/cookies/CookiesStorage;)V", C14170v8.a.f103995j, "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Config {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final List defaults = new ArrayList();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private CookiesStorage storage = new AcceptAllCookiesStorage();

        /* JADX INFO: renamed from: a */
        public final HttpCookies m146599a() {
            return new HttpCookies(this.storage, this.defaults);
        }
    }

    public HttpCookies(CookiesStorage storage, List defaults) {
        Intrinsics.m151744j(storage, "storage");
        Intrinsics.m151744j(defaults, "defaults");
        this.storage = storage;
        this.defaults = defaults;
        this.initializer = BuildersKt__Builders_commonKt.m158294d(GlobalScope.f180758b, Dispatchers.m158456d(), null, new HttpCookies$initializer$1(this, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: P0 */
    public final Object m146590P0(Url url, Continuation continuation) {
        HttpCookies$get$1 httpCookies$get$1;
        HttpCookies httpCookies;
        if (continuation instanceof HttpCookies$get$1) {
            httpCookies$get$1 = (HttpCookies$get$1) continuation;
            int i3 = httpCookies$get$1.f167253p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCookies$get$1.f167253p = i3 - Integer.MIN_VALUE;
            } else {
                httpCookies$get$1 = new HttpCookies$get$1(this, continuation);
            }
        } else {
            httpCookies$get$1 = new HttpCookies$get$1(this, continuation);
        }
        Object objMo146581P0 = httpCookies$get$1.f167251n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCookies$get$1.f167253p;
        if (i4 != 0) {
            if (i4 == 1) {
                url = (Url) httpCookies$get$1.f167250m;
                httpCookies = (HttpCookies) httpCookies$get$1.f167249l;
                ResultKt.m150695b(objMo146581P0);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objMo146581P0);
            }
        }
        ResultKt.m150695b(objMo146581P0);
        Job job = this.initializer;
        httpCookies$get$1.f167249l = this;
        httpCookies$get$1.f167250m = url;
        httpCookies$get$1.f167253p = 1;
        if (job.mo148636r0(httpCookies$get$1) == objF) {
            return objF;
        }
        httpCookies = this;
        CookiesStorage cookiesStorage = httpCookies.storage;
        httpCookies$get$1.f167249l = null;
        httpCookies$get$1.f167250m = null;
        httpCookies$get$1.f167253p = 2;
        objMo146581P0 = cookiesStorage.mo146581P0(url, httpCookies$get$1);
        return objMo146581P0 == objF ? objF : objMo146581P0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.storage.close();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: d */
    public final Object m146591d(HttpRequestBuilder httpRequestBuilder, Continuation continuation) {
        HttpCookies$captureHeaderCookies$1 httpCookies$captureHeaderCookies$1;
        HttpCookies httpCookies;
        Iterator it;
        Url url;
        HttpCookies httpCookies2;
        if (continuation instanceof HttpCookies$captureHeaderCookies$1) {
            httpCookies$captureHeaderCookies$1 = (HttpCookies$captureHeaderCookies$1) continuation;
            int i3 = httpCookies$captureHeaderCookies$1.f167248q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCookies$captureHeaderCookies$1.f167248q = i3 - Integer.MIN_VALUE;
                httpCookies = this;
            } else {
                httpCookies = this;
                httpCookies$captureHeaderCookies$1 = new HttpCookies$captureHeaderCookies$1(httpCookies, continuation);
            }
        } else {
            httpCookies = this;
            httpCookies$captureHeaderCookies$1 = new HttpCookies$captureHeaderCookies$1(httpCookies, continuation);
        }
        Object obj = httpCookies$captureHeaderCookies$1.f167246o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCookies$captureHeaderCookies$1.f167248q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Url urlM147184b = URLBuilderKt.m147214e(httpRequestBuilder.getUrl()).m147184b();
            String strM148149j = httpRequestBuilder.getHeaders().m148149j(HttpHeaders.f167841a.m147011l());
            ArrayList arrayList = null;
            if (strM148149j != null) {
                Map mapM146916d = CookieKt.m146916d(strM148149j, false, 2, null);
                arrayList = new ArrayList(mapM146916d.size());
                for (Map.Entry entry : mapM146916d.entrySet()) {
                    arrayList.add(new Cookie((String) entry.getKey(), (String) entry.getValue(), null, 0, null, null, null, false, false, null, 1020, null));
                }
            }
            if (arrayList != null) {
                it = arrayList.iterator();
                url = urlM147184b;
                httpCookies2 = httpCookies;
            }
            return Unit.f175455a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        it = (Iterator) httpCookies$captureHeaderCookies$1.f167245n;
        url = (Url) httpCookies$captureHeaderCookies$1.f167244m;
        httpCookies2 = (HttpCookies) httpCookies$captureHeaderCookies$1.f167243l;
        ResultKt.m150695b(obj);
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            CookiesStorage cookiesStorage = httpCookies2.storage;
            httpCookies$captureHeaderCookies$1.f167243l = httpCookies2;
            httpCookies$captureHeaderCookies$1.f167244m = url;
            httpCookies$captureHeaderCookies$1.f167245n = it;
            httpCookies$captureHeaderCookies$1.f167248q = 1;
            if (cookiesStorage.mo146582S1(url, cookie, httpCookies$captureHeaderCookies$1) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m146592e(HttpResponse httpResponse, Continuation continuation) {
        HttpCookies$saveCookiesFrom$1 httpCookies$saveCookiesFrom$1;
        Iterator it;
        HttpCookies httpCookies;
        Url url;
        if (continuation instanceof HttpCookies$saveCookiesFrom$1) {
            httpCookies$saveCookiesFrom$1 = (HttpCookies$saveCookiesFrom$1) continuation;
            int i3 = httpCookies$saveCookiesFrom$1.f167263q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCookies$saveCookiesFrom$1.f167263q = i3 - Integer.MIN_VALUE;
            } else {
                httpCookies$saveCookiesFrom$1 = new HttpCookies$saveCookiesFrom$1(this, continuation);
            }
        } else {
            httpCookies$saveCookiesFrom$1 = new HttpCookies$saveCookiesFrom$1(this, continuation);
        }
        Object obj = httpCookies$saveCookiesFrom$1.f167261o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCookies$saveCookiesFrom$1.f167263q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Url url2 = HttpResponseKt.m146804e(httpResponse).getUrl();
            it = HttpMessagePropertiesKt.m147033f(httpResponse).iterator();
            httpCookies = this;
            url = url2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) httpCookies$saveCookiesFrom$1.f167260n;
            url = (Url) httpCookies$saveCookiesFrom$1.f167259m;
            httpCookies = (HttpCookies) httpCookies$saveCookiesFrom$1.f167258l;
            ResultKt.m150695b(obj);
        }
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            CookiesStorage cookiesStorage = httpCookies.storage;
            httpCookies$saveCookiesFrom$1.f167258l = httpCookies;
            httpCookies$saveCookiesFrom$1.f167259m = url;
            httpCookies$saveCookiesFrom$1.f167260n = it;
            httpCookies$saveCookiesFrom$1.f167263q = 1;
            if (cookiesStorage.mo146582S1(url, cookie, httpCookies$saveCookiesFrom$1) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m146593g(HttpRequestBuilder httpRequestBuilder, Continuation continuation) {
        HttpCookies$sendCookiesWith$1 httpCookies$sendCookiesWith$1;
        if (continuation instanceof HttpCookies$sendCookiesWith$1) {
            httpCookies$sendCookiesWith$1 = (HttpCookies$sendCookiesWith$1) continuation;
            int i3 = httpCookies$sendCookiesWith$1.f167267o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCookies$sendCookiesWith$1.f167267o = i3 - Integer.MIN_VALUE;
            } else {
                httpCookies$sendCookiesWith$1 = new HttpCookies$sendCookiesWith$1(this, continuation);
            }
        } else {
            httpCookies$sendCookiesWith$1 = new HttpCookies$sendCookiesWith$1(this, continuation);
        }
        Object objM146590P0 = httpCookies$sendCookiesWith$1.f167265m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpCookies$sendCookiesWith$1.f167267o;
        if (i4 == 0) {
            ResultKt.m150695b(objM146590P0);
            Url urlM147184b = URLBuilderKt.m147214e(httpRequestBuilder.getUrl()).m147184b();
            httpCookies$sendCookiesWith$1.f167264l = httpRequestBuilder;
            httpCookies$sendCookiesWith$1.f167267o = 1;
            objM146590P0 = m146590P0(urlM147184b, httpCookies$sendCookiesWith$1);
            if (objM146590P0 == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpRequestBuilder = (HttpRequestBuilder) httpCookies$sendCookiesWith$1.f167264l;
            ResultKt.m150695b(objM146590P0);
        }
        List list = (List) objM146590P0;
        if (list.isEmpty()) {
            httpRequestBuilder.getHeaders().m148151l(HttpHeaders.f167841a.m147011l());
        } else {
            httpRequestBuilder.getHeaders().m148152m(HttpHeaders.f167841a.m147011l(), HttpCookiesKt.m146603d(list));
        }
        return Unit.f175455a;
    }
}
