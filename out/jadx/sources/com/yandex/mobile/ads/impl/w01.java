package com.yandex.mobile.ads.impl;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class w01 {

    /* JADX INFO: renamed from: b */
    private static final int f160372b = Color.parseColor("#eaeaea");

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ImageView[] f160373a;

    public w01(@NotNull ImageView... imageViews) {
        Intrinsics.m151744j(imageViews, "imageViews");
        this.f160373a = imageViews;
        m142274b();
    }

    /* JADX INFO: renamed from: a */
    public final void m142273a() {
        for (ImageView imageView : this.f160373a) {
            Drawable background = imageView.getBackground();
            Intrinsics.m151742h(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
            ColorDrawable colorDrawable = (ColorDrawable) background;
            Drawable drawable = imageView.getDrawable();
            if (drawable != null && colorDrawable.getAlpha() == 255) {
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(colorDrawable, PropertyValuesHolder.ofInt("alpha", 255, 0));
                Intrinsics.m151743i(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
                objectAnimatorOfPropertyValuesHolder.setTarget(colorDrawable);
                objectAnimatorOfPropertyValuesHolder.setDuration(500L);
                objectAnimatorOfPropertyValuesHolder.start();
                ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(drawable, PropertyValuesHolder.ofInt("alpha", 0, 255));
                Intrinsics.m151743i(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
                objectAnimatorOfPropertyValuesHolder2.setTarget(drawable);
                objectAnimatorOfPropertyValuesHolder2.setDuration(500L);
                objectAnimatorOfPropertyValuesHolder2.start();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m142274b() {
        for (ImageView imageView : this.f160373a) {
            if (imageView != null) {
                if (imageView.getDrawable() != null) {
                    imageView.setBackgroundColor(0);
                } else {
                    imageView.setBackgroundColor(f160372b);
                }
            }
        }
    }
}
