package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class IntegerKeyframeAnimation extends KeyframeAnimation<Integer> {
    public IntegerKeyframeAnimation(List list) {
        super(list);
    }

    /* JADX INFO: renamed from: p */
    public int m43875p() {
        return m43876q(m43843b(), m43845d());
    }

    /* JADX INFO: renamed from: q */
    int m43876q(Keyframe keyframe, float f3) {
        Integer num;
        if (keyframe.f51825b == null || keyframe.f51826c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        LottieValueCallback lottieValueCallback = this.f51263e;
        return (lottieValueCallback == null || (num = (Integer) lottieValueCallback.m44392b(keyframe.f51830g, keyframe.f51831h.floatValue(), (Integer) keyframe.f51825b, (Integer) keyframe.f51826c, f3, m43846e(), m43847f())) == null) ? MiscUtils.m44344j(keyframe.m44372g(), keyframe.m44369d(), f3) : num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer mo43849i(Keyframe keyframe, float f3) {
        return Integer.valueOf(m43876q(keyframe, f3));
    }
}
