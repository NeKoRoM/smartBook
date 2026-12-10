package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h60 extends r60 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ViewGroup f153088a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final u50 f153089b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h60(@NotNull C21645g3 adConfiguration, @NotNull ViewGroup nativeAdView, @NotNull InterfaceC21624fr adEventListener, @NotNull s62 videoEventController, @NotNull u50 feedItemBinder) {
        super(nativeAdView, 0);
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        Intrinsics.m151744j(adEventListener, "adEventListener");
        Intrinsics.m151744j(videoEventController, "videoEventController");
        Intrinsics.m151744j(feedItemBinder, "feedItemBinder");
        this.f153088a = nativeAdView;
        this.f153089b = feedItemBinder;
    }

    /* JADX INFO: renamed from: a */
    public final void m136906a() {
        this.f153089b.m141365b();
    }

    /* JADX INFO: renamed from: a */
    public final void m136907a(@NotNull s50 feedItem) {
        Intrinsics.m151744j(feedItem, "feedItem");
        u50 u50Var = this.f153089b;
        Context context = this.f153088a.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        u50Var.m141364a(context, feedItem.m140619a(), feedItem.m140621c(), feedItem.m140620b());
    }
}
