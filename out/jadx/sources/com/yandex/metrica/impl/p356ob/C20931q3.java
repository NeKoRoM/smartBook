package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.plugins.YandexMetricaPlugins;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q3 */
/* JADX INFO: loaded from: classes10.dex */
public final class C20931q3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final YandexMetricaPlugins f148492a;

    static {
        C20442Y c20442yM131616g = C20442Y.m131616g();
        Intrinsics.m151743i(c20442yM131616g, "ClientServiceLocator.getInstance()");
        InterfaceExecutorC21005sn interfaceExecutorC21005snM131619c = c20442yM131616g.m131619c();
        Intrinsics.m151743i(interfaceExecutorC21005snM131619c, "ClientServiceLocator.get…stance().apiProxyExecutor");
        f148492a = new C20904p3(new C21052ug(interfaceExecutorC21005snM131619c));
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final YandexMetricaPlugins m132793a() {
        return f148492a;
    }
}
