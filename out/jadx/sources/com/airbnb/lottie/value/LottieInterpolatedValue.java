package com.airbnb.lottie.value;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes14.dex */
abstract class LottieInterpolatedValue<T> extends LottieValueCallback<T> {

    /* JADX INFO: renamed from: d */
    private final Object f51848d;

    /* JADX INFO: renamed from: e */
    private final Object f51849e;

    /* JADX INFO: renamed from: f */
    private final Interpolator f51850f;

    @Override // com.airbnb.lottie.value.LottieValueCallback
    /* JADX INFO: renamed from: a */
    public Object mo43598a(LottieFrameInfo lottieFrameInfo) {
        return mo44382d(this.f51848d, this.f51849e, this.f51850f.getInterpolation(lottieFrameInfo.m44378e()));
    }

    /* JADX INFO: renamed from: d */
    abstract Object mo44382d(Object obj, Object obj2, float f3);
}
