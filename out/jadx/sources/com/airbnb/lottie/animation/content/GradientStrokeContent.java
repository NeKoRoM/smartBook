package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes9.dex */
public class GradientStrokeContent extends BaseStrokeContent {

    /* JADX INFO: renamed from: A */
    private final BaseKeyframeAnimation f51181A;

    /* JADX INFO: renamed from: B */
    private ValueCallbackKeyframeAnimation f51182B;

    /* JADX INFO: renamed from: r */
    private final String f51183r;

    /* JADX INFO: renamed from: s */
    private final boolean f51184s;

    /* JADX INFO: renamed from: t */
    private final LongSparseArray f51185t;

    /* JADX INFO: renamed from: u */
    private final LongSparseArray f51186u;

    /* JADX INFO: renamed from: v */
    private final RectF f51187v;

    /* JADX INFO: renamed from: w */
    private final GradientType f51188w;

    /* JADX INFO: renamed from: x */
    private final int f51189x;

    /* JADX INFO: renamed from: y */
    private final BaseKeyframeAnimation f51190y;

    /* JADX INFO: renamed from: z */
    private final BaseKeyframeAnimation f51191z;

    public GradientStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientStroke gradientStroke) {
        super(lottieDrawable, baseLayer, gradientStroke.m43977b().m44049a(), gradientStroke.m43982g().m44050a(), gradientStroke.m43984i(), gradientStroke.m43986k(), gradientStroke.m43988m(), gradientStroke.m43983h(), gradientStroke.m43978c());
        this.f51185t = new LongSparseArray();
        this.f51186u = new LongSparseArray();
        this.f51187v = new RectF();
        this.f51183r = gradientStroke.m43985j();
        this.f51188w = gradientStroke.m43981f();
        this.f51184s = gradientStroke.m43989n();
        this.f51189x = (int) (lottieDrawable.m43710F().m43604d() / 32.0f);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m = gradientStroke.m43980e().mo43944m();
        this.f51190y = baseKeyframeAnimationMo43944m;
        baseKeyframeAnimationMo43944m.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m2 = gradientStroke.m43987l().mo43944m();
        this.f51191z = baseKeyframeAnimationMo43944m2;
        baseKeyframeAnimationMo43944m2.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m2);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m3 = gradientStroke.m43979d().mo43944m();
        this.f51181A = baseKeyframeAnimationMo43944m3;
        baseKeyframeAnimationMo43944m3.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m3);
    }

    /* JADX INFO: renamed from: j */
    private int[] m43817j(int[] iArr) {
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.f51182B;
        if (valueCallbackKeyframeAnimation != null) {
            Integer[] numArr = (Integer[]) valueCallbackKeyframeAnimation.mo43848h();
            int i3 = 0;
            if (iArr.length == numArr.length) {
                while (i3 < iArr.length) {
                    iArr[i3] = numArr[i3].intValue();
                    i3++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i3 < numArr.length) {
                    iArr[i3] = numArr[i3].intValue();
                    i3++;
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: k */
    private int m43818k() {
        int iRound = Math.round(this.f51191z.m43847f() * this.f51189x);
        int iRound2 = Math.round(this.f51181A.m43847f() * this.f51189x);
        int iRound3 = Math.round(this.f51190y.m43847f() * this.f51189x);
        int i3 = iRound != 0 ? IronSourceError.ERROR_NON_EXISTENT_INSTANCE * iRound : 17;
        if (iRound2 != 0) {
            i3 = i3 * 31 * iRound2;
        }
        return iRound3 != 0 ? i3 * 31 * iRound3 : i3;
    }

    /* JADX INFO: renamed from: l */
    private LinearGradient m43819l() {
        long jM43818k = m43818k();
        LinearGradient linearGradient = (LinearGradient) this.f51185t.m2331e(jM43818k);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f51191z.mo43848h();
        PointF pointF2 = (PointF) this.f51181A.mo43848h();
        GradientColor gradientColor = (GradientColor) this.f51190y.mo43848h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m43817j(gradientColor.m43965a()), gradientColor.m43966b(), Shader.TileMode.CLAMP);
        this.f51185t.m2336m(jM43818k, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: m */
    private RadialGradient m43820m() {
        long jM43818k = m43818k();
        RadialGradient radialGradient = (RadialGradient) this.f51186u.m2331e(jM43818k);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f51191z.mo43848h();
        PointF pointF2 = (PointF) this.f51181A.mo43848h();
        GradientColor gradientColor = (GradientColor) this.f51190y.mo43848h();
        int[] iArrM43817j = m43817j(gradientColor.m43965a());
        float[] fArrM43966b = gradientColor.m43966b();
        float f3 = pointF.x;
        float f4 = pointF.y;
        RadialGradient radialGradient2 = new RadialGradient(f3, f4, (float) Math.hypot(pointF2.x - f3, pointF2.y - f4), iArrM43817j, fArrM43966b, Shader.TileMode.CLAMP);
        this.f51186u.m2336m(jM43818k, radialGradient2);
        return radialGradient2;
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: c */
    public void mo43797c(Canvas canvas, Matrix matrix, int i3) {
        if (this.f51184s) {
            return;
        }
        mo43796a(this.f51187v, matrix, false);
        Shader shaderM43819l = this.f51188w == GradientType.LINEAR ? m43819l() : m43820m();
        shaderM43819l.setLocalMatrix(matrix);
        this.f51116i.setShader(shaderM43819l);
        super.mo43797c(canvas, matrix, i3);
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        super.mo43800g(obj, lottieValueCallback);
        if (obj == LottieProperty.f50992L) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.f51182B;
            if (valueCallbackKeyframeAnimation != null) {
                this.f51113f.m44078H(valueCallbackKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f51182B = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51182B = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m43842a(this);
            this.f51113f.m44084i(this.f51182B);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f51183r;
    }
}
