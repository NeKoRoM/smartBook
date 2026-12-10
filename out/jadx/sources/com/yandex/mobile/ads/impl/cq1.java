package com.yandex.mobile.ads.impl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class cq1 implements aq1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bq1 f151122a;

    public cq1(@NotNull tn1 customCertificatesProvider) {
        Intrinsics.m151744j(customCertificatesProvider, "customCertificatesProvider");
        this.f151122a = new bq1(customCertificatesProvider);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(@Nullable X509Certificate[] x509CertificateArr, @Nullable String str) throws CertificateException {
        this.f151122a.m134555a(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(@Nullable X509Certificate[] x509CertificateArr, @Nullable String str) throws CertificateException {
        this.f151122a.m134558b(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    @NotNull
    public final X509Certificate[] getAcceptedIssuers() {
        return this.f151122a.m134561c();
    }
}
