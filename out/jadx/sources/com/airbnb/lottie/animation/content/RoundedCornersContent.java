package com.airbnb.lottie.animation.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class RoundedCornersContent implements ShapeModifierContent, BaseKeyframeAnimation.AnimationListener {

    /* JADX INFO: renamed from: a */
    private final LottieDrawable f51236a;

    /* JADX INFO: renamed from: b */
    private final String f51237b;

    /* JADX INFO: renamed from: c */
    private final BaseKeyframeAnimation f51238c;

    /* JADX INFO: renamed from: d */
    private ShapeData f51239d;

    public RoundedCornersContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RoundedCorners roundedCorners) {
        this.f51236a = lottieDrawable;
        this.f51237b = roundedCorners.m44021c();
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m = roundedCorners.m44020b().mo43944m();
        this.f51238c = baseKeyframeAnimationMo43944m;
        baseLayer.m44084i(baseKeyframeAnimationMo43944m);
        baseKeyframeAnimationMo43944m.m43842a(this);
    }

    /* JADX INFO: renamed from: b */
    private static int m43828b(int i3, int i4) {
        int i5 = i3 / i4;
        return ((i3 ^ i4) >= 0 || i4 * i5 == i3) ? i5 : i5 - 1;
    }

    /* JADX INFO: renamed from: g */
    private static int m43829g(int i3, int i4) {
        return i3 - (m43828b(i3, i4) * i4);
    }

    /* JADX INFO: renamed from: i */
    private ShapeData m43830i(ShapeData shapeData) {
        List listM44022a = shapeData.m44022a();
        boolean zM44025d = shapeData.m44025d();
        int size = listM44022a.size() - 1;
        int i3 = 0;
        while (size >= 0) {
            CubicCurveData cubicCurveData = (CubicCurveData) listM44022a.get(size);
            CubicCurveData cubicCurveData2 = (CubicCurveData) listM44022a.get(m43829g(size - 1, listM44022a.size()));
            PointF pointFM43916c = (size != 0 || zM44025d) ? cubicCurveData2.m43916c() : shapeData.m44023b();
            i3 = (((size != 0 || zM44025d) ? cubicCurveData2.m43915b() : pointFM43916c).equals(pointFM43916c) && cubicCurveData.m43914a().equals(pointFM43916c) && !(!shapeData.m44025d() && size == 0 && size == listM44022a.size() - 1)) ? i3 + 2 : i3 + 1;
            size--;
        }
        ShapeData shapeData2 = this.f51239d;
        if (shapeData2 == null || shapeData2.m44022a().size() != i3) {
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList.add(new CubicCurveData());
            }
            this.f51239d = new ShapeData(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f51239d.m44026e(zM44025d);
        return this.f51239d;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        this.f51236a.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    @Override // com.airbnb.lottie.animation.content.ShapeModifierContent
    /* JADX INFO: renamed from: f */
    public ShapeData mo43831f(ShapeData shapeData) {
        boolean z2;
        List listM44022a = shapeData.m44022a();
        if (listM44022a.size() <= 2) {
            return shapeData;
        }
        float fFloatValue = ((Float) this.f51238c.mo43848h()).floatValue();
        if (fFloatValue == 0.0f) {
            return shapeData;
        }
        ShapeData shapeDataM43830i = m43830i(shapeData);
        shapeDataM43830i.m44027f(shapeData.m44023b().x, shapeData.m44023b().y);
        List listM44022a2 = shapeDataM43830i.m44022a();
        boolean zM44025d = shapeData.m44025d();
        int i3 = 0;
        int i4 = 0;
        while (i3 < listM44022a.size()) {
            CubicCurveData cubicCurveData = (CubicCurveData) listM44022a.get(i3);
            CubicCurveData cubicCurveData2 = (CubicCurveData) listM44022a.get(m43829g(i3 - 1, listM44022a.size()));
            CubicCurveData cubicCurveData3 = (CubicCurveData) listM44022a.get(m43829g(i3 - 2, listM44022a.size()));
            PointF pointFM43916c = (i3 != 0 || zM44025d) ? cubicCurveData2.m43916c() : shapeData.m44023b();
            PointF pointFM43915b = (i3 != 0 || zM44025d) ? cubicCurveData2.m43915b() : pointFM43916c;
            PointF pointFM43914a = cubicCurveData.m43914a();
            PointF pointFM43916c2 = cubicCurveData3.m43916c();
            PointF pointFM43916c3 = cubicCurveData.m43916c();
            if (!shapeData.m44025d() && i3 == 0) {
                z2 = i3 == listM44022a.size() + (-1);
            }
            if (pointFM43915b.equals(pointFM43916c) && pointFM43914a.equals(pointFM43916c) && !z2) {
                float f3 = pointFM43916c.x;
                float f4 = f3 - pointFM43916c2.x;
                float f5 = pointFM43916c.y;
                float f6 = f5 - pointFM43916c2.y;
                float f7 = pointFM43916c3.x - f3;
                float f8 = pointFM43916c3.y - f5;
                float fHypot = (float) Math.hypot(f4, f6);
                float fHypot2 = (float) Math.hypot(f7, f8);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f9 = pointFM43916c.x;
                float f10 = ((pointFM43916c2.x - f9) * fMin) + f9;
                float f11 = pointFM43916c.y;
                float f12 = ((pointFM43916c2.y - f11) * fMin) + f11;
                float f13 = ((pointFM43916c3.x - f9) * fMin2) + f9;
                float f14 = ((pointFM43916c3.y - f11) * fMin2) + f11;
                float f15 = f10 - ((f10 - f9) * 0.5519f);
                float f16 = f12 - ((f12 - f11) * 0.5519f);
                float f17 = f13 - ((f13 - f9) * 0.5519f);
                float f18 = f14 - ((f14 - f11) * 0.5519f);
                CubicCurveData cubicCurveData4 = (CubicCurveData) listM44022a2.get(m43829g(i4 - 1, listM44022a2.size()));
                CubicCurveData cubicCurveData5 = (CubicCurveData) listM44022a2.get(i4);
                cubicCurveData4.m43918e(f10, f12);
                cubicCurveData4.m43919f(f10, f12);
                if (i3 == 0) {
                    shapeDataM43830i.m44027f(f10, f12);
                }
                cubicCurveData5.m43917d(f15, f16);
                CubicCurveData cubicCurveData6 = (CubicCurveData) listM44022a2.get(i4 + 1);
                cubicCurveData5.m43918e(f17, f18);
                cubicCurveData5.m43919f(f13, f14);
                cubicCurveData6.m43917d(f13, f14);
                i4 += 2;
            } else {
                CubicCurveData cubicCurveData7 = (CubicCurveData) listM44022a2.get(m43829g(i4 - 1, listM44022a2.size()));
                CubicCurveData cubicCurveData8 = (CubicCurveData) listM44022a2.get(i4);
                cubicCurveData7.m43918e(cubicCurveData2.m43916c().x, cubicCurveData2.m43916c().y);
                cubicCurveData7.m43919f(cubicCurveData2.m43916c().x, cubicCurveData2.m43916c().y);
                cubicCurveData8.m43917d(cubicCurveData.m43916c().x, cubicCurveData.m43916c().y);
                i4++;
            }
            i3++;
            listM44022a = listM44022a;
        }
        return shapeDataM43830i;
    }

    /* JADX INFO: renamed from: h */
    public BaseKeyframeAnimation m43832h() {
        return this.f51238c;
    }
}
