package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class ScaleKeyframeAnimation extends KeyframeAnimation<ScaleXY> {

    /* JADX INFO: renamed from: i */
    private final ScaleXY f51293i;

    public ScaleKeyframeAnimation(List list) {
        super(list);
        this.f51293i = new ScaleXY();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ScaleXY mo43849i(Keyframe keyframe, float f3) {
        Object obj;
        ScaleXY scaleXY;
        Object obj2 = keyframe.f51825b;
        if (obj2 == null || (obj = keyframe.f51826c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        ScaleXY scaleXY2 = (ScaleXY) obj2;
        ScaleXY scaleXY3 = (ScaleXY) obj;
        LottieValueCallback lottieValueCallback = this.f51263e;
        if (lottieValueCallback != null && (scaleXY = (ScaleXY) lottieValueCallback.m44392b(keyframe.f51830g, keyframe.f51831h.floatValue(), scaleXY2, scaleXY3, f3, m43846e(), m43847f())) != null) {
            return scaleXY;
        }
        this.f51293i.m44397d(MiscUtils.m44343i(scaleXY2.m44395b(), scaleXY3.m44395b(), f3), MiscUtils.m44343i(scaleXY2.m44396c(), scaleXY3.m44396c(), f3));
        return this.f51293i;
    }
}
