package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class nx0 extends wx0 implements g90 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public nx0(@NotNull o90 parentHtmlWebView, @NotNull h90 htmlWebViewListener, @NotNull k90 mobileAdsSchemeRewardListener, @NotNull x80 onCloseButtonListener, @NotNull k90 impressionListener, @NotNull wx0.C22720a htmlWebViewMraidListener, @NotNull lx0 mraidController) {
        super(parentHtmlWebView, htmlWebViewListener, htmlWebViewMraidListener, mraidController);
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        Intrinsics.m151744j(mobileAdsSchemeRewardListener, "mobileAdsSchemeRewardListener");
        Intrinsics.m151744j(onCloseButtonListener, "onCloseButtonListener");
        Intrinsics.m151744j(impressionListener, "impressionListener");
        Intrinsics.m151744j(htmlWebViewMraidListener, "htmlWebViewMraidListener");
        Intrinsics.m151744j(mraidController, "mraidController");
        mraidController.m138671a(onCloseButtonListener);
        mraidController.m138673a((sw0) mobileAdsSchemeRewardListener);
        mraidController.m138672a((rw0) impressionListener);
    }

    @Override // com.yandex.mobile.ads.impl.g90
    /* JADX INFO: renamed from: a */
    public final void mo136627a() {
        m142575b().m138678b();
    }
}
