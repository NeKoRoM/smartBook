package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class jt1 implements o61 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final List<C22061me<?>> f154300a;

    /* JADX WARN: Multi-variable type inference failed */
    public jt1(@Nullable List<? extends C22061me<?>> list) {
        this.f154300a = list;
    }

    @Override // com.yandex.mobile.ads.impl.o61
    /* JADX INFO: renamed from: a */
    public final void mo135987a() {
    }

    @Override // com.yandex.mobile.ads.impl.o61
    /* JADX INFO: renamed from: a */
    public final void mo135988a(@NotNull a21 nativeAdViewAdapter) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
    }

    @Override // com.yandex.mobile.ads.impl.o61
    /* JADX INFO: renamed from: a */
    public final void mo135989a(@NotNull a21 nativeAdViewAdapter, @NotNull C22453sm clickListenerConfigurator) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(clickListenerConfigurator, "clickListenerConfigurator");
        if (this.f154300a != null) {
            C21529e9 c21529e9 = new C21529e9(nativeAdViewAdapter, clickListenerConfigurator);
            for (C22061me<?> c22061me : this.f154300a) {
                InterfaceC22126ne<?> interfaceC22126neM133692a = nativeAdViewAdapter.m133692a(c22061me);
                if (!(interfaceC22126neM133692a instanceof InterfaceC22126ne)) {
                    interfaceC22126neM133692a = null;
                }
                if (interfaceC22126neM133692a != null) {
                    interfaceC22126neM133692a.mo137575c(c22061me.m138847d());
                    Intrinsics.m151742h(c22061me, "null cannot be cast to non-null type com.monetization.ads.network.model.Asset<kotlin.Any?>");
                    interfaceC22126neM133692a.mo137571a(c22061me, c21529e9);
                }
            }
        }
    }
}
