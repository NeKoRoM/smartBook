package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sm */
/* JADX INFO: loaded from: classes9.dex */
public final class C22453sm {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21308b3 f158395a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final li1 f158396b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i80 f158397c;

    public C22453sm(@NotNull C21238a3 adClickable, @NotNull li1 renderedTimer, @NotNull i80 forceImpressionTrackingListener) {
        Intrinsics.m151744j(adClickable, "adClickable");
        Intrinsics.m151744j(renderedTimer, "renderedTimer");
        Intrinsics.m151744j(forceImpressionTrackingListener, "forceImpressionTrackingListener");
        this.f158395a = adClickable;
        this.f158396b = renderedTimer;
        this.f158397c = forceImpressionTrackingListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m140786a(@NotNull C22061me<?> asset, @Nullable fn0 fn0Var, @NotNull a21 nativeAdViewAdapter, @NotNull InterfaceC22381rm clickListenerConfigurable) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(clickListenerConfigurable, "clickListenerConfigurable");
        if (!asset.m138848e() || fn0Var == null) {
            return;
        }
        clickListenerConfigurable.mo137106a(fn0Var, new C22508tm(asset, this.f158395a, nativeAdViewAdapter, this.f158396b, this.f158397c));
    }
}
