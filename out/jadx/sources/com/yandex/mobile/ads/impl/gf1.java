package com.yandex.mobile.ads.impl;

import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import android.widget.ProgressBar;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class gf1 extends Animation {

    /* JADX INFO: renamed from: b */
    private final int f152776b;

    /* JADX INFO: renamed from: c */
    private final int f152777c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final WeakReference<ProgressBar> f152778d;

    public gf1(@NotNull ProgressBar progressBar, int i3, int i4) {
        Intrinsics.m151744j(progressBar, "progressBar");
        this.f152776b = i3;
        this.f152777c = i4;
        this.f152778d = new WeakReference<>(progressBar);
        setInterpolator(new LinearInterpolator());
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f3, @Nullable Transformation transformation) {
        ProgressBar progressBar = this.f152778d.get();
        if (progressBar != null) {
            super.applyTransformation(f3, transformation);
            int i3 = this.f152776b;
            progressBar.setProgress(Math.round(((this.f152777c - i3) * f3) + i3));
        }
    }
}
