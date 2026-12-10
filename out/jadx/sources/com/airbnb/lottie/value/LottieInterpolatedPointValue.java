package com.airbnb.lottie.value;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes9.dex */
public class LottieInterpolatedPointValue extends LottieInterpolatedValue<PointF> {

    /* JADX INFO: renamed from: g */
    private final PointF f51847g;

    @Override // com.airbnb.lottie.value.LottieInterpolatedValue, com.airbnb.lottie.value.LottieValueCallback
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Object mo43598a(LottieFrameInfo lottieFrameInfo) {
        return super.mo43598a(lottieFrameInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public PointF mo44382d(PointF pointF, PointF pointF2, float f3) {
        this.f51847g.set(MiscUtils.m44343i(pointF.x, pointF2.x, f3), MiscUtils.m44343i(pointF.y, pointF2.y, f3));
        return this.f51847g;
    }
}
