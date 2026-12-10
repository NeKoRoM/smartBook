package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.RoundedCornersContent;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: classes10.dex */
public class RoundedCorners implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51488a;

    /* JADX INFO: renamed from: b */
    private final AnimatableValue f51489b;

    public RoundedCorners(String str, AnimatableValue animatableValue) {
        this.f51488a = str;
        this.f51489b = animatableValue;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new RoundedCornersContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableValue m44020b() {
        return this.f51489b;
    }

    /* JADX INFO: renamed from: c */
    public String m44021c() {
        return this.f51488a;
    }
}
