package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ux0 extends wx0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ux0(@NotNull vx0 parentHtmlWebView, @NotNull zc0 htmlWebViewListener, @NotNull s62 videoLifecycleListener, @NotNull mx0 impressionListener, @NotNull mx0 rewardListener, @NotNull mx0 onCloseButtonListener, @NotNull wx0.C22720a htmlWebViewMraidListener, @NotNull lx0 mraidController) {
        super(parentHtmlWebView, htmlWebViewListener, htmlWebViewMraidListener, mraidController);
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        Intrinsics.m151744j(videoLifecycleListener, "videoLifecycleListener");
        Intrinsics.m151744j(impressionListener, "impressionListener");
        Intrinsics.m151744j(rewardListener, "rewardListener");
        Intrinsics.m151744j(onCloseButtonListener, "onCloseButtonListener");
        Intrinsics.m151744j(htmlWebViewMraidListener, "htmlWebViewMraidListener");
        Intrinsics.m151744j(mraidController, "mraidController");
        mraidController.m138675a(videoLifecycleListener);
        mraidController.m138672a((rw0) impressionListener);
        mraidController.m138673a((sw0) rewardListener);
        mraidController.m138671a((e91) onCloseButtonListener);
    }
}
