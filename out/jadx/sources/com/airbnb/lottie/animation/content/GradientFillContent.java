package com.airbnb.lottie.animation.content;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C3826L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class GradientFillContent implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {

    /* JADX INFO: renamed from: a */
    private final String f51160a;

    /* JADX INFO: renamed from: b */
    private final boolean f51161b;

    /* JADX INFO: renamed from: c */
    private final BaseLayer f51162c;

    /* JADX INFO: renamed from: d */
    private final LongSparseArray f51163d = new LongSparseArray();

    /* JADX INFO: renamed from: e */
    private final LongSparseArray f51164e = new LongSparseArray();

    /* JADX INFO: renamed from: f */
    private final Path f51165f;

    /* JADX INFO: renamed from: g */
    private final Paint f51166g;

    /* JADX INFO: renamed from: h */
    private final RectF f51167h;

    /* JADX INFO: renamed from: i */
    private final List f51168i;

    /* JADX INFO: renamed from: j */
    private final GradientType f51169j;

    /* JADX INFO: renamed from: k */
    private final BaseKeyframeAnimation f51170k;

    /* JADX INFO: renamed from: l */
    private final BaseKeyframeAnimation f51171l;

    /* JADX INFO: renamed from: m */
    private final BaseKeyframeAnimation f51172m;

    /* JADX INFO: renamed from: n */
    private final BaseKeyframeAnimation f51173n;

    /* JADX INFO: renamed from: o */
    private BaseKeyframeAnimation f51174o;

    /* JADX INFO: renamed from: p */
    private ValueCallbackKeyframeAnimation f51175p;

    /* JADX INFO: renamed from: q */
    private final LottieDrawable f51176q;

    /* JADX INFO: renamed from: r */
    private final int f51177r;

    /* JADX INFO: renamed from: s */
    private BaseKeyframeAnimation f51178s;

    /* JADX INFO: renamed from: t */
    float f51179t;

    /* JADX INFO: renamed from: u */
    private DropShadowKeyframeAnimation f51180u;

    public GradientFillContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientFill gradientFill) {
        Path path = new Path();
        this.f51165f = path;
        this.f51166g = new LPaint(1);
        this.f51167h = new RectF();
        this.f51168i = new ArrayList();
        this.f51179t = 0.0f;
        this.f51162c = baseLayer;
        this.f51160a = gradientFill.m43973f();
        this.f51161b = gradientFill.m43976i();
        this.f51176q = lottieDrawable;
        this.f51169j = gradientFill.m43972e();
        path.setFillType(gradientFill.m43970c());
        this.f51177r = (int) (lottieDrawable.m43710F().m43604d() / 32.0f);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m = gradientFill.m43971d().mo43944m();
        this.f51170k = baseKeyframeAnimationMo43944m;
        baseKeyframeAnimationMo43944m.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m2 = gradientFill.m43974g().mo43944m();
        this.f51171l = baseKeyframeAnimationMo43944m2;
        baseKeyframeAnimationMo43944m2.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m2);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m3 = gradientFill.m43975h().mo43944m();
        this.f51172m = baseKeyframeAnimationMo43944m3;
        baseKeyframeAnimationMo43944m3.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m3);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m4 = gradientFill.m43969b().mo43944m();
        this.f51173n = baseKeyframeAnimationMo43944m4;
        baseKeyframeAnimationMo43944m4.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m4);
        if (baseLayer.mo44086v() != null) {
            BaseKeyframeAnimation baseKeyframeAnimationMo43944m5 = baseLayer.mo44086v().m43959a().mo43944m();
            this.f51178s = baseKeyframeAnimationMo43944m5;
            baseKeyframeAnimationMo43944m5.m43842a(this);
            baseLayer.m44084i(this.f51178s);
        }
        if (baseLayer.mo44088x() != null) {
            this.f51180u = new DropShadowKeyframeAnimation(this, baseLayer, baseLayer.mo44088x());
        }
    }

    /* JADX INFO: renamed from: b */
    private int[] m43813b(int[] iArr) {
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.f51175p;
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

    /* JADX INFO: renamed from: i */
    private int m43814i() {
        int iRound = Math.round(this.f51172m.m43847f() * this.f51177r);
        int iRound2 = Math.round(this.f51173n.m43847f() * this.f51177r);
        int iRound3 = Math.round(this.f51170k.m43847f() * this.f51177r);
        int i3 = iRound != 0 ? IronSourceError.ERROR_NON_EXISTENT_INSTANCE * iRound : 17;
        if (iRound2 != 0) {
            i3 = i3 * 31 * iRound2;
        }
        return iRound3 != 0 ? i3 * 31 * iRound3 : i3;
    }

    /* JADX INFO: renamed from: j */
    private LinearGradient m43815j() {
        long jM43814i = m43814i();
        LinearGradient linearGradient = (LinearGradient) this.f51163d.m2331e(jM43814i);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f51172m.mo43848h();
        PointF pointF2 = (PointF) this.f51173n.mo43848h();
        GradientColor gradientColor = (GradientColor) this.f51170k.mo43848h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m43813b(gradientColor.m43965a()), gradientColor.m43966b(), Shader.TileMode.CLAMP);
        this.f51163d.m2336m(jM43814i, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: k */
    private RadialGradient m43816k() {
        long jM43814i = m43814i();
        RadialGradient radialGradient = (RadialGradient) this.f51164e.m2331e(jM43814i);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f51172m.mo43848h();
        PointF pointF2 = (PointF) this.f51173n.mo43848h();
        GradientColor gradientColor = (GradientColor) this.f51170k.mo43848h();
        int[] iArrM43813b = m43813b(gradientColor.m43965a());
        float[] fArrM43966b = gradientColor.m43966b();
        float f3 = pointF.x;
        float f4 = pointF.y;
        float fHypot = (float) Math.hypot(pointF2.x - f3, pointF2.y - f4);
        RadialGradient radialGradient2 = new RadialGradient(f3, f4, fHypot <= 0.0f ? 0.001f : fHypot, iArrM43813b, fArrM43966b, Shader.TileMode.CLAMP);
        this.f51164e.m2336m(jM43814i, radialGradient2);
        return radialGradient2;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        this.f51165f.reset();
        for (int i3 = 0; i3 < this.f51168i.size(); i3++) {
            this.f51165f.addPath(((PathContent) this.f51168i.get(i3)).mo43809F(), matrix);
        }
        this.f51165f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: c */
    public void mo43797c(Canvas canvas, Matrix matrix, int i3) {
        if (this.f51161b) {
            return;
        }
        C3826L.m43569a("GradientFillContent#draw");
        this.f51165f.reset();
        for (int i4 = 0; i4 < this.f51168i.size(); i4++) {
            this.f51165f.addPath(((PathContent) this.f51168i.get(i4)).mo43809F(), matrix);
        }
        this.f51165f.computeBounds(this.f51167h, false);
        Shader shaderM43815j = this.f51169j == GradientType.LINEAR ? m43815j() : m43816k();
        shaderM43815j.setLocalMatrix(matrix);
        this.f51166g.setShader(shaderM43815j);
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51174o;
        if (baseKeyframeAnimation != null) {
            this.f51166g.setColorFilter((ColorFilter) baseKeyframeAnimation.mo43848h());
        }
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51178s;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = ((Float) baseKeyframeAnimation2.mo43848h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f51166g.setMaskFilter(null);
            } else if (fFloatValue != this.f51179t) {
                this.f51166g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f51179t = fFloatValue;
        }
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.f51180u;
        if (dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.m43864a(this.f51166g);
        }
        this.f51166g.setAlpha(MiscUtils.m44337c((int) ((((i3 / 255.0f) * ((Integer) this.f51171l.mo43848h()).intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f51165f, this.f51166g);
        C3826L.m43570b("GradientFillContent#draw");
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        this.f51176q.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
        for (int i3 = 0; i3 < list2.size(); i3++) {
            Content content = (Content) list2.get(i3);
            if (content instanceof PathContent) {
                this.f51168i.add((PathContent) content);
            }
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation2;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation3;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation4;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation5;
        if (obj == LottieProperty.f50999d) {
            this.f51171l.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50991K) {
            BaseKeyframeAnimation baseKeyframeAnimation = this.f51174o;
            if (baseKeyframeAnimation != null) {
                this.f51162c.m44078H(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f51174o = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51174o = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m43842a(this);
            this.f51162c.m44084i(this.f51174o);
            return;
        }
        if (obj == LottieProperty.f50992L) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = this.f51175p;
            if (valueCallbackKeyframeAnimation2 != null) {
                this.f51162c.m44078H(valueCallbackKeyframeAnimation2);
            }
            if (lottieValueCallback == null) {
                this.f51175p = null;
                return;
            }
            this.f51163d.m2328b();
            this.f51164e.m2328b();
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51175p = valueCallbackKeyframeAnimation3;
            valueCallbackKeyframeAnimation3.m43842a(this);
            this.f51162c.m44084i(this.f51175p);
            return;
        }
        if (obj == LottieProperty.f51005j) {
            BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51178s;
            if (baseKeyframeAnimation2 != null) {
                baseKeyframeAnimation2.m43854n(lottieValueCallback);
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation4 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51178s = valueCallbackKeyframeAnimation4;
            valueCallbackKeyframeAnimation4.m43842a(this);
            this.f51162c.m44084i(this.f51178s);
            return;
        }
        if (obj == LottieProperty.f51000e && (dropShadowKeyframeAnimation5 = this.f51180u) != null) {
            dropShadowKeyframeAnimation5.m43865b(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50987G && (dropShadowKeyframeAnimation4 = this.f51180u) != null) {
            dropShadowKeyframeAnimation4.m43868f(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50988H && (dropShadowKeyframeAnimation3 = this.f51180u) != null) {
            dropShadowKeyframeAnimation3.m43866c(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50989I && (dropShadowKeyframeAnimation2 = this.f51180u) != null) {
            dropShadowKeyframeAnimation2.m43867e(lottieValueCallback);
        } else {
            if (obj != LottieProperty.f50990J || (dropShadowKeyframeAnimation = this.f51180u) == null) {
                return;
            }
            dropShadowKeyframeAnimation.m43869g(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f51160a;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: h */
    public void mo43801h(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        MiscUtils.m44345k(keyPath, i3, list, keyPath2, this);
    }
}
