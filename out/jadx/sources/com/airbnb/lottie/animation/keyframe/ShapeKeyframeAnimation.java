package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import com.airbnb.lottie.animation.content.ShapeModifierContent;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ShapeKeyframeAnimation extends BaseKeyframeAnimation<ShapeData, Path> {

    /* JADX INFO: renamed from: i */
    private final ShapeData f51294i;

    /* JADX INFO: renamed from: j */
    private final Path f51295j;

    /* JADX INFO: renamed from: k */
    private List f51296k;

    public ShapeKeyframeAnimation(List list) {
        super(list);
        this.f51294i = new ShapeData();
        this.f51295j = new Path();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path mo43849i(Keyframe keyframe, float f3) {
        this.f51294i.m44024c((ShapeData) keyframe.f51825b, (ShapeData) keyframe.f51826c, f3);
        ShapeData shapeDataMo43831f = this.f51294i;
        List list = this.f51296k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                shapeDataMo43831f = ((ShapeModifierContent) this.f51296k.get(size)).mo43831f(shapeDataMo43831f);
            }
        }
        MiscUtils.m44342h(shapeDataMo43831f, this.f51295j);
        return this.f51295j;
    }

    /* JADX INFO: renamed from: q */
    public void m43888q(List list) {
        this.f51296k = list;
    }
}
