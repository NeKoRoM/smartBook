package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.parser.DropShadowEffect;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ShapeLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    private final ContentGroup f51618D;

    /* JADX INFO: renamed from: E */
    private final CompositionLayer f51619E;

    ShapeLayer(LottieDrawable lottieDrawable, Layer layer, CompositionLayer compositionLayer) {
        super(lottieDrawable, layer);
        this.f51619E = compositionLayer;
        ContentGroup contentGroup = new ContentGroup(lottieDrawable, this, new ShapeGroup("__container", layer.m44106n(), false));
        this.f51618D = contentGroup;
        contentGroup.mo43799e(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: I */
    protected void mo44079I(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        this.f51618D.mo43801h(keyPath, i3, list, keyPath2);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        super.mo43796a(rectF, matrix, z2);
        this.f51618D.mo43796a(rectF, this.f51552o, z2);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: t */
    void mo44085t(Canvas canvas, Matrix matrix, int i3) {
        this.f51618D.mo43797c(canvas, matrix, i3);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: v */
    public BlurEffect mo44086v() {
        BlurEffect blurEffectMo44086v = super.mo44086v();
        return blurEffectMo44086v != null ? blurEffectMo44086v : this.f51619E.mo44086v();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: x */
    public DropShadowEffect mo44088x() {
        DropShadowEffect dropShadowEffectMo44088x = super.mo44088x();
        return dropShadowEffectMo44088x != null ? dropShadowEffectMo44088x : this.f51619E.mo44088x();
    }
}
