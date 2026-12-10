package com.squareup.picasso;

import android.net.NetworkInfo;
import com.unity3d.services.core.network.model.HttpRequest;
import java.io.IOException;
import okhttp3.CacheControl;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes5.dex */
class NetworkRequestHandler extends RequestHandler {

    /* JADX INFO: renamed from: a */
    private final Downloader f131012a;

    /* JADX INFO: renamed from: b */
    private final Stats f131013b;

    /* JADX INFO: loaded from: classes.dex */
    static class ContentLengthException extends IOException {
        ContentLengthException(String str) {
            super(str);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class ResponseException extends IOException {

        /* JADX INFO: renamed from: b */
        final int f131014b;

        /* JADX INFO: renamed from: c */
        final int f131015c;

        ResponseException(int i3, int i4) {
            super("HTTP " + i3);
            this.f131014b = i3;
            this.f131015c = i4;
        }
    }

    NetworkRequestHandler(Downloader downloader, Stats stats) {
        this.f131012a = downloader;
        this.f131013b = stats;
    }

    /* JADX INFO: renamed from: j */
    private static okhttp3.Request m119587j(Request request, int i3) {
        CacheControl cacheControlBuild;
        if (i3 == 0) {
            cacheControlBuild = null;
        } else if (NetworkPolicy.m119584a(i3)) {
            cacheControlBuild = CacheControl.FORCE_CACHE;
        } else {
            CacheControl.Builder builder = new CacheControl.Builder();
            if (!NetworkPolicy.m119585b(i3)) {
                builder.noCache();
            }
            if (!NetworkPolicy.m119586c(i3)) {
                builder.noStore();
            }
            cacheControlBuild = builder.build();
        }
        okhttp3.Request.Builder builderUrl = new okhttp3.Request.Builder().url(request.f131084d.toString());
        if (cacheControlBuild != null) {
            builderUrl.cacheControl(cacheControlBuild);
        }
        return builderUrl.build();
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: c */
    public boolean mo119512c(Request request) {
        String scheme = request.f131084d.getScheme();
        return "http".equals(scheme) || HttpRequest.DEFAULT_SCHEME.equals(scheme);
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: e */
    int mo119588e() {
        return 2;
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: f */
    public RequestHandler.Result mo119513f(Request request, int i3) throws ResponseException, ContentLengthException {
        Response responseMo119572a = this.f131012a.mo119572a(m119587j(request, i3));
        ResponseBody responseBodyBody = responseMo119572a.body();
        if (!responseMo119572a.isSuccessful()) {
            responseBodyBody.close();
            throw new ResponseException(responseMo119572a.code(), request.f131083c);
        }
        Picasso.LoadedFrom loadedFrom = responseMo119572a.cacheResponse() == null ? Picasso.LoadedFrom.NETWORK : Picasso.LoadedFrom.DISK;
        if (loadedFrom == Picasso.LoadedFrom.DISK && responseBodyBody.getContentLength() == 0) {
            responseBodyBody.close();
            throw new ContentLengthException("Received response with 0 content-length header.");
        }
        if (loadedFrom == Picasso.LoadedFrom.NETWORK && responseBodyBody.getContentLength() > 0) {
            this.f131013b.m119657f(responseBodyBody.getContentLength());
        }
        return new RequestHandler.Result(responseBodyBody.getSource(), loadedFrom);
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: h */
    boolean mo119589h(boolean z2, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: i */
    boolean mo119590i() {
        return true;
    }
}
