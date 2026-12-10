package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ki */
/* JADX INFO: loaded from: classes4.dex */
public final class C21933ki implements uc0 {
    @Override // com.yandex.mobile.ads.impl.uc0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final g90 mo138220a(@NotNull o90 parentHtmlWebView, @NotNull h90 htmlWebViewListener, @NotNull k90 rewardListener, @NotNull x80 onCloseButtonListener, @NotNull k90 impressionListener) {
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        Intrinsics.m151744j(rewardListener, "rewardListener");
        Intrinsics.m151744j(onCloseButtonListener, "onCloseButtonListener");
        Intrinsics.m151744j(impressionListener, "impressionListener");
        C21798ii c21798ii = new C21798ii(parentHtmlWebView);
        c21798ii.mo137784a(htmlWebViewListener);
        return c21798ii;
    }

    @Override // com.yandex.mobile.ads.impl.uc0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final tc0 mo138221a(@NotNull C22447sh parentHtmlWebView, @NotNull mn1.C22080b htmlWebViewListener, @NotNull x62 videoLifecycleListener, @NotNull dg0 impressionListener) {
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        Intrinsics.m151744j(htmlWebViewListener, "htmlWebViewListener");
        Intrinsics.m151744j(videoLifecycleListener, "videoLifecycleListener");
        Intrinsics.m151744j(impressionListener, "impressionListener");
        C21870ji c21870ji = new C21870ji(parentHtmlWebView);
        c21870ji.mo137784a(htmlWebViewListener);
        return c21870ji;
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
        C21870ji c21870ji = new C21870ji(parentHtmlWebView);
        c21870ji.mo137784a(htmlWebViewListener);
        return c21870ji;
    }
}
