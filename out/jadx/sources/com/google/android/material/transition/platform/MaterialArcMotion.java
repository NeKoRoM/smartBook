package com.google.android.material.transition.platform;

import android.graphics.Path;
import android.graphics.PointF;
import android.transition.PathMotion;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
public final class MaterialArcMotion extends PathMotion {
    /* JADX INFO: renamed from: a */
    private static PointF m78817a(float f3, float f4, float f5, float f6) {
        return f4 > f6 ? new PointF(f5, f4) : new PointF(f3, f6);
    }

    @Override // android.transition.PathMotion
    public Path getPath(float f3, float f4, float f5, float f6) {
        Path path = new Path();
        path.moveTo(f3, f4);
        PointF pointFM78817a = m78817a(f3, f4, f5, f6);
        path.quadTo(pointFM78817a.x, pointFM78817a.y, f5, f6);
        return path;
    }
}
