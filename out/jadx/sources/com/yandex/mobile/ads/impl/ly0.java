package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ly0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hf0 f155272a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ly0$a */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class ViewOnClickListenerC22029a implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(@Nullable View view) {
            ViewParent parent = view != null ? view.getParent() : null;
            ViewParent parent2 = parent != null ? parent.getParent() : null;
            ViewPager2 viewPager2 = parent2 instanceof ViewPager2 ? (ViewPager2) parent2 : null;
            if (viewPager2 != null) {
                viewPager2.callOnClick();
            }
        }
    }

    public ly0(@NotNull hf0 imageProvider) {
        Intrinsics.m151744j(imageProvider, "imageProvider");
        this.f155272a = imageProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ky0 m138681a(@NotNull ViewGroup parent) {
        Intrinsics.m151744j(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.m151741g(context);
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setOnClickListener(new ViewOnClickListenerC22029a());
        return new ky0(imageView, new uf0(imageView, this.f155272a));
    }
}
