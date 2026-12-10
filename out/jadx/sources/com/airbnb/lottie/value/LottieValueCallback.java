package com.airbnb.lottie.value;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;

/* JADX INFO: loaded from: classes2.dex */
public class LottieValueCallback<T> {

    /* JADX INFO: renamed from: a */
    private final LottieFrameInfo f51852a;

    /* JADX INFO: renamed from: b */
    private BaseKeyframeAnimation f51853b;

    /* JADX INFO: renamed from: c */
    protected Object f51854c;

    public LottieValueCallback() {
        this.f51852a = new LottieFrameInfo();
        this.f51854c = null;
    }

    public LottieValueCallback(Object obj) {
        this.f51852a = new LottieFrameInfo();
        this.f51854c = obj;
    }

    /* JADX INFO: renamed from: a */
    public Object mo43598a(LottieFrameInfo lottieFrameInfo) {
        return this.f51854c;
    }

    /* JADX INFO: renamed from: b */
    public final Object m44392b(float f3, float f4, Object obj, Object obj2, float f5, float f6, float f7) {
        return mo43598a(this.f51852a.m44381h(f3, f4, obj, obj2, f5, f6, f7));
    }

    /* JADX INFO: renamed from: c */
    public final void m44393c(BaseKeyframeAnimation baseKeyframeAnimation) {
        this.f51853b = baseKeyframeAnimation;
    }
}
