package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.ShapeContent;
import com.airbnb.lottie.model.animatable.AnimatableShapeValue;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: classes.dex */
public class ShapePath implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51502a;

    /* JADX INFO: renamed from: b */
    private final int f51503b;

    /* JADX INFO: renamed from: c */
    private final AnimatableShapeValue f51504c;

    /* JADX INFO: renamed from: d */
    private final boolean f51505d;

    public ShapePath(String str, int i3, AnimatableShapeValue animatableShapeValue, boolean z2) {
        this.f51502a = str;
        this.f51503b = i3;
        this.f51504c = animatableShapeValue;
        this.f51505d = z2;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new ShapeContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public String m44036b() {
        return this.f51502a;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableShapeValue m44037c() {
        return this.f51504c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m44038d() {
        return this.f51505d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f51502a + ", index=" + this.f51503b + '}';
    }
}
