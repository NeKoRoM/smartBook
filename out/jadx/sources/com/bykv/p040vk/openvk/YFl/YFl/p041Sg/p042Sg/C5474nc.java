package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.nc */
/* JADX INFO: loaded from: classes2.dex */
class C5474nc extends ProxySelector {

    /* JADX INFO: renamed from: d */
    private static final List f62163d = Collections.singletonList(Proxy.NO_PROXY);

    /* JADX INFO: renamed from: a */
    private final ProxySelector f62164a = ProxySelector.getDefault();

    /* JADX INFO: renamed from: b */
    private final String f62165b;

    /* JADX INFO: renamed from: c */
    private final int f62166c;

    private C5474nc(String str, int i3) {
        this.f62165b = str;
        this.f62166c = i3;
    }

    /* JADX INFO: renamed from: a */
    static void m55501a(String str, int i3) {
        ProxySelector.setDefault(new C5474nc(str, i3));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f62164a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List select(URI uri) {
        if (uri != null) {
            return (this.f62165b.equalsIgnoreCase(uri.getHost()) && this.f62166c == uri.getPort()) ? f62163d : this.f62164a.select(uri);
        }
        throw new IllegalArgumentException("URI can't be null");
    }
}
