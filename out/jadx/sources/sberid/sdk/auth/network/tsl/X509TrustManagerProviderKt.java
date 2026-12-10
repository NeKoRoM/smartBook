package sberid.sdk.auth.network.tsl;

import android.content.res.Resources;
import android.util.Log;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import sberid.sdk.auth.R;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001b\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001e¨\u0006 "}, m150671d2 = {"Landroid/content/res/Resources;", "resources", "", "isAddSystemCertification", "Ljavax/net/ssl/X509TrustManager;", "f", "(Landroid/content/res/Resources;Z)Ljavax/net/ssl/X509TrustManager;", "Ljava/security/KeyStore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/res/Resources;Z)Ljava/security/KeyStore;", "Ljava/security/cert/CertificateFactory;", "c", "()Ljava/security/cert/CertificateFactory;", "e", "()Ljava/security/KeyStore;", "certificateFactory", "keyStore", "res", "", "resId", "", "g", "(Ljava/security/cert/CertificateFactory;Ljava/security/KeyStore;Landroid/content/res/Resources;I)V", "a", "(Ljava/security/KeyStore;)Ljava/security/KeyStore;", "Ljava/io/Closeable;", "closeable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/Closeable;)V", "", "Ljava/util/List;", "CA_CERTIFICATE", "SberIdSDK_release"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class X509TrustManagerProviderKt {

    /* JADX INFO: renamed from: a */
    private static final List f194628a = CollectionsKt.m151045q(Integer.valueOf(R.raw.f194410f), Integer.valueOf(R.raw.f194411g), Integer.valueOf(R.raw.f194412h), Integer.valueOf(R.raw.f194413i), Integer.valueOf(R.raw.f194409e), Integer.valueOf(R.raw.f194408d), Integer.valueOf(R.raw.f194405a), Integer.valueOf(R.raw.f194406b), Integer.valueOf(R.raw.f194407c));

    /* JADX INFO: renamed from: a */
    private static final KeyStore m167383a(KeyStore keyStore) {
        try {
            TrustManagerFactory factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            factory.init((KeyStore) null);
            Intrinsics.m151743i(factory, "factory");
            TrustManager[] trustManagers = factory.getTrustManagers();
            Intrinsics.m151741g(trustManagers);
            boolean z2 = true;
            if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                z2 = false;
            }
            if (!z2) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unexpected default trust managers: ");
                String string = Arrays.toString(trustManagers);
                Intrinsics.m151743i(string, "java.util.Arrays.toString(this)");
                sb.append(string);
                throw new IllegalStateException(sb.toString().toString());
            }
            TrustManager trustManager = trustManagers[0];
            if (trustManager == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            }
            X509Certificate[] acceptedIssuers = ((X509TrustManager) trustManager).getAcceptedIssuers();
            Intrinsics.m151743i(acceptedIssuers, "(trustManagers[0] as X50…tManager).acceptedIssuers");
            int length = acceptedIssuers.length;
            for (int i3 = 0; i3 < length; i3++) {
                keyStore.setCertificateEntry("item_" + i3, acceptedIssuers[i3]);
            }
            return keyStore;
        } catch (KeyStoreException e3) {
            Log.e("TrustManager", "Factory is always created", e3);
        } catch (NoSuchAlgorithmException e4) {
            Log.e("TrustManager", "Default algorithm of TrustManagerFactory and TLS protocol are supported by every Android device", e4);
        }
    }

    /* JADX INFO: renamed from: b */
    private static final void m167384b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e3) {
                Log.e("TrustManager", "IOException thrown while closing Closeable.", e3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static final CertificateFactory m167385c() throws Exception {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            Intrinsics.m151743i(certificateFactory, "CertificateFactory.getInstance(CERTIFICATE_FORMAT)");
            return certificateFactory;
        } catch (CertificateException e3) {
            throw new Exception("X.509 is supported everywhere", e3);
        }
    }

    /* JADX INFO: renamed from: d */
    private static final KeyStore m167386d(Resources resources, boolean z2) throws Exception {
        CertificateFactory certificateFactoryM167385c = m167385c();
        KeyStore keyStoreM167387e = m167387e();
        Iterator it = f194628a.iterator();
        while (it.hasNext()) {
            m167389g(certificateFactoryM167385c, keyStoreM167387e, resources, ((Number) it.next()).intValue());
        }
        return !z2 ? keyStoreM167387e : m167383a(keyStoreM167387e);
    }

    /* JADX INFO: renamed from: e */
    private static final KeyStore m167387e() throws Exception {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            Intrinsics.m151743i(keyStore, "KeyStore.getInstance(Key…oad(null, null)\n        }");
            return keyStore;
        } catch (IOException e3) {
            throw new Exception("There must be no error with this KeyStore's format", e3);
        } catch (KeyStoreException e4) {
            throw new Exception("KeyStore with default type can be always created", e4);
        } catch (NoSuchAlgorithmException e5) {
            throw new Exception("KeyStore is empty now, there is no need for integrity checking algorithm", e5);
        } catch (CertificateException e6) {
            throw new Exception("There are no certificates in KeyStore, so no exception may be thrown", e6);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final X509TrustManager m167388f(Resources resources, boolean z2) {
        Intrinsics.m151744j(resources, "resources");
        try {
            TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            tmf.init(m167386d(resources, z2));
            Intrinsics.m151743i(tmf, "tmf");
            TrustManager trustManager = tmf.getTrustManagers()[0];
            if (trustManager != null) {
                return (X509TrustManager) trustManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        } catch (KeyStoreException e3) {
            Log.e("TrustManager", "Factory is always created: ", e3);
            return null;
        } catch (NoSuchAlgorithmException e4) {
            Log.e("TrustManager", "Default algorithm of TrustManagerFactory and TLS protocol are supported by every Android device:", e4);
            return null;
        } catch (Exception e5) {
            Log.e("TrustManager", "Create Trust Manager: ", e5);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static final void m167389g(CertificateFactory certificateFactory, KeyStore keyStore, Resources resources, int i3) {
        InputStream inputStreamOpenRawResource = null;
        try {
            try {
                inputStreamOpenRawResource = resources.openRawResource(i3);
                keyStore.setCertificateEntry(resources.getResourceName(i3), certificateFactory.generateCertificate(inputStreamOpenRawResource));
                m167384b(inputStreamOpenRawResource);
            } catch (KeyStoreException e3) {
                throw new Exception("KeyStore is inited already, aliases aren't repeated certainly", e3);
            } catch (CertificateException e4) {
                throw new Exception("Certificate is certainly valid", e4);
            }
        } catch (Throwable th) {
            m167384b(inputStreamOpenRawResource);
            throw th;
        }
    }
}
