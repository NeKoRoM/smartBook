package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ud0 implements InterfaceC22335qq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f159182a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final pm1 f159183b;

    public ud0(@NotNull Context context, @NotNull pm1 sslSocketFactoryCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sslSocketFactoryCreator, "sslSocketFactoryCreator");
        this.f159182a = context;
        this.f159183b = sslSocketFactoryCreator;
    }

    /* JADX INFO: renamed from: b */
    private final HttpsURLConnection m141393b(String str) throws ProtocolException {
        StringBuilder sb = new StringBuilder(str.length() + 13);
        if (!StringsKt.m157971R(str, "https://", false, 2, null)) {
            sb.append("https://");
        }
        sb.append(str);
        if (!StringsKt.m157980z(str, "/ping", false, 2, null)) {
            sb.append("/ping");
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(string).openConnection());
        Intrinsics.m151742h(uRLConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnection;
        httpsURLConnection.setSSLSocketFactory(this.f159183b.mo139842a(this.f159182a));
        httpsURLConnection.setRequestMethod("HEAD");
        httpsURLConnection.setConnectTimeout(2000);
        httpsURLConnection.setReadTimeout(2000);
        return httpsURLConnection;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22335qq
    /* JADX INFO: renamed from: a */
    public final boolean mo138335a(@NotNull String host) {
        HttpsURLConnection httpsURLConnectionM141393b;
        Intrinsics.m151744j(host, "host");
        boolean z2 = false;
        try {
            httpsURLConnectionM141393b = m141393b(host);
            try {
                int responseCode = httpsURLConnectionM141393b.getResponseCode();
                if (200 <= responseCode && responseCode < 500) {
                    z2 = true;
                }
                httpsURLConnectionM141393b.disconnect();
                return z2;
            } catch (Throwable unused) {
                try {
                    dl0.m135498c(new Object[0]);
                    return false;
                } finally {
                    if (httpsURLConnectionM141393b != null) {
                        httpsURLConnectionM141393b.disconnect();
                    }
                }
            }
        } catch (Throwable unused2) {
            httpsURLConnectionM141393b = null;
        }
    }
}
