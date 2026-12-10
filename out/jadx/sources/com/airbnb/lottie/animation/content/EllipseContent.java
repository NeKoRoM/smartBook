package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EllipseContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {

    /* JADX INFO: renamed from: b */
    private final String f51140b;

    /* JADX INFO: renamed from: c */
    private final LottieDrawable f51141c;

    /* JADX INFO: renamed from: d */
    private final BaseKeyframeAnimation f51142d;

    /* JADX INFO: renamed from: e */
    private final BaseKeyframeAnimation f51143e;

    /* JADX INFO: renamed from: f */
    private final CircleShape f51144f;

    /* JADX INFO: renamed from: h */
    private boolean f51146h;

    /* JADX INFO: renamed from: a */
    private final Path f51139a = new Path();

    /* JADX INFO: renamed from: g */
    private final CompoundTrimPathContent f51145g = new CompoundTrimPathContent();

    public EllipseContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, CircleShape circleShape) {
        this.f51140b = circleShape.m43960b();
        this.f51141c = lottieDrawable;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m = circleShape.m43962d().mo43944m();
        this.f51142d = baseKeyframeAnimationMo43944m;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m2 = circleShape.m43961c().mo43944m();
        this.f51143e = baseKeyframeAnimationMo43944m2;
        this.f51144f = circleShape;
        baseLayer.m44084i(baseKeyframeAnimationMo43944m);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m2);
        baseKeyframeAnimationMo43944m.m43842a(this);
        baseKeyframeAnimationMo43944m2.m43842a(this);
    }

    /* JADX INFO: renamed from: b */
    private void m43812b() {
        this.f51146h = false;
        this.f51141c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    /* JADX INFO: renamed from: F */
    public Path mo43809F() {
        if (this.f51146h) {
            return this.f51139a;
        }
        this.f51139a.reset();
        if (this.f51144f.m43963e()) {
            this.f51146h = true;
            return this.f51139a;
        }
        PointF pointF = (PointF) this.f51142d.mo43848h();
        float f3 = pointF.x / 2.0f;
        float f4 = pointF.y / 2.0f;
        float f5 = f3 * 0.55228f;
        float f6 = 0.55228f * f4;
        this.f51139a.reset();
        if (this.f51144f.m43964f()) {
            float f7 = -f4;
            this.f51139a.moveTo(0.0f, f7);
            float f8 = 0.0f - f5;
            float f9 = -f3;
            float f10 = 0.0f - f6;
            this.f51139a.cubicTo(f8, f7, f9, f10, f9, 0.0f);
            float f11 = f6 + 0.0f;
            this.f51139a.cubicTo(f9, f11, f8, f4, 0.0f, f4);
            float f12 = f5 + 0.0f;
            this.f51139a.cubicTo(f12, f4, f3, f11, f3, 0.0f);
            this.f51139a.cubicTo(f3, f10, f12, f7, 0.0f, f7);
        } else {
            float f13 = -f4;
            this.f51139a.moveTo(0.0f, f13);
            float f14 = f5 + 0.0f;
            float f15 = 0.0f - f6;
            this.f51139a.cubicTo(f14, f13, f3, f15, f3, 0.0f);
            float f16 = f6 + 0.0f;
            this.f51139a.cubicTo(f3, f16, f14, f4, 0.0f, f4);
            float f17 = 0.0f - f5;
            float f18 = -f3;
            this.f51139a.cubicTo(f17, f4, f18, f16, f18, 0.0f);
            this.f51139a.cubicTo(f18, f15, f17, f13, 0.0f, f13);
        }
        PointF pointF2 = (PointF) this.f51143e.mo43848h();
        this.f51139a.offset(pointF2.x, pointF2.y);
        this.f51139a.close();
        this.f51145g.m43805b(this.f51139a);
        this.f51146h = true;
        return this.f51139a;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        m43812b();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            Content content = (Content) list.get(i3);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m43838j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f51145g.m43804a(trimPathContent);
                    trimPathContent.m43834b(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        if (obj == LottieProperty.f51006k) {
            this.f51142d.m43854n(lottieValueCallback);
        } else if (obj == LottieProperty.f51009n) {
            this.f51143e.m43854n(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f51140b;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: h */
    public void mo43801h(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        MiscUtils.m44345k(keyPath, i3, list, keyPath2, this);
    }
}
