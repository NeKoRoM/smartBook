package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;

/* JADX INFO: loaded from: classes10.dex */
public class PathKeyframe extends Keyframe<PointF> {

    /* JADX INFO: renamed from: q */
    private Path f51286q;

    /* JADX INFO: renamed from: r */
    private final Keyframe f51287r;

    public PathKeyframe(LottieComposition lottieComposition, Keyframe keyframe) {
        super(lottieComposition, (PointF) keyframe.f51825b, (PointF) keyframe.f51826c, keyframe.f51827d, keyframe.f51828e, keyframe.f51829f, keyframe.f51830g, keyframe.f51831h);
        this.f51287r = keyframe;
        m43881i();
    }

    /* JADX INFO: renamed from: i */
    public void m43881i() {
        Object obj;
        Object obj2;
        Object obj3 = this.f51826c;
        boolean z2 = (obj3 == null || (obj2 = this.f51825b) == null || !((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) ? false : true;
        Object obj4 = this.f51825b;
        if (obj4 == null || (obj = this.f51826c) == null || z2) {
            return;
        }
        Keyframe keyframe = this.f51287r;
        this.f51286q = Utils.m44349d((PointF) obj4, (PointF) obj, keyframe.f51838o, keyframe.f51839p);
    }

    /* JADX INFO: renamed from: j */
    Path m43882j() {
        return this.f51286q;
    }
}
