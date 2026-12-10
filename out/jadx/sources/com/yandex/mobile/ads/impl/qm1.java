package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class qm1 implements pm1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wp1 f157352a;

    public qm1(@NotNull wp1 sdkSettings) {
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        this.f157352a = sdkSettings;
    }

    @Override // com.yandex.mobile.ads.impl.pm1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final SSLSocketFactory mo139842a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        un1 un1VarM142488a = this.f157352a.m142488a(context);
        Intrinsics.m151744j(context, "context");
        tn1 customCertificatesProvider = new tn1(context);
        if (un1VarM142488a != null && un1VarM142488a.m141521Z()) {
            Intrinsics.m151744j(customCertificatesProvider, "customCertificatesProvider");
            aq1 trustManager = zm0.m143594a(customCertificatesProvider);
            Intrinsics.m151744j(trustManager, "trustManager");
            SSLSocketFactory socketFactory = new nm1(trustManager).m139194a().getSocketFactory();
            Intrinsics.m151743i(socketFactory, "getSocketFactory(...)");
            return socketFactory;
        }
        if (C21915k9.m138103a(21)) {
            int i3 = xd1.f160852b;
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLSv1");
                try {
                    sSLContext.init(null, null, null);
                } catch (KeyManagementException e3) {
                    dl0.m135497b(e3.getMessage());
                }
                SSLSocketFactory socketFactory2 = sSLContext.getSocketFactory();
                Intrinsics.m151743i(socketFactory2, "getSocketFactory(...)");
                return new xd1(socketFactory2);
            } catch (NoSuchAlgorithmException e4) {
                dl0.m135497b("TLSv1", e4.getMessage());
            }
        }
        return null;
    }
}
