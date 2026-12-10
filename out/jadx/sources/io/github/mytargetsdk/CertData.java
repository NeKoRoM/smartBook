package io.github.mytargetsdk;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class CertData {

    /* JADX INFO: renamed from: a */
    public final X509TrustManager f166344a;

    /* JADX INFO: renamed from: b */
    public final SSLContext f166345b;

    /* JADX INFO: renamed from: c */
    public final TrustManagerFactory f166346c;

    public CertData(X509TrustManager x509TrustManager, SSLContext sSLContext, TrustManagerFactory trustManagerFactory) {
        this.f166344a = x509TrustManager;
        this.f166345b = sSLContext;
        this.f166346c = trustManagerFactory;
    }
}
