package com.yandex.mobile.ads.impl;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ko1 extends C21572ex {

    /* JADX INFO: renamed from: s */
    @Nullable
    private final SSLSocketFactory f154735s;

    public ko1(@Nullable String str, @Nullable qd0 qd0Var, @Nullable SSLSocketFactory sSLSocketFactory) {
        super(str, 8000, 8000, qd0Var);
        this.f154735s = sSLSocketFactory;
    }

    @Override // com.yandex.mobile.ads.impl.C21572ex
    @NotNull
    /* JADX INFO: renamed from: a */
    public final HttpURLConnection mo136006a(@NotNull URL url) {
        Intrinsics.m151744j(url, "url");
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        SSLSocketFactory sSLSocketFactory = this.f154735s;
        if (sSLSocketFactory != null && (httpURLConnection instanceof HttpsURLConnection)) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
        }
        Intrinsics.m151741g(httpURLConnection);
        return httpURLConnection;
    }
}
