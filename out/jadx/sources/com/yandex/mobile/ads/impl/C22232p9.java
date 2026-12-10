package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C22232p9 implements InterfaceC22304q9 {

    /* JADX INFO: renamed from: b */
    static final /* synthetic */ KProperty<Object>[] f156630b = {C22170o9.m139387a(C22232p9.class, "adViewReference", "getAdViewReference()Lcom/monetization/ads/banner/InternalAdView;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vh1 f156631a;

    public C22232p9(@NotNull zk0 adView) {
        Intrinsics.m151744j(adView, "adView");
        this.f156631a = wh1.m142438a(adView);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22304q9
    /* JADX INFO: renamed from: a */
    public final boolean mo137677a() {
        zk0 zk0Var = (zk0) this.f156631a.getValue(this, f156630b[0]);
        return zk0Var != null && w92.m142372b(zk0Var) >= 1;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22304q9
    /* JADX INFO: renamed from: b */
    public final boolean mo137678b() {
        zk0 zk0Var = (zk0) this.f156631a.getValue(this, f156630b[0]);
        return (zk0Var == null || w92.m142375d(zk0Var)) ? false : true;
    }
}
