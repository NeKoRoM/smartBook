package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class RectangleContent implements BaseKeyframeAnimation.AnimationListener, KeyPathElementContent, PathContent {

    /* JADX INFO: renamed from: c */
    private final String f51217c;

    /* JADX INFO: renamed from: d */
    private final boolean f51218d;

    /* JADX INFO: renamed from: e */
    private final LottieDrawable f51219e;

    /* JADX INFO: renamed from: f */
    private final BaseKeyframeAnimation f51220f;

    /* JADX INFO: renamed from: g */
    private final BaseKeyframeAnimation f51221g;

    /* JADX INFO: renamed from: h */
    private final BaseKeyframeAnimation f51222h;

    /* JADX INFO: renamed from: k */
    private boolean f51225k;

    /* JADX INFO: renamed from: a */
    private final Path f51215a = new Path();

    /* JADX INFO: renamed from: b */
    private final RectF f51216b = new RectF();

    /* JADX INFO: renamed from: i */
    private final CompoundTrimPathContent f51223i = new CompoundTrimPathContent();

    /* JADX INFO: renamed from: j */
    private BaseKeyframeAnimation f51224j = null;

    public RectangleContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RectangleShape rectangleShape) {
        this.f51217c = rectangleShape.m44011c();
        this.f51218d = rectangleShape.m44014f();
        this.f51219e = lottieDrawable;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m = rectangleShape.m44012d().mo43944m();
        this.f51220f = baseKeyframeAnimationMo43944m;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m2 = rectangleShape.m44013e().mo43944m();
        this.f51221g = baseKeyframeAnimationMo43944m2;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m3 = rectangleShape.m44010b().mo43944m();
        this.f51222h = baseKeyframeAnimationMo43944m3;
        baseLayer.m44084i(baseKeyframeAnimationMo43944m);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m2);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m3);
        baseKeyframeAnimationMo43944m.m43842a(this);
        baseKeyframeAnimationMo43944m2.m43842a(this);
        baseKeyframeAnimationMo43944m3.m43842a(this);
    }

    /* JADX INFO: renamed from: b */
    private void m43827b() {
        this.f51225k = false;
        this.f51219e.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    /* JADX INFO: renamed from: F */
    public Path mo43809F() {
        BaseKeyframeAnimation baseKeyframeAnimation;
        if (this.f51225k) {
            return this.f51215a;
        }
        this.f51215a.reset();
        if (this.f51218d) {
            this.f51225k = true;
            return this.f51215a;
        }
        PointF pointF = (PointF) this.f51221g.mo43848h();
        float f3 = pointF.x / 2.0f;
        float f4 = pointF.y / 2.0f;
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51222h;
        float fM43871p = baseKeyframeAnimation2 == null ? 0.0f : ((FloatKeyframeAnimation) baseKeyframeAnimation2).m43871p();
        if (fM43871p == 0.0f && (baseKeyframeAnimation = this.f51224j) != null) {
            fM43871p = Math.min(((Float) baseKeyframeAnimation.mo43848h()).floatValue(), Math.min(f3, f4));
        }
        float fMin = Math.min(f3, f4);
        if (fM43871p > fMin) {
            fM43871p = fMin;
        }
        PointF pointF2 = (PointF) this.f51220f.mo43848h();
        this.f51215a.moveTo(pointF2.x + f3, (pointF2.y - f4) + fM43871p);
        this.f51215a.lineTo(pointF2.x + f3, (pointF2.y + f4) - fM43871p);
        if (fM43871p > 0.0f) {
            RectF rectF = this.f51216b;
            float f5 = pointF2.x;
            float f6 = fM43871p * 2.0f;
            float f7 = pointF2.y;
            rectF.set((f5 + f3) - f6, (f7 + f4) - f6, f5 + f3, f7 + f4);
            this.f51215a.arcTo(this.f51216b, 0.0f, 90.0f, false);
        }
        this.f51215a.lineTo((pointF2.x - f3) + fM43871p, pointF2.y + f4);
        if (fM43871p > 0.0f) {
            RectF rectF2 = this.f51216b;
            float f8 = pointF2.x;
            float f9 = pointF2.y;
            float f10 = fM43871p * 2.0f;
            rectF2.set(f8 - f3, (f9 + f4) - f10, (f8 - f3) + f10, f9 + f4);
            this.f51215a.arcTo(this.f51216b, 90.0f, 90.0f, false);
        }
        this.f51215a.lineTo(pointF2.x - f3, (pointF2.y - f4) + fM43871p);
        if (fM43871p > 0.0f) {
            RectF rectF3 = this.f51216b;
            float f11 = pointF2.x;
            float f12 = pointF2.y;
            float f13 = fM43871p * 2.0f;
            rectF3.set(f11 - f3, f12 - f4, (f11 - f3) + f13, (f12 - f4) + f13);
            this.f51215a.arcTo(this.f51216b, 180.0f, 90.0f, false);
        }
        this.f51215a.lineTo((pointF2.x + f3) - fM43871p, pointF2.y - f4);
        if (fM43871p > 0.0f) {
            RectF rectF4 = this.f51216b;
            float f14 = pointF2.x;
            float f15 = fM43871p * 2.0f;
            float f16 = pointF2.y;
            rectF4.set((f14 + f3) - f15, f16 - f4, f14 + f3, (f16 - f4) + f15);
            this.f51215a.arcTo(this.f51216b, 270.0f, 90.0f, false);
        }
        this.f51215a.close();
        this.f51223i.m43805b(this.f51215a);
        this.f51225k = true;
        return this.f51215a;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        m43827b();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            Content content = (Content) list.get(i3);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m43838j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f51223i.m43804a(trimPathContent);
                    trimPathContent.m43834b(this);
                } else if (content instanceof RoundedCornersContent) {
                    this.f51224j = ((RoundedCornersContent) content).m43832h();
                }
            } else if (content instanceof RoundedCornersContent) {
                this.f51224j = ((RoundedCornersContent) content).m43832h();
            }
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        if (obj == LottieProperty.f51007l) {
            this.f51221g.m43854n(lottieValueCallback);
        } else if (obj == LottieProperty.f51009n) {
            this.f51220f.m43854n(lottieValueCallback);
        } else if (obj == LottieProperty.f51008m) {
            this.f51222h.m43854n(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f51217c;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: h */
    public void mo43801h(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        MiscUtils.m44345k(keyPath, i3, list, keyPath2, this);
    }
}
