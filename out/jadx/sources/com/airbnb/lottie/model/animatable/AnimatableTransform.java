package com.airbnb.lottie.model.animatable;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.ModifierContent;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: classes8.dex */
public class AnimatableTransform implements ModifierContent, ContentModel {

    /* JADX INFO: renamed from: a */
    private final AnimatablePathValue f51401a;

    /* JADX INFO: renamed from: b */
    private final AnimatableValue f51402b;

    /* JADX INFO: renamed from: c */
    private final AnimatableScaleValue f51403c;

    /* JADX INFO: renamed from: d */
    private final AnimatableFloatValue f51404d;

    /* JADX INFO: renamed from: e */
    private final AnimatableIntegerValue f51405e;

    /* JADX INFO: renamed from: f */
    private final AnimatableFloatValue f51406f;

    /* JADX INFO: renamed from: g */
    private final AnimatableFloatValue f51407g;

    /* JADX INFO: renamed from: h */
    private final AnimatableFloatValue f51408h;

    /* JADX INFO: renamed from: i */
    private final AnimatableFloatValue f51409i;

    public AnimatableTransform() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public AnimatableTransform(AnimatablePathValue animatablePathValue, AnimatableValue animatableValue, AnimatableScaleValue animatableScaleValue, AnimatableFloatValue animatableFloatValue, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, AnimatableFloatValue animatableFloatValue4, AnimatableFloatValue animatableFloatValue5) {
        this.f51401a = animatablePathValue;
        this.f51402b = animatableValue;
        this.f51403c = animatableScaleValue;
        this.f51404d = animatableFloatValue;
        this.f51405e = animatableIntegerValue;
        this.f51408h = animatableFloatValue2;
        this.f51409i = animatableFloatValue3;
        this.f51406f = animatableFloatValue4;
        this.f51407g = animatableFloatValue5;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public TransformKeyframeAnimation m43949b() {
        return new TransformKeyframeAnimation(this);
    }

    /* JADX INFO: renamed from: c */
    public AnimatablePathValue m43950c() {
        return this.f51401a;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m43951d() {
        return this.f51409i;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableIntegerValue m43952e() {
        return this.f51405e;
    }

    /* JADX INFO: renamed from: f */
    public AnimatableValue m43953f() {
        return this.f51402b;
    }

    /* JADX INFO: renamed from: g */
    public AnimatableFloatValue m43954g() {
        return this.f51404d;
    }

    /* JADX INFO: renamed from: h */
    public AnimatableScaleValue m43955h() {
        return this.f51403c;
    }

    /* JADX INFO: renamed from: i */
    public AnimatableFloatValue m43956i() {
        return this.f51406f;
    }

    /* JADX INFO: renamed from: j */
    public AnimatableFloatValue m43957j() {
        return this.f51407g;
    }

    /* JADX INFO: renamed from: k */
    public AnimatableFloatValue m43958k() {
        return this.f51408h;
    }
}
