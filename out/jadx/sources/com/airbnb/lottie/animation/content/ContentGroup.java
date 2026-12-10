package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class ContentGroup implements DrawingContent, PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {

    /* JADX INFO: renamed from: a */
    private final Paint f51128a;

    /* JADX INFO: renamed from: b */
    private final RectF f51129b;

    /* JADX INFO: renamed from: c */
    private final Matrix f51130c;

    /* JADX INFO: renamed from: d */
    private final Path f51131d;

    /* JADX INFO: renamed from: e */
    private final RectF f51132e;

    /* JADX INFO: renamed from: f */
    private final String f51133f;

    /* JADX INFO: renamed from: g */
    private final boolean f51134g;

    /* JADX INFO: renamed from: h */
    private final List f51135h;

    /* JADX INFO: renamed from: i */
    private final LottieDrawable f51136i;

    /* JADX INFO: renamed from: j */
    private List f51137j;

    /* JADX INFO: renamed from: k */
    private TransformKeyframeAnimation f51138k;

    public ContentGroup(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeGroup shapeGroup) {
        this(lottieDrawable, baseLayer, shapeGroup.m44034c(), shapeGroup.m44035d(), m43806b(lottieDrawable, baseLayer, shapeGroup.m44033b()), m43807i(shapeGroup.m44033b()));
    }

    ContentGroup(LottieDrawable lottieDrawable, BaseLayer baseLayer, String str, boolean z2, List list, AnimatableTransform animatableTransform) {
        this.f51128a = new LPaint();
        this.f51129b = new RectF();
        this.f51130c = new Matrix();
        this.f51131d = new Path();
        this.f51132e = new RectF();
        this.f51133f = str;
        this.f51136i = lottieDrawable;
        this.f51134g = z2;
        this.f51135h = list;
        if (animatableTransform != null) {
            TransformKeyframeAnimation transformKeyframeAnimationM43949b = animatableTransform.m43949b();
            this.f51138k = transformKeyframeAnimationM43949b;
            transformKeyframeAnimationM43949b.m43897a(baseLayer);
            this.f51138k.m43898b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Content content = (Content) list.get(size);
            if (content instanceof GreedyContent) {
                arrayList.add((GreedyContent) content);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((GreedyContent) arrayList.get(size2)).mo43821b(list.listIterator(list.size()));
        }
    }

    /* JADX INFO: renamed from: b */
    private static List m43806b(LottieDrawable lottieDrawable, BaseLayer baseLayer, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            Content contentMo43948a = ((ContentModel) list.get(i3)).mo43948a(lottieDrawable, baseLayer);
            if (contentMo43948a != null) {
                arrayList.add(contentMo43948a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    static AnimatableTransform m43807i(List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            ContentModel contentModel = (ContentModel) list.get(i3);
            if (contentModel instanceof AnimatableTransform) {
                return (AnimatableTransform) contentModel;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private boolean m43808l() {
        int i3 = 0;
        for (int i4 = 0; i4 < this.f51135h.size(); i4++) {
            if ((this.f51135h.get(i4) instanceof DrawingContent) && (i3 = i3 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    /* JADX INFO: renamed from: F */
    public Path mo43809F() {
        this.f51130c.reset();
        TransformKeyframeAnimation transformKeyframeAnimation = this.f51138k;
        if (transformKeyframeAnimation != null) {
            this.f51130c.set(transformKeyframeAnimation.m43901f());
        }
        this.f51131d.reset();
        if (this.f51134g) {
            return this.f51131d;
        }
        for (int size = this.f51135h.size() - 1; size >= 0; size--) {
            Content content = (Content) this.f51135h.get(size);
            if (content instanceof PathContent) {
                this.f51131d.addPath(((PathContent) content).mo43809F(), this.f51130c);
            }
        }
        return this.f51131d;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        this.f51130c.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.f51138k;
        if (transformKeyframeAnimation != null) {
            this.f51130c.preConcat(transformKeyframeAnimation.m43901f());
        }
        this.f51132e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f51135h.size() - 1; size >= 0; size--) {
            Content content = (Content) this.f51135h.get(size);
            if (content instanceof DrawingContent) {
                ((DrawingContent) content).mo43796a(this.f51132e, this.f51130c, z2);
                rectF.union(this.f51132e);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: c */
    public void mo43797c(Canvas canvas, Matrix matrix, int i3) {
        if (this.f51134g) {
            return;
        }
        this.f51130c.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.f51138k;
        if (transformKeyframeAnimation != null) {
            this.f51130c.preConcat(transformKeyframeAnimation.m43901f());
            i3 = (int) (((((this.f51138k.m43903h() == null ? 100 : ((Integer) this.f51138k.m43903h().mo43848h()).intValue()) / 100.0f) * i3) / 255.0f) * 255.0f);
        }
        boolean z2 = this.f51136i.m43744a0() && m43808l() && i3 != 255;
        if (z2) {
            this.f51129b.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo43796a(this.f51129b, this.f51130c, true);
            this.f51128a.setAlpha(i3);
            Utils.m44358m(canvas, this.f51129b, this.f51128a);
        }
        if (z2) {
            i3 = 255;
        }
        for (int size = this.f51135h.size() - 1; size >= 0; size--) {
            Object obj = this.f51135h.get(size);
            if (obj instanceof DrawingContent) {
                ((DrawingContent) obj).mo43797c(canvas, this.f51130c, i3);
            }
        }
        if (z2) {
            canvas.restore();
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        this.f51136i.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f51135h.size());
        arrayList.addAll(list);
        for (int size = this.f51135h.size() - 1; size >= 0; size--) {
            Content content = (Content) this.f51135h.get(size);
            content.mo43799e(arrayList, this.f51135h.subList(0, size));
            arrayList.add(content);
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        TransformKeyframeAnimation transformKeyframeAnimation = this.f51138k;
        if (transformKeyframeAnimation != null) {
            transformKeyframeAnimation.m43899c(obj, lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f51133f;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: h */
    public void mo43801h(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        if (keyPath.m43934g(getName(), i3) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.m43930a(getName());
                if (keyPath.m43931c(getName(), i3)) {
                    list.add(keyPath2.m43936i(this));
                }
            }
            if (keyPath.m43935h(getName(), i3)) {
                int iM43933e = i3 + keyPath.m43933e(getName(), i3);
                for (int i4 = 0; i4 < this.f51135h.size(); i4++) {
                    Content content = (Content) this.f51135h.get(i4);
                    if (content instanceof KeyPathElement) {
                        ((KeyPathElement) content).mo43801h(keyPath, iM43933e, list, keyPath2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    List m43810j() {
        if (this.f51137j == null) {
            this.f51137j = new ArrayList();
            for (int i3 = 0; i3 < this.f51135h.size(); i3++) {
                Content content = (Content) this.f51135h.get(i3);
                if (content instanceof PathContent) {
                    this.f51137j.add((PathContent) content);
                }
            }
        }
        return this.f51137j;
    }

    /* JADX INFO: renamed from: k */
    Matrix m43811k() {
        TransformKeyframeAnimation transformKeyframeAnimation = this.f51138k;
        if (transformKeyframeAnimation != null) {
            return transformKeyframeAnimation.m43901f();
        }
        this.f51130c.reset();
        return this.f51130c;
    }
}
