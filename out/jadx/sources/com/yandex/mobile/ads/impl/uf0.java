package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class uf0 extends w82<ImageView, mf0> {

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hf0 f159201c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final qf0 f159202d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final rt1 f159203e;

    public /* synthetic */ uf0(ImageView imageView, hf0 hf0Var) {
        this(imageView, hf0Var, new qf0(hf0Var), new rt1());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf0(@NotNull ImageView view, @NotNull hf0 imageProvider, @NotNull qf0 imageValueValidator, @NotNull rt1 smartCenterImageRenderer) {
        super(view);
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(imageValueValidator, "imageValueValidator");
        Intrinsics.m151744j(smartCenterImageRenderer, "smartCenterImageRenderer");
        this.f159201c = imageProvider;
        this.f159202d = imageValueValidator;
        this.f159203e = smartCenterImageRenderer;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133954a(View view) {
        ImageView view2 = (ImageView) view;
        Intrinsics.m151744j(view2, "view");
        view2.setImageDrawable(null);
        this.f159203e.m140495a(view2);
        super.mo133954a(view2);
    }

    /* JADX INFO: renamed from: a */
    public final void m141408a(@NotNull ImageView view) {
        Intrinsics.m151744j(view, "view");
        view.setImageDrawable(null);
        this.f159203e.m140495a(view);
        super.mo133954a(view);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo133956b(@NotNull ImageView view, @NotNull mf0 imageValue) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(imageValue, "imageValue");
        Bitmap bitmapMo136987a = this.f159201c.mo136987a(imageValue);
        if (bitmapMo136987a == null) {
            return;
        }
        if (imageValue.m138869d() != null) {
            this.f159203e.m140496a(view, imageValue, bitmapMo136987a);
        } else {
            view.setImageBitmap(bitmapMo136987a);
        }
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, mf0 mf0Var) {
        ImageView imageView = (ImageView) view;
        mf0 imageValue = mf0Var;
        Intrinsics.m151744j(imageView, "imageView");
        Intrinsics.m151744j(imageValue, "imageValue");
        return this.f159202d.m140044a(imageView.getDrawable(), imageValue);
    }
}
