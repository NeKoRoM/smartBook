package androidx.transition;

import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: loaded from: classes10.dex */
class PathProperty<T> extends Property<T, Float> {

    /* JADX INFO: renamed from: a */
    private final Property f47747a;

    /* JADX INFO: renamed from: b */
    private final PathMeasure f47748b;

    /* JADX INFO: renamed from: c */
    private final float f47749c;

    /* JADX INFO: renamed from: d */
    private final float[] f47750d;

    /* JADX INFO: renamed from: e */
    private final PointF f47751e;

    /* JADX INFO: renamed from: f */
    private float f47752f;

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(Object obj) {
        return Float.valueOf(this.f47752f);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(Object obj, Float f3) {
        this.f47752f = f3.floatValue();
        this.f47748b.getPosTan(this.f47749c * f3.floatValue(), this.f47750d, null);
        PointF pointF = this.f47751e;
        float[] fArr = this.f47750d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f47747a.set(obj, pointF);
    }
}
