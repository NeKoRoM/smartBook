package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class GradientColorKeyframeAnimation extends KeyframeAnimation<GradientColor> {

    /* JADX INFO: renamed from: i */
    private final GradientColor f51282i;

    public GradientColorKeyframeAnimation(List list) {
        super(list);
        GradientColor gradientColor = (GradientColor) ((Keyframe) list.get(0)).f51825b;
        int iM43967c = gradientColor != null ? gradientColor.m43967c() : 0;
        this.f51282i = new GradientColor(new float[iM43967c], new int[iM43967c]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public GradientColor mo43849i(Keyframe keyframe, float f3) {
        this.f51282i.m43968d((GradientColor) keyframe.f51825b, (GradientColor) keyframe.f51826c, f3);
        return this.f51282i;
    }
}
