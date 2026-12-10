package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FloatKeyframeAnimation extends KeyframeAnimation<Float> {
    public FloatKeyframeAnimation(List list) {
        super(list);
    }

    /* JADX INFO: renamed from: p */
    public float m43871p() {
        return m43872q(m43843b(), m43845d());
    }

    /* JADX INFO: renamed from: q */
    float m43872q(Keyframe keyframe, float f3) {
        Float f4;
        if (keyframe.f51825b == null || keyframe.f51826c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        LottieValueCallback lottieValueCallback = this.f51263e;
        return (lottieValueCallback == null || (f4 = (Float) lottieValueCallback.m44392b(keyframe.f51830g, keyframe.f51831h.floatValue(), (Float) keyframe.f51825b, (Float) keyframe.f51826c, f3, m43846e(), m43847f())) == null) ? MiscUtils.m44343i(keyframe.m44371f(), keyframe.m44368c(), f3) : f4.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float mo43849i(Keyframe keyframe, float f3) {
        return Float.valueOf(m43872q(keyframe, f3));
    }
}
