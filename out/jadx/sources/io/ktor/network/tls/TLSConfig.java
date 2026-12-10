package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.SecureRandom;
import java.util.List;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lio/ktor/network/tls/TLSConfig;", "", "Ljava/security/SecureRandom;", "random", "", "Lio/ktor/network/tls/CertificateAndKey;", "certificates", "Ljavax/net/ssl/X509TrustManager;", "trustManager", "Lio/ktor/network/tls/CipherSuite;", "cipherSuites", "", "serverName", "<init>", "(Ljava/security/SecureRandom;Ljava/util/List;Ljavax/net/ssl/X509TrustManager;Ljava/util/List;Ljava/lang/String;)V", "a", "Ljava/security/SecureRandom;", "c", "()Ljava/security/SecureRandom;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "Ljavax/net/ssl/X509TrustManager;", "e", "()Ljavax/net/ssl/X509TrustManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "()Ljava/lang/String;", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TLSConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SecureRandom random;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List certificates;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final X509TrustManager trustManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List cipherSuites;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String serverName;

    public TLSConfig(SecureRandom random, List certificates, X509TrustManager trustManager, List cipherSuites, String str) {
        Intrinsics.m151744j(random, "random");
        Intrinsics.m151744j(certificates, "certificates");
        Intrinsics.m151744j(trustManager, "trustManager");
        Intrinsics.m151744j(cipherSuites, "cipherSuites");
        this.random = random;
        this.certificates = certificates;
        this.trustManager = trustManager;
        this.cipherSuites = cipherSuites;
        this.serverName = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getCertificates() {
        return this.certificates;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getCipherSuites() {
        return this.cipherSuites;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SecureRandom getRandom() {
        return this.random;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getServerName() {
        return this.serverName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final X509TrustManager getTrustManager() {
        return this.trustManager;
    }
}
