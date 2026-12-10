package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
public class RepeaterContent implements DrawingContent, PathContent, GreedyContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {

    /* JADX INFO: renamed from: a */
    private final Matrix f51226a = new Matrix();

    /* JADX INFO: renamed from: b */
    private final Path f51227b = new Path();

    /* JADX INFO: renamed from: c */
    private final LottieDrawable f51228c;

    /* JADX INFO: renamed from: d */
    private final BaseLayer f51229d;

    /* JADX INFO: renamed from: e */
    private final String f51230e;

    /* JADX INFO: renamed from: f */
    private final boolean f51231f;

    /* JADX INFO: renamed from: g */
    private final BaseKeyframeAnimation f51232g;

    /* JADX INFO: renamed from: h */
    private final BaseKeyframeAnimation f51233h;

    /* JADX INFO: renamed from: i */
    private final TransformKeyframeAnimation f51234i;

    /* JADX INFO: renamed from: j */
    private ContentGroup f51235j;

    public RepeaterContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, Repeater repeater) {
        this.f51228c = lottieDrawable;
        this.f51229d = baseLayer;
        this.f51230e = repeater.m44016c();
        this.f51231f = repeater.m44019f();
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m = repeater.m44015b().mo43944m();
        this.f51232g = baseKeyframeAnimationMo43944m;
        baseLayer.m44084i(baseKeyframeAnimationMo43944m);
        baseKeyframeAnimationMo43944m.m43842a(this);
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m2 = repeater.m44017d().mo43944m();
        this.f51233h = baseKeyframeAnimationMo43944m2;
        baseLayer.m44084i(baseKeyframeAnimationMo43944m2);
        baseKeyframeAnimationMo43944m2.m43842a(this);
        TransformKeyframeAnimation transformKeyframeAnimationM43949b = repeater.m44018e().m43949b();
        this.f51234i = transformKeyframeAnimationM43949b;
        transformKeyframeAnimationM43949b.m43897a(baseLayer);
        transformKeyframeAnimationM43949b.m43898b(this);
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    /* JADX INFO: renamed from: F */
    public Path mo43809F() {
        Path pathMo43809F = this.f51235j.mo43809F();
        this.f51227b.reset();
        float fFloatValue = ((Float) this.f51232g.mo43848h()).floatValue();
        float fFloatValue2 = ((Float) this.f51233h.mo43848h()).floatValue();
        for (int i3 = ((int) fFloatValue) - 1; i3 >= 0; i3--) {
            this.f51226a.set(this.f51234i.m43902g(i3 + fFloatValue2));
            this.f51227b.addPath(pathMo43809F, this.f51226a);
        }
        return this.f51227b;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        this.f51235j.mo43796a(rectF, matrix, z2);
    }

    @Override // com.airbnb.lottie.animation.content.GreedyContent
    /* JADX INFO: renamed from: b */
    public void mo43821b(ListIterator listIterator) {
        if (this.f51235j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((Content) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f51235j = new ContentGroup(this.f51228c, this.f51229d, "Repeater", this.f51231f, arrayList, null);
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: c */
    public void mo43797c(Canvas canvas, Matrix matrix, int i3) {
        float fFloatValue = ((Float) this.f51232g.mo43848h()).floatValue();
        float fFloatValue2 = ((Float) this.f51233h.mo43848h()).floatValue();
        float fFloatValue3 = ((Float) this.f51234i.m43904i().mo43848h()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) this.f51234i.m43900e().mo43848h()).floatValue() / 100.0f;
        for (int i4 = ((int) fFloatValue) - 1; i4 >= 0; i4--) {
            this.f51226a.set(matrix);
            float f3 = i4;
            this.f51226a.preConcat(this.f51234i.m43902g(f3 + fFloatValue2));
            this.f51235j.mo43797c(canvas, this.f51226a, (int) (i3 * MiscUtils.m44343i(fFloatValue3, fFloatValue4, f3 / fFloatValue)));
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        this.f51228c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
        this.f51235j.mo43799e(list, list2);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        if (this.f51234i.m43899c(obj, lottieValueCallback)) {
            return;
        }
        if (obj == LottieProperty.f51016u) {
            this.f51232g.m43854n(lottieValueCallback);
        } else if (obj == LottieProperty.f51017v) {
            this.f51233h.m43854n(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f51230e;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: h */
    public void mo43801h(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        MiscUtils.m44345k(keyPath, i3, list, keyPath2, this);
    }
}
