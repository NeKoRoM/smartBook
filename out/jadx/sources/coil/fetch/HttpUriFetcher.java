package coil.fetch;

import android.net.Uri;
import android.os.NetworkOnMainThreadException;
import android.webkit.MimeTypeMap;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.ImageSource;
import coil.decode.ImageSources;
import coil.disk.DiskCache;
import coil.p511network.CacheResponse;
import coil.p511network.CacheStrategy;
import coil.p511network.HttpException;
import coil.p513util.Calls;
import coil.p513util.Utils;
import coil.request.Options;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.json.C13371cr;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.IOException;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 12\u00020\u0001:\u0002?@B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u0004\u0018\u00010\u0017*\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020#*\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020#*\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010*\u001a\u00020)*\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010+J\u0010\u0010-\u001a\u00020,H\u0096@¢\u0006\u0004\b-\u0010.J#\u00101\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010/H\u0001¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00106R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010:R\u0014\u0010>\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010=¨\u0006A"}, m150671d2 = {"Lcoil/fetch/HttpUriFetcher;", "Lcoil/fetch/Fetcher;", "", "url", "Lcoil/request/Options;", "options", "Lkotlin/Lazy;", "Lokhttp3/Call$Factory;", "callFactory", "Lcoil/disk/DiskCache;", "diskCache", "", "respectCacheHeaders", "<init>", "(Ljava/lang/String;Lcoil/request/Options;Lkotlin/Lazy;Lkotlin/Lazy;Z)V", "Lcoil/disk/DiskCache$Snapshot;", "i", "()Lcoil/disk/DiskCache$Snapshot;", "snapshot", "Lokhttp3/Request;", "request", "Lokhttp3/Response;", C13371cr.f99728n, "Lcoil/network/CacheResponse;", "cacheResponse", C13832nb.f102296q, "(Lcoil/disk/DiskCache$Snapshot;Lokhttp3/Request;Lokhttp3/Response;Lcoil/network/CacheResponse;)Lcoil/disk/DiskCache$Snapshot;", "h", "()Lokhttp3/Request;", "c", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lokhttp3/Request;Lokhttp3/Response;)Z", "j", "(Lcoil/disk/DiskCache$Snapshot;)Lcoil/network/CacheResponse;", "Lcoil/decode/ImageSource;", "l", "(Lcoil/disk/DiskCache$Snapshot;)Lcoil/decode/ImageSource;", "Lokhttp3/ResponseBody;", "m", "(Lokhttp3/ResponseBody;)Lcoil/decode/ImageSource;", "Lcoil/decode/DataSource;", CampaignEx.JSON_KEY_AD_K, "(Lokhttp3/Response;)Lcoil/decode/DataSource;", "Lcoil/fetch/FetchResult;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/MediaType;", "contentType", "f", "(Ljava/lang/String;Lokhttp3/MediaType;)Ljava/lang/String;", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcoil/request/Options;", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Z", "()Ljava/lang/String;", "diskCacheKey", "Lokio/FileSystem;", "()Lokio/FileSystem;", "fileSystem", "Companion", "Factory", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class HttpUriFetcher implements Fetcher {

    /* JADX INFO: renamed from: g */
    private static final CacheControl f50064g = new CacheControl.Builder().noCache().noStore().build();

    /* JADX INFO: renamed from: h */
    private static final CacheControl f50065h = new CacheControl.Builder().noCache().onlyIfCached().build();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy callFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy diskCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean respectCacheHeaders;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcoil/fetch/HttpUriFetcher$Factory;", "Lcoil/fetch/Fetcher$Factory;", "Landroid/net/Uri;", "Lkotlin/Lazy;", "Lokhttp3/Call$Factory;", "callFactory", "Lcoil/disk/DiskCache;", "diskCache", "", "respectCacheHeaders", "<init>", "(Lkotlin/Lazy;Lkotlin/Lazy;Z)V", "data", "c", "(Landroid/net/Uri;)Z", "Lcoil/request/Options;", "options", "Lcoil/ImageLoader;", "imageLoader", "Lcoil/fetch/Fetcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;Lcoil/request/Options;Lcoil/ImageLoader;)Lcoil/fetch/Fetcher;", "a", "Lkotlin/Lazy;", "Z", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Factory implements Fetcher.Factory<Uri> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Lazy callFactory;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Lazy diskCache;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final boolean respectCacheHeaders;

        public Factory(Lazy lazy, Lazy lazy2, boolean z2) {
            this.callFactory = lazy;
            this.diskCache = lazy2;
            this.respectCacheHeaders = z2;
        }

        /* JADX INFO: renamed from: c */
        private final boolean m43012c(Uri data) {
            return Intrinsics.m151739e(data.getScheme(), "http") || Intrinsics.m151739e(data.getScheme(), HttpRequest.DEFAULT_SCHEME);
        }

        @Override // coil.fetch.Fetcher.Factory
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Fetcher mo42985a(Uri data, Options options, ImageLoader imageLoader) {
            if (m43012c(data)) {
                return new HttpUriFetcher(data.toString(), options, this.callFactory, this.diskCache, this.respectCacheHeaders);
            }
            return null;
        }
    }

    public HttpUriFetcher(String str, Options options, Lazy lazy, Lazy lazy2, boolean z2) {
        this.url = str;
        this.options = options;
        this.callFactory = lazy;
        this.diskCache = lazy2;
        this.respectCacheHeaders = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m43000c(Request request, Continuation continuation) throws IOException {
        HttpUriFetcher$executeNetworkRequest$1 httpUriFetcher$executeNetworkRequest$1;
        Response responseExecute;
        if (continuation instanceof HttpUriFetcher$executeNetworkRequest$1) {
            httpUriFetcher$executeNetworkRequest$1 = (HttpUriFetcher$executeNetworkRequest$1) continuation;
            int i3 = httpUriFetcher$executeNetworkRequest$1.f50076n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpUriFetcher$executeNetworkRequest$1.f50076n = i3 - Integer.MIN_VALUE;
            } else {
                httpUriFetcher$executeNetworkRequest$1 = new HttpUriFetcher$executeNetworkRequest$1(this, continuation);
            }
        } else {
            httpUriFetcher$executeNetworkRequest$1 = new HttpUriFetcher$executeNetworkRequest$1(this, continuation);
        }
        Object objM43318a = httpUriFetcher$executeNetworkRequest$1.f50074l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpUriFetcher$executeNetworkRequest$1.f50076n;
        if (i4 == 0) {
            ResultKt.m150695b(objM43318a);
            if (!Utils.m43359s()) {
                Call callNewCall = ((Call.Factory) this.callFactory.getValue()).newCall(request);
                httpUriFetcher$executeNetworkRequest$1.f50076n = 1;
                objM43318a = Calls.m43318a(callNewCall, httpUriFetcher$executeNetworkRequest$1);
                if (objM43318a == objF) {
                    return objF;
                }
            } else {
                if (this.options.getNetworkCachePolicy().getReadEnabled()) {
                    throw new NetworkOnMainThreadException();
                }
                responseExecute = FirebasePerfOkHttpClient.execute(((Call.Factory) this.callFactory.getValue()).newCall(request));
            }
            if (!responseExecute.isSuccessful() || responseExecute.code() == 304) {
                return responseExecute;
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody != null) {
                Utils.m43344d(responseBodyBody);
            }
            throw new HttpException(responseExecute);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(objM43318a);
        responseExecute = (Response) objM43318a;
        if (responseExecute.isSuccessful()) {
        }
        return responseExecute;
    }

    /* JADX INFO: renamed from: d */
    private final String m43001d() {
        String diskCacheKey = this.options.getDiskCacheKey();
        return diskCacheKey == null ? this.url : diskCacheKey;
    }

    /* JADX INFO: renamed from: e */
    private final FileSystem m43002e() {
        Object value = this.diskCache.getValue();
        Intrinsics.m151741g(value);
        return ((DiskCache) value).getFileSystem();
    }

    /* JADX INFO: renamed from: g */
    private final boolean m43003g(Request request, Response response) {
        return this.options.getDiskCachePolicy().getWriteEnabled() && (!this.respectCacheHeaders || CacheStrategy.INSTANCE.m43114c(request, response));
    }

    /* JADX INFO: renamed from: h */
    private final Request m43004h() {
        Request.Builder builderHeaders = new Request.Builder().url(this.url).headers(this.options.getHeaders());
        for (Map.Entry entry : this.options.getTags().getTags().entrySet()) {
            Object key = entry.getKey();
            Intrinsics.m151742h(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            builderHeaders.tag((Class) key, entry.getValue());
        }
        boolean readEnabled = this.options.getDiskCachePolicy().getReadEnabled();
        boolean readEnabled2 = this.options.getNetworkCachePolicy().getReadEnabled();
        if (!readEnabled2 && readEnabled) {
            builderHeaders.cacheControl(CacheControl.FORCE_CACHE);
        } else if (!readEnabled2 || readEnabled) {
            if (!readEnabled2 && !readEnabled) {
                builderHeaders.cacheControl(f50065h);
            }
        } else if (this.options.getDiskCachePolicy().getWriteEnabled()) {
            builderHeaders.cacheControl(CacheControl.FORCE_NETWORK);
        } else {
            builderHeaders.cacheControl(f50064g);
        }
        return builderHeaders.build();
    }

    /* JADX INFO: renamed from: i */
    private final DiskCache.Snapshot m43005i() {
        DiskCache diskCache;
        if (!this.options.getDiskCachePolicy().getReadEnabled() || (diskCache = (DiskCache) this.diskCache.getValue()) == null) {
            return null;
        }
        return diskCache.mo42913b(m43001d());
    }

    /* JADX INFO: renamed from: j */
    private final CacheResponse m43006j(DiskCache.Snapshot snapshot) throws Throwable {
        Throwable th;
        CacheResponse cacheResponse;
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(m43002e().source(snapshot.getMetadata()));
            try {
                cacheResponse = new CacheResponse(bufferedSourceBuffer);
                if (bufferedSourceBuffer != null) {
                    try {
                        bufferedSourceBuffer.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                th = null;
            } catch (Throwable th3) {
                if (bufferedSourceBuffer != null) {
                    try {
                        bufferedSourceBuffer.close();
                    } catch (Throwable th4) {
                        ExceptionsKt.m150662a(th3, th4);
                    }
                }
                th = th3;
                cacheResponse = null;
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.m151741g(cacheResponse);
            return cacheResponse;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    private final DataSource m43007k(Response response) {
        return response.networkResponse() != null ? DataSource.NETWORK : DataSource.DISK;
    }

    /* JADX INFO: renamed from: l */
    private final ImageSource m43008l(DiskCache.Snapshot snapshot) {
        return ImageSources.m42897c(snapshot.getData(), m43002e(), m43001d(), snapshot);
    }

    /* JADX INFO: renamed from: m */
    private final ImageSource m43009m(ResponseBody responseBody) {
        return ImageSources.m42895a(responseBody.getSource(), this.options.getContext());
    }

    /* JADX INFO: renamed from: n */
    private final DiskCache.Snapshot m43010n(DiskCache.Snapshot snapshot, Request request, Response response, CacheResponse cacheResponse) {
        DiskCache.Editor editorMo42912a;
        Throwable th;
        Unit unit;
        Long lValueOf;
        Unit unit2;
        Throwable th2 = null;
        if (!m43003g(request, response)) {
            if (snapshot != null) {
                Utils.m43344d(snapshot);
            }
            return null;
        }
        if (snapshot != null) {
            editorMo42912a = snapshot.mo42919N1();
        } else {
            DiskCache diskCache = (DiskCache) this.diskCache.getValue();
            editorMo42912a = diskCache != null ? diskCache.mo42912a(m43001d()) : null;
        }
        try {
            if (editorMo42912a == null) {
                return null;
            }
            try {
                if (response.code() != 304 || cacheResponse == null) {
                    BufferedSink bufferedSinkBuffer = Okio.buffer(m43002e().sink(editorMo42912a.getMetadata(), false));
                    try {
                        new CacheResponse(response).m43105g(bufferedSinkBuffer);
                        unit = Unit.f175455a;
                        if (bufferedSinkBuffer != null) {
                            try {
                                bufferedSinkBuffer.close();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        th = null;
                    } catch (Throwable th4) {
                        if (bufferedSinkBuffer != null) {
                            try {
                                bufferedSinkBuffer.close();
                            } catch (Throwable th5) {
                                ExceptionsKt.m150662a(th4, th5);
                            }
                        }
                        th = th4;
                        unit = null;
                    }
                    if (th != null) {
                        throw th;
                    }
                    Intrinsics.m151741g(unit);
                    BufferedSink bufferedSinkBuffer2 = Okio.buffer(m43002e().sink(editorMo42912a.getData(), false));
                    try {
                        ResponseBody responseBodyBody = response.body();
                        Intrinsics.m151741g(responseBodyBody);
                        lValueOf = Long.valueOf(responseBodyBody.getSource().readAll(bufferedSinkBuffer2));
                        if (bufferedSinkBuffer2 != null) {
                            try {
                                bufferedSinkBuffer2.close();
                            } catch (Throwable th6) {
                                th2 = th6;
                            }
                        }
                    } catch (Throwable th7) {
                        if (bufferedSinkBuffer2 != null) {
                            try {
                                bufferedSinkBuffer2.close();
                            } catch (Throwable th8) {
                                ExceptionsKt.m150662a(th7, th8);
                            }
                        }
                        th2 = th7;
                        lValueOf = null;
                    }
                    if (th2 != null) {
                        throw th2;
                    }
                    Intrinsics.m151741g(lValueOf);
                } else {
                    Response responseBuild = response.newBuilder().headers(CacheStrategy.INSTANCE.m43112a(cacheResponse.getResponseHeaders(), response.headers())).build();
                    BufferedSink bufferedSinkBuffer3 = Okio.buffer(m43002e().sink(editorMo42912a.getMetadata(), false));
                    try {
                        new CacheResponse(responseBuild).m43105g(bufferedSinkBuffer3);
                        unit2 = Unit.f175455a;
                        if (bufferedSinkBuffer3 != null) {
                            try {
                                bufferedSinkBuffer3.close();
                            } catch (Throwable th9) {
                                th2 = th9;
                            }
                        }
                    } catch (Throwable th10) {
                        if (bufferedSinkBuffer3 != null) {
                            try {
                                bufferedSinkBuffer3.close();
                            } catch (Throwable th11) {
                                ExceptionsKt.m150662a(th10, th11);
                            }
                        }
                        th2 = th10;
                        unit2 = null;
                    }
                    if (th2 != null) {
                        throw th2;
                    }
                    Intrinsics.m151741g(unit2);
                }
                DiskCache.Snapshot snapshotMo42918a = editorMo42912a.mo42918a();
                Utils.m43344d(response);
                return snapshotMo42918a;
            } catch (Exception e3) {
                Utils.m43341a(editorMo42912a);
                throw e3;
            }
        } catch (Throwable th12) {
            Utils.m43344d(response);
            throw th12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x012c A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:72:0x0188, B:54:0x011e, B:56:0x012c, B:58:0x013a, B:61:0x0143, B:63:0x014d, B:65:0x0155, B:67:0x016d), top: B:81:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:58:0x013a A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:72:0x0188, B:54:0x011e, B:56:0x012c, B:58:0x013a, B:61:0x0143, B:63:0x014d, B:65:0x0155, B:67:0x016d), top: B:81:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:63:0x014d A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:72:0x0188, B:54:0x011e, B:56:0x012c, B:58:0x013a, B:61:0x0143, B:63:0x014d, B:65:0x0155, B:67:0x016d), top: B:81:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0155 A[Catch: Exception -> 0x013f, TryCatch #0 {Exception -> 0x013f, blocks: (B:72:0x0188, B:54:0x011e, B:56:0x012c, B:58:0x013a, B:61:0x0143, B:63:0x014d, B:65:0x0155, B:67:0x016d), top: B:81:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:67:0x016d A[Catch: Exception -> 0x013f, TRY_LEAVE, TryCatch #0 {Exception -> 0x013f, blocks: (B:72:0x0188, B:54:0x011e, B:56:0x012c, B:58:0x013a, B:61:0x0143, B:63:0x014d, B:65:0x0155, B:67:0x016d), top: B:81:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0182 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0183  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil.fetch.Fetcher
    /* JADX INFO: renamed from: a */
    public Object mo42984a(Continuation continuation) throws Exception {
        HttpUriFetcher$fetch$1 httpUriFetcher$fetch$1;
        DiskCache.Snapshot snapshot;
        Exception e3;
        CacheStrategy cacheStrategyM43118b;
        HttpUriFetcher httpUriFetcher;
        DiskCache.Snapshot snapshotM43010n;
        CacheStrategy cacheStrategy;
        Response response;
        ResponseBody responseBodyM43366z;
        Response response2;
        Exception e4;
        Object objM43000c;
        HttpUriFetcher httpUriFetcher2;
        if (continuation instanceof HttpUriFetcher$fetch$1) {
            httpUriFetcher$fetch$1 = (HttpUriFetcher$fetch$1) continuation;
            int i3 = httpUriFetcher$fetch$1.f50082q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpUriFetcher$fetch$1.f50082q = i3 - Integer.MIN_VALUE;
            } else {
                httpUriFetcher$fetch$1 = new HttpUriFetcher$fetch$1(this, continuation);
            }
        } else {
            httpUriFetcher$fetch$1 = new HttpUriFetcher$fetch$1(this, continuation);
        }
        Object obj = httpUriFetcher$fetch$1.f50080o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = httpUriFetcher$fetch$1.f50082q;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                response2 = (Response) httpUriFetcher$fetch$1.f50079n;
                snapshotM43010n = (DiskCache.Snapshot) httpUriFetcher$fetch$1.f50078m;
                httpUriFetcher2 = (HttpUriFetcher) httpUriFetcher$fetch$1.f50077l;
                try {
                    ResultKt.m150695b(obj);
                    Response response3 = (Response) obj;
                    ResponseBody responseBodyM43366z2 = Utils.m43366z(response3);
                    return new SourceResult(httpUriFetcher2.m43009m(responseBodyM43366z2), httpUriFetcher2.m43011f(httpUriFetcher2.url, responseBodyM43366z2.get$contentType()), httpUriFetcher2.m43007k(response3));
                } catch (Exception e5) {
                    e4 = e5;
                    Utils.m43344d(response2);
                    throw e4;
                }
            }
            CacheStrategy cacheStrategy2 = (CacheStrategy) httpUriFetcher$fetch$1.f50079n;
            snapshot = (DiskCache.Snapshot) httpUriFetcher$fetch$1.f50078m;
            httpUriFetcher = (HttpUriFetcher) httpUriFetcher$fetch$1.f50077l;
            try {
                ResultKt.m150695b(obj);
                cacheStrategy = cacheStrategy2;
                snapshotM43010n = snapshot;
                try {
                    response = (Response) obj;
                    responseBodyM43366z = Utils.m43366z(response);
                    try {
                        snapshotM43010n = httpUriFetcher.m43010n(snapshotM43010n, cacheStrategy.getNetworkRequest(), response, cacheStrategy.getCacheResponse());
                        if (snapshotM43010n != null) {
                            ImageSource imageSourceM43008l = httpUriFetcher.m43008l(snapshotM43010n);
                            String str = httpUriFetcher.url;
                            CacheResponse cacheResponseM43006j = httpUriFetcher.m43006j(snapshotM43010n);
                            return new SourceResult(imageSourceM43008l, httpUriFetcher.m43011f(str, cacheResponseM43006j != null ? cacheResponseM43006j.m43100b() : null), DataSource.NETWORK);
                        }
                        if (responseBodyM43366z.getContentLength() > 0) {
                            return new SourceResult(httpUriFetcher.m43009m(responseBodyM43366z), httpUriFetcher.m43011f(httpUriFetcher.url, responseBodyM43366z.get$contentType()), httpUriFetcher.m43007k(response));
                        }
                        Utils.m43344d(response);
                        Request requestM43004h = httpUriFetcher.m43004h();
                        httpUriFetcher$fetch$1.f50077l = httpUriFetcher;
                        httpUriFetcher$fetch$1.f50078m = snapshotM43010n;
                        httpUriFetcher$fetch$1.f50079n = response;
                        httpUriFetcher$fetch$1.f50082q = 2;
                        objM43000c = httpUriFetcher.m43000c(requestM43004h, httpUriFetcher$fetch$1);
                        if (objM43000c == objF) {
                            return objF;
                        }
                        response2 = response;
                        obj = objM43000c;
                        httpUriFetcher2 = httpUriFetcher;
                        Response response4 = (Response) obj;
                        ResponseBody responseBodyM43366z3 = Utils.m43366z(response4);
                        return new SourceResult(httpUriFetcher2.m43009m(responseBodyM43366z3), httpUriFetcher2.m43011f(httpUriFetcher2.url, responseBodyM43366z3.get$contentType()), httpUriFetcher2.m43007k(response4));
                    } catch (Exception e6) {
                        response2 = response;
                        e4 = e6;
                        Utils.m43344d(response2);
                        throw e4;
                    }
                } catch (Exception e7) {
                    e3 = e7;
                    snapshot = snapshotM43010n;
                    if (snapshot != null) {
                        Utils.m43344d(snapshot);
                    }
                    throw e3;
                }
            } catch (Exception e8) {
                e3 = e8;
                if (snapshot != null) {
                    Utils.m43344d(snapshot);
                }
                throw e3;
            }
        }
        ResultKt.m150695b(obj);
        DiskCache.Snapshot snapshotM43005i = m43005i();
        try {
            if (snapshotM43005i != null) {
                Long size = m43002e().metadata(snapshotM43005i.getMetadata()).getSize();
                if (size != null && size.longValue() == 0) {
                    return new SourceResult(m43008l(snapshotM43005i), m43011f(this.url, null), DataSource.DISK);
                }
                if (!this.respectCacheHeaders) {
                    ImageSource imageSourceM43008l2 = m43008l(snapshotM43005i);
                    String str2 = this.url;
                    CacheResponse cacheResponseM43006j2 = m43006j(snapshotM43005i);
                    return new SourceResult(imageSourceM43008l2, m43011f(str2, cacheResponseM43006j2 != null ? cacheResponseM43006j2.m43100b() : null), DataSource.DISK);
                }
                cacheStrategyM43118b = new CacheStrategy.Factory(m43004h(), m43006j(snapshotM43005i)).m43118b();
                if (cacheStrategyM43118b.getNetworkRequest() == null && cacheStrategyM43118b.getCacheResponse() != null) {
                    return new SourceResult(m43008l(snapshotM43005i), m43011f(this.url, cacheStrategyM43118b.getCacheResponse().m43100b()), DataSource.DISK);
                }
            } else {
                cacheStrategyM43118b = new CacheStrategy.Factory(m43004h(), null).m43118b();
            }
            Request networkRequest = cacheStrategyM43118b.getNetworkRequest();
            Intrinsics.m151741g(networkRequest);
            httpUriFetcher$fetch$1.f50077l = this;
            httpUriFetcher$fetch$1.f50078m = snapshotM43005i;
            httpUriFetcher$fetch$1.f50079n = cacheStrategyM43118b;
            httpUriFetcher$fetch$1.f50082q = 1;
            Object objM43000c2 = m43000c(networkRequest, httpUriFetcher$fetch$1);
            if (objM43000c2 == objF) {
                return objF;
            }
            httpUriFetcher = this;
            CacheStrategy cacheStrategy3 = cacheStrategyM43118b;
            snapshotM43010n = snapshotM43005i;
            obj = objM43000c2;
            cacheStrategy = cacheStrategy3;
            response = (Response) obj;
            responseBodyM43366z = Utils.m43366z(response);
            snapshotM43010n = httpUriFetcher.m43010n(snapshotM43010n, cacheStrategy.getNetworkRequest(), response, cacheStrategy.getCacheResponse());
            if (snapshotM43010n != null) {
                ImageSource imageSourceM43008l3 = httpUriFetcher.m43008l(snapshotM43010n);
                String str3 = httpUriFetcher.url;
                CacheResponse cacheResponseM43006j3 = httpUriFetcher.m43006j(snapshotM43010n);
                return new SourceResult(imageSourceM43008l3, httpUriFetcher.m43011f(str3, cacheResponseM43006j3 != null ? cacheResponseM43006j3.m43100b() : null), DataSource.NETWORK);
            }
            if (responseBodyM43366z.getContentLength() > 0) {
                return new SourceResult(httpUriFetcher.m43009m(responseBodyM43366z), httpUriFetcher.m43011f(httpUriFetcher.url, responseBodyM43366z.get$contentType()), httpUriFetcher.m43007k(response));
            }
            Utils.m43344d(response);
            Request requestM43004h2 = httpUriFetcher.m43004h();
            httpUriFetcher$fetch$1.f50077l = httpUriFetcher;
            httpUriFetcher$fetch$1.f50078m = snapshotM43010n;
            httpUriFetcher$fetch$1.f50079n = response;
            httpUriFetcher$fetch$1.f50082q = 2;
            objM43000c = httpUriFetcher.m43000c(requestM43004h2, httpUriFetcher$fetch$1);
            if (objM43000c == objF) {
                return objF;
            }
            response2 = response;
            obj = objM43000c;
            httpUriFetcher2 = httpUriFetcher;
            Response response5 = (Response) obj;
            ResponseBody responseBodyM43366z4 = Utils.m43366z(response5);
            return new SourceResult(httpUriFetcher2.m43009m(responseBodyM43366z4), httpUriFetcher2.m43011f(httpUriFetcher2.url, responseBodyM43366z4.get$contentType()), httpUriFetcher2.m43007k(response5));
        } catch (Exception e9) {
            snapshot = snapshotM43005i;
            e3 = e9;
            if (snapshot != null) {
                Utils.m43344d(snapshot);
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: f */
    public final String m43011f(String url, MediaType contentType) {
        String strM43351k;
        String mediaType = contentType != null ? contentType.getMediaType() : null;
        if ((mediaType == null || StringsKt.m157971R(mediaType, "text/plain", false, 2, null)) && (strM43351k = Utils.m43351k(MimeTypeMap.getSingleton(), url)) != null) {
            return strM43351k;
        }
        if (mediaType != null) {
            return StringsKt.m158030h1(mediaType, ';', null, 2, null);
        }
        return null;
    }
}
