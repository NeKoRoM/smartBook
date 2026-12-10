package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class xd1 extends SSLSocketFactory {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f160852b = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final SSLSocketFactory f160853a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xd1$a */
    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    public static final class C22741a {
        private C22741a() {
        }

        public /* synthetic */ C22741a(int i3) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static final String[] m142714a(SSLSocketFactory sSLSocketFactory) {
            int i3 = xd1.f160852b;
            String[] defaultCipherSuites = sSLSocketFactory.getDefaultCipherSuites();
            ArrayList arrayList = new ArrayList(Arrays.asList(Arrays.copyOf(defaultCipherSuites, defaultCipherSuites.length)));
            arrayList.remove("TLS_RSA_WITH_AES_128_CBC_SHA");
            arrayList.add(0, "TLS_RSA_WITH_AES_128_CBC_SHA");
            return (String[]) arrayList.toArray(new String[0]);
        }

        /* JADX INFO: renamed from: b */
        public static final String[] m142715b(SSLSocketFactory sSLSocketFactory) {
            int i3 = xd1.f160852b;
            String[] supportedCipherSuites = sSLSocketFactory.getSupportedCipherSuites();
            ArrayList arrayList = new ArrayList(Arrays.asList(Arrays.copyOf(supportedCipherSuites, supportedCipherSuites.length)));
            arrayList.remove("TLS_RSA_WITH_AES_128_CBC_SHA");
            arrayList.add(0, "TLS_RSA_WITH_AES_128_CBC_SHA");
            return (String[]) arrayList.toArray(new String[0]);
        }
    }

    public xd1(@NotNull SSLSocketFactory delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        this.f160853a = delegate;
    }

    @Override // javax.net.SocketFactory
    @NotNull
    public final Socket createSocket(@NotNull String arg0, int i3) throws IOException {
        Intrinsics.m151744j(arg0, "arg0");
        Socket socketCreateSocket = this.f160853a.createSocket(arg0, i3);
        String[] strArrM142714a = C22741a.m142714a(this.f160853a);
        Intrinsics.m151742h(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
        ((SSLSocket) socketCreateSocket).setEnabledCipherSuites(strArrM142714a);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    @NotNull
    public final Socket createSocket(@NotNull String arg0, int i3, @NotNull InetAddress arg2, int i4) throws IOException {
        Intrinsics.m151744j(arg0, "arg0");
        Intrinsics.m151744j(arg2, "arg2");
        Socket socketCreateSocket = this.f160853a.createSocket(arg0, i3, arg2, i4);
        String[] strArrM142714a = C22741a.m142714a(this.f160853a);
        Intrinsics.m151742h(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
        ((SSLSocket) socketCreateSocket).setEnabledCipherSuites(strArrM142714a);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    @NotNull
    public final Socket createSocket(@NotNull InetAddress arg0, int i3) throws IOException {
        Intrinsics.m151744j(arg0, "arg0");
        Socket socketCreateSocket = this.f160853a.createSocket(arg0, i3);
        String[] strArrM142714a = C22741a.m142714a(this.f160853a);
        Intrinsics.m151742h(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
        ((SSLSocket) socketCreateSocket).setEnabledCipherSuites(strArrM142714a);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    @NotNull
    public final Socket createSocket(@NotNull InetAddress arg0, int i3, @NotNull InetAddress arg2, int i4) throws IOException {
        Intrinsics.m151744j(arg0, "arg0");
        Intrinsics.m151744j(arg2, "arg2");
        Socket socketCreateSocket = this.f160853a.createSocket(arg0, i3, arg2, i4);
        String[] strArrM142714a = C22741a.m142714a(this.f160853a);
        Intrinsics.m151742h(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
        ((SSLSocket) socketCreateSocket).setEnabledCipherSuites(strArrM142714a);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    @NotNull
    public final Socket createSocket(@NotNull Socket arg0, @NotNull String arg1, int i3, boolean z2) throws IOException {
        Intrinsics.m151744j(arg0, "arg0");
        Intrinsics.m151744j(arg1, "arg1");
        Socket socketCreateSocket = this.f160853a.createSocket(arg0, arg1, i3, z2);
        String[] strArrM142714a = C22741a.m142714a(this.f160853a);
        Intrinsics.m151742h(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
        ((SSLSocket) socketCreateSocket).setEnabledCipherSuites(strArrM142714a);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    @NotNull
    public final String[] getDefaultCipherSuites() {
        return C22741a.m142714a(this.f160853a);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    @NotNull
    public final String[] getSupportedCipherSuites() {
        return C22741a.m142715b(this.f160853a);
    }
}
