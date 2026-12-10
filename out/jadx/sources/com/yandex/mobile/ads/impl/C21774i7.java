package com.yandex.mobile.ads.impl;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i7 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21774i7 {

    /* JADX INFO: renamed from: a */
    @JvmField
    @NotNull
    public static final GradientDrawable f153489a;

    /* JADX INFO: renamed from: b */
    @JvmField
    @NotNull
    public static final ColorDrawable f153490b;

    static {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#ff303030"), Color.parseColor("#ff181818"), Color.parseColor("#ff000000")});
        gradientDrawable.setCornerRadius(0.0f);
        f153489a = gradientDrawable;
        f153490b = new ColorDrawable(Color.parseColor("#ff000000"));
    }
}
