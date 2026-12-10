package io.ktor.network.tls;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lio/ktor/network/tls/CertificateAndKey;", "", "", "Ljava/security/cert/X509Certificate;", "a", "[Ljava/security/cert/X509Certificate;", "()[Ljava/security/cert/X509Certificate;", "certificateChain", "Ljava/security/PrivateKey;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/security/PrivateKey;", "()Ljava/security/PrivateKey;", C14170v8.h.f104159W, "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CertificateAndKey {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final X509Certificate[] certificateChain;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PrivateKey key;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final X509Certificate[] getCertificateChain() {
        return this.certificateChain;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PrivateKey getKey() {
        return this.key;
    }
}
