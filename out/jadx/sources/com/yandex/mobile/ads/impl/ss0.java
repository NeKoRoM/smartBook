package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ss0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lf0 f158484a;

    public /* synthetic */ ss0() {
        this(new lf0());
    }

    public ss0(@NotNull lf0 imageSubViewBinder) {
        Intrinsics.m151744j(imageSubViewBinder, "imageSubViewBinder");
        this.f158484a = imageSubViewBinder;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final gp1 m140865a(@NotNull CustomizableMediaView mediaView, @NotNull hf0 imageProvider, @NotNull ws0 mediaViewRenderController) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        ImageView imageView = new ImageView(mediaView.getContext());
        this.f158484a.getClass();
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(imageView, "imageView");
        Context context = mediaView.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        if (!b50.m134218a(context, a50.f149800e)) {
            mediaView.removeAllViews();
        }
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        mediaView.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        uf0 uf0Var = new uf0(imageView, imageProvider);
        return new gp1(mediaView, uf0Var, mediaViewRenderController, new x82(uf0Var));
    }
}
