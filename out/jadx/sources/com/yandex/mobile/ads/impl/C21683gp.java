package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21683gp {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C21622fp> f152875a;

    /* JADX INFO: renamed from: b */
    private int f152876b;

    /* JADX INFO: renamed from: c */
    private boolean f152877c;

    /* JADX INFO: renamed from: d */
    private boolean f152878d;

    public C21683gp(@NotNull List<C21622fp> connectionSpecs) {
        Intrinsics.m151744j(connectionSpecs, "connectionSpecs");
        this.f152875a = connectionSpecs;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21622fp m136776a(@NotNull SSLSocket sslSocket) throws IOException {
        boolean z2;
        C21622fp c21622fp;
        Intrinsics.m151744j(sslSocket, "sslSocket");
        int i3 = this.f152876b;
        int size = this.f152875a.size();
        while (true) {
            z2 = true;
            if (i3 >= size) {
                c21622fp = null;
                break;
            }
            c21622fp = this.f152875a.get(i3);
            if (c21622fp.m136257a(sslSocket)) {
                this.f152876b = i3 + 1;
                break;
            }
            i3++;
        }
        if (c21622fp != null) {
            int size2 = this.f152875a.size();
            for (int i4 = this.f152876b; i4 < size2; i4++) {
                if (this.f152875a.get(i4).m136257a(sslSocket)) {
                    this.f152877c = z2;
                    c21622fp.m136255a(sslSocket, this.f152878d);
                    return c21622fp;
                }
            }
            z2 = false;
            this.f152877c = z2;
            c21622fp.m136255a(sslSocket, this.f152878d);
            return c21622fp;
        }
        boolean z3 = this.f152878d;
        List<C21622fp> list = this.f152875a;
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        Intrinsics.m151741g(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        Intrinsics.m151743i(string, "toString(...)");
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + z3 + ", modes=" + list + ", supported protocols=" + string);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m136777a(@NotNull IOException e3) {
        Intrinsics.m151744j(e3, "e");
        this.f152878d = true;
        return (!this.f152877c || (e3 instanceof ProtocolException) || (e3 instanceof InterruptedIOException) || ((e3 instanceof SSLHandshakeException) && (e3.getCause() instanceof CertificateException)) || (e3 instanceof SSLPeerUnverifiedException) || !(e3 instanceof SSLException)) ? false : true;
    }
}
