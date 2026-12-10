package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes5.dex */
public class LottieInterpolatedFloatValue extends LottieInterpolatedValue<Float> {
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue, com.airbnb.lottie.value.LottieValueCallback
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Object mo43598a(LottieFrameInfo lottieFrameInfo) {
        return super.mo43598a(lottieFrameInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Float mo44382d(Float f3, Float f4, float f5) {
        return Float.valueOf(MiscUtils.m44343i(f3.floatValue(), f4.floatValue(), f5));
    }
}
