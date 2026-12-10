package io.ktor.network.tls;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0017\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\u0007R\u001a\u0010\u0011\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\u0007R\u001a\u0010\u0014\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0017\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\u0007R\u001a\u0010\u001a\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\u0007¨\u0006\u001b"}, m150671d2 = {"Lio/ktor/network/tls/CertificateType;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "B", "()B", "RSA", "c", "a", "DSS", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getRSA_FIXED_DH", "RSA_FIXED_DH", "e", "getDSS_FIXED_DH", "DSS_FIXED_DH", "f", "getRSA_EPHEMERAL_DH_RESERVED", "RSA_EPHEMERAL_DH_RESERVED", "g", "getDSS_EPHEMERAL_DH_RESERVED", "DSS_EPHEMERAL_DH_RESERVED", "h", "getFORTEZZA_DMS_RESERVED", "FORTEZZA_DMS_RESERVED", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CertificateType {

    /* JADX INFO: renamed from: a */
    public static final CertificateType f168653a = new CertificateType();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final byte RSA = 1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final byte DSS = 2;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final byte RSA_FIXED_DH = 3;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final byte DSS_FIXED_DH = 4;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final byte RSA_EPHEMERAL_DH_RESERVED = 5;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final byte DSS_EPHEMERAL_DH_RESERVED = 6;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final byte FORTEZZA_DMS_RESERVED = Ascii.DC4;

    private CertificateType() {
    }

    /* JADX INFO: renamed from: a */
    public final byte m147759a() {
        return DSS;
    }

    /* JADX INFO: renamed from: b */
    public final byte m147760b() {
        return RSA;
    }
}
