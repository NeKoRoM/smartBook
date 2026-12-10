package com.airbnb.lottie.animation.keyframe;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public class TransformKeyframeAnimation {

    /* JADX INFO: renamed from: a */
    private final Matrix f51307a = new Matrix();

    /* JADX INFO: renamed from: b */
    private final Matrix f51308b;

    /* JADX INFO: renamed from: c */
    private final Matrix f51309c;

    /* JADX INFO: renamed from: d */
    private final Matrix f51310d;

    /* JADX INFO: renamed from: e */
    private final float[] f51311e;

    /* JADX INFO: renamed from: f */
    private BaseKeyframeAnimation f51312f;

    /* JADX INFO: renamed from: g */
    private BaseKeyframeAnimation f51313g;

    /* JADX INFO: renamed from: h */
    private BaseKeyframeAnimation f51314h;

    /* JADX INFO: renamed from: i */
    private BaseKeyframeAnimation f51315i;

    /* JADX INFO: renamed from: j */
    private BaseKeyframeAnimation f51316j;

    /* JADX INFO: renamed from: k */
    private FloatKeyframeAnimation f51317k;

    /* JADX INFO: renamed from: l */
    private FloatKeyframeAnimation f51318l;

    /* JADX INFO: renamed from: m */
    private BaseKeyframeAnimation f51319m;

    /* JADX INFO: renamed from: n */
    private BaseKeyframeAnimation f51320n;

    public TransformKeyframeAnimation(AnimatableTransform animatableTransform) {
        this.f51312f = animatableTransform.m43950c() == null ? null : animatableTransform.m43950c().mo43944m();
        this.f51313g = animatableTransform.m43953f() == null ? null : animatableTransform.m43953f().mo43944m();
        this.f51314h = animatableTransform.m43955h() == null ? null : animatableTransform.m43955h().mo43944m();
        this.f51315i = animatableTransform.m43954g() == null ? null : animatableTransform.m43954g().mo43944m();
        FloatKeyframeAnimation floatKeyframeAnimation = animatableTransform.m43956i() == null ? null : (FloatKeyframeAnimation) animatableTransform.m43956i().mo43944m();
        this.f51317k = floatKeyframeAnimation;
        if (floatKeyframeAnimation != null) {
            this.f51308b = new Matrix();
            this.f51309c = new Matrix();
            this.f51310d = new Matrix();
            this.f51311e = new float[9];
        } else {
            this.f51308b = null;
            this.f51309c = null;
            this.f51310d = null;
            this.f51311e = null;
        }
        this.f51318l = animatableTransform.m43957j() == null ? null : (FloatKeyframeAnimation) animatableTransform.m43957j().mo43944m();
        if (animatableTransform.m43952e() != null) {
            this.f51316j = animatableTransform.m43952e().mo43944m();
        }
        if (animatableTransform.m43958k() != null) {
            this.f51319m = animatableTransform.m43958k().mo43944m();
        } else {
            this.f51319m = null;
        }
        if (animatableTransform.m43951d() != null) {
            this.f51320n = animatableTransform.m43951d().mo43944m();
        } else {
            this.f51320n = null;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m43896d() {
        for (int i3 = 0; i3 < 9; i3++) {
            this.f51311e[i3] = 0.0f;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43897a(BaseLayer baseLayer) {
        baseLayer.m44084i(this.f51316j);
        baseLayer.m44084i(this.f51319m);
        baseLayer.m44084i(this.f51320n);
        baseLayer.m44084i(this.f51312f);
        baseLayer.m44084i(this.f51313g);
        baseLayer.m44084i(this.f51314h);
        baseLayer.m44084i(this.f51315i);
        baseLayer.m44084i(this.f51317k);
        baseLayer.m44084i(this.f51318l);
    }

    /* JADX INFO: renamed from: b */
    public void m43898b(BaseKeyframeAnimation.AnimationListener animationListener) {
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51316j;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.m43842a(animationListener);
        }
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51319m;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.m43842a(animationListener);
        }
        BaseKeyframeAnimation baseKeyframeAnimation3 = this.f51320n;
        if (baseKeyframeAnimation3 != null) {
            baseKeyframeAnimation3.m43842a(animationListener);
        }
        BaseKeyframeAnimation baseKeyframeAnimation4 = this.f51312f;
        if (baseKeyframeAnimation4 != null) {
            baseKeyframeAnimation4.m43842a(animationListener);
        }
        BaseKeyframeAnimation baseKeyframeAnimation5 = this.f51313g;
        if (baseKeyframeAnimation5 != null) {
            baseKeyframeAnimation5.m43842a(animationListener);
        }
        BaseKeyframeAnimation baseKeyframeAnimation6 = this.f51314h;
        if (baseKeyframeAnimation6 != null) {
            baseKeyframeAnimation6.m43842a(animationListener);
        }
        BaseKeyframeAnimation baseKeyframeAnimation7 = this.f51315i;
        if (baseKeyframeAnimation7 != null) {
            baseKeyframeAnimation7.m43842a(animationListener);
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f51317k;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.m43842a(animationListener);
        }
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.f51318l;
        if (floatKeyframeAnimation2 != null) {
            floatKeyframeAnimation2.m43842a(animationListener);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m43899c(Object obj, LottieValueCallback lottieValueCallback) {
        if (obj == LottieProperty.f51001f) {
            BaseKeyframeAnimation baseKeyframeAnimation = this.f51312f;
            if (baseKeyframeAnimation == null) {
                this.f51312f = new ValueCallbackKeyframeAnimation(lottieValueCallback, new PointF());
                return true;
            }
            baseKeyframeAnimation.m43854n(lottieValueCallback);
            return true;
        }
        if (obj == LottieProperty.f51002g) {
            BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51313g;
            if (baseKeyframeAnimation2 == null) {
                this.f51313g = new ValueCallbackKeyframeAnimation(lottieValueCallback, new PointF());
                return true;
            }
            baseKeyframeAnimation2.m43854n(lottieValueCallback);
            return true;
        }
        if (obj == LottieProperty.f51003h) {
            BaseKeyframeAnimation baseKeyframeAnimation3 = this.f51313g;
            if (baseKeyframeAnimation3 instanceof SplitDimensionPathKeyframeAnimation) {
                ((SplitDimensionPathKeyframeAnimation) baseKeyframeAnimation3).m43891r(lottieValueCallback);
                return true;
            }
        }
        if (obj == LottieProperty.f51004i) {
            BaseKeyframeAnimation baseKeyframeAnimation4 = this.f51313g;
            if (baseKeyframeAnimation4 instanceof SplitDimensionPathKeyframeAnimation) {
                ((SplitDimensionPathKeyframeAnimation) baseKeyframeAnimation4).m43892s(lottieValueCallback);
                return true;
            }
        }
        if (obj == LottieProperty.f51010o) {
            BaseKeyframeAnimation baseKeyframeAnimation5 = this.f51314h;
            if (baseKeyframeAnimation5 == null) {
                this.f51314h = new ValueCallbackKeyframeAnimation(lottieValueCallback, new ScaleXY());
                return true;
            }
            baseKeyframeAnimation5.m43854n(lottieValueCallback);
            return true;
        }
        if (obj == LottieProperty.f51011p) {
            BaseKeyframeAnimation baseKeyframeAnimation6 = this.f51315i;
            if (baseKeyframeAnimation6 == null) {
                this.f51315i = new ValueCallbackKeyframeAnimation(lottieValueCallback, Float.valueOf(0.0f));
                return true;
            }
            baseKeyframeAnimation6.m43854n(lottieValueCallback);
            return true;
        }
        if (obj == LottieProperty.f50998c) {
            BaseKeyframeAnimation baseKeyframeAnimation7 = this.f51316j;
            if (baseKeyframeAnimation7 == null) {
                this.f51316j = new ValueCallbackKeyframeAnimation(lottieValueCallback, 100);
                return true;
            }
            baseKeyframeAnimation7.m43854n(lottieValueCallback);
            return true;
        }
        if (obj == LottieProperty.f50983C) {
            BaseKeyframeAnimation baseKeyframeAnimation8 = this.f51319m;
            if (baseKeyframeAnimation8 == null) {
                this.f51319m = new ValueCallbackKeyframeAnimation(lottieValueCallback, Float.valueOf(100.0f));
                return true;
            }
            baseKeyframeAnimation8.m43854n(lottieValueCallback);
            return true;
        }
        if (obj == LottieProperty.f50984D) {
            BaseKeyframeAnimation baseKeyframeAnimation9 = this.f51320n;
            if (baseKeyframeAnimation9 == null) {
                this.f51320n = new ValueCallbackKeyframeAnimation(lottieValueCallback, Float.valueOf(100.0f));
                return true;
            }
            baseKeyframeAnimation9.m43854n(lottieValueCallback);
            return true;
        }
        if (obj == LottieProperty.f51012q) {
            if (this.f51317k == null) {
                this.f51317k = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe(Float.valueOf(0.0f))));
            }
            this.f51317k.m43854n(lottieValueCallback);
            return true;
        }
        if (obj != LottieProperty.f51013r) {
            return false;
        }
        if (this.f51318l == null) {
            this.f51318l = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe(Float.valueOf(0.0f))));
        }
        this.f51318l.m43854n(lottieValueCallback);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public BaseKeyframeAnimation m43900e() {
        return this.f51320n;
    }

    /* JADX INFO: renamed from: f */
    public Matrix m43901f() {
        PointF pointF;
        this.f51307a.reset();
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51313g;
        if (baseKeyframeAnimation != null && (pointF = (PointF) baseKeyframeAnimation.mo43848h()) != null) {
            float f3 = pointF.x;
            if (f3 != 0.0f || pointF.y != 0.0f) {
                this.f51307a.preTranslate(f3, pointF.y);
            }
        }
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51315i;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = baseKeyframeAnimation2 instanceof ValueCallbackKeyframeAnimation ? ((Float) baseKeyframeAnimation2.mo43848h()).floatValue() : ((FloatKeyframeAnimation) baseKeyframeAnimation2).m43871p();
            if (fFloatValue != 0.0f) {
                this.f51307a.preRotate(fFloatValue);
            }
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f51317k;
        if (floatKeyframeAnimation != null) {
            FloatKeyframeAnimation floatKeyframeAnimation2 = this.f51318l;
            float fCos = floatKeyframeAnimation2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-floatKeyframeAnimation2.m43871p()) + 90.0f));
            FloatKeyframeAnimation floatKeyframeAnimation3 = this.f51318l;
            float fSin = floatKeyframeAnimation3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-floatKeyframeAnimation3.m43871p()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(floatKeyframeAnimation.m43871p()));
            m43896d();
            float[] fArr = this.f51311e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f4 = -fSin;
            fArr[3] = f4;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f51308b.setValues(fArr);
            m43896d();
            float[] fArr2 = this.f51311e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f51309c.setValues(fArr2);
            m43896d();
            float[] fArr3 = this.f51311e;
            fArr3[0] = fCos;
            fArr3[1] = f4;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f51310d.setValues(fArr3);
            this.f51309c.preConcat(this.f51308b);
            this.f51310d.preConcat(this.f51309c);
            this.f51307a.preConcat(this.f51310d);
        }
        BaseKeyframeAnimation baseKeyframeAnimation3 = this.f51314h;
        if (baseKeyframeAnimation3 != null) {
            ScaleXY scaleXY = (ScaleXY) baseKeyframeAnimation3.mo43848h();
            if (scaleXY.m44395b() != 1.0f || scaleXY.m44396c() != 1.0f) {
                this.f51307a.preScale(scaleXY.m44395b(), scaleXY.m44396c());
            }
        }
        BaseKeyframeAnimation baseKeyframeAnimation4 = this.f51312f;
        if (baseKeyframeAnimation4 != null) {
            PointF pointF2 = (PointF) baseKeyframeAnimation4.mo43848h();
            float f5 = pointF2.x;
            if (f5 != 0.0f || pointF2.y != 0.0f) {
                this.f51307a.preTranslate(-f5, -pointF2.y);
            }
        }
        return this.f51307a;
    }

    /* JADX INFO: renamed from: g */
    public Matrix m43902g(float f3) {
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51313g;
        PointF pointF = baseKeyframeAnimation == null ? null : (PointF) baseKeyframeAnimation.mo43848h();
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51314h;
        ScaleXY scaleXY = baseKeyframeAnimation2 == null ? null : (ScaleXY) baseKeyframeAnimation2.mo43848h();
        this.f51307a.reset();
        if (pointF != null) {
            this.f51307a.preTranslate(pointF.x * f3, pointF.y * f3);
        }
        if (scaleXY != null) {
            double d3 = f3;
            this.f51307a.preScale((float) Math.pow(scaleXY.m44395b(), d3), (float) Math.pow(scaleXY.m44396c(), d3));
        }
        BaseKeyframeAnimation baseKeyframeAnimation3 = this.f51315i;
        if (baseKeyframeAnimation3 != null) {
            float fFloatValue = ((Float) baseKeyframeAnimation3.mo43848h()).floatValue();
            BaseKeyframeAnimation baseKeyframeAnimation4 = this.f51312f;
            PointF pointF2 = baseKeyframeAnimation4 != null ? (PointF) baseKeyframeAnimation4.mo43848h() : null;
            this.f51307a.preRotate(fFloatValue * f3, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return this.f51307a;
    }

    /* JADX INFO: renamed from: h */
    public BaseKeyframeAnimation m43903h() {
        return this.f51316j;
    }

    /* JADX INFO: renamed from: i */
    public BaseKeyframeAnimation m43904i() {
        return this.f51319m;
    }

    /* JADX INFO: renamed from: j */
    public void m43905j(float f3) {
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51316j;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.mo43853m(f3);
        }
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51319m;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.mo43853m(f3);
        }
        BaseKeyframeAnimation baseKeyframeAnimation3 = this.f51320n;
        if (baseKeyframeAnimation3 != null) {
            baseKeyframeAnimation3.mo43853m(f3);
        }
        BaseKeyframeAnimation baseKeyframeAnimation4 = this.f51312f;
        if (baseKeyframeAnimation4 != null) {
            baseKeyframeAnimation4.mo43853m(f3);
        }
        BaseKeyframeAnimation baseKeyframeAnimation5 = this.f51313g;
        if (baseKeyframeAnimation5 != null) {
            baseKeyframeAnimation5.mo43853m(f3);
        }
        BaseKeyframeAnimation baseKeyframeAnimation6 = this.f51314h;
        if (baseKeyframeAnimation6 != null) {
            baseKeyframeAnimation6.mo43853m(f3);
        }
        BaseKeyframeAnimation baseKeyframeAnimation7 = this.f51315i;
        if (baseKeyframeAnimation7 != null) {
            baseKeyframeAnimation7.mo43853m(f3);
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f51317k;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.mo43853m(f3);
        }
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.f51318l;
        if (floatKeyframeAnimation2 != null) {
            floatKeyframeAnimation2.mo43853m(f3);
        }
    }
}
