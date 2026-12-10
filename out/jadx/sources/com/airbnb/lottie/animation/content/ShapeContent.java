package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ShapeKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ShapeContent implements PathContent, BaseKeyframeAnimation.AnimationListener {

    /* JADX INFO: renamed from: b */
    private final String f51241b;

    /* JADX INFO: renamed from: c */
    private final boolean f51242c;

    /* JADX INFO: renamed from: d */
    private final LottieDrawable f51243d;

    /* JADX INFO: renamed from: e */
    private final ShapeKeyframeAnimation f51244e;

    /* JADX INFO: renamed from: f */
    private boolean f51245f;

    /* JADX INFO: renamed from: a */
    private final Path f51240a = new Path();

    /* JADX INFO: renamed from: g */
    private final CompoundTrimPathContent f51246g = new CompoundTrimPathContent();

    public ShapeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapePath shapePath) {
        this.f51241b = shapePath.m44036b();
        this.f51242c = shapePath.m44038d();
        this.f51243d = lottieDrawable;
        ShapeKeyframeAnimation shapeKeyframeAnimationMo43944m = shapePath.m44037c().mo43944m();
        this.f51244e = shapeKeyframeAnimationMo43944m;
        baseLayer.m44084i(shapeKeyframeAnimationMo43944m);
        shapeKeyframeAnimationMo43944m.m43842a(this);
    }

    /* JADX INFO: renamed from: b */
    private void m43833b() {
        this.f51245f = false;
        this.f51243d.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    /* JADX INFO: renamed from: F */
    public Path mo43809F() {
        if (this.f51245f) {
            return this.f51240a;
        }
        this.f51240a.reset();
        if (this.f51242c) {
            this.f51245f = true;
            return this.f51240a;
        }
        Path path = (Path) this.f51244e.mo43848h();
        if (path == null) {
            return this.f51240a;
        }
        this.f51240a.set(path);
        this.f51240a.setFillType(Path.FillType.EVEN_ODD);
        this.f51246g.m43805b(this.f51240a);
        this.f51245f = true;
        return this.f51240a;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        m43833b();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[SYNTHETIC] */
    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Content content = (Content) list.get(i3);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m43838j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f51246g.m43804a(trimPathContent);
                    trimPathContent.m43834b(this);
                } else if (!(content instanceof ShapeModifierContent)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((ShapeModifierContent) content);
                }
            } else if (!(content instanceof ShapeModifierContent)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((ShapeModifierContent) content);
            }
        }
        this.f51244e.m43888q(arrayList);
    }
}
