package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tm */
/* JADX INFO: loaded from: classes14.dex */
public final class C22508tm {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22061me<?> f158841a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21308b3 f158842b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final a21 f158843c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final li1 f158844d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final i80 f158845e;

    public C22508tm(@NotNull C22061me<?> asset, @NotNull InterfaceC21308b3 adClickable, @NotNull a21 nativeAdViewAdapter, @NotNull li1 renderedTimer, @NotNull i80 forceImpressionTrackingListener) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(adClickable, "adClickable");
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(renderedTimer, "renderedTimer");
        Intrinsics.m151744j(forceImpressionTrackingListener, "forceImpressionTrackingListener");
        this.f158841a = asset;
        this.f158842b = adClickable;
        this.f158843c = nativeAdViewAdapter;
        this.f158844d = renderedTimer;
        this.f158845e = forceImpressionTrackingListener;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final View.OnClickListener m141131a(@NotNull fn0 link) {
        Intrinsics.m151744j(link, "link");
        return this.f158843c.m133698f().mo139903a(this.f158841a, link, this.f158842b, this.f158843c, this.f158844d, this.f158845e);
    }
}
