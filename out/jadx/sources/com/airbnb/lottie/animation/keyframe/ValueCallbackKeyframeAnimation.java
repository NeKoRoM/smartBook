package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.Collections;

/* JADX INFO: loaded from: classes13.dex */
public class ValueCallbackKeyframeAnimation<K, A> extends BaseKeyframeAnimation<K, A> {

    /* JADX INFO: renamed from: i */
    private final Object f51321i;

    public ValueCallbackKeyframeAnimation(LottieValueCallback lottieValueCallback) {
        this(lottieValueCallback, null);
    }

    public ValueCallbackKeyframeAnimation(LottieValueCallback lottieValueCallback, Object obj) {
        super(Collections.emptyList());
        m43854n(lottieValueCallback);
        this.f51321i = obj;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: c */
    float mo43844c() {
        return 1.0f;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: h */
    public Object mo43848h() {
        LottieValueCallback lottieValueCallback = this.f51263e;
        Object obj = this.f51321i;
        return lottieValueCallback.m44392b(0.0f, 0.0f, obj, obj, m43847f(), m43847f(), m43847f());
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: i */
    Object mo43849i(Keyframe keyframe, float f3) {
        return mo43848h();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: k */
    public void mo43851k() {
        if (this.f51263e != null) {
            super.mo43851k();
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: m */
    public void mo43853m(float f3) {
        this.f51262d = f3;
    }
}
