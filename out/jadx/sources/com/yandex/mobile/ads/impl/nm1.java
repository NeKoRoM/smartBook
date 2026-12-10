package com.yandex.mobile.ads.impl;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class nm1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final X509TrustManager f155958a;

    public nm1(@NotNull aq1 trustManager) {
        Intrinsics.m151744j(trustManager, "trustManager");
        this.f155958a = trustManager;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final SSLContext m139194a() {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new X509TrustManager[]{this.f155958a}, null);
            Intrinsics.m151741g(sSLContext);
            return sSLContext;
        } catch (KeyManagementException e3) {
            throw new IllegalStateException("Failed to initialize SSLContext", e3);
        } catch (NoSuchAlgorithmException e4) {
            throw new IllegalStateException("No system TLS", e4);
        }
    }
}
