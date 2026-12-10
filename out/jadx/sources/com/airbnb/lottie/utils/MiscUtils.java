package com.airbnb.lottie.utils;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.animation.content.KeyPathElementContent;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeData;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class MiscUtils {

    /* JADX INFO: renamed from: a */
    private static final PointF f51816a = new PointF();

    /* JADX INFO: renamed from: a */
    public static PointF m44335a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* JADX INFO: renamed from: b */
    public static float m44336b(float f3, float f4, float f5) {
        return Math.max(f4, Math.min(f5, f3));
    }

    /* JADX INFO: renamed from: c */
    public static int m44337c(int i3, int i4, int i5) {
        return Math.max(i4, Math.min(i5, i3));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m44338d(float f3, float f4, float f5) {
        return f3 >= f4 && f3 <= f5;
    }

    /* JADX INFO: renamed from: e */
    private static int m44339e(int i3, int i4) {
        int i5 = i3 / i4;
        return (((i3 ^ i4) >= 0) || i3 % i4 == 0) ? i5 : i5 - 1;
    }

    /* JADX INFO: renamed from: f */
    static int m44340f(float f3, float f4) {
        return m44341g((int) f3, (int) f4);
    }

    /* JADX INFO: renamed from: g */
    private static int m44341g(int i3, int i4) {
        return i3 - (i4 * m44339e(i3, i4));
    }

    /* JADX INFO: renamed from: h */
    public static void m44342h(ShapeData shapeData, Path path) {
        path.reset();
        PointF pointFM44023b = shapeData.m44023b();
        path.moveTo(pointFM44023b.x, pointFM44023b.y);
        f51816a.set(pointFM44023b.x, pointFM44023b.y);
        for (int i3 = 0; i3 < shapeData.m44022a().size(); i3++) {
            CubicCurveData cubicCurveData = (CubicCurveData) shapeData.m44022a().get(i3);
            PointF pointFM43914a = cubicCurveData.m43914a();
            PointF pointFM43915b = cubicCurveData.m43915b();
            PointF pointFM43916c = cubicCurveData.m43916c();
            PointF pointF = f51816a;
            if (pointFM43914a.equals(pointF) && pointFM43915b.equals(pointFM43916c)) {
                path.lineTo(pointFM43916c.x, pointFM43916c.y);
            } else {
                path.cubicTo(pointFM43914a.x, pointFM43914a.y, pointFM43915b.x, pointFM43915b.y, pointFM43916c.x, pointFM43916c.y);
            }
            pointF.set(pointFM43916c.x, pointFM43916c.y);
        }
        if (shapeData.m44025d()) {
            path.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static float m44343i(float f3, float f4, float f5) {
        return f3 + (f5 * (f4 - f3));
    }

    /* JADX INFO: renamed from: j */
    public static int m44344j(int i3, int i4, float f3) {
        return (int) (i3 + (f3 * (i4 - i3)));
    }

    /* JADX INFO: renamed from: k */
    public static void m44345k(KeyPath keyPath, int i3, List list, KeyPath keyPath2, KeyPathElementContent keyPathElementContent) {
        if (keyPath.m43931c(keyPathElementContent.getName(), i3)) {
            list.add(keyPath2.m43930a(keyPathElementContent.getName()).m43936i(keyPathElementContent));
        }
    }
}
