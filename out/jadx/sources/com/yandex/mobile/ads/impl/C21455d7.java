package com.yandex.mobile.ads.impl;

import android.R;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d7 */
/* JADX INFO: loaded from: classes11.dex */
public final class C21455d7 {

    /* JADX INFO: renamed from: a */
    @JvmField
    @NotNull
    public static final ColorDrawable f151309a = new ColorDrawable(Color.parseColor("#80ffffff"));

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final LayerDrawable f151310b;

    static {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{0, 0});
        gradientDrawable.setCornerRadius(0.0f);
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{C21392c7.m134732c(), C21392c7.m134732c()});
        gradientDrawable2.setCornerRadius(0.0f);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ClipDrawable(gradientDrawable2, 3, 1)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        f151310b = layerDrawable;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static LayerDrawable m135245a() {
        return f151310b;
    }
}
