package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PathKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.PointKeyframeAnimation;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class AnimatablePathValue implements AnimatableValue<PointF, PointF> {

    /* JADX INFO: renamed from: a */
    private final List f51394a;

    public AnimatablePathValue(List list) {
        this.f51394a = list;
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    /* JADX INFO: renamed from: l */
    public boolean mo43943l() {
        return this.f51394a.size() == 1 && ((Keyframe) this.f51394a.get(0)).m44373h();
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    /* JADX INFO: renamed from: m */
    public BaseKeyframeAnimation mo43944m() {
        return ((Keyframe) this.f51394a.get(0)).m44373h() ? new PointKeyframeAnimation(this.f51394a) : new PathKeyframeAnimation(this.f51394a);
    }

    @Override // com.airbnb.lottie.model.animatable.AnimatableValue
    /* JADX INFO: renamed from: n */
    public List mo43945n() {
        return this.f51394a;
    }
}
