package com.yandex.mobile.ads.impl;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class am0 extends qb1 {

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Method f149997d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Method f149998e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final Method f149999f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final Class<?> f150000g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final Class<?> f150001h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.am0$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class C21283a implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final List<String> f150002a;

        /* JADX INFO: renamed from: b */
        private boolean f150003b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private String f150004c;

        public C21283a(@NotNull ArrayList protocols) {
            Intrinsics.m151744j(protocols, "protocols");
            this.f150002a = protocols;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m134026a() {
            return this.f150004c;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m134027b() {
            return this.f150003b;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public final Object invoke(@NotNull Object proxy, @NotNull Method method, @Nullable Object[] objArr) throws Throwable {
            Intrinsics.m151744j(proxy, "proxy");
            Intrinsics.m151744j(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (Intrinsics.m151739e(name, "supports") && Intrinsics.m151739e(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (Intrinsics.m151739e(name, "unsupported") && Intrinsics.m151739e(Void.TYPE, returnType)) {
                this.f150003b = true;
                return null;
            }
            if (Intrinsics.m151739e(name, "protocols") && objArr.length == 0) {
                return this.f150002a;
            }
            if ((Intrinsics.m151739e(name, "selectProtocol") || Intrinsics.m151739e(name, "select")) && Intrinsics.m151739e(String.class, returnType) && objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof List) {
                    Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list = (List) obj;
                    int size = list.size();
                    if (size >= 0) {
                        int i3 = 0;
                        while (true) {
                            Object obj2 = list.get(i3);
                            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            if (this.f150002a.contains(str)) {
                                this.f150004c = str;
                                return str;
                            }
                            if (i3 != size) {
                                i3++;
                            }
                        }
                    }
                    String str2 = this.f150002a.get(0);
                    this.f150004c = str2;
                    return str2;
                }
            }
            if ((!Intrinsics.m151739e(name, "protocolSelected") && !Intrinsics.m151739e(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj3 = objArr[0];
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type kotlin.String");
            this.f150004c = (String) obj3;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.am0$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C21284b {
        @Nullable
        /* JADX INFO: renamed from: a */
        public static am0 m134028a() {
            String property = System.getProperty("java.specification.version", "unknown");
            try {
                Intrinsics.m151741g(property);
                if (Integer.parseInt(property) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                Method method = cls.getMethod("put", SSLSocket.class, cls2);
                Method method2 = cls.getMethod("get", SSLSocket.class);
                Method method3 = cls.getMethod("remove", SSLSocket.class);
                Intrinsics.m151741g(method);
                Intrinsics.m151741g(method2);
                Intrinsics.m151741g(method3);
                Intrinsics.m151741g(cls3);
                Intrinsics.m151741g(cls4);
                return new am0(method, method2, method3, cls3, cls4);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }
    }

    public am0(@NotNull Method putMethod, @NotNull Method getMethod, @NotNull Method removeMethod, @NotNull Class<?> clientProviderClass, @NotNull Class<?> serverProviderClass) {
        Intrinsics.m151744j(putMethod, "putMethod");
        Intrinsics.m151744j(getMethod, "getMethod");
        Intrinsics.m151744j(removeMethod, "removeMethod");
        Intrinsics.m151744j(clientProviderClass, "clientProviderClass");
        Intrinsics.m151744j(serverProviderClass, "serverProviderClass");
        this.f149997d = putMethod;
        this.f149998e = getMethod;
        this.f149999f = removeMethod;
        this.f150000g = clientProviderClass;
        this.f150001h = serverProviderClass;
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    /* JADX INFO: renamed from: a */
    public final void mo134023a(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        try {
            this.f149999f.invoke(null, sslSocket);
        } catch (IllegalAccessException e3) {
            throw new AssertionError("failed to remove ALPN", e3);
        } catch (InvocationTargetException e4) {
            throw new AssertionError("failed to remove ALPN", e4);
        }
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    /* JADX INFO: renamed from: a */
    public final void mo134024a(@NotNull SSLSocket sslSocket, @Nullable String str, @NotNull List<? extends fg1> protocols) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        Intrinsics.m151744j(protocols, "protocols");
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
        try {
            this.f149997d.invoke(null, sslSocket, Proxy.newProxyInstance(qb1.class.getClassLoader(), new Class[]{this.f150000g, this.f150001h}, new C21283a(arrayList2)));
        } catch (IllegalAccessException e3) {
            throw new AssertionError("failed to set ALPN", e3);
        } catch (InvocationTargetException e4) {
            throw new AssertionError("failed to set ALPN", e4);
        }
    }

    @Override // com.yandex.mobile.ads.impl.qb1
    @Nullable
    /* JADX INFO: renamed from: b */
    public final String mo134025b(@NotNull SSLSocket sslSocket) {
        Intrinsics.m151744j(sslSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f149998e.invoke(null, sslSocket));
            Intrinsics.m151742h(invocationHandler, "null cannot be cast to non-null type com.monetization.ads.embedded.okhttp.src.main.kotlin.okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            C21283a c21283a = (C21283a) invocationHandler;
            if (!c21283a.m134027b() && c21283a.m134026a() == null) {
                qb1.m140020a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            }
            if (c21283a.m134027b()) {
                return null;
            }
            return c21283a.m134026a();
        } catch (IllegalAccessException e3) {
            throw new AssertionError("failed to get ALPN selected protocol", e3);
        } catch (InvocationTargetException e4) {
            throw new AssertionError("failed to get ALPN selected protocol", e4);
        }
    }
}
