package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class ShapeGroup implements ContentModel {

    /* JADX INFO: renamed from: a */
    private final String f51499a;

    /* JADX INFO: renamed from: b */
    private final List f51500b;

    /* JADX INFO: renamed from: c */
    private final boolean f51501c;

    public ShapeGroup(String str, List list, boolean z2) {
        this.f51499a = str;
        this.f51500b = list;
        this.f51501c = z2;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    /* JADX INFO: renamed from: a */
    public Content mo43948a(LottieDrawable lottieDrawable, BaseLayer baseLayer) {
        return new ContentGroup(lottieDrawable, baseLayer, this);
    }

    /* JADX INFO: renamed from: b */
    public List m44033b() {
        return this.f51500b;
    }

    /* JADX INFO: renamed from: c */
    public String m44034c() {
        return this.f51499a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m44035d() {
        return this.f51501c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f51499a + "' Shapes: " + Arrays.toString(this.f51500b.toArray()) + '}';
    }
}
