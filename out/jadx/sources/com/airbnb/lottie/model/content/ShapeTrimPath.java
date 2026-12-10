package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.TrimPathContent;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: classes.dex */
public class ShapeTrimPath implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51526a;

    /* JADX INFO: renamed from: b */
    private final Type f51527b;

    /* JADX INFO: renamed from: c */
    private final AnimatableFloatValue f51528c;

    /* JADX INFO: renamed from: d */
    private final AnimatableFloatValue f51529d;

    /* JADX INFO: renamed from: e */
    private final AnimatableFloatValue f51530e;

    /* JADX INFO: renamed from: f */
    private final boolean f51531f;

    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        /* JADX INFO: renamed from: a */
        public static Type m44057a(int i3) {
            if (i3 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i3 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i3);
        }
    }

    public ShapeTrimPath(String str, Type type, AnimatableFloatValue animatableFloatValue, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, boolean z2) {
        this.f51526a = str;
        this.f51527b = type;
        this.f51528c = animatableFloatValue;
        this.f51529d = animatableFloatValue2;
        this.f51530e = animatableFloatValue3;
        this.f51531f = z2;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new TrimPathContent(baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m44051b() {
        return this.f51529d;
    }

    /* JADX INFO: renamed from: c */
    public String m44052c() {
        return this.f51526a;
    }

    /* JADX INFO: renamed from: d */
    public AnimatableFloatValue m44053d() {
        return this.f51530e;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableFloatValue m44054e() {
        return this.f51528c;
    }

    /* JADX INFO: renamed from: f */
    public Type m44055f() {
        return this.f51527b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m44056g() {
        return this.f51531f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f51528c + ", end: " + this.f51529d + ", offset: " + this.f51530e + "}";
    }
}
