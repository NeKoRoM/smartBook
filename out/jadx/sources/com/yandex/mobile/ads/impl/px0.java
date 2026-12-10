package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class px0 implements uc0 {
    @Override // com.yandex.mobile.ads.impl.uc0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final g90 mo138220a(@NotNull o90 parentHtmlWebView, @NotNull h90 htmlWebViewListener, @NotNull k90 rewardListener, @NotNull x80 onCloseButtonListener, @NotNull k90 impressionListener) {
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        Intrinsics.m151744j(rewardListener, "rewardListener");
        Intrinsics.m151744j(onCloseButtonListener, "onCloseButtonListener");
        Intrinsics.m151744j(impressionListener, "impressionListener");
        nx0 nx0Var = new nx0(parentHtmlWebView, htmlWebViewListener, rewardListener, onCloseButtonListener, impressionListener, new wx0.C22720a(htmlWebViewListener), new lx0(parentHtmlWebView));
        nx0Var.mo137784a(htmlWebViewListener);
        return nx0Var;
    }

    @Override // com.yandex.mobile.ads.impl.uc0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final tc0 mo138221a(@NotNull C22447sh parentHtmlWebView, @NotNull mn1.C22080b htmlWebViewListener, @NotNull x62 videoLifecycleListener, @NotNull dg0 impressionListener) {
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        Intrinsics.m151744j(videoLifecycleListener, "videoLifecycleListener");
        Intrinsics.m151744j(impressionListener, "impressionListener");
        ox0 ox0Var = new ox0(parentHtmlWebView, htmlWebViewListener, videoLifecycleListener, impressionListener, new wx0.C22720a(htmlWebViewListener), new lx0(parentHtmlWebView));
        ox0Var.mo137784a(htmlWebViewListener);
        return ox0Var;
    }

    @Override // com.yandex.mobile.ads.impl.uc0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final tc0 mo138222a(@NotNull vx0 parentHtmlWebView, @NotNull zc0 htmlWebViewListener, @NotNull s62 videoLifecycleListener, @NotNull mx0 impressionListener, @NotNull mx0 rewardListener, @NotNull mx0 onCloseButtonListener) {
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        Intrinsics.m151744j(videoLifecycleListener, "videoLifecycleListener");
        Intrinsics.m151744j(impressionListener, "impressionListener");
        Intrinsics.m151744j(rewardListener, "rewardListener");
        Intrinsics.m151744j(onCloseButtonListener, "onCloseButtonListener");
        ux0 ux0Var = new ux0(parentHtmlWebView, htmlWebViewListener, videoLifecycleListener, impressionListener, rewardListener, onCloseButtonListener, new wx0.C22720a(htmlWebViewListener), new lx0(parentHtmlWebView));
        ux0Var.mo137784a(htmlWebViewListener);
        return ux0Var;
    }
}
