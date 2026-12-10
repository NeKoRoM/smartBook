package com.yandex.mobile.ads.impl;

import com.monetization.ads.nativeads.ExtendedNativeAdView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oh */
/* JADX INFO: loaded from: classes6.dex */
public final class C22186oh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22130nh<ExtendedNativeAdView> f156307a;

    public C22186oh(@NotNull C22130nh<ExtendedNativeAdView> layoutDesignsController) {
        Intrinsics.m151744j(layoutDesignsController, "layoutDesignsController");
        this.f156307a = layoutDesignsController;
    }

    /* JADX INFO: renamed from: a */
    public final void m139433a() {
        this.f156307a.m139125a();
    }

    /* JADX INFO: renamed from: a */
    public final void m139434a(@Nullable ms1 ms1Var, @NotNull InterfaceC21607fh attachEventListener) {
        Intrinsics.m151744j(attachEventListener, "attachEventListener");
        if (this.f156307a.m139126a(ms1Var)) {
            attachEventListener.mo136180a();
        } else {
            attachEventListener.mo136181a(C22485t6.m140999g());
        }
    }
}
