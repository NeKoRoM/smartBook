package com.google.android.material.shape;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public final class AbsoluteCornerSize implements CornerSize {

    /* JADX INFO: renamed from: a */
    private final float f84257a;

    public AbsoluteCornerSize(float f3) {
        this.f84257a = f3;
    }

    @Override // com.google.android.material.shape.CornerSize
    /* JADX INFO: renamed from: a */
    public float mo77508a(RectF rectF) {
        return this.f84257a;
    }

    /* JADX INFO: renamed from: b */
    public float m77509b() {
        return this.f84257a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbsoluteCornerSize) && this.f84257a == ((AbsoluteCornerSize) obj).f84257a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f84257a)});
    }
}
