package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class ShapeData {

    /* JADX INFO: renamed from: a */
    private final List f51490a;

    /* JADX INFO: renamed from: b */
    private PointF f51491b;

    /* JADX INFO: renamed from: c */
    private boolean f51492c;

    public ShapeData() {
        this.f51490a = new ArrayList();
    }

    public ShapeData(PointF pointF, boolean z2, List list) {
        this.f51491b = pointF;
        this.f51492c = z2;
        this.f51490a = new ArrayList(list);
    }

    /* JADX INFO: renamed from: a */
    public List m44022a() {
        return this.f51490a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m44023b() {
        return this.f51491b;
    }

    /* JADX INFO: renamed from: c */
    public void m44024c(ShapeData shapeData, ShapeData shapeData2, float f3) {
        if (this.f51491b == null) {
            this.f51491b = new PointF();
        }
        this.f51492c = shapeData.m44025d() || shapeData2.m44025d();
        if (shapeData.m44022a().size() != shapeData2.m44022a().size()) {
            Logger.m44309c("Curves must have the same number of control points. Shape 1: " + shapeData.m44022a().size() + "\tShape 2: " + shapeData2.m44022a().size());
        }
        int iMin = Math.min(shapeData.m44022a().size(), shapeData2.m44022a().size());
        if (this.f51490a.size() < iMin) {
            for (int size = this.f51490a.size(); size < iMin; size++) {
                this.f51490a.add(new CubicCurveData());
            }
        } else if (this.f51490a.size() > iMin) {
            for (int size2 = this.f51490a.size() - 1; size2 >= iMin; size2--) {
                List list = this.f51490a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM44023b = shapeData.m44023b();
        PointF pointFM44023b2 = shapeData2.m44023b();
        m44027f(MiscUtils.m44343i(pointFM44023b.x, pointFM44023b2.x, f3), MiscUtils.m44343i(pointFM44023b.y, pointFM44023b2.y, f3));
        for (int size3 = this.f51490a.size() - 1; size3 >= 0; size3--) {
            CubicCurveData cubicCurveData = (CubicCurveData) shapeData.m44022a().get(size3);
            CubicCurveData cubicCurveData2 = (CubicCurveData) shapeData2.m44022a().get(size3);
            PointF pointFM43914a = cubicCurveData.m43914a();
            PointF pointFM43915b = cubicCurveData.m43915b();
            PointF pointFM43916c = cubicCurveData.m43916c();
            PointF pointFM43914a2 = cubicCurveData2.m43914a();
            PointF pointFM43915b2 = cubicCurveData2.m43915b();
            PointF pointFM43916c2 = cubicCurveData2.m43916c();
            ((CubicCurveData) this.f51490a.get(size3)).m43917d(MiscUtils.m44343i(pointFM43914a.x, pointFM43914a2.x, f3), MiscUtils.m44343i(pointFM43914a.y, pointFM43914a2.y, f3));
            ((CubicCurveData) this.f51490a.get(size3)).m43918e(MiscUtils.m44343i(pointFM43915b.x, pointFM43915b2.x, f3), MiscUtils.m44343i(pointFM43915b.y, pointFM43915b2.y, f3));
            ((CubicCurveData) this.f51490a.get(size3)).m43919f(MiscUtils.m44343i(pointFM43916c.x, pointFM43916c2.x, f3), MiscUtils.m44343i(pointFM43916c.y, pointFM43916c2.y, f3));
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m44025d() {
        return this.f51492c;
    }

    /* JADX INFO: renamed from: e */
    public void m44026e(boolean z2) {
        this.f51492c = z2;
    }

    /* JADX INFO: renamed from: f */
    public void m44027f(float f3, float f4) {
        if (this.f51491b == null) {
            this.f51491b = new PointF();
        }
        this.f51491b.set(f3, f4);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f51490a.size() + "closed=" + this.f51492c + '}';
    }
}
