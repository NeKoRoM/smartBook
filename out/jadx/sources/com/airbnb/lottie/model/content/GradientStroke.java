package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.GradientStrokeContent;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableGradientColorValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatablePointValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class GradientStroke implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51429a;

    /* JADX INFO: renamed from: b */
    private final GradientType f51430b;

    /* JADX INFO: renamed from: c */
    private final AnimatableGradientColorValue f51431c;

    /* JADX INFO: renamed from: d */
    private final AnimatableIntegerValue f51432d;

    /* JADX INFO: renamed from: e */
    private final AnimatablePointValue f51433e;

    /* JADX INFO: renamed from: f */
    private final AnimatablePointValue f51434f;

    /* JADX INFO: renamed from: g */
    private final AnimatableFloatValue f51435g;

    /* JADX INFO: renamed from: h */
    private final ShapeStroke.LineCapType f51436h;

    /* JADX INFO: renamed from: i */
    private final ShapeStroke.LineJoinType f51437i;

    /* JADX INFO: renamed from: j */
    private final float f51438j;

    /* JADX INFO: renamed from: k */
    private final List f51439k;

    /* JADX INFO: renamed from: l */
    private final AnimatableFloatValue f51440l;

    /* JADX INFO: renamed from: m */
    private final boolean f51441m;

    public GradientStroke(String str, GradientType gradientType, AnimatableGradientColorValue animatableGradientColorValue, AnimatableIntegerValue animatableIntegerValue, AnimatablePointValue animatablePointValue, AnimatablePointValue animatablePointValue2, AnimatableFloatValue animatableFloatValue, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f3, List list, AnimatableFloatValue animatableFloatValue2, boolean z2) {
        this.f51429a = str;
        this.f51430b = gradientType;
        this.f51431c = animatableGradientColorValue;
        this.f51432d = animatableIntegerValue;
        this.f51433e = animatablePointValue;
        this.f51434f = animatablePointValue2;
        this.f51435g = animatableFloatValue;
        this.f51436h = lineCapType;
        this.f51437i = lineJoinType;
        this.f51438j = f3;
        this.f51439k = list;
        this.f51440l = animatableFloatValue2;
        this.f51441m = z2;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new GradientStrokeContent(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public ShapeStroke.LineCapType m43977b() {
        return this.f51436h;
    }

    /* JADX INFO: renamed from: c */
    public AnimatableFloatValue m43978c() {
        return this.f51440l;
    }

    /* JADX INFO: renamed from: d */
    public AnimatablePointValue m43979d() {
        return this.f51434f;
    }

    /* JADX INFO: renamed from: e */
    public AnimatableGradientColorValue m43980e() {
        return this.f51431c;
    }

    /* JADX INFO: renamed from: f */
    public GradientType m43981f() {
        return this.f51430b;
    }

    /* JADX INFO: renamed from: g */
    public ShapeStroke.LineJoinType m43982g() {
        return this.f51437i;
    }

    /* JADX INFO: renamed from: h */
    public List m43983h() {
        return this.f51439k;
    }

    /* JADX INFO: renamed from: i */
    public float m43984i() {
        return this.f51438j;
    }

    /* JADX INFO: renamed from: j */
    public String m43985j() {
        return this.f51429a;
    }

    /* JADX INFO: renamed from: k */
    public AnimatableIntegerValue m43986k() {
        return this.f51432d;
    }

    /* JADX INFO: renamed from: l */
    public AnimatablePointValue m43987l() {
        return this.f51433e;
    }

    /* JADX INFO: renamed from: m */
    public AnimatableFloatValue m43988m() {
        return this.f51435g;
    }

    /* JADX INFO: renamed from: n */
    public boolean m43989n() {
        return this.f51441m;
    }
}
