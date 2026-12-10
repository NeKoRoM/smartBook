package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes10.dex */
public class ShapeAppearancePathProvider {

    /* JADX INFO: renamed from: a */
    private final ShapePath[] f84348a = new ShapePath[4];

    /* JADX INFO: renamed from: b */
    private final Matrix[] f84349b = new Matrix[4];

    /* JADX INFO: renamed from: c */
    private final Matrix[] f84350c = new Matrix[4];

    /* JADX INFO: renamed from: d */
    private final PointF f84351d = new PointF();

    /* JADX INFO: renamed from: e */
    private final Path f84352e = new Path();

    /* JADX INFO: renamed from: f */
    private final Path f84353f = new Path();

    /* JADX INFO: renamed from: g */
    private final ShapePath f84354g = new ShapePath();

    /* JADX INFO: renamed from: h */
    private final float[] f84355h = new float[2];

    /* JADX INFO: renamed from: i */
    private final float[] f84356i = new float[2];

    /* JADX INFO: renamed from: j */
    private final Path f84357j = new Path();

    /* JADX INFO: renamed from: k */
    private final Path f84358k = new Path();

    /* JADX INFO: renamed from: l */
    private boolean f84359l = true;

    /* JADX INFO: loaded from: classes9.dex */
    private static class Lazy {

        /* JADX INFO: renamed from: a */
        static final ShapeAppearancePathProvider f84360a = new ShapeAppearancePathProvider();
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RestrictTo
    public interface PathListener {
        /* JADX INFO: renamed from: a */
        void mo77584a(ShapePath shapePath, Matrix matrix, int i3);

        /* JADX INFO: renamed from: b */
        void mo77585b(ShapePath shapePath, Matrix matrix, int i3);
    }

    static final class ShapeAppearancePathSpec {

        /* JADX INFO: renamed from: a */
        public final ShapeAppearanceModel f84361a;

        /* JADX INFO: renamed from: b */
        public final Path f84362b;

        /* JADX INFO: renamed from: c */
        public final RectF f84363c;

        /* JADX INFO: renamed from: d */
        public final PathListener f84364d;

        /* JADX INFO: renamed from: e */
        public final float f84365e;

        ShapeAppearancePathSpec(ShapeAppearanceModel shapeAppearanceModel, float f3, RectF rectF, PathListener pathListener, Path path) {
            this.f84364d = pathListener;
            this.f84361a = shapeAppearanceModel;
            this.f84365e = f3;
            this.f84363c = rectF;
            this.f84362b = path;
        }
    }

    public ShapeAppearancePathProvider() {
        for (int i3 = 0; i3 < 4; i3++) {
            this.f84348a[i3] = new ShapePath();
            this.f84349b[i3] = new Matrix();
            this.f84350c[i3] = new Matrix();
        }
    }

    /* JADX INFO: renamed from: a */
    private float m77654a(int i3) {
        return ((i3 + 1) % 4) * 90;
    }

