package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.RepeaterContent;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: classes9.dex */
public class Repeater implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51483a;

    /* JADX INFO: renamed from: b */
    private final AnimatableFloatValue f51484b;

    /* JADX INFO: renamed from: c */
    private final AnimatableFloatValue f51485c;

    /* JADX INFO: renamed from: d */
    private final AnimatableTransform f51486d;

    /* JADX INFO: renamed from: e */
    private final boolean f51487e;

    public Repeater(String str, AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2, AnimatableTransform animatableTransform, boolean z2) {
        this.f51483a = str;
        this.f51484b = animatableFloatValue;
        this.f51485c = animatableFloatValue2;
        this.f51486d = animatableTransform;
        this.f51487e = z2;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new RepeaterContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m44015b() {
        return this.f51484b;
    }

    /* JADX INFO: renamed from: c */
    public String m44016c() {
        return this.f51483a;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m44017d() {
        return this.f51485c;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableTransform m44018e() {
        return this.f51486d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m44019f() {
        return this.f51487e;
    }
}
