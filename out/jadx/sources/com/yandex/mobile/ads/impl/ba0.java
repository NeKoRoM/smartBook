package com.yandex.mobile.ads.impl;

import com.monetization.ads.nativeads.ExtendedNativeAdView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ba0 implements x90 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final um0<ExtendedNativeAdView> f150261a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22140np f150262b;

    public ba0(@NotNull um0<ExtendedNativeAdView> layoutDesignsController, @NotNull InterfaceC22140np contentCloseListener) {
        Intrinsics.m151744j(layoutDesignsController, "layoutDesignsController");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        this.f150261a = layoutDesignsController;
        this.f150262b = contentCloseListener;
    }

    @Override // com.yandex.mobile.ads.impl.x90
    /* JADX INFO: renamed from: c */
    public final void mo134262c() {
        if (this.f150261a.m141480a()) {
            return;
        }
        this.f150262b.mo135197f();
    }

    @Override // com.yandex.mobile.ads.impl.x90
    public final void invalidate() {
        this.f150261a.m141481b();
    }
}
