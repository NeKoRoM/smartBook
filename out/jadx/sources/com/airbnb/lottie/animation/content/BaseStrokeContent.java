package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.C3826L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.IntegerKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseStrokeContent implements BaseKeyframeAnimation.AnimationListener, KeyPathElementContent, DrawingContent {

    /* JADX INFO: renamed from: e */
    private final LottieDrawable f51112e;

    /* JADX INFO: renamed from: f */
    protected final BaseLayer f51113f;

    /* JADX INFO: renamed from: h */
    private final float[] f51115h;

    /* JADX INFO: renamed from: i */
    final Paint f51116i;

    /* JADX INFO: renamed from: j */
    private final BaseKeyframeAnimation f51117j;

    /* JADX INFO: renamed from: k */
    private final BaseKeyframeAnimation f51118k;

    /* JADX INFO: renamed from: l */
    private final List f51119l;

    /* JADX INFO: renamed from: m */
    private final BaseKeyframeAnimation f51120m;

    /* JADX INFO: renamed from: n */
    private BaseKeyframeAnimation f51121n;

    /* JADX INFO: renamed from: o */
    private BaseKeyframeAnimation f51122o;

    /* JADX INFO: renamed from: p */
    float f51123p;

    /* JADX INFO: renamed from: q */
    private DropShadowKeyframeAnimation f51124q;

    /* JADX INFO: renamed from: a */
    private final PathMeasure f51108a = new PathMeasure();

    /* JADX INFO: renamed from: b */
    private final Path f51109b = new Path();

    /* JADX INFO: renamed from: c */
    private final Path f51110c = new Path();

    /* JADX INFO: renamed from: d */
    private final RectF f51111d = new RectF();

    /* JADX INFO: renamed from: g */
    private final List f51114g = new ArrayList();

    /* JADX INFO: loaded from: classes9.dex */
    private static final class PathGroup {

        /* JADX INFO: renamed from: a */
        private final List f51125a;

        /* JADX INFO: renamed from: b */
        private final TrimPathContent f51126b;

        private PathGroup(TrimPathContent trimPathContent) {
            this.f51125a = new ArrayList();
            this.f51126b = trimPathContent;
        }
    }

    BaseStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, Paint.Cap cap, Paint.Join join, float f3, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue, List list, AnimatableFloatValue animatableFloatValue2) {
        LPaint lPaint = new LPaint(1);
        this.f51116i = lPaint;
        this.f51123p = 0.0f;
        this.f51112e = lottieDrawable;
        this.f51113f = baseLayer;
        lPaint.setStyle(Paint.Style.STROKE);
        lPaint.setStrokeCap(cap);
        lPaint.setStrokeJoin(join);
        lPaint.setStrokeMiter(f3);
        this.f51118k = animatableIntegerValue.mo43944m();
        this.f51117j = animatableFloatValue.mo43944m();
        if (animatableFloatValue2 == null) {
            this.f51120m = null;
        } else {
            this.f51120m = animatableFloatValue2.mo43944m();
        }
        this.f51119l = new ArrayList(list.size());
        this.f51115h = new float[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.f51119l.add(((AnimatableFloatValue) list.get(i3)).mo43944m());
        }
        baseLayer.m44084i(this.f51118k);
        baseLayer.m44084i(this.f51117j);
        for (int i4 = 0; i4 < this.f51119l.size(); i4++) {
            baseLayer.m44084i((BaseKeyframeAnimation) this.f51119l.get(i4));
        }
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51120m;
        if (baseKeyframeAnimation != null) {
            baseLayer.m44084i(baseKeyframeAnimation);
        }
        this.f51118k.m43842a(this);
        this.f51117j.m43842a(this);
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((BaseKeyframeAnimation) this.f51119l.get(i5)).m43842a(this);
        }
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51120m;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.m43842a(this);
        }
        if (baseLayer.mo44086v() != null) {
            BaseKeyframeAnimation baseKeyframeAnimationMo43944m = baseLayer.mo44086v().m43959a().mo43944m();
            this.f51122o = baseKeyframeAnimationMo43944m;
            baseKeyframeAnimationMo43944m.m43842a(this);
            baseLayer.m44084i(this.f51122o);
        }
        if (baseLayer.mo44088x() != null) {
            this.f51124q = new DropShadowKeyframeAnimation(this, baseLayer, baseLayer.mo44088x());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m43794b(Matrix matrix) {
        C3826L.m43569a("StrokeContent#applyDashPattern");
        if (this.f51119l.isEmpty()) {
            C3826L.m43570b("StrokeContent#applyDashPattern");
            return;
        }
        float fM44352g = Utils.m44352g(matrix);
        for (int i3 = 0; i3 < this.f51119l.size(); i3++) {
            this.f51115h[i3] = ((Float) ((BaseKeyframeAnimation) this.f51119l.get(i3)).mo43848h()).floatValue();
            if (i3 % 2 == 0) {
                float[] fArr = this.f51115h;
                if (fArr[i3] < 1.0f) {
                    fArr[i3] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f51115h;
                if (fArr2[i3] < 0.1f) {
                    fArr2[i3] = 0.1f;
                }
            }
            float[] fArr3 = this.f51115h;
            fArr3[i3] = fArr3[i3] * fM44352g;
        }
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51120m;
        this.f51116i.setPathEffect(new DashPathEffect(this.f51115h, baseKeyframeAnimation == null ? 0.0f : fM44352g * ((Float) baseKeyframeAnimation.mo43848h()).floatValue()));
        C3826L.m43570b("StrokeContent#applyDashPattern");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x011f  */
    /* JADX INFO: renamed from: i */
    private void m43795i(Canvas canvas, PathGroup pathGroup, Matrix matrix) {
        float f3;
        C3826L.m43569a("StrokeContent#applyTrimPath");
        if (pathGroup.f51126b == null) {
            C3826L.m43570b("StrokeContent#applyTrimPath");
            return;
        }
        this.f51109b.reset();
        for (int size = pathGroup.f51125a.size() - 1; size >= 0; size--) {
            this.f51109b.addPath(((PathContent) pathGroup.f51125a.get(size)).mo43809F(), matrix);
        }
        float fFloatValue = ((Float) pathGroup.f51126b.m43837i().mo43848h()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) pathGroup.f51126b.m43835g().mo43848h()).floatValue() / 100.0f;
        float fFloatValue3 = ((Float) pathGroup.f51126b.m43836h().mo43848h()).floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f51109b, this.f51116i);
            C3826L.m43570b("StrokeContent#applyTrimPath");
            return;
        }
        this.f51108a.setPath(this.f51109b, false);
        float length = this.f51108a.getLength();
        while (this.f51108a.nextContour()) {
            length += this.f51108a.getLength();
        }
        float f4 = fFloatValue3 * length;
        float f5 = (fFloatValue * length) + f4;
        float fMin = Math.min((fFloatValue2 * length) + f4, (f5 + length) - 1.0f);
        float f6 = 0.0f;
        for (int size2 = pathGroup.f51125a.size() - 1; size2 >= 0; size2--) {
            this.f51110c.set(((PathContent) pathGroup.f51125a.get(size2)).mo43809F());
            this.f51110c.transform(matrix);
            this.f51108a.setPath(this.f51110c, false);
            float length2 = this.f51108a.getLength();
            if (fMin > length) {
                float f7 = fMin - length;
                if (f7 >= f6 + length2 || f6 >= f7) {
                    f3 = f6 + length2;
                    if (f3 < f5 && f6 <= fMin) {
                        if (f3 > fMin || f5 >= f6) {
                            Utils.m44346a(this.f51110c, f5 < f6 ? 0.0f : (f5 - f6) / length2, fMin > f3 ? 1.0f : (fMin - f6) / length2, 0.0f);
                            canvas.drawPath(this.f51110c, this.f51116i);
                        } else {
                            canvas.drawPath(this.f51110c, this.f51116i);
                        }
                    }
                } else {
                    Utils.m44346a(this.f51110c, f5 > length ? (f5 - length) / length2 : 0.0f, Math.min(f7 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f51110c, this.f51116i);
                }
            } else {
                f3 = f6 + length2;
                if (f3 < f5) {
                }
            }
            f6 += length2;
        }
        C3826L.m43570b("StrokeContent#applyTrimPath");
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        C3826L.m43569a("StrokeContent#getBounds");
        this.f51109b.reset();
        for (int i3 = 0; i3 < this.f51114g.size(); i3++) {
            PathGroup pathGroup = (PathGroup) this.f51114g.get(i3);
            for (int i4 = 0; i4 < pathGroup.f51125a.size(); i4++) {
                this.f51109b.addPath(((PathContent) pathGroup.f51125a.get(i4)).mo43809F(), matrix);
            }
        }
        this.f51109b.computeBounds(this.f51111d, false);
        float fM43871p = ((FloatKeyframeAnimation) this.f51117j).m43871p();
        RectF rectF2 = this.f51111d;
        float f3 = fM43871p / 2.0f;
        rectF2.set(rectF2.left - f3, rectF2.top - f3, rectF2.right + f3, rectF2.bottom + f3);
        rectF.set(this.f51111d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        C3826L.m43570b("StrokeContent#getBounds");
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: c */
    public void mo43797c(Canvas canvas, Matrix matrix, int i3) {
        C3826L.m43569a("StrokeContent#draw");
        if (Utils.m44353h(matrix)) {
            C3826L.m43570b("StrokeContent#draw");
            return;
        }
        this.f51116i.setAlpha(MiscUtils.m44337c((int) ((((i3 / 255.0f) * ((IntegerKeyframeAnimation) this.f51118k).m43875p()) / 100.0f) * 255.0f), 0, 255));
        this.f51116i.setStrokeWidth(((FloatKeyframeAnimation) this.f51117j).m43871p() * Utils.m44352g(matrix));
        if (this.f51116i.getStrokeWidth() <= 0.0f) {
            C3826L.m43570b("StrokeContent#draw");
            return;
        }
        m43794b(matrix);
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51121n;
        if (baseKeyframeAnimation != null) {
            this.f51116i.setColorFilter((ColorFilter) baseKeyframeAnimation.mo43848h());
        }
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51122o;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = ((Float) baseKeyframeAnimation2.mo43848h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f51116i.setMaskFilter(null);
            } else if (fFloatValue != this.f51123p) {
                this.f51116i.setMaskFilter(this.f51113f.m44087w(fFloatValue));
            }
            this.f51123p = fFloatValue;
        }
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.f51124q;
        if (dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.m43864a(this.f51116i);
        }
        for (int i4 = 0; i4 < this.f51114g.size(); i4++) {
            PathGroup pathGroup = (PathGroup) this.f51114g.get(i4);
            if (pathGroup.f51126b != null) {
                m43795i(canvas, pathGroup, matrix);
            } else {
                C3826L.m43569a("StrokeContent#buildPath");
                this.f51109b.reset();
                for (int size = pathGroup.f51125a.size() - 1; size >= 0; size--) {
                    this.f51109b.addPath(((PathContent) pathGroup.f51125a.get(size)).mo43809F(), matrix);
                }
                C3826L.m43570b("StrokeContent#buildPath");
                C3826L.m43569a("StrokeContent#drawPath");
                canvas.drawPath(this.f51109b, this.f51116i);
                C3826L.m43570b("StrokeContent#drawPath");
            }
        }
        C3826L.m43570b("StrokeContent#draw");
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        this.f51112e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
        TrimPathContent trimPathContent = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            Content content = (Content) list.get(size);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent2 = (TrimPathContent) content;
                if (trimPathContent2.m43838j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    trimPathContent = trimPathContent2;
                }
            }
        }
        if (trimPathContent != null) {
            trimPathContent.m43834b(this);
        }
        PathGroup pathGroup = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            Content content2 = (Content) list2.get(size2);
            if (content2 instanceof TrimPathContent) {
                TrimPathContent trimPathContent3 = (TrimPathContent) content2;
                if (trimPathContent3.m43838j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (pathGroup != null) {
                        this.f51114g.add(pathGroup);
                    }
                    pathGroup = new PathGroup(trimPathContent3);
                    trimPathContent3.m43834b(this);
                } else if (!(content2 instanceof PathContent)) {
                    if (pathGroup == null) {
                        pathGroup = new PathGroup(trimPathContent);
                    }
                    pathGroup.f51125a.add((PathContent) content2);
                }
            } else if (!(content2 instanceof PathContent)) {
                if (pathGroup == null) {
                    pathGroup = new PathGroup(trimPathContent);
                }
                pathGroup.f51125a.add((PathContent) content2);
            }
        }
        if (pathGroup != null) {
            this.f51114g.add(pathGroup);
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
            this.f51118k.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f51014s) {
            this.f51117j.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50991K) {
            BaseKeyframeAnimation baseKeyframeAnimation = this.f51121n;
            if (baseKeyframeAnimation != null) {
                this.f51113f.m44078H(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f51121n = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51121n = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m43842a(this);
            this.f51113f.m44084i(this.f51121n);
            return;
        }
        if (obj == LottieProperty.f51005j) {
            BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51122o;
            if (baseKeyframeAnimation2 != null) {
                baseKeyframeAnimation2.m43854n(lottieValueCallback);
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51122o = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m43842a(this);
            this.f51113f.m44084i(this.f51122o);
            return;
        }
        if (obj == LottieProperty.f51000e && (dropShadowKeyframeAnimation5 = this.f51124q) != null) {
            dropShadowKeyframeAnimation5.m43865b(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50987G && (dropShadowKeyframeAnimation4 = this.f51124q) != null) {
            dropShadowKeyframeAnimation4.m43868f(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50988H && (dropShadowKeyframeAnimation3 = this.f51124q) != null) {
            dropShadowKeyframeAnimation3.m43866c(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50989I && (dropShadowKeyframeAnimation2 = this.f51124q) != null) {
            dropShadowKeyframeAnimation2.m43867e(lottieValueCallback);
        } else {
            if (obj != LottieProperty.f50990J || (dropShadowKeyframeAnimation = this.f51124q) == null) {
                return;
            }
            dropShadowKeyframeAnimation.m43869g(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: h */
    public void mo43801h(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        MiscUtils.m44345k(keyPath, i3, list, keyPath2, this);
    }
}
