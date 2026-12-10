package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e9 */
/* JADX INFO: loaded from: classes7.dex */
public final class C21529e9 implements z82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a21 f151875a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22453sm f151876b;

    public C21529e9(@NotNull a21 nativeAdViewAdapter, @NotNull C22453sm clickListenerConfigurator) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(clickListenerConfigurator, "clickListenerConfigurator");
        this.f151875a = nativeAdViewAdapter;
        this.f151876b = clickListenerConfigurator;
    }

    @Override // com.yandex.mobile.ads.impl.z82
    /* JADX INFO: renamed from: a */
    public final void mo135729a(@NotNull View view, @NotNull C22061me asset) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(view, "view");
    }

    @Override // com.yandex.mobile.ads.impl.z82
    /* JADX INFO: renamed from: a */
    public final void mo135730a(@NotNull C22061me<?> asset, @NotNull InterfaceC22381rm clickListenerConfigurable) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(clickListenerConfigurable, "clickListenerConfigurable");
        this.f151876b.m140786a(asset, asset.m138844a(), this.f151875a, clickListenerConfigurable);
    }
}
