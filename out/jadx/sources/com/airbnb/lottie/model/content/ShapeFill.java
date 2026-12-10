package com.airbnb.lottie.model.content;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.FillContent;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: classes12.dex */
public class ShapeFill implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final boolean f51493a;

    /* JADX INFO: renamed from: b */
    private final Path.FillType f51494b;

    /* JADX INFO: renamed from: c */
    private final String f51495c;

    /* JADX INFO: renamed from: d */
    private final AnimatableColorValue f51496d;

    /* JADX INFO: renamed from: e */
    private final AnimatableIntegerValue f51497e;

    /* JADX INFO: renamed from: f */
    private final boolean f51498f;

    public ShapeFill(String str, boolean z2, Path.FillType fillType, AnimatableColorValue animatableColorValue, AnimatableIntegerValue animatableIntegerValue, boolean z3) {
        this.f51495c = str;
        this.f51493a = z2;
        this.f51494b = fillType;
        this.f51496d = animatableColorValue;
        this.f51497e = animatableIntegerValue;
        this.f51498f = z3;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new FillContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableColorValue m44028b() {
        return this.f51496d;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m44029c() {
        return this.f51494b;
    }

    /* JADX INFO: renamed from: d */
    public String m44030d() {
        return this.f51495c;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableIntegerValue m44031e() {
        return this.f51497e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m44032f() {
        return this.f51498f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f51493a + '}';
    }
}
