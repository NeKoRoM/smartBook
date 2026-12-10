package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation<PointF, PointF> {

    /* JADX INFO: renamed from: i */
    private final PointF f51297i;

    /* JADX INFO: renamed from: j */
    private final PointF f51298j;

    /* JADX INFO: renamed from: k */
    private final BaseKeyframeAnimation f51299k;

    /* JADX INFO: renamed from: l */
    private final BaseKeyframeAnimation f51300l;

    /* JADX INFO: renamed from: m */
    protected LottieValueCallback f51301m;

    /* JADX INFO: renamed from: n */
    protected LottieValueCallback f51302n;

    public SplitDimensionPathKeyframeAnimation(BaseKeyframeAnimation baseKeyframeAnimation, BaseKeyframeAnimation baseKeyframeAnimation2) {
        super(Collections.emptyList());
        this.f51297i = new PointF();
        this.f51298j = new PointF();
        this.f51299k = baseKeyframeAnimation;
        this.f51300l = baseKeyframeAnimation2;
        mo43853m(m43847f());
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: m */
    public void mo43853m(float f3) {
        this.f51299k.mo43853m(f3);
        this.f51300l.mo43853m(f3);
        this.f51297i.set(((Float) this.f51299k.mo43848h()).floatValue(), ((Float) this.f51300l.mo43848h()).floatValue());
        for (int i3 = 0; i3 < this.f51259a.size(); i3++) {
            ((BaseKeyframeAnimation.AnimationListener) this.f51259a.get(i3)).mo43798d();
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo43848h() {
        return mo43849i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF mo43849i(Keyframe keyframe, float f3) {
        Float f4;
        Keyframe keyframeM43843b;
        Keyframe keyframeM43843b2;
        Float f5 = null;
        if (this.f51301m == null || (keyframeM43843b2 = this.f51299k.m43843b()) == null) {
            f4 = null;
        } else {
            float fM43845d = this.f51299k.m43845d();
            Float f6 = keyframeM43843b2.f51831h;
            LottieValueCallback lottieValueCallback = this.f51301m;
            float f7 = keyframeM43843b2.f51830g;
            f4 = (Float) lottieValueCallback.m44392b(f7, f6 == null ? f7 : f6.floatValue(), (Float) keyframeM43843b2.f51825b, (Float) keyframeM43843b2.f51826c, f3, f3, fM43845d);
        }
        if (this.f51302n != null && (keyframeM43843b = this.f51300l.m43843b()) != null) {
            float fM43845d2 = this.f51300l.m43845d();
            Float f8 = keyframeM43843b.f51831h;
            LottieValueCallback lottieValueCallback2 = this.f51302n;
            float f9 = keyframeM43843b.f51830g;
            f5 = (Float) lottieValueCallback2.m44392b(f9, f8 == null ? f9 : f8.floatValue(), (Float) keyframeM43843b.f51825b, (Float) keyframeM43843b.f51826c, f3, f3, fM43845d2);
        }
        if (f4 == null) {
            this.f51298j.set(this.f51297i.x, 0.0f);
        } else {
            this.f51298j.set(f4.floatValue(), 0.0f);
        }
        if (f5 == null) {
            PointF pointF = this.f51298j;
            pointF.set(pointF.x, this.f51297i.y);
        } else {
            PointF pointF2 = this.f51298j;
            pointF2.set(pointF2.x, f5.floatValue());
        }
        return this.f51298j;
    }

    /* JADX INFO: renamed from: r */
    public void m43891r(LottieValueCallback lottieValueCallback) {
        LottieValueCallback lottieValueCallback2 = this.f51301m;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.m44393c(null);
        }
        this.f51301m = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.m44393c(this);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m43892s(LottieValueCallback lottieValueCallback) {
        LottieValueCallback lottieValueCallback2 = this.f51302n;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.m44393c(null);
        }
        this.f51302n = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.m44393c(this);
        }
    }
}
