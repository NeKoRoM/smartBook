package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class w60 {

    /* JADX INFO: renamed from: d */
    private static final int f160420d = Color.parseColor("#66000000");

    /* JADX INFO: renamed from: e */
    private static final int f160421e = Color.parseColor("#00000000");

    /* JADX INFO: renamed from: f */
    private static final int f160422f = Color.parseColor("#7f7f7f");

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160423a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21563er f160424b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final x60 f160425c;

    @JvmOverloads
    public w60(@NotNull Context context, @NotNull C21563er nativeAdAssets, @NotNull x60 feedbackAppearanceResolver) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(feedbackAppearanceResolver, "feedbackAppearanceResolver");
        this.f160423a = context;
        this.f160424b = nativeAdAssets;
        this.f160425c = feedbackAppearanceResolver;
    }

    /* JADX INFO: renamed from: a */
    public final void m142306a(@NotNull ImageView feedbackView, @NotNull FrameLayout feedbackContainer, int i3) {
        Intrinsics.m151744j(feedbackView, "feedbackView");
        Intrinsics.m151744j(feedbackContainer, "feedbackContainer");
        if (!this.f160425c.m142669a()) {
            int i4 = f160422f;
            Drawable drawable = ContextCompat.getDrawable(this.f160423a, C21220R.drawable.monetization_ads_internal_ic_close_gray);
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i4, PorterDuff.Mode.SRC_ATOP);
            if (drawable != null) {
                drawable.setColorFilter(porterDuffColorFilter);
            }
            feedbackView.setImageDrawable(drawable);
            feedbackContainer.setPadding(0, 0, 0, 0);
            feedbackContainer.setBackground(null);
            feedbackContainer.setVisibility(0);
            return;
        }
        if (this.f160424b.m135896i() != null) {
            int i5 = f160422f;
            Drawable drawable2 = ContextCompat.getDrawable(this.f160423a, C21220R.drawable.monetization_ads_internal_ic_close_gray);
            PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_ATOP);
            if (drawable2 != null) {
                drawable2.setColorFilter(porterDuffColorFilter2);
            }
            feedbackView.setImageDrawable(drawable2);
            feedbackContainer.setPadding(0, 0, 0, 0);
            feedbackContainer.setBackground(null);
            feedbackContainer.setVisibility(8);
            return;
        }
        if (this.f160424b.m135895h() != null) {
            Drawable drawable3 = ContextCompat.getDrawable(this.f160423a, C21220R.drawable.monetization_ads_internal_ic_close_gray);
            PorterDuffColorFilter porterDuffColorFilter3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
            if (drawable3 != null) {
                drawable3.setColorFilter(porterDuffColorFilter3);
            }
            feedbackView.setImageDrawable(drawable3);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{f160420d, f160421e});
            feedbackContainer.setPadding(0, 0, 0, i3);
            feedbackContainer.setBackground(gradientDrawable);
            feedbackContainer.setVisibility(0);
        }
    }
}
