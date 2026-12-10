package com.yandex.mobile.ads.impl;

import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.net.Socket;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mc */
/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
@JvmName
public final class C22052mc {
    @DoNotInline
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final aq1 m138827a(@NotNull InterfaceC22779xs customCertificatesProvider) throws CertificateException {
        Intrinsics.m151744j(customCertificatesProvider, "customCertificatesProvider");
        return new oo1(customCertificatesProvider);
    }

    @DoNotInline
    /* JADX INFO: renamed from: a */
    public static final void m138828a(@NotNull X509TrustManager trustManager, @Nullable X509Certificate[] x509CertificateArr, @Nullable String str, @Nullable Socket socket) throws CertificateException {
        Intrinsics.m151744j(trustManager, "trustManager");
        if (on2.m139498a(trustManager)) {
            pn2.m139848a(trustManager).checkClientTrusted(x509CertificateArr, str, socket);
        } else {
            trustManager.checkClientTrusted(x509CertificateArr, str);
        }
    }

    @DoNotInline
    /* JADX INFO: renamed from: a */
    public static final void m138829a(@NotNull X509TrustManager trustManager, @Nullable X509Certificate[] x509CertificateArr, @Nullable String str, @Nullable SSLEngine sSLEngine) throws CertificateException {
        Intrinsics.m151744j(trustManager, "trustManager");
        if (on2.m139498a(trustManager)) {
            pn2.m139848a(trustManager).checkClientTrusted(x509CertificateArr, str, sSLEngine);
        } else {
            trustManager.checkClientTrusted(x509CertificateArr, str);
        }
    }

    @DoNotInline
    /* JADX INFO: renamed from: b */
    public static final void m138830b(@NotNull X509TrustManager trustManager, @Nullable X509Certificate[] x509CertificateArr, @Nullable String str, @Nullable Socket socket) throws CertificateException {
        Intrinsics.m151744j(trustManager, "trustManager");
        if (on2.m139498a(trustManager)) {
            pn2.m139848a(trustManager).checkServerTrusted(x509CertificateArr, str, socket);
        } else {
            trustManager.checkServerTrusted(x509CertificateArr, str);
        }
    }

    @DoNotInline
    /* JADX INFO: renamed from: b */
    public static final void m138831b(@NotNull X509TrustManager trustManager, @Nullable X509Certificate[] x509CertificateArr, @Nullable String str, @Nullable SSLEngine sSLEngine) throws CertificateException {
        Intrinsics.m151744j(trustManager, "trustManager");
        if (on2.m139498a(trustManager)) {
            pn2.m139848a(trustManager).checkServerTrusted(x509CertificateArr, str, sSLEngine);
        } else {
            trustManager.checkServerTrusted(x509CertificateArr, str);
        }
    }
}
