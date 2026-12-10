package com.group_ib.sdk;

import android.os.Build;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.group_ib.sdk.s0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12591s0 {

    /* JADX INFO: renamed from: a */
    public static boolean f94420a;

    /* JADX INFO: renamed from: com.group_ib.sdk.s0$a */
    public class a implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            try {
                x509CertificateArr[0].checkValidity();
            } catch (Exception unused) {
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            try {
                x509CertificateArr[0].checkValidity();
            } catch (Exception unused) {
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public final X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.s0$b */
    /* JADX INFO: loaded from: classes14.dex */
    public class b implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89143a(HttpsURLConnection httpsURLConnection, boolean z2) {
        SSLContext sSLContext;
        if (z2) {
            sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{new a()}, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            HttpsURLConnection.setDefaultHostnameVerifier(new b());
        } else {
            String str = C12610x.f94479a;
            sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, new SecureRandom());
        }
        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m89144b(HttpsURLConnection httpsURLConnection) {
        if (Build.VERSION.SDK_INT < 26 && !f94420a) {
            C12572n1.m89100n("ConnectionHelper", "SSL pinning check is unavailable for current Android OS");
            f94420a = true;
        }
        return true;
    }
}
