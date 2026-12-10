package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.FrameLayout;
import com.monetization.ads.nativeads.view.pager.MultiBannerControlsContainer;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class iy0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rm1<MultiBannerControlsContainer> f153977a = new rm1<>();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final MultiBannerControlsContainer m137630a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        rm1<MultiBannerControlsContainer> rm1Var = this.f153977a;
        int i3 = C21220R.layout.monetization_ads_internal_multibanner_controls;
        rm1Var.getClass();
        MultiBannerControlsContainer multiBannerControlsContainer = (MultiBannerControlsContainer) rm1.m140390a(context, MultiBannerControlsContainer.class, i3, null);
        if (multiBannerControlsContainer != null) {
            multiBannerControlsContainer.setLayoutParams(layoutParams);
        }
        return multiBannerControlsContainer;
    }
}
