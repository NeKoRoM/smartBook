package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: loaded from: classes2.dex */
public class StrokeContent extends BaseStrokeContent {

    /* JADX INFO: renamed from: r */
    private final BaseLayer f51247r;

    /* JADX INFO: renamed from: s */
    private final String f51248s;

    /* JADX INFO: renamed from: t */
    private final boolean f51249t;

    /* JADX INFO: renamed from: u */
    private final BaseKeyframeAnimation f51250u;

    /* JADX INFO: renamed from: v */
    private BaseKeyframeAnimation f51251v;

    public StrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeStroke shapeStroke) {
        super(lottieDrawable, baseLayer, shapeStroke.m44039b().m44049a(), shapeStroke.m44042e().m44050a(), shapeStroke.m44044g(), shapeStroke.m44046i(), shapeStroke.m44047j(), shapeStroke.m44043f(), shapeStroke.m44041d());
        this.f51247r = baseLayer;
        this.f51248s = shapeStroke.m44045h();
        this.f51249t = shapeStroke.m44048k();
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m = shapeStroke.m44040c().mo43944m();
        this.f51250u = baseKeyframeAnimationMo43944m;
        baseKeyframeAnimationMo43944m.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m);
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: c */
    public void mo43797c(Canvas canvas, Matrix matrix, int i3) {
        if (this.f51249t) {
            return;
        }
        this.f51116i.setColor(((ColorKeyframeAnimation) this.f51250u).m43861p());
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51251v;
        if (baseKeyframeAnimation != null) {
            this.f51116i.setColorFilter((ColorFilter) baseKeyframeAnimation.mo43848h());
        }
        super.mo43797c(canvas, matrix, i3);
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        super.mo43800g(obj, lottieValueCallback);
        if (obj == LottieProperty.f50997b) {
            this.f51250u.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50991K) {
            BaseKeyframeAnimation baseKeyframeAnimation = this.f51251v;
            if (baseKeyframeAnimation != null) {
                this.f51247r.m44078H(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f51251v = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51251v = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m43842a(this);
            this.f51247r.m44084i(this.f51250u);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f51248s;
    }
}
