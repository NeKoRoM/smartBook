package com.google.android.material.animation;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.RestrictTo;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class AnimationUtils {

    /* JADX INFO: renamed from: a */
    public static final TimeInterpolator f82171a = new LinearInterpolator();

    /* JADX INFO: renamed from: b */
    public static final TimeInterpolator f82172b = new FastOutSlowInInterpolator();

    /* JADX INFO: renamed from: c */
    public static final TimeInterpolator f82173c = new FastOutLinearInInterpolator();

    /* JADX INFO: renamed from: d */
    public static final TimeInterpolator f82174d = new LinearOutSlowInInterpolator();

    /* JADX INFO: renamed from: e */
    public static final TimeInterpolator f82175e = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public static float m74721a(float f3, float f4, float f5) {
        return f3 + (f5 * (f4 - f3));
    }

    /* JADX INFO: renamed from: b */
    public static float m74722b(float f3, float f4, float f5, float f6, float f7) {
        if (f7 <= f5) {
            return f3;
        }
        return f7 >= f6 ? f4 : m74721a(f3, f4, (f7 - f5) / (f6 - f5));
    }

    /* JADX INFO: renamed from: c */
    public static int m74723c(int i3, int i4, float f3) {
        return i3 + Math.round(f3 * (i4 - i3));
    }
}
