package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.RestrictTo;
import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public final class ClampedCornerSize implements CornerSize {

    /* JADX INFO: renamed from: a */
    private final float f84260a;

    public ClampedCornerSize(float f3) {
        this.f84260a = f3;
    }

    /* JADX INFO: renamed from: b */
    public static ClampedCornerSize m77510b(AbsoluteCornerSize absoluteCornerSize) {
        return new ClampedCornerSize(absoluteCornerSize.m77509b());
    }

    /* JADX INFO: renamed from: c */
    private static float m77511c(RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    @Override // com.google.android.material.shape.CornerSize
    /* JADX INFO: renamed from: a */
    public float mo77508a(RectF rectF) {
        return Math.min(this.f84260a, m77511c(rectF));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClampedCornerSize) && this.f84260a == ((ClampedCornerSize) obj).f84260a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f84260a)});
    }
}
