package ru.yoomoney.sdk.kassa.payments.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.util.Base64;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.ByteStreamsKt;
import kotlin.p400io.CloseableKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0017J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\fH\u0002J\f\u0010\u0015\u001a\u00020\f*\u00020\fH\u0002¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/utils/WebTrustManagerImpl;", "Lru/yoomoney/sdk/kassa/payments/utils/WebTrustManager;", "()V", "checkCertificate", "", "context", "Landroid/content/Context;", "error", "Landroid/net/http/SslError;", "fromBase64String", "Ljava/io/InputStream;", "base64cert", "", "fromPem", "pem", "getPemAsString", "contex", "certName", "initTrustStore", "Ljavax/net/ssl/TrustManagerFactory;", "readPemCert", "pemKeyContent", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WebTrustManagerImpl implements WebTrustManager {
    private final InputStream fromBase64String(String base64cert) {
        return new ByteArrayInputStream(Base64.decode(base64cert, 2));
    }

    private final InputStream fromPem(String pem) {
        return fromBase64String(pemKeyContent(pem));
    }

    private final String getPemAsString(Context contex, String certName) {
        InputStream inputStreamOpenRawResource = contex.getResources().openRawResource(contex.getResources().getIdentifier(certName, "raw", contex.getPackageName()));
        Intrinsics.m151743i(inputStreamOpenRawResource, "contex.resources.openRaw…e\n            )\n        )");
        byte[] bArrM151479c = ByteStreamsKt.m151479c(inputStreamOpenRawResource);
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        Intrinsics.m151743i(ISO_8859_1, "ISO_8859_1");
        return new String(bArrM151479c, ISO_8859_1);
    }

    private final TrustManagerFactory initTrustStore(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException {
        CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
        Intrinsics.m151743i(certificateFactory, "getInstance(\"X.509\")");
        List listQ = CollectionsKt.m151045q("ym_root_ca", "ym_sub_ca");
        List list = listQ;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(readPemCert(context, (String) it.next()));
        }
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null);
        int i3 = 0;
        for (Object obj : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            InputStream inputStream = (InputStream) obj;
            try {
                Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(inputStream);
                CloseableKt.m151481a(inputStream, null);
                keyStore.setCertificateEntry((String) listQ.get(i3), certificateGenerateCertificate);
                i3 = i4;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.m151481a(inputStream, th);
                    throw th2;
                }
            }
        }
        Intrinsics.m151743i(keyStore, "getInstance(KeyStore.get…)\n            }\n        }");
        TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        tmf.init(keyStore);
        Intrinsics.m151743i(tmf, "tmf");
        return tmf;
    }

    private final String pemKeyContent(String str) {
        return StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(StringsKt.m157963J(str, "\\s+", "", false, 4, null), "\n", "", false, 4, null), "-----BEGIN PUBLIC KEY-----", "", false, 4, null), "-----END PUBLIC KEY-----", "", false, 4, null), "-----BEGIN CERTIFICATE-----", "", false, 4, null), "-----END CERTIFICATE-----", "", false, 4, null);
    }

    private final InputStream readPemCert(Context contex, String certName) {
        return fromPem(StringsKt.m157939f(getPemAsString(contex, certName)));
    }

    @Override // ru.yoomoney.sdk.kassa.payments.utils.WebTrustManager
    @SuppressLint({"DiscouragedPrivateApi"})
    public boolean checkCertificate(@NotNull Context context, @NotNull SslError error) {
        boolean z2 = true;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(error, "error");
        boolean z3 = false;
        if (error.getPrimaryError() != 3) {
            return false;
        }
        SslCertificate certificate = error.getCertificate();
        try {
            Result.Companion companion = Result.INSTANCE;
            Field declaredField = certificate.getClass().getDeclaredField("mX509Certificate");
            Intrinsics.m151743i(declaredField, "cert.javaClass.getDeclar…Field(\"mX509Certificate\")");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(certificate);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate[] x509CertificateArr = {(X509Certificate) obj};
            TrustManager[] trustManagers = initTrustStore(context).getTrustManagers();
            Intrinsics.m151743i(trustManagers, "trustManagerFactory.trustManagers");
            int length = trustManagers.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z2 = false;
                    break;
                }
                TrustManager trustManager = trustManagers[i3];
                if (trustManager instanceof X509TrustManager) {
                    try {
                        ((X509TrustManager) trustManager).checkServerTrusted(x509CertificateArr, "generic");
                        break;
                    } catch (Exception unused) {
                        continue;
                        i3++;
                    }
                }
                i3++;
            }
            try {
                Result.m150685b(Unit.f175455a);
                return z2;
            } catch (Throwable th) {
                th = th;
                z3 = z2;
                Result.Companion companion2 = Result.INSTANCE;
                Result.m150685b(ResultKt.m150694a(th));
                return z3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
