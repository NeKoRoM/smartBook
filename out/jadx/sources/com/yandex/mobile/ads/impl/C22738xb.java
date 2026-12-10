package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xb */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"NewApi"})
@SourceDebugExtension
public final class C22738xb implements pu1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xb$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        @Nullable
        /* JADX INFO: renamed from: a */
        public static C22738xb m142697a() {
            if (m142698b()) {
                return new C22738xb();
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m142698b() {
            int i3 = qb1.f157239c;
            return Intrinsics.m151739e("Dalvik", System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT >= 29;
        }
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public final void mo135346a(@NotNull SSLSocket sslSocket, @Nullable String str, @NotNull List<? extends fg1> protocols) throws IOException {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Intrinsics.m151744j(protocols, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sslSocket, true);
            SSLParameters sSLParameters = sslSocket.getSSLParameters();
            int i3 = qb1.f157239c;
            sSLParameters.setApplicationProtocols((String[]) qb1.C22308a.m140024a(protocols).toArray(new String[0]));
            sslSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e3) {
            throw new IOException("Android internal error", e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    /* JADX INFO: renamed from: a */
    public final boolean mo135347a() {
        return a.m142698b();
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    /* JADX INFO: renamed from: a */
    public final boolean mo135348a(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        return SSLSockets.isSupportedSocket(sslSocket);
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    @SuppressLint({"NewApi"})
    @Nullable
    /* JADX INFO: renamed from: b */
    public final String mo135349b(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        String applicationProtocol = sslSocket.getApplicationProtocol();
        if (applicationProtocol == null || Intrinsics.m151739e(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }
}
