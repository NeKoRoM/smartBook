package com.squareup.picasso;

import android.content.Context;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.File;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class OkHttp3Downloader implements Downloader {

    /* JADX INFO: renamed from: a */
    final Call.Factory f131016a;

    /* JADX INFO: renamed from: b */
    private final okhttp3.Cache f131017b;

    /* JADX INFO: renamed from: c */
    private boolean f131018c;

    public OkHttp3Downloader(Context context) {
        this(Utils.m119668e(context));
    }

    public OkHttp3Downloader(File file) {
        this(file, Utils.m119664a(file));
    }

    public OkHttp3Downloader(File file, long j3) {
        this(new OkHttpClient.Builder().cache(new okhttp3.Cache(file, j3)).build());
        this.f131018c = false;
    }

    public OkHttp3Downloader(OkHttpClient okHttpClient) {
        this.f131018c = true;
        this.f131016a = okHttpClient;
        this.f131017b = okHttpClient.cache();
    }

    @Override // com.squareup.picasso.Downloader
    /* JADX INFO: renamed from: a */
    public Response mo119572a(okhttp3.Request request) {
        return FirebasePerfOkHttpClient.execute(this.f131016a.newCall(request));
    }
}
