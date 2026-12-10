package ru.yoomoney.sdk.yoopinning;

import android.annotation.SuppressLint;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.X509TrustManager;
import javax.security.cert.CertificateException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.tls.OkHostnameVerifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jose4j.base64url.Base64;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u0004\u0018\u00010\t*\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\u000b2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0014\u0010\rJ+\u0010\u0015\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0015\u001a\u00020\u000b2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/YooTrustManager;", "Ljavax/net/ssl/X509TrustManager;", "Lru/yoomoney/sdk/yoopinning/CertRepository;", "certRepository", "<init>", "(Lru/yoomoney/sdk/yoopinning/CertRepository;)V", "", "Ljava/security/cert/X509Certificate;", "chain", "", "host", "", "c", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V", "a", "([Ljava/security/cert/X509Certificate;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/security/cert/X509Certificate;)Ljava/lang/String;", "authType", "checkClientTrusted", "checkServerTrusted", "([Ljava/security/cert/X509Certificate;Ljava/lang/String;Ljava/lang/String;)V", "getAcceptedIssuers", "()[Ljava/security/cert/X509Certificate;", "Lru/yoomoney/sdk/yoopinning/CertRepository;", "Companion", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SuppressLint({"CustomX509TrustManager"})
public final class YooTrustManager implements X509TrustManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CertRepository certRepository;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/YooTrustManager$Companion;", "", "()V", "SERVER_AUTH_OID", "", "getYooTrustManager", "Ljavax/net/ssl/X509TrustManager;", "certRepository", "Lru/yoomoney/sdk/yoopinning/CertRepository;", "getYooTrustManager$yoopinning_release", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final X509TrustManager getYooTrustManager$yoopinning_release(@NotNull CertRepository certRepository) {
            Intrinsics.m151744j(certRepository, "certRepository");
            return new YooTrustManager(certRepository);
        }
    }

    public YooTrustManager(@NotNull CertRepository certRepository) {
        Intrinsics.m151744j(certRepository, "certRepository");
        this.certRepository = certRepository;
        certRepository.updateCertificates();
    }

    /* JADX INFO: renamed from: a */
    private final void m167294a(X509Certificate[] chain) throws CertificateException {
        List<String> blackList = ((CertificatesLists) this.certRepository.getCertificates().getValue()).getBlackList();
        Iterator itM151696a = ArrayIteratorKt.m151696a(chain);
        while (itM151696a.hasNext()) {
            if (CollectionsKt.m151126j0(blackList, m167297d((X509Certificate) itM151696a.next()))) {
                throw new CertificateException("Certificate in blackList");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m167295b(X509Certificate[] chain) throws CertificateException {
        Object next;
        List<String> whiteList = ((CertificatesLists) this.certRepository.getCertificates().getValue()).getWhiteList();
        Iterator it = ArraysKt.m151013y1(chain).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!CollectionsKt.m151126j0(whiteList, m167297d((X509Certificate) next)));
        if (((X509Certificate) next) == null) {
            throw new CertificateException("No one certificate in whiteList");
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m167296c(X509Certificate[] chain, String host) throws CertificateException, CertificateNotYetValidException, CertificateExpiredException {
        m167294a(chain);
        m167295b(chain);
        X509Certificate x509Certificate = (X509Certificate) ArraysKt.m150996q0(chain);
        if (x509Certificate != null) {
            if (!x509Certificate.getExtendedKeyUsage().contains("1.3.6.1.5.5.7.3.1")) {
                throw new CertificateException("It isn't WEB OID");
            }
            if (host != null) {
                OkHostnameVerifier.INSTANCE.verify(host, x509Certificate);
            }
        }
        Iterator itM151696a = ArrayIteratorKt.m151696a(chain);
        while (itM151696a.hasNext()) {
            ((X509Certificate) itM151696a.next()).checkValidity();
        }
    }

    /* JADX INFO: renamed from: d */
    private final String m167297d(X509Certificate x509Certificate) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Intrinsics.m151743i(messageDigest, "getInstance(\"SHA-256\")");
        messageDigest.update(x509Certificate.getEncoded());
        return Base64.m163809b(messageDigest.digest());
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(@Nullable X509Certificate[] chain, @Nullable String authType) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(@Nullable X509Certificate[] chain, @Nullable String authType) throws CertificateException, CertificateNotYetValidException, CertificateExpiredException {
        List listL0;
        X509Certificate[] x509CertificateArr;
        if (chain == null || (listL0 = ArraysKt.m150986l0(chain)) == null) {
            x509CertificateArr = null;
        } else {
            Object[] array = listL0.toArray(new X509Certificate[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            x509CertificateArr = (X509Certificate[]) array;
        }
        if (x509CertificateArr == null) {
            x509CertificateArr = new X509Certificate[0];
        }
        m167296c(x509CertificateArr, null);
    }

    public final void checkServerTrusted(@NotNull X509Certificate[] chain, @NotNull String authType, @NotNull String host) throws CertificateException, CertificateNotYetValidException, CertificateExpiredException {
        Intrinsics.m151744j(chain, "chain");
        Intrinsics.m151744j(authType, "authType");
        Intrinsics.m151744j(host, "host");
        m167296c(chain, host);
    }

    @Override // javax.net.ssl.X509TrustManager
    @NotNull
    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}
