package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.EllipseContent;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: classes.dex */
public class CircleShape implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51412a;

    /* JADX INFO: renamed from: b */
    private final AnimatableValue f51413b;

    /* JADX INFO: renamed from: c */
    private final AnimatablePointValue f51414c;

    /* JADX INFO: renamed from: d */
    private final boolean f51415d;

    /* JADX INFO: renamed from: e */
    private final boolean f51416e;

    public CircleShape(String str, AnimatableValue animatableValue, AnimatablePointValue animatablePointValue, boolean z2, boolean z3) {
        this.f51412a = str;
        this.f51413b = animatableValue;
        this.f51414c = animatablePointValue;
        this.f51415d = z2;
        this.f51416e = z3;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new EllipseContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public String m43960b() {
        return this.f51412a;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableValue m43961c() {
        return this.f51413b;
    }

    /* JADX INFO: renamed from: d */
    public AnimatablePointValue m43962d() {
        return this.f51414c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m43963e() {
        return this.f51416e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m43964f() {
        return this.f51415d;
    }
}
