package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public abstract class i20 {

    /* JADX INFO: renamed from: a */
    @JvmField
    @NotNull
    public static final C21765a f153435a = new C21765a();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i20$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C21765a extends i20 {
        C21765a() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i20$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface InterfaceC21766b {
        @NotNull
        /* JADX INFO: renamed from: a */
        i20 mo134633a(@NotNull InterfaceC21803il interfaceC21803il);
    }

    /* JADX INFO: renamed from: a */
    public static void m137189a(@NotNull InterfaceC21803il call) {
        Intrinsics.m151744j(call, "call");
    }

    /* JADX INFO: renamed from: a */
    public static void m137190a(@NotNull InterfaceC21803il call, @NotNull ph1 connection) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(connection, "connection");
    }

    /* JADX INFO: renamed from: a */
    public static void m137191a(@NotNull InterfaceC21803il call, @NotNull IOException ioe) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(ioe, "ioe");
    }

    /* JADX INFO: renamed from: a */
    public static void m137192a(@NotNull InterfaceC21803il call, @NotNull String domainName) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(domainName, "domainName");
    }

    /* JADX INFO: renamed from: a */
    public static void m137193a(@NotNull InterfaceC21803il call, @NotNull String domainName, @NotNull List inetAddressList) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(domainName, "domainName");
        Intrinsics.m151744j(inetAddressList, "inetAddressList");
    }

    /* JADX INFO: renamed from: a */
    public static void m137194a(@NotNull oh1 call) {
        Intrinsics.m151744j(call, "call");
    }

    /* JADX INFO: renamed from: a */
    public static void m137195a(@NotNull oh1 call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(inetSocketAddress, "inetSocketAddress");
        Intrinsics.m151744j(proxy, "proxy");
    }

    /* JADX INFO: renamed from: a */
    public static void m137196a(@NotNull oh1 call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @NotNull IOException ioe) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(inetSocketAddress, "inetSocketAddress");
        Intrinsics.m151744j(proxy, "proxy");
        Intrinsics.m151744j(ioe, "ioe");
    }

    /* JADX INFO: renamed from: b */
    public static void m137197b(@NotNull oh1 call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(inetSocketAddress, "inetSocketAddress");
        Intrinsics.m151744j(proxy, "proxy");
    }
}
