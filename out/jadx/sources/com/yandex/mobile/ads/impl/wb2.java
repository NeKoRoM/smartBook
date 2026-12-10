package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Build;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class wb2 implements vb2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Lazy f160481a = LazyKt.m150666b(C22683a.f160482b);

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wb2$a */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C22683a extends Lambda implements Function0<CertificateFactory> {

        /* JADX INFO: renamed from: b */
        public static final C22683a f160482b = new C22683a();

        C22683a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
        }
    }

    @Override // com.yandex.mobile.ads.impl.vb2
    /* JADX INFO: renamed from: a */
    public final boolean mo141974a(@NotNull Context context, @NotNull SslError sslError) {
        X509Certificate x509CertificateM138911a;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sslError, "sslError");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        if (un1VarM142488a == null || !un1VarM142488a.m141521Z()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            x509CertificateM138911a = sslError.getCertificate().getX509Certificate();
        } else {
            SslCertificate certificate = sslError.getCertificate();
            Intrinsics.m151743i(certificate, "getCertificate(...)");
            Object value = this.f160481a.getValue();
            Intrinsics.m151743i(value, "getValue(...)");
            x509CertificateM138911a = mm1.m138911a(certificate, (CertificateFactory) value);
        }
        if (x509CertificateM138911a == null) {
            return false;
        }
        Intrinsics.m151744j(context, "context");
        try {
            zm0.m143594a(new tn1(context)).checkServerTrusted(new X509Certificate[]{x509CertificateM138911a}, "RSA");
            return true;
        } catch (Exception unused) {
            Object[] args = new Object[0];
            int i4 = dl0.f151601b;
            Intrinsics.m151744j(args, "args");
            return false;
        }
    }
}
