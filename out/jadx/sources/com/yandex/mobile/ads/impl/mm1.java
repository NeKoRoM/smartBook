package com.yandex.mobile.ads.impl;

import android.net.http.SslCertificate;
import android.os.Bundle;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class mm1 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final X509Certificate m138911a(@NotNull SslCertificate sslCertificate, @NotNull CertificateFactory x509CertificateFactory) {
        byte[] byteArray;
        Intrinsics.m151744j(sslCertificate, "<this>");
        Intrinsics.m151744j(x509CertificateFactory, "x509CertificateFactory");
        if (!Intrinsics.m151739e(x509CertificateFactory.getType(), AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509)) {
            x509CertificateFactory.getType();
            dl0.m135497b(new Object[0]);
            return null;
        }
        Bundle bundleSaveState = SslCertificate.saveState(sslCertificate);
        if (bundleSaveState == null || (byteArray = bundleSaveState.getByteArray("x509-certificate")) == null) {
            return null;
        }
        try {
            Certificate certificateGenerateCertificate = x509CertificateFactory.generateCertificate(new ByteArrayInputStream(byteArray));
            if (certificateGenerateCertificate instanceof X509Certificate) {
                return (X509Certificate) certificateGenerateCertificate;
            }
            return null;
        } catch (CertificateException unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }
}
