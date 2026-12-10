package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;

/* JADX INFO: loaded from: classes.dex */
public class PatternPathMotion extends PathMotion {

    /* JADX INFO: renamed from: a */
    private Path f47753a;

    /* JADX INFO: renamed from: b */
    private final Path f47754b = new Path();

    /* JADX INFO: renamed from: c */
    private final Matrix f47755c = new Matrix();

    public PatternPathMotion(Path path) {
        m40952c(path);
    }

    /* JADX INFO: renamed from: b */
    private static float m40951b(float f3, float f4) {
        return (float) Math.sqrt((f3 * f3) + (f4 * f4));
    }

    @Override // androidx.transition.PathMotion
    /* JADX INFO: renamed from: a */
    public Path mo40843a(float f3, float f4, float f5, float f6) {
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float fM40951b = m40951b(f7, f8);
        double dAtan2 = Math.atan2(f8, f7);
        this.f47755c.setScale(fM40951b, fM40951b);
        this.f47755c.postRotate((float) Math.toDegrees(dAtan2));
        this.f47755c.postTranslate(f3, f4);
        Path path = new Path();
        this.f47754b.transform(this.f47755c, path);
        return path;
    }

    /* JADX INFO: renamed from: c */
    public void m40952c(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f3 = fArr[0];
        float f4 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f5 = fArr[0];
        float f6 = fArr[1];
        if (f5 == f3 && f6 == f4) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.f47755c.setTranslate(-f5, -f6);
        float f7 = f3 - f5;
        float f8 = f4 - f6;
        float fM40951b = 1.0f / m40951b(f7, f8);
        this.f47755c.postScale(fM40951b, fM40951b);
        this.f47755c.postRotate((float) Math.toDegrees(-Math.atan2(f8, f7)));
        path.transform(this.f47755c, this.f47754b);
        this.f47753a = path;
    }
}