    /* JADX INFO: renamed from: b */
    private void m77655b(ShapeAppearancePathSpec shapeAppearancePathSpec, int i3) {
        this.f84355h[0] = this.f84348a[i3].m77684k();
        this.f84355h[1] = this.f84348a[i3].m77685l();
        this.f84349b[i3].mapPoints(this.f84355h);
        if (i3 == 0) {
            Path path = shapeAppearancePathSpec.f84362b;
            float[] fArr = this.f84355h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = shapeAppearancePathSpec.f84362b;
            float[] fArr2 = this.f84355h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f84348a[i3].m77679d(this.f84349b[i3], shapeAppearancePathSpec.f84362b);
        PathListener pathListener = shapeAppearancePathSpec.f84364d;
        if (pathListener != null) {
            pathListener.mo77584a(this.f84348a[i3], this.f84349b[i3], i3);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m77656c(ShapeAppearancePathSpec shapeAppearancePathSpec, int i3) {
        int i4 = (i3 + 1) % 4;
        this.f84355h[0] = this.f84348a[i3].m77682i();
        this.f84355h[1] = this.f84348a[i3].m77683j();
        this.f84349b[i3].mapPoints(this.f84355h);
        this.f84356i[0] = this.f84348a[i4].m77684k();
        this.f84356i[1] = this.f84348a[i4].m77685l();
        this.f84349b[i4].mapPoints(this.f84356i);
        float[] fArr = this.f84355h;
        float f3 = fArr[0];
        float[] fArr2 = this.f84356i;
        float fMax = Math.max(((float) Math.hypot(f3 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fM77660i = m77660i(shapeAppearancePathSpec.f84363c, i3);
        this.f84354g.m77688o(0.0f, 0.0f);
        EdgeTreatment edgeTreatmentM77661j = m77661j(i3, shapeAppearancePathSpec.f84361a);
        edgeTreatmentM77661j.mo75153b(fMax, fM77660i, shapeAppearancePathSpec.f84365e, this.f84354g);
        this.f84357j.reset();
        this.f84354g.m77679d(this.f84350c[i3], this.f84357j);
        if (this.f84359l && (edgeTreatmentM77661j.mo77515a() || m77663l(this.f84357j, i3) || m77663l(this.f84357j, i4))) {
            Path path = this.f84357j;
            path.op(path, this.f84353f, Path.Op.DIFFERENCE);
            this.f84355h[0] = this.f84354g.m77684k();
            this.f84355h[1] = this.f84354g.m77685l();
            this.f84350c[i3].mapPoints(this.f84355h);
            Path path2 = this.f84352e;
            float[] fArr3 = this.f84355h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f84354g.m77679d(this.f84350c[i3], this.f84352e);
        } else {
            this.f84354g.m77679d(this.f84350c[i3], shapeAppearancePathSpec.f84362b);
        }
        PathListener pathListener = shapeAppearancePathSpec.f84364d;
        if (pathListener != null) {
            pathListener.mo77585b(this.f84354g, this.f84350c[i3], i3);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m77657f(int i3, RectF rectF, PointF pointF) {
        if (i3 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i3 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i3 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    /* JADX INFO: renamed from: g */
    private CornerSize m77658g(int i3, ShapeAppearanceModel shapeAppearanceModel) {
        if (i3 == 1) {
            return shapeAppearanceModel.m77606l();
        }
        if (i3 != 2) {
            return i3 != 3 ? shapeAppearanceModel.m77613t() : shapeAppearanceModel.m77611r();
        }
        return shapeAppearanceModel.m77604j();
    }

    /* JADX INFO: renamed from: h */
    private CornerTreatment m77659h(int i3, ShapeAppearanceModel shapeAppearanceModel) {
        if (i3 == 1) {
            return shapeAppearanceModel.m77605k();
        }
        if (i3 != 2) {
            return i3 != 3 ? shapeAppearanceModel.m77612s() : shapeAppearanceModel.m77610q();
        }
        return shapeAppearanceModel.m77603i();
    }

    /* JADX INFO: renamed from: i */
    private float m77660i(RectF rectF, int i3) {
        float[] fArr = this.f84355h;
        ShapePath shapePath = this.f84348a[i3];
        fArr[0] = shapePath.f84368c;
        fArr[1] = shapePath.f84369d;
        this.f84349b[i3].mapPoints(fArr);
        return (i3 == 1 || i3 == 3) ? Math.abs(rectF.centerX() - this.f84355h[0]) : Math.abs(rectF.centerY() - this.f84355h[1]);
    }

    /* JADX INFO: renamed from: j */
    private EdgeTreatment m77661j(int i3, ShapeAppearanceModel shapeAppearanceModel) {
        if (i3 == 1) {
            return shapeAppearanceModel.m77602h();
        }
        if (i3 != 2) {
            return i3 != 3 ? shapeAppearanceModel.m77608o() : shapeAppearanceModel.m77609p();
        }
        return shapeAppearanceModel.m77607n();
    }

    /* JADX INFO: renamed from: k */
    public static ShapeAppearancePathProvider m77662k() {
        return Lazy.f84360a;
    }

    /* JADX INFO: renamed from: l */
    private boolean m77663l(Path path, int i3) {
        this.f84358k.reset();
        this.f84348a[i3].m77679d(this.f84349b[i3], this.f84358k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f84358k.computeBounds(rectF, true);
        path.op(this.f84358k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    private void m77664m(ShapeAppearancePathSpec shapeAppearancePathSpec, int i3) {
        m77659h(i3, shapeAppearancePathSpec.f84361a).m77514c(this.f84348a[i3], 90.0f, shapeAppearancePathSpec.f84365e, shapeAppearancePathSpec.f84363c, m77658g(i3, shapeAppearancePathSpec.f84361a));
        float fM77654a = m77654a(i3);
        this.f84349b[i3].reset();
        m77657f(i3, shapeAppearancePathSpec.f84363c, this.f84351d);
        Matrix matrix = this.f84349b[i3];
        PointF pointF = this.f84351d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f84349b[i3].preRotate(fM77654a);
    }

    /* JADX INFO: renamed from: n */
    private void m77665n(int i3) {
        this.f84355h[0] = this.f84348a[i3].m77682i();
        this.f84355h[1] = this.f84348a[i3].m77683j();
        this.f84349b[i3].mapPoints(this.f84355h);
        float fM77654a = m77654a(i3);
        this.f84350c[i3].reset();
        Matrix matrix = this.f84350c[i3];
        float[] fArr = this.f84355h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f84350c[i3].preRotate(fM77654a);
    }

    /* JADX INFO: renamed from: d */
    public void m77666d(ShapeAppearanceModel shapeAppearanceModel, float f3, RectF rectF, Path path) {
        m77667e(shapeAppearanceModel, f3, rectF, null, path);
    }

    /* JADX INFO: renamed from: e */
    public void m77667e(ShapeAppearanceModel shapeAppearanceModel, float f3, RectF rectF, PathListener pathListener, Path path) {
        path.rewind();
        this.f84352e.rewind();
        this.f84353f.rewind();
        this.f84353f.addRect(rectF, Path.Direction.CW);
        ShapeAppearancePathSpec shapeAppearancePathSpec = new ShapeAppearancePathSpec(shapeAppearanceModel, f3, rectF, pathListener, path);
        for (int i3 = 0; i3 < 4; i3++) {
            m77664m(shapeAppearancePathSpec, i3);
            m77665n(i3);
        }
        for (int i4 = 0; i4 < 4; i4++) {
            m77655b(shapeAppearancePathSpec, i4);
            m77656c(shapeAppearancePathSpec, i4);
        }
        path.close();
        this.f84352e.close();
        if (this.f84352e.isEmpty()) {
            return;
        }
        path.op(this.f84352e, Path.Op.UNION);
    }
}
