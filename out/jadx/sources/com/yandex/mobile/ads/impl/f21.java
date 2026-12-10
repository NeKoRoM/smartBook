package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f21 implements o61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final fz0 f152263a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private a21 f152264b;

    @JvmOverloads
    public f21(@NotNull fz0 nativeAd, @Nullable a21 a21Var) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        this.f152263a = nativeAd;
        this.f152264b = a21Var;
    }

    @Override // com.yandex.mobile.ads.impl.o61
    /* JADX INFO: renamed from: a */
    public final void mo135987a() {
        a21 a21Var = this.f152264b;
        if (a21Var != null) {
            for (C22061me<?> c22061me : this.f152263a.m136491b()) {
                InterfaceC22126ne<?> interfaceC22126neM133692a = a21Var.m133692a(c22061me);
                if (interfaceC22126neM133692a instanceof InterfaceC21631fy) {
                    ((InterfaceC21631fy) interfaceC22126neM133692a).mo136485b(c22061me.m138847d());
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.o61
    /* JADX INFO: renamed from: a */
    public final void mo135988a(@NotNull a21 nativeAdViewAdapter) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        nativeAdViewAdapter.m133693a();
    }

    @Override // com.yandex.mobile.ads.impl.o61
    /* JADX INFO: renamed from: a */
    public final void mo135989a(@NotNull a21 nativeAdViewAdapter, @NotNull C22453sm clickListenerConfigurator) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(clickListenerConfigurator, "clickListenerConfigurator");
        this.f152264b = nativeAdViewAdapter;
        C22047m9 c22047m9 = new C22047m9(nativeAdViewAdapter, clickListenerConfigurator, this.f152263a.m136494e(), new u92());
        for (C22061me<?> c22061me : this.f152263a.m136491b()) {
            InterfaceC22126ne<?> interfaceC22126neM133692a = nativeAdViewAdapter.m133692a(c22061me);
            if (!(interfaceC22126neM133692a instanceof InterfaceC22126ne)) {
                interfaceC22126neM133692a = null;
            }
            if (interfaceC22126neM133692a != null) {
                interfaceC22126neM133692a.mo137575c(c22061me.m138847d());
                Intrinsics.m151742h(c22061me, "null cannot be cast to non-null type com.monetization.ads.network.model.Asset<kotlin.Any?>");
                interfaceC22126neM133692a.mo137571a(c22061me, c22047m9);
            }
        }
    }
}
