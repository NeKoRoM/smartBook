package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class rt1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ut1 f157980a = new ut1();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22558ug f157981b = new C22558ug();

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22842yi f157982c = new C22842yi();

    /* JADX INFO: renamed from: d */
    @Nullable
    private tt1 f157983d;

    /* JADX INFO: renamed from: a */
    public final void m140495a(@NotNull ImageView view) {
        Intrinsics.m151744j(view, "view");
        view.removeOnLayoutChangeListener(this.f157983d);
    }

    /* JADX INFO: renamed from: a */
    public final void m140496a(@NotNull ImageView view, @NotNull mf0 imageValue, @NotNull Bitmap originalBitmap) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(imageValue, "imageValue");
        Intrinsics.m151744j(originalBitmap, "originalBitmap");
        tt1 tt1Var = new tt1(this.f157981b, this.f157982c, this.f157980a, imageValue, originalBitmap);
        this.f157983d = tt1Var;
        view.addOnLayoutChangeListener(tt1Var);
        if (view.getLayoutParams().width == -1 || view.getLayoutParams().height == -1 || view.getLayoutParams().width == -2 || view.getLayoutParams().height == -2) {
            view.setImageBitmap(originalBitmap);
        }
    }
}
