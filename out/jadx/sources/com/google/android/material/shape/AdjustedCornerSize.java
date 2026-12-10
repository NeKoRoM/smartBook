package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.RestrictTo;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public final class AdjustedCornerSize implements CornerSize {

    /* JADX INFO: renamed from: a */
    private final CornerSize f84258a;

    /* JADX INFO: renamed from: b */
    private final float f84259b;

    public AdjustedCornerSize(float f3, CornerSize cornerSize) {
        while (cornerSize instanceof AdjustedCornerSize) {
            cornerSize = ((AdjustedCornerSize) cornerSize).f84258a;
            f3 += ((AdjustedCornerSize) cornerSize).f84259b;
        }
        this.f84258a = cornerSize;
        this.f84259b = f3;
    }

    @Override // com.google.android.material.shape.CornerSize
    /* JADX INFO: renamed from: a */
    public float mo77508a(RectF rectF) {
        return Math.max(0.0f, this.f84258a.mo77508a(rectF) + this.f84259b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdjustedCornerSize)) {
            return false;
        }
        AdjustedCornerSize adjustedCornerSize = (AdjustedCornerSize) obj;
        return this.f84258a.equals(adjustedCornerSize.f84258a) && this.f84259b == adjustedCornerSize.f84259b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f84258a, Float.valueOf(this.f84259b)});
    }
}
