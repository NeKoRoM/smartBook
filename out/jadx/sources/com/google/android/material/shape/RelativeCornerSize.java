package com.google.android.material.shape;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class RelativeCornerSize implements CornerSize {

    /* JADX INFO: renamed from: a */
    private final float f84321a;

    public RelativeCornerSize(float f3) {
        this.f84321a = f3;
    }

    /* JADX INFO: renamed from: b */
    public static RelativeCornerSize m77592b(RectF rectF, CornerSize cornerSize) {
        return cornerSize instanceof RelativeCornerSize ? (RelativeCornerSize) cornerSize : new RelativeCornerSize(cornerSize.mo77508a(rectF) / m77593c(rectF));
    }

    /* JADX INFO: renamed from: c */
    private static float m77593c(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // com.google.android.material.shape.CornerSize
    /* JADX INFO: renamed from: a */
    public float mo77508a(RectF rectF) {
        return this.f84321a * m77593c(rectF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RelativeCornerSize) && this.f84321a == ((RelativeCornerSize) obj).f84321a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f84321a)});
    }
}
