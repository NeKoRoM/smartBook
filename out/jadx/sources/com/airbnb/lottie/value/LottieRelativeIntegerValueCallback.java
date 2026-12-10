package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes12.dex */
public class LottieRelativeIntegerValueCallback extends LottieValueCallback<Integer> {
    /* JADX INFO: renamed from: d */
    public Integer m44388d(LottieFrameInfo lottieFrameInfo) {
        Object obj = this.f51854c;
        if (obj != null) {
            return (Integer) obj;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    @Override // com.airbnb.lottie.value.LottieValueCallback
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Integer mo43598a(LottieFrameInfo lottieFrameInfo) {
        return Integer.valueOf(MiscUtils.m44344j(((Integer) lottieFrameInfo.m44380g()).intValue(), ((Integer) lottieFrameInfo.m44375b()).intValue(), lottieFrameInfo.m44376c()) + m44388d(lottieFrameInfo).intValue());
    }
}
