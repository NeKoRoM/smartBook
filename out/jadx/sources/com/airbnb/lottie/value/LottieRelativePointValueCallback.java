package com.airbnb.lottie.value;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes14.dex */
public class LottieRelativePointValueCallback extends LottieValueCallback<PointF> {

    /* JADX INFO: renamed from: d */
    private final PointF f51851d;

    /* JADX INFO: renamed from: d */
    public PointF m44390d(LottieFrameInfo lottieFrameInfo) {
        Object obj = this.f51854c;
        if (obj != null) {
            return (PointF) obj;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    @Override // com.airbnb.lottie.value.LottieValueCallback
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final PointF mo43598a(LottieFrameInfo lottieFrameInfo) {
        this.f51851d.set(MiscUtils.m44343i(((PointF) lottieFrameInfo.m44380g()).x, ((PointF) lottieFrameInfo.m44375b()).x, lottieFrameInfo.m44376c()), MiscUtils.m44343i(((PointF) lottieFrameInfo.m44380g()).y, ((PointF) lottieFrameInfo.m44375b()).y, lottieFrameInfo.m44376c()));
        PointF pointFM44390d = m44390d(lottieFrameInfo);
        this.f51851d.offset(pointFM44390d.x, pointFM44390d.y);
        return this.f51851d;
    }
}
