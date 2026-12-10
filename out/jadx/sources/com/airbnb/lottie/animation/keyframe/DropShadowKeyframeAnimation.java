package com.airbnb.lottie.animation.keyframe;

import android.graphics.Color;
import android.graphics.Paint;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.parser.DropShadowEffect;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: loaded from: classes12.dex */
public class DropShadowKeyframeAnimation implements BaseKeyframeAnimation.AnimationListener {

    /* JADX INFO: renamed from: a */
    private final BaseKeyframeAnimation.AnimationListener f51273a;

    /* JADX INFO: renamed from: b */
    private final BaseKeyframeAnimation f51274b;

    /* JADX INFO: renamed from: c */
    private final BaseKeyframeAnimation f51275c;

    /* JADX INFO: renamed from: d */
    private final BaseKeyframeAnimation f51276d;

    /* JADX INFO: renamed from: e */
    private final BaseKeyframeAnimation f51277e;

    /* JADX INFO: renamed from: f */
    private final BaseKeyframeAnimation f51278f;

    /* JADX INFO: renamed from: g */
    private boolean f51279g = true;

    public DropShadowKeyframeAnimation(BaseKeyframeAnimation.AnimationListener animationListener, BaseLayer baseLayer, DropShadowEffect dropShadowEffect) {
        this.f51273a = animationListener;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m = dropShadowEffect.m44180a().mo43944m();
        this.f51274b = baseKeyframeAnimationMo43944m;
        baseKeyframeAnimationMo43944m.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m2 = dropShadowEffect.m44183d().mo43944m();
        this.f51275c = baseKeyframeAnimationMo43944m2;
        baseKeyframeAnimationMo43944m2.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m2);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m3 = dropShadowEffect.m44181b().mo43944m();
        this.f51276d = baseKeyframeAnimationMo43944m3;
        baseKeyframeAnimationMo43944m3.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m3);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m4 = dropShadowEffect.m44182c().mo43944m();
        this.f51277e = baseKeyframeAnimationMo43944m4;
        baseKeyframeAnimationMo43944m4.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m4);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m5 = dropShadowEffect.m44184e().mo43944m();
        this.f51278f = baseKeyframeAnimationMo43944m5;
        baseKeyframeAnimationMo43944m5.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m5);
    }

    /* JADX INFO: renamed from: a */
    public void m43864a(Paint paint) {
        if (this.f51279g) {
            this.f51279g = false;
            double dFloatValue = ((double) ((Float) this.f51276d.mo43848h()).floatValue()) * 0.017453292519943295d;
            float fFloatValue = ((Float) this.f51277e.mo43848h()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.f51274b.mo43848h()).intValue();
            paint.setShadowLayer(((Float) this.f51278f.mo43848h()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.f51275c.mo43848h()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m43865b(LottieValueCallback lottieValueCallback) {
        this.f51274b.m43854n(lottieValueCallback);
    }

    /* JADX INFO: renamed from: c */
    public void m43866c(LottieValueCallback lottieValueCallback) {
        this.f51276d.m43854n(lottieValueCallback);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        this.f51279g = true;
        this.f51273a.mo43798d();
    }

    /* JADX INFO: renamed from: e */
    public void m43867e(LottieValueCallback lottieValueCallback) {
        this.f51277e.m43854n(lottieValueCallback);
    }

    /* JADX INFO: renamed from: f */
    public void m43868f(final LottieValueCallback lottieValueCallback) {
        if (lottieValueCallback == null) {
            this.f51275c.m43854n(null);
        } else {
            this.f51275c.m43854n(new LottieValueCallback<Float>() { // from class: com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation.1
                @Override // com.airbnb.lottie.value.LottieValueCallback
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Float mo43598a(LottieFrameInfo lottieFrameInfo) {
                    Float f3 = (Float) lottieValueCallback.mo43598a(lottieFrameInfo);
                    if (f3 == null) {
                        return null;
                    }
                    return Float.valueOf(f3.floatValue() * 2.55f);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public void m43869g(LottieValueCallback lottieValueCallback) {
        this.f51278f.m43854n(lottieValueCallback);
    }
}
