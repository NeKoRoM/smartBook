package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class ReversableAnimatedValueInterpolator implements TimeInterpolator {

    /* JADX INFO: renamed from: a */
    private final TimeInterpolator f83726a;

    public ReversableAnimatedValueInterpolator(TimeInterpolator timeInterpolator) {
        this.f83726a = timeInterpolator;
    }

    /* JADX INFO: renamed from: a */
    public static TimeInterpolator m76976a(boolean z2, TimeInterpolator timeInterpolator) {
        return z2 ? timeInterpolator : new ReversableAnimatedValueInterpolator(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f3) {
        return 1.0f - this.f83726a.getInterpolation(f3);
    }
}
