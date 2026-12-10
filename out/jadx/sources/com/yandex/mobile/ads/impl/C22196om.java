package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.om */
/* JADX INFO: loaded from: classes7.dex */
public final class C22196om {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<tj0> f156374a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final View.OnClickListener f156375b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22470sy f156376c;

    @JvmOverloads
    public C22196om(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22577uq coreInstreamAdBreak, @NotNull i42<tj0> videoAdInfo, @NotNull n82 videoTracker, @NotNull yj0 playbackListener, @NotNull j62 videoClicks, @NotNull View.OnClickListener clickListener, @NotNull C22470sy deviceTypeProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(playbackListener, "playbackListener");
        Intrinsics.m151744j(videoClicks, "videoClicks");
        Intrinsics.m151744j(clickListener, "clickListener");
        Intrinsics.m151744j(deviceTypeProvider, "deviceTypeProvider");
        this.f156374a = videoAdInfo;
        this.f156375b = clickListener;
        this.f156376c = deviceTypeProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m139493a(@NotNull View clickControl) {
        Intrinsics.m151744j(clickControl, "clickControl");
        C22470sy c22470sy = this.f156376c;
        Context context = clickControl.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        EnumC22413ry enumC22413ryM140891a = c22470sy.m140891a(context);
        String strM136442b = this.f156374a.m137220b().m136442b();
        if ((strM136442b == null || strM136442b.length() == 0) || enumC22413ryM140891a == EnumC22413ry.f158130d) {
            clickControl.setVisibility(8);
        } else {
            clickControl.setOnClickListener(this.f156375b);
        }
    }
}
