package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.tls.extensions.HashAndSign;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\f\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/network/tls/CertificateInfo;", "", "", "types", "", "Lio/ktor/network/tls/extensions/HashAndSign;", "hashAndSign", "", "Ljavax/security/auth/x500/X500Principal;", "authorities", "<init>", "([B[Lio/ktor/network/tls/extensions/HashAndSign;Ljava/util/Set;)V", "a", "[B", "c", "()[B", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[Lio/ktor/network/tls/extensions/HashAndSign;", "()[Lio/ktor/network/tls/extensions/HashAndSign;", "Ljava/util/Set;", "()Ljava/util/Set;", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CertificateInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final byte[] types;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HashAndSign[] hashAndSign;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Set authorities;

    public CertificateInfo(byte[] types, HashAndSign[] hashAndSign, Set authorities) {
        Intrinsics.m151744j(types, "types");
        Intrinsics.m151744j(hashAndSign, "hashAndSign");
        Intrinsics.m151744j(authorities, "authorities");
        this.types = types;
        this.hashAndSign = hashAndSign;
        this.authorities = authorities;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Set getAuthorities() {
        return this.authorities;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HashAndSign[] getHashAndSign() {
        return this.hashAndSign;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final byte[] getTypes() {
        return this.types;
    }
}
