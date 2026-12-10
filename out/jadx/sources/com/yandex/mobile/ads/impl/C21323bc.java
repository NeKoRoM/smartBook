package com.yandex.mobile.ads.impl;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bc */
/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class C21323bc extends qb1 {

    /* JADX INFO: renamed from: f */
    private static final boolean f150305f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f150306g = 0;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ArrayList f150307d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22137nn f150308e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bc$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a implements b02 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final X509TrustManager f150309a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final Method f150310b;

        public a(@NotNull X509TrustManager trustManager, @NotNull Method findByIssuerAndSignatureMethod) {
            Intrinsics.m151744j(trustManager, "trustManager");
            Intrinsics.m151744j(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            this.f150309a = trustManager;
            this.f150310b = findByIssuerAndSignatureMethod;
        }

        @Override // com.yandex.mobile.ads.impl.b02
        @Nullable
        /* JADX INFO: renamed from: a */
        public final X509Certificate mo134145a(@NotNull X509Certificate cert) {
            Intrinsics.m151744j(cert, "cert");
            try {
                Object objInvoke = this.f150310b.invoke(this.f150309a, cert);
                Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
                return ((TrustAnchor) objInvoke).getTrustedCert();
            } catch (IllegalAccessException e3) {
                throw new AssertionError("unable to get issues and signature", e3);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f150309a, aVar.f150309a) && Intrinsics.m151739e(this.f150310b, aVar.f150310b);
        }

        public final int hashCode() {
            return this.f150310b.hashCode() + (this.f150309a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f150309a + ", findByIssuerAndSignatureMethod=" + this.f150310b + ")";
        }
    }

    static {
        f150305f = qb1.C22308a.m140025b() && Build.VERSION.SDK_INT < 30;
    }

    public C21323bc() {
        int i3 = lv1.f155240h;
        lv1 lv1VarM138662a = lv1.C22024a.m138662a("com.android.org.conscrypt");
        int i4 = C21462dc.f151410g;
        List listS = CollectionsKt.m151047s(lv1VarM138662a, new C21574ey(C21462dc.a.m135350a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (((pu1) obj).mo135347a()) {
                arrayList.add(obj);
            }
        }
        this.f150307d = arrayList;
        this.f150308e = C22137nn.a.m139198a();
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final AbstractC22898zl mo134308a(@NotNull X509TrustManager trustManager) {
        Intrinsics.m151744j(trustManager, "trustManager");
        C22824yb c22824ybM143134a = C22824yb.a.m143134a(trustManager);
        if (c22824ybM143134a != null) {
            return c22824ybM143134a;
        }
        Intrinsics.m151744j(trustManager, "trustManager");
        return new C22560ui(mo134312b(trustManager));
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    /* JADX INFO: renamed from: a */
    public final void mo134309a(@Nullable Object obj, @NotNull String message) {
        Intrinsics.m151744j(message, "message");
        if (this.f150308e.m139197a(obj)) {
            return;
        }
        qb1.m140020a(5, message, (Throwable) null);
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    /* JADX INFO: renamed from: a */
    public final void mo134310a(@NotNull Socket socket, @NotNull InetSocketAddress address, int i3) throws IOException {
        Intrinsics.m151744j(socket, "socket");
        Intrinsics.m151744j(address, "address");
        try {
            socket.connect(address, i3);
        } catch (ClassCastException e3) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e3;
            }
            throw new IOException("Exception in connect", e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    /* JADX INFO: renamed from: a */
    public final void mo134024a(@NotNull SSLSocket sslSocket, @Nullable String str, @NotNull List<fg1> protocols) {
        Object next;
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Intrinsics.m151744j(protocols, "protocols");
        Iterator it = this.f150307d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((pu1) next).mo135348a(sslSocket));
        pu1 pu1Var = (pu1) next;
        if (pu1Var != null) {
            pu1Var.mo135346a(sslSocket, str, protocols);
        }
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    /* JADX INFO: renamed from: a */
    public final boolean mo134311a(@NotNull String hostname) {
        Intrinsics.m151744j(hostname, "hostname");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
        }
        if (i3 >= 23) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        }
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    @NotNull
    /* JADX INFO: renamed from: b */
    public final b02 mo134312b(@NotNull X509TrustManager trustManager) {
        Intrinsics.m151744j(trustManager, "trustManager");
        try {
            Method declaredMethod = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            Intrinsics.m151741g(declaredMethod);
            return new a(trustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo134312b(trustManager);
        }
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final Object mo134313b() {
        Intrinsics.m151744j("response.body().close()", "closer");
        return this.f150308e.m139196a();
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final String mo134025b(@NotNull SSLSocket sslSocket) {
        Object next;
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Iterator it = this.f150307d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((pu1) next).mo135348a(sslSocket));
        pu1 pu1Var = (pu1) next;
        if (pu1Var != null) {
            return pu1Var.mo135349b(sslSocket);
        }
        return null;
    }
}
