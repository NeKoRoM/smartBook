package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ImageView;
import com.monetization.ads.nativeads.CustomizableMediaView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class gp1 extends ps0 {

    /* JADX INFO: renamed from: d */
    @NotNull
    private final x82<ImageView, mf0> f152883d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp1(@NotNull CustomizableMediaView mediaView, @NotNull uf0 imageViewAdapter, @NotNull ws0 mediaViewRenderController, @NotNull x82<ImageView, mf0> imageViewWrapper) {
        super(mediaView, mediaViewRenderController);
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(imageViewAdapter, "imageViewAdapter");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        Intrinsics.m151744j(imageViewWrapper, "imageViewWrapper");
        this.f152883d = imageViewWrapper;
    }

    /* JADX INFO: renamed from: a */
    private static mf0 m136779a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (mf0) list.get(0);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133954a(View view) {
        CustomizableMediaView mediaView = (CustomizableMediaView) view;
        Intrinsics.m151744j(mediaView, "mediaView");
        this.f152883d.m142681a();
        super.mo133954a(mediaView);
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo136780a(@NotNull CustomizableMediaView mediaView) {
        Intrinsics.m151744j(mediaView, "mediaView");
        this.f152883d.m142681a();
    }

    @Override // com.yandex.mobile.ads.impl.ps0, com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133956b(@NotNull CustomizableMediaView mediaView, @NotNull ms0 mediaValue) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaValue, "mediaValue");
        super.mo133956b(mediaView, mediaValue);
        mf0 mf0VarM136779a = m136779a(mediaValue.m138961a());
        if (mf0VarM136779a == null) {
            return;
        }
        this.f152883d.m142685b(mf0VarM136779a);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo136782a(C22061me asset, z82 viewConfigurator, ms0 ms0Var) {
        ms0 ms0Var2 = ms0Var;
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(viewConfigurator, "viewConfigurator");
        this.f152883d.m142682a(asset, viewConfigurator, m136779a(ms0Var2 != null ? ms0Var2.m138961a() : null));
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo136783a(@NotNull ms0 mediaValue) {
        Intrinsics.m151744j(mediaValue, "mediaValue");
        mf0 mf0VarM136779a = m136779a(mediaValue.m138961a());
        if (mf0VarM136779a == null) {
            return;
        }
        this.f152883d.m142685b(mf0VarM136779a);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, ms0 ms0Var) {
        CustomizableMediaView mediaView = (CustomizableMediaView) view;
        ms0 mediaValue = ms0Var;
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaValue, "mediaValue");
        mf0 mf0VarM136779a = m136779a(mediaValue.m138961a());
        if (mf0VarM136779a != null) {
            return this.f152883d.m142683a(mf0VarM136779a);
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    @NotNull
    /* JADX INFO: renamed from: d */
    public final ps0.EnumC22268a mo136784d() {
        return ps0.EnumC22268a.f156862f;
    }
}
