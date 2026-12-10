package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class qb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static volatile qb1 f157237a;

    /* JADX INFO: renamed from: b */
    private static final Logger f157238b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f157239c = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qb1$a */
    /* JADX INFO: loaded from: classes6.dex */
    @SourceDebugExtension
    public static final class C22308a {
        private C22308a() {
        }

        public /* synthetic */ C22308a(int i3) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static qb1 m140023a() {
            return qb1.f157237a;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static ArrayList m140024a(@NotNull List protocols) {
            Intrinsics.m151744j(protocols, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((fg1) obj) != fg1.f152391d) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((fg1) it.next()).toString());
            }
            return arrayList2;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m140025b() {
            return Intrinsics.m151739e("Dalvik", System.getProperty("java.vm.name"));
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public static byte[] m140026b(@NotNull List protocols) {
            Intrinsics.m151744j(protocols, "protocols");
            Buffer buffer = new Buffer();
            for (String str : m140024a(protocols)) {
                buffer.writeByte(str.length());
                buffer.writeUtf8(str);
            }
            return buffer.readByteArray();
        }
    }

    static {
        qb1 bm0Var;
        qb1 qb1VarM134028a;
        if (Intrinsics.m151739e("Dalvik", System.getProperty("java.vm.name"))) {
            C22883zb.m143535a();
            qb1VarM134028a = C22681wb.f160469e ? new C22681wb() : null;
            if (qb1VarM134028a == null) {
                bm0Var = C21323bc.f150305f ? new C21323bc() : null;
                Intrinsics.m151741g(bm0Var);
                qb1VarM134028a = bm0Var;
            }
        } else {
            bm0Var = bm0.f150478d ? new bm0() : null;
            if (bm0Var != null) {
                qb1VarM134028a = bm0Var;
            } else {
                qb1VarM134028a = am0.C21284b.m134028a();
                if (qb1VarM134028a == null) {
                    qb1VarM134028a = new qb1();
                }
            }
        }
        f157237a = qb1VarM134028a;
        f157238b = Logger.getLogger(k81.class.getName());
    }

    /* JADX INFO: renamed from: a */
    public static void m140020a(int i3, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.m151744j(message, "message");
        f157238b.log(i3 == 5 ? Level.WARNING : Level.INFO, message, th);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static SSLSocketFactory m140021c(@NotNull X509TrustManager trustManager) {
        Intrinsics.m151744j(trustManager, "trustManager");
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            Intrinsics.m151743i(sSLContext, "getInstance(...)");
            sSLContext.init(null, new TrustManager[]{trustManager}, null);
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            Intrinsics.m151743i(socketFactory, "getSocketFactory(...)");
            return socketFactory;
        } catch (GeneralSecurityException e3) {
            throw new AssertionError("No System TLS: " + e3, e3);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static X509TrustManager m140022c() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        Intrinsics.m151741g(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                Intrinsics.m151742h(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        Intrinsics.m151743i(string, "toString(...)");
        throw new IllegalStateException(("Unexpected default trust managers: " + string).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public AbstractC22898zl mo134308a(@NotNull X509TrustManager trustManager) {
        Intrinsics.m151744j(trustManager, "trustManager");
        return new C22560ui(mo134312b(trustManager));
    }

    /* JADX INFO: renamed from: a */
    public void mo134309a(@Nullable Object obj, @NotNull String message) {
        Intrinsics.m151744j(message, "message");
        if (obj == null) {
            message = message + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        m140020a(5, message, (Throwable) obj);
    }

    /* JADX INFO: renamed from: a */
    public void mo134310a(@NotNull Socket socket, @NotNull InetSocketAddress address, int i3) throws IOException {
        Intrinsics.m151744j(socket, "socket");
        Intrinsics.m151744j(address, "address");
        socket.connect(address, i3);
    }

    /* JADX INFO: renamed from: a */
    public void mo134023a(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
    }

    /* JADX INFO: renamed from: a */
    public void mo134024a(@NotNull SSLSocket sslSocket, @Nullable String str, @NotNull List<fg1> protocols) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Intrinsics.m151744j(protocols, "protocols");
    }

    /* JADX INFO: renamed from: a */
    public boolean mo134311a(@NotNull String hostname) {
        Intrinsics.m151744j(hostname, "hostname");
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public b02 mo134312b(@NotNull X509TrustManager trustManager) {
        Intrinsics.m151744j(trustManager, "trustManager");
        X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        Intrinsics.m151743i(acceptedIssuers, "getAcceptedIssuers(...)");
        return new C22696wi((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo134313b() {
        Intrinsics.m151744j("response.body().close()", "closer");
        if (f157238b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public String mo134025b(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        return null;
    }

    @NotNull
    public final String toString() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.m151743i(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}
