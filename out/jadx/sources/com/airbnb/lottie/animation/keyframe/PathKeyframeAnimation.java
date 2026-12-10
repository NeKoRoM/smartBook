package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PathKeyframeAnimation extends KeyframeAnimation<PointF> {

    /* JADX INFO: renamed from: i */
    private final PointF f51288i;

    /* JADX INFO: renamed from: j */
    private final float[] f51289j;

    /* JADX INFO: renamed from: k */
    private final PathMeasure f51290k;

    /* JADX INFO: renamed from: l */
    private PathKeyframe f51291l;

    public PathKeyframeAnimation(List list) {
        super(list);
        this.f51288i = new PointF();
        this.f51289j = new float[2];
        this.f51290k = new PathMeasure();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo43849i(Keyframe keyframe, float f3) {
        PointF pointF;
        PathKeyframe pathKeyframe = (PathKeyframe) keyframe;
        Path pathM43882j = pathKeyframe.m43882j();
        if (pathM43882j == null) {
            return (PointF) keyframe.f51825b;
        }
        LottieValueCallback lottieValueCallback = this.f51263e;
        if (lottieValueCallback != null && (pointF = (PointF) lottieValueCallback.m44392b(pathKeyframe.f51830g, pathKeyframe.f51831h.floatValue(), (PointF) pathKeyframe.f51825b, (PointF) pathKeyframe.f51826c, m43846e(), f3, m43847f())) != null) {
            return pointF;
        }
        if (this.f51291l != pathKeyframe) {
            this.f51290k.setPath(pathM43882j, false);
            this.f51291l = pathKeyframe;
        }
        PathMeasure pathMeasure = this.f51290k;
        pathMeasure.getPosTan(f3 * pathMeasure.getLength(), this.f51289j, null);
        PointF pointF2 = this.f51288i;
        float[] fArr = this.f51289j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f51288i;
    }
}
