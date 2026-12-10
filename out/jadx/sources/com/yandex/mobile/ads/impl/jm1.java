package com.yandex.mobile.ads.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class jm1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22620v9 f154241a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hm1 f154242b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21803il f154243c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final i20 f154244d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private List<? extends Proxy> f154245e;

    /* JADX INFO: renamed from: f */
    private int f154246f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private List<? extends InetSocketAddress> f154247g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final ArrayList f154248h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jm1$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C21876a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static String m137802a(@NotNull InetSocketAddress inetSocketAddress) {
            Intrinsics.m151744j(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                Intrinsics.m151743i(hostName, "getHostName(...)");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            Intrinsics.m151743i(hostAddress, "getHostAddress(...)");
            return hostAddress;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jm1$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C21877b {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final List<gm1> f154249a;

        /* JADX INFO: renamed from: b */
        private int f154250b;

        public C21877b(@NotNull ArrayList routes) {
            Intrinsics.m151744j(routes, "routes");
            this.f154249a = routes;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final List<gm1> m137803a() {
            return this.f154249a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m137804b() {
            return this.f154250b < this.f154249a.size();
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final gm1 m137805c() {
            if (!m137804b()) {
                throw new NoSuchElementException();
            }
            List<gm1> list = this.f154249a;
            int i3 = this.f154250b;
            this.f154250b = i3 + 1;
            return list.get(i3);
        }
    }

    public jm1(@NotNull C22620v9 address, @NotNull hm1 routeDatabase, @NotNull oh1 call, @NotNull i20 eventListener) {
        Intrinsics.m151744j(address, "address");
        Intrinsics.m151744j(routeDatabase, "routeDatabase");
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(eventListener, "eventListener");
        this.f154241a = address;
        this.f154242b = routeDatabase;
        this.f154243c = call;
        this.f154244d = eventListener;
        this.f154245e = CollectionsKt.m151042n();
        this.f154247g = CollectionsKt.m151042n();
        this.f154248h = new ArrayList();
        m137797a(address.m141964k(), address.m141959f());
    }

    /* JADX INFO: renamed from: a */
    private final void m137797a(be0 url, Proxy proxy) {
        List<? extends Proxy> proxies;
        i20 i20Var = this.f154244d;
        InterfaceC21803il call = this.f154243c;
        i20Var.getClass();
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(url, "url");
        if (proxy != null) {
            proxies = CollectionsKt.m151033e(proxy);
        } else {
            URI uriM134371l = url.m134371l();
            if (uriM134371l.getHost() == null) {
                proxies = v12.m141841a(Proxy.NO_PROXY);
            } else {
                List<Proxy> listSelect = this.f154241a.m141961h().select(uriM134371l);
                if (listSelect == null || listSelect.isEmpty()) {
                    proxies = v12.m141841a(Proxy.NO_PROXY);
                } else {
                    Intrinsics.m151741g(listSelect);
                    proxies = v12.m141854b(listSelect);
                }
            }
        }
        this.f154245e = proxies;
        this.f154246f = 0;
        i20 i20Var2 = this.f154244d;
        InterfaceC21803il call2 = this.f154243c;
        i20Var2.getClass();
        Intrinsics.m151744j(call2, "call");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(proxies, "proxies");
    }

    /* JADX INFO: renamed from: a */
    private final void m137798a(Proxy proxy) throws IOException {
        String strM134366g;
        int iM134368i;
        ArrayList arrayList = new ArrayList();
        this.f154247g = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strM134366g = this.f154241a.m141964k().m134366g();
            iM134368i = this.f154241a.m141964k().m134368i();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
            }
            Intrinsics.m151741g(socketAddressAddress);
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strM134366g = C21876a.m137802a(inetSocketAddress);
            iM134368i = inetSocketAddress.getPort();
        }
        if (1 > iM134368i || iM134368i >= 65536) {
            throw new SocketException("No route to " + strM134366g + StringUtils.PROCESS_POSTFIX_DELIMITER + iM134368i + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strM134366g, iM134368i));
            return;
        }
        i20 i20Var = this.f154244d;
        InterfaceC21803il interfaceC21803il = this.f154243c;
        i20Var.getClass();
        i20.m137192a(interfaceC21803il, strM134366g);
        List<InetAddress> listMo140212a = this.f154241a.m141956c().mo140212a(strM134366g);
        if (listMo140212a.isEmpty()) {
            throw new UnknownHostException(this.f154241a.m141956c() + " returned no addresses for " + strM134366g);
        }
        i20 i20Var2 = this.f154244d;
        InterfaceC21803il interfaceC21803il2 = this.f154243c;
        i20Var2.getClass();
        i20.m137193a(interfaceC21803il2, strM134366g, listMo140212a);
        Iterator<InetAddress> it = listMo140212a.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress(it.next(), iM134368i));
        }
    }

    /* JADX INFO: renamed from: c */
    private final Proxy m137799c() throws IOException {
        if (this.f154246f < this.f154245e.size()) {
            List<? extends Proxy> list = this.f154245e;
            int i3 = this.f154246f;
            this.f154246f = i3 + 1;
            Proxy proxy = list.get(i3);
            m137798a(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f154241a.m141964k().m134366g() + "; exhausted proxy configurations: " + this.f154245e);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m137800a() {
        return this.f154246f < this.f154245e.size() || !this.f154248h.isEmpty();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21877b m137801b() throws IOException {
        if (!m137800a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.f154246f < this.f154245e.size()) {
            Proxy proxyM137799c = m137799c();
            Iterator<? extends InetSocketAddress> it = this.f154247g.iterator();
            while (it.hasNext()) {
                gm1 gm1Var = new gm1(this.f154241a, proxyM137799c, it.next());
                if (this.f154242b.m137062c(gm1Var)) {
                    this.f154248h.add(gm1Var);
                } else {
                    arrayList.add(gm1Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            CollectionsKt.m151060E(arrayList, this.f154248h);
            this.f154248h.clear();
        }
        return new C21877b(arrayList);
    }
}
