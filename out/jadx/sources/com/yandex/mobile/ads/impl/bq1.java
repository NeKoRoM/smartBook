package com.yandex.mobile.ads.impl;

import android.util.Log;
import java.io.IOException;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class bq1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22779xs f150586a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Lazy f150587b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private KeyStore f150588c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private X509TrustManager f150589d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Object f150590e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bq1$a */
    static final class C21360a extends Lambda implements Function0<X509TrustManager> {

        /* JADX INFO: renamed from: b */
        public static final C21360a f150591b = new C21360a();

        C21360a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            X509TrustManager x509TrustManagerM134666a = c02.m134666a((KeyStore) null);
            if (x509TrustManagerM134666a != null) {
                return x509TrustManagerM134666a;
            }
            throw new IllegalArgumentException("Failed to create default TrustManager");
        }
    }

    public bq1(@NotNull InterfaceC22779xs customCertificatesProvider) {
        Intrinsics.m151744j(customCertificatesProvider, "customCertificatesProvider");
        this.f150586a = customCertificatesProvider;
        this.f150587b = LazyKt.m150666b(C21360a.f150591b);
        this.f150590e = new Object();
    }

    /* JADX INFO: renamed from: a */
    private final void m134552a() {
        KeyStore keyStore;
        m134554b();
        m134554b();
        if (this.f150588c == null) {
            int i3 = c02.f150709b;
            KeyStore keyStore2 = null;
            try {
                keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                try {
                    keyStore.load(null);
                } catch (IOException unused) {
                }
            } catch (GeneralSecurityException unused2) {
                keyStore = null;
            }
            if (keyStore == null) {
                Log.w("SdkTrustManager", "Custom KeyStore is null, failed to add certs");
            } else {
                byte[][] bArrMo137043a = this.f150586a.mo137043a();
                ArrayList arrayList = new ArrayList();
                for (byte[] bArr : bArrMo137043a) {
                    X509Certificate x509CertificateM134665a = c02.m134665a(bArr);
                    if (x509CertificateM134665a != null) {
                        arrayList.add(x509CertificateM134665a);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m134553a(keyStore, (X509Certificate) it.next());
                }
                keyStore2 = keyStore;
            }
            this.f150588c = keyStore2;
        }
        m134554b();
        if (this.f150589d == null) {
            m134554b();
            if (this.f150588c != null) {
                m134554b();
                this.f150589d = c02.m134666a(this.f150588c);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m134553a(KeyStore keyStore, X509Certificate x509Certificate) {
        try {
            keyStore.setCertificateEntry("custom_cert_" + keyStore.size(), x509Certificate);
        } catch (KeyStoreException e3) {
            Log.w("SdkTrustManager", "Failed to store certificate", e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m134554b() {
        if (!Thread.holdsLock(this.f150590e)) {
            throw new IllegalStateException("Operation should be performed under lock");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134555a(@Nullable X509Certificate[] x509CertificateArr, @Nullable String str) throws CertificateException {
        ((X509TrustManager) this.f150587b.getValue()).checkClientTrusted(x509CertificateArr, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m134556a(@Nullable X509Certificate[] x509CertificateArr, @Nullable String str, @Nullable Socket socket) throws CertificateException {
        if (c02.m134667a()) {
            C22052mc.m138828a((X509TrustManager) this.f150587b.getValue(), x509CertificateArr, str, socket);
        } else {
            ((X509TrustManager) this.f150587b.getValue()).checkClientTrusted(x509CertificateArr, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134557a(@Nullable X509Certificate[] x509CertificateArr, @Nullable String str, @Nullable SSLEngine sSLEngine) throws CertificateException {
        if (c02.m134667a()) {
            C22052mc.m138829a((X509TrustManager) this.f150587b.getValue(), x509CertificateArr, str, sSLEngine);
        } else {
            ((X509TrustManager) this.f150587b.getValue()).checkClientTrusted(x509CertificateArr, str);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m134558b(@Nullable X509Certificate[] x509CertificateArr, @Nullable String str) throws CertificateException {
        Unit unit;
        try {
            ((X509TrustManager) this.f150587b.getValue()).checkServerTrusted(x509CertificateArr, str);
        } catch (CertificateException e3) {
            synchronized (this.f150590e) {
                try {
                    m134552a();
                    m134554b();
                    X509TrustManager x509TrustManager = this.f150589d;
                    if (x509TrustManager != null) {
                        x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                        unit = Unit.f175455a;
                    } else {
                        unit = null;
                    }
                    if (unit != null) {
                        Unit unit2 = Unit.f175455a;
                    } else {
                        Log.w("SdkTrustManager", "Custom TrustManager is null");
                        throw e3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m134559b(@Nullable X509Certificate[] x509CertificateArr, @Nullable String str, @Nullable Socket socket) throws CertificateException {
        Unit unit;
        try {
            X509TrustManager x509TrustManager = (X509TrustManager) this.f150587b.getValue();
            if (c02.m134667a()) {
                C22052mc.m138830b(x509TrustManager, x509CertificateArr, str, socket);
            } else {
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
            }
        } catch (CertificateException e3) {
            synchronized (this.f150590e) {
                try {
                    m134552a();
                    m134554b();
                    X509TrustManager x509TrustManager2 = this.f150589d;
                    if (x509TrustManager2 != null) {
                        if (c02.m134667a()) {
                            C22052mc.m138830b(x509TrustManager2, x509CertificateArr, str, socket);
                        } else {
                            x509TrustManager2.checkServerTrusted(x509CertificateArr, str);
                        }
                        unit = Unit.f175455a;
                    } else {
                        unit = null;
                    }
                    if (unit != null) {
                        Unit unit2 = Unit.f175455a;
                    } else {
                        Log.w("SdkTrustManager", "Custom TrustManager is null");
                        throw e3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m134560b(@Nullable X509Certificate[] x509CertificateArr, @Nullable String str, @Nullable SSLEngine sSLEngine) throws CertificateException {
        Unit unit;
        try {
            X509TrustManager x509TrustManager = (X509TrustManager) this.f150587b.getValue();
            if (c02.m134667a()) {
                C22052mc.m138831b(x509TrustManager, x509CertificateArr, str, sSLEngine);
            } else {
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
            }
        } catch (CertificateException e3) {
            synchronized (this.f150590e) {
                try {
                    m134552a();
                    m134554b();
                    X509TrustManager x509TrustManager2 = this.f150589d;
                    if (x509TrustManager2 != null) {
                        if (c02.m134667a()) {
                            C22052mc.m138831b(x509TrustManager2, x509CertificateArr, str, sSLEngine);
                        } else {
                            x509TrustManager2.checkServerTrusted(x509CertificateArr, str);
                        }
                        unit = Unit.f175455a;
                    } else {
                        unit = null;
                    }
                    if (unit != null) {
                        Unit unit2 = Unit.f175455a;
                    } else {
                        Log.w("SdkTrustManager", "Custom TrustManager is null");
                        throw e3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final X509Certificate[] m134561c() {
        X509Certificate[] acceptedIssuers = ((X509TrustManager) this.f150587b.getValue()).getAcceptedIssuers();
        Intrinsics.m151743i(acceptedIssuers, "getAcceptedIssuers(...)");
        return acceptedIssuers;
    }
}
