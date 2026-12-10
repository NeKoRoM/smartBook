package p000a;

import android.content.Context;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;

/* JADX INFO: renamed from: a.h6 */
/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class C0082h6 implements InterfaceC0231w5 {

    /* JADX INFO: renamed from: a */
    public final KeyStore f468a;

    /* JADX INFO: renamed from: b */
    public final TrustManagerFactory f469b;

    /* JADX INFO: renamed from: c */
    public final SSLContext f470c;

    /* JADX INFO: renamed from: d */
    public final X509TrustManager f471d;

    public C0082h6(Context context, List certsResourceIds) throws NoSuchAlgorithmException, KeyStoreException {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(certsResourceIds, "certsResourceIds");
        this.f468a = m61a(context, certsResourceIds);
        TrustManagerFactory trustManagerFactoryM63c = m63c(mo65b());
        this.f469b = trustManagerFactoryM63c;
        this.f471d = m67d();
        this.f470c = m62b(trustManagerFactoryM63c);
    }

    /* JADX INFO: renamed from: a */
    public static KeyStore m61a(Context context, List list) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        String defaultType = KeyStore.getDefaultType();
        Intrinsics.m151743i(defaultType, "getDefaultType()");
        KeyStore keyStore = KeyStore.getInstance(defaultType);
        keyStore.load(null, null);
        CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
        Intrinsics.m151743i(certificateFactory, "getInstance(SSLInteractor.CERTIFICATE_TYPE)");
        ArrayList<InputStream> arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(context.getResources().openRawResource(((Number) it.next()).intValue()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (InputStream inputStream : arrayList) {
            try {
                Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(inputStream);
                CloseableKt.m151481a(inputStream, null);
                arrayList2.add(certificateGenerateCertificate);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(inputStream, th);
                    throw th2;
                }
            }
        }
        int i3 = 0;
        for (Object obj : arrayList2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            keyStore.setCertificateEntry(String.valueOf(i3), (Certificate) obj);
            i3 = i4;
        }
        Intrinsics.m151743i(keyStore, "keyStore");
        return keyStore;
    }

    /* JADX INFO: renamed from: b */
    public static SSLContext m62b(TrustManagerFactory trustManagerFactory) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        Intrinsics.m151743i(sSLContext, "getInstance(SSLInteractor.PROTOCOL)");
        sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
        return sSLContext;
    }

    /* JADX INFO: renamed from: c */
    public static TrustManagerFactory m63c(KeyStore keyStore) throws NoSuchAlgorithmException, KeyStoreException {
        String defaultAlgorithm = TrustManagerFactory.getDefaultAlgorithm();
        Intrinsics.m151743i(defaultAlgorithm, "getDefaultAlgorithm()");
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(defaultAlgorithm);
        Intrinsics.m151743i(trustManagerFactory, "getInstance(trustManagerAlgorithm)");
        trustManagerFactory.init(keyStore);
        return trustManagerFactory;
    }

    @Override // p000a.InterfaceC0231w5
    /* JADX INFO: renamed from: a */
    public final X509TrustManager mo64a() {
        return this.f471d;
    }

    @Override // p000a.InterfaceC0231w5
    /* JADX INFO: renamed from: b */
    public final KeyStore mo65b() {
        return this.f468a;
    }

    @Override // p000a.InterfaceC0231w5
    /* JADX INFO: renamed from: c */
    public final SSLContext mo66c() {
        return this.f470c;
    }

    /* JADX INFO: renamed from: d */
    public final X509TrustManager m67d() {
        TrustManager[] trustManagers = this.f469b.getTrustManagers();
        Intrinsics.m151743i(trustManagers, "trustManagerFactory.trustManagers");
        for (TrustManager trustManager : trustManagers) {
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        TrustManager trustManager2 = this.f469b.getTrustManagers()[0];
        Intrinsics.m151742h(trustManager2, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        return (X509TrustManager) trustManager2;
    }
}
