package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.PolystarContent;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: classes3.dex */
public class PolystarShape implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51463a;

    /* JADX INFO: renamed from: b */
    private final Type f51464b;

    /* JADX INFO: renamed from: c */
    private final AnimatableFloatValue f51465c;

    /* JADX INFO: renamed from: d */
    private final AnimatableValue f51466d;

    /* JADX INFO: renamed from: e */
    private final AnimatableFloatValue f51467e;

    /* JADX INFO: renamed from: f */
    private final AnimatableFloatValue f51468f;

    /* JADX INFO: renamed from: g */
    private final AnimatableFloatValue f51469g;

    /* JADX INFO: renamed from: h */
    private final AnimatableFloatValue f51470h;

    /* JADX INFO: renamed from: i */
    private final AnimatableFloatValue f51471i;

    /* JADX INFO: renamed from: j */
    private final boolean f51472j;

    /* JADX INFO: renamed from: k */
    private final boolean f51473k;

    public enum Type {
        STAR(1),
        POLYGON(2);


        /* JADX INFO: renamed from: b */
        private final int f51477b;

        Type(int i3) {
            this.f51477b = i3;
        }

        /* JADX INFO: renamed from: a */
        public static Type m44009a(int i3) {
            for (Type type : values()) {
                if (type.f51477b == i3) {
                    return type;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, Type type, AnimatableFloatValue animatableFloatValue, AnimatableValue animatableValue, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, AnimatableFloatValue animatableFloatValue4, AnimatableFloatValue animatableFloatValue5, AnimatableFloatValue animatableFloatValue6, boolean z2, boolean z3) {
        this.f51463a = str;
        this.f51464b = type;
        this.f51465c = animatableFloatValue;
        this.f51466d = animatableValue;
        this.f51467e = animatableFloatValue2;
        this.f51468f = animatableFloatValue3;
        this.f51469g = animatableFloatValue4;
        this.f51470h = animatableFloatValue5;
        this.f51471i = animatableFloatValue6;
        this.f51472j = z2;
        this.f51473k = z3;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new PolystarContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public AnimatableFloatValue m43998b() {
        return this.f51468f;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableFloatValue m43999c() {
        return this.f51470h;
    }

    /* JADX INFO: renamed from: d */
    public String m44000d() {
        return this.f51463a;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableFloatValue m44001e() {
        return this.f51469g;
    }

    /* JADX INFO: renamed from: f */
    public AnimatableFloatValue m44002f() {
        return this.f51471i;
    }

    /* JADX INFO: renamed from: g */
    public AnimatableFloatValue m44003g() {
        return this.f51465c;
    }

    /* JADX INFO: renamed from: h */
    public AnimatableValue m44004h() {
        return this.f51466d;
    }

    /* JADX INFO: renamed from: i */
    public AnimatableFloatValue m44005i() {
        return this.f51467e;
    }

    /* JADX INFO: renamed from: j */
    public Type m44006j() {
        return this.f51464b;
    }

    /* JADX INFO: renamed from: k */
    public boolean m44007k() {
        return this.f51472j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m44008l() {
        return this.f51473k;
    }
}
