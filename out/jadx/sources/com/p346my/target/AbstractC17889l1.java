package com.p346my.target;

import android.content.Context;
import io.github.mytargetsdk.CertData;
import io.github.mytargetsdk.CertManager;
import java.net.HttpURLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.my.target.l1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17889l1 {

    /* JADX INFO: renamed from: a */
    public static CertData f128431a;

    /* JADX INFO: renamed from: b */
    public static boolean f128432b;

    /* JADX INFO: renamed from: a */
    public static CertData m117204a() {
        return f128431a;
    }

    /* JADX INFO: renamed from: a */
    public static void m117205a(Context context) {
        if (f128432b) {
            return;
        }
        CertData certDataM146078a = new CertManager().m146078a(context);
        f128431a = certDataM146078a;
        if (certDataM146078a == null) {
            AbstractC17864ja.m117088b("DigitalGovCertsUtils: can't init digital gov certs – certData is null");
        }
        f128432b = true;
    }

    /* JADX INFO: renamed from: a */
    public static void m117206a(HttpURLConnection httpURLConnection) {
        CertData certData = f128431a;
        if (certData != null && (httpURLConnection instanceof HttpsURLConnection)) {
            try {
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(certData.f166345b.getSocketFactory());
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("DigitalGovCertsUtils: can't setSSLSocketFactory to httpsURLConnection" + th.getMessage());
            }
        }
    }
}
