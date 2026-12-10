package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class PointKeyframeAnimation extends KeyframeAnimation<PointF> {

    /* JADX INFO: renamed from: i */
    private final PointF f51292i;

    public PointKeyframeAnimation(List list) {
        super(list);
        this.f51292i = new PointF();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo43849i(Keyframe keyframe, float f3) {
        return mo43850j(keyframe, f3, f3, f3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF mo43850j(Keyframe keyframe, float f3, float f4, float f5) {
        Object obj;
        PointF pointF;
        Object obj2 = keyframe.f51825b;
        if (obj2 == null || (obj = keyframe.f51826c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) obj2;
        PointF pointF3 = (PointF) obj;
        LottieValueCallback lottieValueCallback = this.f51263e;
        if (lottieValueCallback != null && (pointF = (PointF) lottieValueCallback.m44392b(keyframe.f51830g, keyframe.f51831h.floatValue(), pointF2, pointF3, f3, m43846e(), m43847f())) != null) {
            return pointF;
        }
        PointF pointF4 = this.f51292i;
        float f6 = pointF2.x;
        float f7 = f6 + (f4 * (pointF3.x - f6));
        float f8 = pointF2.y;
        pointF4.set(f7, f8 + (f5 * (pointF3.y - f8)));
        return this.f51292i;
    }
}
