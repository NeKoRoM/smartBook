package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R.\u0010\u001c\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u001f\u0010 R$\u0010(\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m150671d2 = {"Lio/ktor/network/tls/TLSConfigBuilder;", "", "<init>", "()V", "Lio/ktor/network/tls/TLSConfig;", "a", "()Lio/ktor/network/tls/TLSConfig;", "", "Lio/ktor/network/tls/CertificateAndKey;", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "certificates", "Ljava/security/SecureRandom;", "Ljava/security/SecureRandom;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/security/SecureRandom;", "h", "(Ljava/security/SecureRandom;)V", "random", "Ljavax/net/ssl/TrustManager;", "value", "c", "Ljavax/net/ssl/TrustManager;", "f", "()Ljavax/net/ssl/TrustManager;", "j", "(Ljavax/net/ssl/TrustManager;)V", "trustManager", "", "Lio/ktor/network/tls/CipherSuite;", "g", "(Ljava/util/List;)V", "cipherSuites", "", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "i", "(Ljava/lang/String;)V", "serverName", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TLSConfigBuilder {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private SecureRandom random;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private TrustManager trustManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String serverName;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List certificates = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List cipherSuites = CIOCipherSuites.f168639a.m147753a();

    /* JADX INFO: renamed from: a */
    public final TLSConfig m147914a() throws NoSuchAlgorithmException, KeyStoreException {
        SecureRandom secureRandom = this.random;
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
        }
        SecureRandom secureRandom2 = secureRandom;
        List list = this.certificates;
        TrustManager trustManager = this.trustManager;
        X509TrustManager x509TrustManagerM147925b = trustManager instanceof X509TrustManager ? (X509TrustManager) trustManager : null;
        if (x509TrustManagerM147925b == null) {
            x509TrustManagerM147925b = TLSConfigBuilderKt.m147925b();
        }
        return new TLSConfig(secureRandom2, list, x509TrustManagerM147925b, this.cipherSuites, this.serverName);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getCertificates() {
        return this.certificates;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getCipherSuites() {
        return this.cipherSuites;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SecureRandom getRandom() {
        return this.random;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getServerName() {
        return this.serverName;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TrustManager getTrustManager() {
        return this.trustManager;
    }

    /* JADX INFO: renamed from: g */
    public final void m147920g(List list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.cipherSuites = list;
    }

    /* JADX INFO: renamed from: h */
    public final void m147921h(SecureRandom secureRandom) {
        this.random = secureRandom;
    }

    /* JADX INFO: renamed from: i */
    public final void m147922i(String str) {
        this.serverName = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m147923j(TrustManager trustManager) {
        if (trustManager == null || (trustManager instanceof X509TrustManager)) {
            this.trustManager = trustManager;
            return;
        }
        throw new IllegalStateException(("Failed to set [trustManager]: " + trustManager + ". Only [X509TrustManager] supported.").toString());
    }
}
