package com.yandex.mobile.ads.impl;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dc */
/* JADX INFO: loaded from: classes10.dex */
public class C21462dc implements pu1 {

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final C21400cc f151409f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f151410g = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Class<? super SSLSocket> f151411a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Method f151412b;

    /* JADX INFO: renamed from: c */
    private final Method f151413c;

    /* JADX INFO: renamed from: d */
    private final Method f151414d;

    /* JADX INFO: renamed from: e */
    private final Method f151415e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dc$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(int i3) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static C21400cc m135350a() {
            return C21462dc.f151409f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static C21462dc m135352b(Class cls) {
            Class superclass = cls;
            while (!Intrinsics.m151739e(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            Intrinsics.m151741g(superclass);
            return new C21462dc(superclass);
        }
    }

    static {
        Intrinsics.m151744j("com.google.android.gms.org.conscrypt", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
        f151409f = new C21400cc();
    }

    public C21462dc(@NotNull Class<? super SSLSocket> sslSocketClass) throws NoSuchMethodException {
        Intrinsics.m151744j(sslSocketClass, "sslSocketClass");
        this.f151411a = sslSocketClass;
        Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        Intrinsics.m151743i(declaredMethod, "getDeclaredMethod(...)");
        this.f151412b = declaredMethod;
        this.f151413c = sslSocketClass.getMethod("setHostname", String.class);
        this.f151414d = sslSocketClass.getMethod("getAlpnSelectedProtocol", null);
        this.f151415e = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    /* JADX INFO: renamed from: a */
    public final void mo135346a(@NotNull SSLSocket sslSocket, @Nullable String str, @NotNull List<? extends fg1> protocols) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Intrinsics.m151744j(protocols, "protocols");
        Intrinsics.m151744j(sslSocket, "sslSocket");
        if (this.f151411a.isInstance(sslSocket)) {
            try {
                this.f151412b.invoke(sslSocket, Boolean.TRUE);
                if (str != null) {
                    this.f151413c.invoke(sslSocket, str);
                }
                Method method = this.f151415e;
                int i3 = qb1.f157239c;
                method.invoke(sslSocket, qb1.C22308a.m140026b(protocols));
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            } catch (InvocationTargetException e4) {
                throw new AssertionError(e4);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    /* JADX INFO: renamed from: a */
    public final boolean mo135347a() {
        return C21323bc.f150305f;
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    /* JADX INFO: renamed from: a */
    public final boolean mo135348a(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        return this.f151411a.isInstance(sslSocket);
    }

    @Override // com.yandex.mobile.ads.impl.pu1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final String mo135349b(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Intrinsics.m151744j(sslSocket, "sslSocket");
        if (!this.f151411a.isInstance(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f151414d.invoke(sslSocket, null);
            if (bArr == null) {
                return null;
            }
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.m151743i(UTF_8, "UTF_8");
            return new String(bArr, UTF_8);
        } catch (IllegalAccessException e3) {
            throw new AssertionError(e3);
        } catch (NullPointerException e4) {
            if (Intrinsics.m151739e(e4.getMessage(), "ssl == null")) {
                return null;
            }
            throw e4;
        } catch (InvocationTargetException e5) {
            throw new AssertionError(e5);
        }
    }
}
