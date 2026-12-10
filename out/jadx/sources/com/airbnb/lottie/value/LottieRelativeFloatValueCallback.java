package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes3.dex */
public class LottieRelativeFloatValueCallback extends LottieValueCallback<Float> {
    /* JADX INFO: renamed from: d */
    public Float m44386d(LottieFrameInfo lottieFrameInfo) {
        Object obj = this.f51854c;
        if (obj != null) {
            return (Float) obj;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    @Override // com.airbnb.lottie.value.LottieValueCallback
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Float mo43598a(LottieFrameInfo lottieFrameInfo) {
        return Float.valueOf(MiscUtils.m44343i(((Float) lottieFrameInfo.m44380g()).floatValue(), ((Float) lottieFrameInfo.m44375b()).floatValue(), lottieFrameInfo.m44376c()) + m44386d(lottieFrameInfo).floatValue());
    }
}
