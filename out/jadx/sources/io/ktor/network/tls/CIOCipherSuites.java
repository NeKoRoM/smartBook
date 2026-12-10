package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.tls.extensions.HashAlgorithm;
import io.ktor.network.tls.extensions.SignatureAlgorithm;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Lio/ktor/network/tls/CIOCipherSuites;", "", "<init>", "()V", "Lio/ktor/network/tls/CipherSuite;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/network/tls/CipherSuite;", "getTLS_RSA_WITH_AES_128_GCM_SHA256", "()Lio/ktor/network/tls/CipherSuite;", "TLS_RSA_WITH_AES_128_GCM_SHA256", "c", "getECDHE_ECDSA_AES256_SHA384", "ECDHE_ECDSA_AES256_SHA384", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getECDHE_ECDSA_AES128_SHA256", "ECDHE_ECDSA_AES128_SHA256", "e", "getECDHE_RSA_AES256_SHA384", "ECDHE_RSA_AES256_SHA384", "f", "getECDHE_RSA_AES128_SHA256", "ECDHE_RSA_AES128_SHA256", "g", "getTLS_RSA_WITH_AES256_CBC_SHA", "TLS_RSA_WITH_AES256_CBC_SHA", "h", "getTLS_RSA_WITH_AES128_CBC_SHA", "TLS_RSA_WITH_AES128_CBC_SHA", "", "i", "Ljava/util/List;", "a", "()Ljava/util/List;", "SupportedSuites", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CIOCipherSuites {

    /* JADX INFO: renamed from: a */
    public static final CIOCipherSuites f168639a = new CIOCipherSuites();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final CipherSuite TLS_RSA_WITH_AES_128_GCM_SHA256;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final CipherSuite ECDHE_ECDSA_AES256_SHA384;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final CipherSuite ECDHE_ECDSA_AES128_SHA256;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final CipherSuite ECDHE_RSA_AES256_SHA384;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final CipherSuite ECDHE_RSA_AES128_SHA256;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final CipherSuite TLS_RSA_WITH_AES256_CBC_SHA;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final CipherSuite TLS_RSA_WITH_AES128_CBC_SHA;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final List SupportedSuites;

    static {
        SecretExchangeType secretExchangeType = SecretExchangeType.RSA;
        HashAlgorithm hashAlgorithm = HashAlgorithm.SHA256;
        SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.RSA;
        CipherSuite cipherSuite = new CipherSuite((short) 156, "TLS_RSA_WITH_AES_128_GCM_SHA256", "AES128-GCM-SHA256", secretExchangeType, "AES/GCM/NoPadding", 128, 4, 12, 16, "AEAD", 0, hashAlgorithm, signatureAlgorithm, null, Segment.SIZE, null);
        TLS_RSA_WITH_AES_128_GCM_SHA256 = cipherSuite;
        SecretExchangeType secretExchangeType2 = SecretExchangeType.ECDHE;
        HashAlgorithm hashAlgorithm2 = HashAlgorithm.SHA384;
        SignatureAlgorithm signatureAlgorithm2 = SignatureAlgorithm.ECDSA;
        CipherSuite cipherSuite2 = new CipherSuite((short) -16340, "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "ECDHE-ECDSA-AES256-GCM-SHA384", secretExchangeType2, "AES/GCM/NoPadding", 256, 4, 12, 16, "AEAD", 0, hashAlgorithm2, signatureAlgorithm2, null, Segment.SIZE, null);
        ECDHE_ECDSA_AES256_SHA384 = cipherSuite2;
        CipherSuite cipherSuite3 = new CipherSuite((short) -16341, "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "ECDHE-ECDSA-AES128-GCM-SHA256", secretExchangeType2, "AES/GCM/NoPadding", 128, 4, 12, 16, "AEAD", 0, hashAlgorithm, signatureAlgorithm2, null, Segment.SIZE, null);
        ECDHE_ECDSA_AES128_SHA256 = cipherSuite3;
        CipherSuite cipherSuite4 = new CipherSuite((short) -16336, "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", "ECDHE-RSA-AES256-GCM-SHA384", secretExchangeType2, "AES/GCM/NoPadding", 256, 4, 12, 16, "AEAD", 0, hashAlgorithm2, signatureAlgorithm, null, Segment.SIZE, null);
        ECDHE_RSA_AES256_SHA384 = cipherSuite4;
        CipherSuite cipherSuite5 = new CipherSuite((short) -16337, "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "ECDHE-RSA-AES128-GCM-SHA256", secretExchangeType2, "AES/GCM/NoPadding", 128, 4, 12, 16, "AEAD", 0, hashAlgorithm, signatureAlgorithm, null, Segment.SIZE, null);
        ECDHE_RSA_AES128_SHA256 = cipherSuite5;
        CipherType cipherType = CipherType.CBC;
        CipherSuite cipherSuite6 = new CipherSuite((short) 53, "TLS_RSA_WITH_AES_256_CBC_SHA", "AES-256-CBC-SHA", secretExchangeType, "AES/CBC/NoPadding", 256, 16, 48, 20, "HmacSHA1", 160, hashAlgorithm, signatureAlgorithm, cipherType);
        TLS_RSA_WITH_AES256_CBC_SHA = cipherSuite6;
        CipherSuite cipherSuite7 = new CipherSuite((short) 47, "TLS_RSA_WITH_AES_128_CBC_SHA", "AES-128-CBC-SHA", secretExchangeType, "AES/CBC/NoPadding", 128, 16, 48, 20, "HmacSHA1", 160, hashAlgorithm, signatureAlgorithm, cipherType);
        TLS_RSA_WITH_AES128_CBC_SHA = cipherSuite7;
        List listQ = CollectionsKt.m151045q(cipherSuite2, cipherSuite4, cipherSuite3, cipherSuite5, cipherSuite, cipherSuite6, cipherSuite7);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (CipherSuitesJvmKt.m147775a((CipherSuite) obj)) {
                arrayList.add(obj);
            }
        }
        SupportedSuites = arrayList;
    }

    private CIOCipherSuites() {
    }

    /* JADX INFO: renamed from: a */
    public final List m147753a() {
        return SupportedSuites;
    }
}
