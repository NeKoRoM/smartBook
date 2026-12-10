package com.yandex.mobile.ads.impl;

import android.view.View;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class hp1 extends ps0 {

    /* JADX INFO: renamed from: d */
    @NotNull
    private final x82<vx0, fq0> f153287d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp1(@NotNull CustomizableMediaView mediaView, @NotNull xx0 mraidWebViewAdapter, @NotNull ws0 mediaViewRenderController, @NotNull x82<vx0, fq0> mraidWebViewWrapper) {
        super(mediaView, mediaViewRenderController);
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mraidWebViewAdapter, "mraidWebViewAdapter");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        Intrinsics.m151744j(mraidWebViewWrapper, "mraidWebViewWrapper");
        this.f153287d = mraidWebViewWrapper;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133954a(View view) {
        CustomizableMediaView mediaView = (CustomizableMediaView) view;
        Intrinsics.m151744j(mediaView, "mediaView");
        this.f153287d.m142681a();
        super.mo133954a(mediaView);
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo136780a(@NotNull CustomizableMediaView mediaView) {
        Intrinsics.m151744j(mediaView, "mediaView");
        this.f153287d.m142681a();
    }

    @Override // com.yandex.mobile.ads.impl.ps0, com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133956b(@NotNull CustomizableMediaView mediaView, @NotNull ms0 mediaValue) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaValue, "mediaValue");
        super.mo133956b(mediaView, mediaValue);
        fq0 fq0VarM138962b = mediaValue.m138962b();
        if (fq0VarM138962b == null) {
            return;
        }
        this.f153287d.m142685b(fq0VarM138962b);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo136782a(C22061me asset, z82 viewConfigurator, ms0 ms0Var) {
        ms0 ms0Var2 = ms0Var;
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(viewConfigurator, "viewConfigurator");
        this.f153287d.m142682a(asset, viewConfigurator, ms0Var2 != null ? ms0Var2.m138962b() : null);
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo136783a(@NotNull ms0 mediaValue) {
        Intrinsics.m151744j(mediaValue, "mediaValue");
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, ms0 ms0Var) {
        CustomizableMediaView mediaView = (CustomizableMediaView) view;
        ms0 mediaValue = ms0Var;
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaValue, "mediaValue");
        fq0 fq0VarM138962b = mediaValue.m138962b();
        if (fq0VarM138962b != null) {
            return this.f153287d.m142683a(fq0VarM138962b);
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    @NotNull
    /* JADX INFO: renamed from: d */
    public final ps0.EnumC22268a mo136784d() {
        return ps0.EnumC22268a.f156859c;
    }
}
