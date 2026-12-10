package io.github.mytargetsdk;

import android.content.Context;
import android.util.Log;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
public final class CertManager {

    /* JADX INFO: renamed from: a */
    private final List f166349a;

    public CertManager() {
        ArrayList arrayList = new ArrayList();
        this.f166349a = arrayList;
        arrayList.add(Integer.valueOf(R.raw.f166350a));
        arrayList.add(Integer.valueOf(R.raw.f166351b));
    }

    /* JADX INFO: renamed from: b */
    private final CertificateFactory m146073b() {
        try {
            return CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
        } catch (CertificateException e3) {
            Log.e("CertManager", "", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final KeyStore m146074c() {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            return keyStore;
        } catch (Throwable th) {
            Log.e("CertManager", "", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private final SSLContext m146075d(TrustManagerFactory trustManagerFactory) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagerFactory.getTrustManagers(), new SecureRandom());
            return sSLContext;
        } catch (Throwable th) {
            Log.e("CertManager", "", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private final TrustManagerFactory m146076e(KeyStore keyStore) {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            return trustManagerFactory;
        } catch (Throwable th) {
            Log.e("CertManager", "", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private final X509TrustManager m146077f(TrustManagerFactory trustManagerFactory) {
        for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final CertData m146078a(Context context) {
        String str;
        if (context == null) {
            Log.e("CertManager", "Error make certData – context is null");
            return null;
        }
        CertificateFactory certificateFactoryM146073b = m146073b();
        if (certificateFactoryM146073b == null) {
            Log.e("CertManager", "Error make certData – certificateFactory is null");
            return null;
        }
        KeyStore keyStoreM146074c = m146074c();
        if (keyStoreM146074c == null) {
            Log.e("CertManager", "Error make certData – keyStore is null");
            return null;
        }
        CertLoader certLoader = new CertLoader(context, certificateFactoryM146073b);
        Iterator it = this.f166349a.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            Certificate certificateM146071d = certLoader.m146071d(iIntValue);
            if (certificateM146071d != null) {
                try {
                    if (iIntValue == R.raw.f166350a) {
                        str = "root_ca";
                    } else if (iIntValue == R.raw.f166351b) {
                        str = "sub_ca";
                    } else {
                        str = "resid_" + iIntValue;
                    }
                    keyStoreM146074c.setCertificateEntry("russian_trusted_" + str, certificateM146071d);
                } catch (KeyStoreException e3) {
                    Log.e("CertManager", "", e3);
                }
            }
        }
        for (X509Certificate x509Certificate : certLoader.m146072e()) {
            try {
                keyStoreM146074c.setCertificateEntry(x509Certificate.getIssuerDN().getName(), x509Certificate);
            } catch (KeyStoreException e4) {
                Log.e("CertManager", "", e4);
            }
        }
        TrustManagerFactory trustManagerFactoryM146076e = m146076e(keyStoreM146074c);
        if (trustManagerFactoryM146076e == null) {
            Log.e("CertManager", "Error make certData – trustManagerFactory is null");
            return null;
        }
        X509TrustManager x509TrustManagerM146077f = m146077f(trustManagerFactoryM146076e);
        if (x509TrustManagerM146077f == null) {
            Log.e("CertManager", "Error make certData – x509TrustManager is null");
            return null;
        }
        SSLContext sSLContextM146075d = m146075d(trustManagerFactoryM146076e);
        if (sSLContextM146075d != null) {
            return new CertData(x509TrustManagerM146077f, sSLContextM146075d, trustManagerFactoryM146076e);
        }
        Log.e("CertManager", "Error make certData – sslContext is null");
        return null;
    }
}
