package com.yandex.mobile.ads.impl;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.monetization.ads.nativeads.CustomizableMediaView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ip1 extends ps0 {

    /* JADX INFO: renamed from: d */
    @NotNull
    private final x82<ViewPager2, List<mf0>> f153885d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip1(@NotNull CustomizableMediaView mediaView, @NotNull ry0 multiBannerViewAdapter, @NotNull ws0 mediaViewRenderController, @NotNull x82<ViewPager2, List<mf0>> multiBannerViewWrapper) {
        super(mediaView, mediaViewRenderController);
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(multiBannerViewAdapter, "multiBannerViewAdapter");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        Intrinsics.m151744j(multiBannerViewWrapper, "multiBannerViewWrapper");
        this.f153885d = multiBannerViewWrapper;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133954a(View view) {
        CustomizableMediaView mediaView = (CustomizableMediaView) view;
        Intrinsics.m151744j(mediaView, "mediaView");
        this.f153885d.m142681a();
        super.mo133954a(mediaView);
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo136780a(@NotNull CustomizableMediaView mediaView) {
        Intrinsics.m151744j(mediaView, "mediaView");
        this.f153885d.m142681a();
    }

    @Override // com.yandex.mobile.ads.impl.ps0, com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133956b(@NotNull CustomizableMediaView mediaView, @NotNull ms0 mediaValue) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaValue, "mediaValue");
        super.mo133956b(mediaView, mediaValue);
        List<mf0> listM138961a = mediaValue.m138961a();
        if (listM138961a == null || !(!listM138961a.isEmpty())) {
            return;
        }
        this.f153885d.m142685b(listM138961a);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo136782a(C22061me asset, z82 viewConfigurator, ms0 ms0Var) {
        ms0 ms0Var2 = ms0Var;
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(viewConfigurator, "viewConfigurator");
        this.f153885d.m142682a(asset, viewConfigurator, ms0Var2 != null ? ms0Var2.m138961a() : null);
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo136783a(@NotNull ms0 mediaValue) {
        Intrinsics.m151744j(mediaValue, "mediaValue");
        List<mf0> listM138961a = mediaValue.m138961a();
        if (listM138961a == null || !(!listM138961a.isEmpty())) {
            return;
        }
        this.f153885d.m142685b(listM138961a);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, ms0 ms0Var) {
        CustomizableMediaView mediaView = (CustomizableMediaView) view;
        ms0 mediaValue = ms0Var;
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaValue, "mediaValue");
        List<mf0> listM138961a = mediaValue.m138961a();
        if (listM138961a == null || !(!listM138961a.isEmpty())) {
            return false;
        }
        return this.f153885d.m142683a(listM138961a);
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    @NotNull
    /* JADX INFO: renamed from: d */
    public final ps0.EnumC22268a mo136784d() {
        return ps0.EnumC22268a.f156861e;
    }
}
