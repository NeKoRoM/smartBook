package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ox0 extends wx0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ox0(@NotNull C22447sh parentHtmlWebView, @NotNull mn1.C22080b htmlWebViewListener, @NotNull x62 videoLifecycleListener, @NotNull dg0 impressionListener, @NotNull wx0.C22720a htmlWebViewMraidListener, @NotNull lx0 mraidController) {
        super(parentHtmlWebView, htmlWebViewListener, htmlWebViewMraidListener, mraidController);
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        Intrinsics.m151744j(videoLifecycleListener, "videoLifecycleListener");
        Intrinsics.m151744j(impressionListener, "impressionListener");
        Intrinsics.m151744j(htmlWebViewMraidListener, "htmlWebViewMraidListener");
        Intrinsics.m151744j(mraidController, "mraidController");
        mraidController.m138675a(videoLifecycleListener);
        mraidController.m138672a(impressionListener);
    }
}
