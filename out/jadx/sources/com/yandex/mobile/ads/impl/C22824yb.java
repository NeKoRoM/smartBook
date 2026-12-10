package com.yandex.mobile.ads.impl;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yb */
/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class C22824yb extends AbstractC22898zl {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final X509TrustManager f161350a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final X509TrustManagerExtensions f161351b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yb$a */
    public static final class a {
        @Nullable
        /* JADX INFO: renamed from: a */
        public static C22824yb m143134a(@NotNull X509TrustManager trustManager) {
            X509TrustManagerExtensions x509TrustManagerExtensions;
            Intrinsics.m151744j(trustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new X509TrustManagerExtensions(trustManager);
            } catch (IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new C22824yb(trustManager, x509TrustManagerExtensions);
            }
            return null;
        }
    }

    public C22824yb(@NotNull X509TrustManager trustManager, @NotNull X509TrustManagerExtensions x509TrustManagerExtensions) {
        Intrinsics.m151744j(trustManager, "trustManager");
        Intrinsics.m151744j(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f161350a = trustManager;
        this.f161351b = x509TrustManagerExtensions;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22898zl
    @NotNull
    /* JADX INFO: renamed from: a */
    public final List mo141419a(@NotNull String hostname, @NotNull List chain) throws SSLPeerUnverifiedException {
        Intrinsics.m151744j(chain, "chain");
        Intrinsics.m151744j(hostname, "hostname");
        try {
            List<X509Certificate> listCheckServerTrusted = this.f161351b.checkServerTrusted((X509Certificate[]) chain.toArray(new X509Certificate[0]), "RSA", hostname);
            Intrinsics.m151743i(listCheckServerTrusted, "checkServerTrusted(...)");
            return listCheckServerTrusted;
        } catch (CertificateException e3) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e3.getMessage());
            sSLPeerUnverifiedException.initCause(e3);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof C22824yb) && ((C22824yb) obj).f161350a == this.f161350a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f161350a);
    }
}
