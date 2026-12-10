package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C3826L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class FillContent implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {

    /* JADX INFO: renamed from: a */
    private final Path f51147a;

    /* JADX INFO: renamed from: b */
    private final Paint f51148b;

    /* JADX INFO: renamed from: c */
    private final BaseLayer f51149c;

    /* JADX INFO: renamed from: d */
    private final String f51150d;

    /* JADX INFO: renamed from: e */
    private final boolean f51151e;

    /* JADX INFO: renamed from: f */
    private final List f51152f;

    /* JADX INFO: renamed from: g */
    private final BaseKeyframeAnimation f51153g;

    /* JADX INFO: renamed from: h */
    private final BaseKeyframeAnimation f51154h;

    /* JADX INFO: renamed from: i */
    private BaseKeyframeAnimation f51155i;

    /* JADX INFO: renamed from: j */
    private final LottieDrawable f51156j;

    /* JADX INFO: renamed from: k */
    private BaseKeyframeAnimation f51157k;

    /* JADX INFO: renamed from: l */
    float f51158l;

    /* JADX INFO: renamed from: m */
    private DropShadowKeyframeAnimation f51159m;

    public FillContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeFill shapeFill) {
        Path path = new Path();
        this.f51147a = path;
        this.f51148b = new LPaint(1);
        this.f51152f = new ArrayList();
        this.f51149c = baseLayer;
        this.f51150d = shapeFill.m44030d();
        this.f51151e = shapeFill.m44032f();
        this.f51156j = lottieDrawable;
        if (baseLayer.mo44086v() != null) {
            BaseKeyframeAnimation baseKeyframeAnimationMo43944m = baseLayer.mo44086v().m43959a().mo43944m();
            this.f51157k = baseKeyframeAnimationMo43944m;
            baseKeyframeAnimationMo43944m.m43842a(this);
            baseLayer.m44084i(this.f51157k);
        }
        if (baseLayer.mo44088x() != null) {
            this.f51159m = new DropShadowKeyframeAnimation(this, baseLayer, baseLayer.mo44088x());
        }
        if (shapeFill.m44028b() == null || shapeFill.m44031e() == null) {
            this.f51153g = null;
            this.f51154h = null;
            return;
        }
        path.setFillType(shapeFill.m44029c());
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m2 = shapeFill.m44028b().mo43944m();
        this.f51153g = baseKeyframeAnimationMo43944m2;
        baseKeyframeAnimationMo43944m2.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m2);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m3 = shapeFill.m44031e().mo43944m();
        this.f51154h = baseKeyframeAnimationMo43944m3;
        baseKeyframeAnimationMo43944m3.m43842a(this);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m3);
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        this.f51147a.reset();
        for (int i3 = 0; i3 < this.f51152f.size(); i3++) {
            this.f51147a.addPath(((PathContent) this.f51152f.get(i3)).mo43809F(), matrix);
        }
        this.f51147a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: c */
    public void mo43797c(Canvas canvas, Matrix matrix, int i3) {
        if (this.f51151e) {
            return;
        }
        C3826L.m43569a("FillContent#draw");
        this.f51148b.setColor((MiscUtils.m44337c((int) ((((i3 / 255.0f) * ((Integer) this.f51154h.mo43848h()).intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((ColorKeyframeAnimation) this.f51153g).m43861p() & 16777215));
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51155i;
        if (baseKeyframeAnimation != null) {
            this.f51148b.setColorFilter((ColorFilter) baseKeyframeAnimation.mo43848h());
        }
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51157k;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = ((Float) baseKeyframeAnimation2.mo43848h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f51148b.setMaskFilter(null);
            } else if (fFloatValue != this.f51158l) {
                this.f51148b.setMaskFilter(this.f51149c.m44087w(fFloatValue));
            }
            this.f51158l = fFloatValue;
        }
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.f51159m;
        if (dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.m43864a(this.f51148b);
        }
        this.f51147a.reset();
        for (int i4 = 0; i4 < this.f51152f.size(); i4++) {
            this.f51147a.addPath(((PathContent) this.f51152f.get(i4)).mo43809F(), matrix);
        }
        canvas.drawPath(this.f51147a, this.f51148b);
        C3826L.m43570b("FillContent#draw");
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        this.f51156j.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
        for (int i3 = 0; i3 < list2.size(); i3++) {
            Content content = (Content) list2.get(i3);
            if (content instanceof PathContent) {
                this.f51152f.add((PathContent) content);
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
        if (obj == LottieProperty.f50996a) {
            this.f51153g.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50999d) {
            this.f51154h.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50991K) {
            BaseKeyframeAnimation baseKeyframeAnimation = this.f51155i;
            if (baseKeyframeAnimation != null) {
                this.f51149c.m44078H(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f51155i = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51155i = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m43842a(this);
            this.f51149c.m44084i(this.f51155i);
            return;
        }
        if (obj == LottieProperty.f51005j) {
            BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51157k;
            if (baseKeyframeAnimation2 != null) {
                baseKeyframeAnimation2.m43854n(lottieValueCallback);
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51157k = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m43842a(this);
            this.f51149c.m44084i(this.f51157k);
            return;
        }
        if (obj == LottieProperty.f51000e && (dropShadowKeyframeAnimation5 = this.f51159m) != null) {
            dropShadowKeyframeAnimation5.m43865b(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50987G && (dropShadowKeyframeAnimation4 = this.f51159m) != null) {
            dropShadowKeyframeAnimation4.m43868f(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50988H && (dropShadowKeyframeAnimation3 = this.f51159m) != null) {
            dropShadowKeyframeAnimation3.m43866c(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50989I && (dropShadowKeyframeAnimation2 = this.f51159m) != null) {
            dropShadowKeyframeAnimation2.m43867e(lottieValueCallback);
        } else {
            if (obj != LottieProperty.f50990J || (dropShadowKeyframeAnimation = this.f51159m) == null) {
                return;
            }
            dropShadowKeyframeAnimation.m43869g(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f51150d;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: h */
    public void mo43801h(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        MiscUtils.m44345k(keyPath, i3, list, keyPath2, this);
    }
}
