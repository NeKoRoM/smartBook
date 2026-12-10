package com.airbnb.lottie.model.content;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.GradientFillContent;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: classes13.dex */
public class GradientFill implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final GradientType f51419a;

    /* JADX INFO: renamed from: b */
    private final Path.FillType f51420b;

    /* JADX INFO: renamed from: c */
    private final AnimatableGradientColorValue f51421c;

    /* JADX INFO: renamed from: d */
    private final AnimatableIntegerValue f51422d;

    /* JADX INFO: renamed from: e */
    private final AnimatablePointValue f51423e;

    /* JADX INFO: renamed from: f */
    private final AnimatablePointValue f51424f;

    /* JADX INFO: renamed from: g */
    private final String f51425g;

    /* JADX INFO: renamed from: h */
    private final AnimatableFloatValue f51426h;

    /* JADX INFO: renamed from: i */
    private final AnimatableFloatValue f51427i;

    /* JADX INFO: renamed from: j */
    private final boolean f51428j;

    public GradientFill(String str, GradientType gradientType, Path.FillType fillType, AnimatableGradientColorValue animatableGradientColorValue, AnimatableIntegerValue animatableIntegerValue, AnimatablePointValue animatablePointValue, AnimatablePointValue animatablePointValue2, AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2, boolean z2) {
        this.f51419a = gradientType;
        this.f51420b = fillType;
        this.f51421c = animatableGradientColorValue;
        this.f51422d = animatableIntegerValue;
        this.f51423e = animatablePointValue;
        this.f51424f = animatablePointValue2;
        this.f51425g = str;
        this.f51426h = animatableFloatValue;
        this.f51427i = animatableFloatValue2;
        this.f51428j = z2;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new GradientFillContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatablePointValue m43969b() {
        return this.f51424f;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m43970c() {
        return this.f51420b;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableGradientColorValue m43971d() {
        return this.f51421c;
    }

    /* JADX INFO: renamed from: e */
    public GradientType m43972e() {
        return this.f51419a;
    }

    /* JADX INFO: renamed from: f */
    public String m43973f() {
        return this.f51425g;
    }

    /* JADX INFO: renamed from: g */
    public AnimatableIntegerValue m43974g() {
        return this.f51422d;
    }

    /* JADX INFO: renamed from: h */
    public AnimatablePointValue m43975h() {
        return this.f51423e;
    }

    /* JADX INFO: renamed from: i */
    public boolean m43976i() {
        return this.f51428j;
    }
}
