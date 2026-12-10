package com.dynatrace.android.agent.comm.ssl;

import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes9.dex */
public class LocalX509TrustManager implements X509TrustManager {

    /* JADX INFO: renamed from: a */
    private X509TrustManager f68571a;

    /* JADX INFO: renamed from: b */
    private X509TrustManager f68572b;

    /* JADX INFO: renamed from: c */
    private X509Certificate[] f68573c;

    /* JADX INFO: renamed from: d */
    private boolean f68574d;

    public LocalX509TrustManager(KeyStore keyStore, boolean z2) {
        this.f68571a = null;
        this.f68572b = null;
        this.f68574d = z2;
        ArrayList arrayList = new ArrayList();
        SimpleX509TrustManager simpleX509TrustManager = new SimpleX509TrustManager(null);
        this.f68572b = simpleX509TrustManager;
        for (X509Certificate x509Certificate : simpleX509TrustManager.getAcceptedIssuers()) {
            arrayList.add(x509Certificate);
        }
        if (keyStore != null) {
            SimpleX509TrustManager simpleX509TrustManager2 = new SimpleX509TrustManager(keyStore);
            this.f68571a = simpleX509TrustManager2;
            for (X509Certificate x509Certificate2 : simpleX509TrustManager2.getAcceptedIssuers()) {
                arrayList.add(x509Certificate2);
            }
        }
        this.f68573c = (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
    }

    /* JADX INFO: renamed from: a */
    private void m61083a(X509Certificate[] x509CertificateArr, String str, boolean z2) throws CertificateException {
        if (this.f68574d) {
            return;
        }
        if (z2) {
            try {
                this.f68572b.checkServerTrusted(x509CertificateArr, str);
                return;
            } catch (CertificateException e3) {
                X509TrustManager x509TrustManager = this.f68571a;
                if (x509TrustManager == null) {
                    throw e3;
                }
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                return;
            }
        }
        try {
            this.f68572b.checkClientTrusted(x509CertificateArr, str);
        } catch (CertificateException e4) {
            X509TrustManager x509TrustManager2 = this.f68571a;
            if (x509TrustManager2 == null) {
                throw e4;
            }
            x509TrustManager2.checkClientTrusted(x509CertificateArr, str);
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        m61083a(x509CertificateArr, str, false);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        m61083a(x509CertificateArr, str, true);
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return this.f68573c;
    }
}
