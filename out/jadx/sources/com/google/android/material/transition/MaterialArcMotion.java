package com.google.android.material.transition;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.transition.PathMotion;

/* JADX INFO: loaded from: classes8.dex */
public final class MaterialArcMotion extends PathMotion {
    /* JADX INFO: renamed from: b */
    private static PointF m78727b(float f3, float f4, float f5, float f6) {
        return f4 > f6 ? new PointF(f5, f4) : new PointF(f3, f6);
    }

    @Override // androidx.transition.PathMotion
    /* JADX INFO: renamed from: a */
    public Path mo40843a(float f3, float f4, float f5, float f6) {
        Path path = new Path();
        path.moveTo(f3, f4);
        PointF pointFM78727b = m78727b(f3, f4, f5, f6);
        path.quadTo(pointFM78727b.x, pointFM78727b.y, f5, f6);
        return path;
    }
}
