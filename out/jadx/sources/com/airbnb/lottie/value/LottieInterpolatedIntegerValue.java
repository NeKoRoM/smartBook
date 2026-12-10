package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes13.dex */
public class LottieInterpolatedIntegerValue extends LottieInterpolatedValue<Integer> {
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue, com.airbnb.lottie.value.LottieValueCallback
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Object mo43598a(LottieFrameInfo lottieFrameInfo) {
        return super.mo43598a(lottieFrameInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Integer mo44382d(Integer num, Integer num2, float f3) {
        return Integer.valueOf(MiscUtils.m44344j(num.intValue(), num2.intValue(), f3));
    }
}
