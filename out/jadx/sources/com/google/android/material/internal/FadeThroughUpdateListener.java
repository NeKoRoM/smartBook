package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public class FadeThroughUpdateListener implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    private final View f83654a;

    /* JADX INFO: renamed from: b */
    private final View f83655b;

    /* JADX INFO: renamed from: c */
    private final float[] f83656c = new float[2];

    public FadeThroughUpdateListener(View view, View view2) {
        this.f83654a = view;
        this.f83655b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        FadeThroughUtils.m76889a(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f83656c);
        View view = this.f83654a;
        if (view != null) {
            view.setAlpha(this.f83656c[0]);
        }
        View view2 = this.f83655b;
        if (view2 != null) {
            view2.setAlpha(this.f83656c[1]);
        }
    }
}
