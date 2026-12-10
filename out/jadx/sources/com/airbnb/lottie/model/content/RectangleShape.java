package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.RectangleContent;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: classes13.dex */
public class RectangleShape implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51478a;

    /* JADX INFO: renamed from: b */
    private final AnimatableValue f51479b;

    /* JADX INFO: renamed from: c */
    private final AnimatableValue f51480c;

    /* JADX INFO: renamed from: d */
    private final AnimatableFloatValue f51481d;

    /* JADX INFO: renamed from: e */
    private final boolean f51482e;

    public RectangleShape(String str, AnimatableValue animatableValue, AnimatableValue animatableValue2, AnimatableFloatValue animatableFloatValue, boolean z2) {
        this.f51478a = str;
        this.f51479b = animatableValue;
        this.f51480c = animatableValue2;
        this.f51481d = animatableFloatValue;
        this.f51482e = z2;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new RectangleContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m44010b() {
        return this.f51481d;
    }

    /* JADX INFO: renamed from: c */
    public String m44011c() {
        return this.f51478a;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableValue m44012d() {
        return this.f51479b;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableValue m44013e() {
        return this.f51480c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m44014f() {
        return this.f51482e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f51479b + ", size=" + this.f51480c + '}';
    }
}
