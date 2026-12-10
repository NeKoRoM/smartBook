package androidx.interpolator.view.animation;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes8.dex */
abstract class LookupTableInterpolator implements Interpolator {

    /* JADX INFO: renamed from: a */
    private final float[] f38084a;

    /* JADX INFO: renamed from: b */
    private final float f38085b;

    protected LookupTableInterpolator(float[] fArr) {
        this.f38084a = fArr;
        this.f38085b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f3) {
        if (f3 >= 1.0f) {
            return 1.0f;
        }
        if (f3 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f38084a;
        int iMin = Math.min((int) ((fArr.length - 1) * f3), fArr.length - 2);
        float f4 = this.f38085b;
        float f5 = (f3 - (iMin * f4)) / f4;
        float[] fArr2 = this.f38084a;
        float f6 = fArr2[iMin];
        return f6 + (f5 * (fArr2[iMin + 1] - f6));
    }
}
