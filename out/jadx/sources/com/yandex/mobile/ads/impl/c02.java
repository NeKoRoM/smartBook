package com.yandex.mobile.ads.impl;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c02 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Lazy f150708a = LazyKt.m150666b(C21381a.f150710b);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f150709b = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c02$a */
    /* JADX INFO: loaded from: classes6.dex */
    static final class C21381a extends Lambda implements Function0<CertificateFactory> {

        /* JADX INFO: renamed from: b */
        public static final C21381a f150710b = new C21381a();

        C21381a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            try {
                return CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            } catch (CertificateException unused) {
                return null;
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final X509Certificate m134665a(@NotNull byte[] certBytes) {
        Intrinsics.m151744j(certBytes, "certBytes");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(certBytes);
        try {
            CertificateFactory certificateFactory = (CertificateFactory) f150708a.getValue();
            return (X509Certificate) (certificateFactory != null ? certificateFactory.generateCertificate(byteArrayInputStream) : null);
        } catch (CertificateException unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final X509TrustManager m134666a(@Nullable KeyStore keyStore) {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            Intrinsics.m151741g(trustManagers);
            ArrayList arrayList = new ArrayList();
            for (TrustManager trustManager : trustManagers) {
                if (trustManager instanceof X509TrustManager) {
                    arrayList.add(trustManager);
                }
            }
            return (X509TrustManager) CollectionsKt.m151152w0(arrayList);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    @ChecksSdkIntAtLeast
    /* JADX INFO: renamed from: a */
    public static final boolean m134667a() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
