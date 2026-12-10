package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TrimPathContent implements Content, BaseKeyframeAnimation.AnimationListener {

    /* JADX INFO: renamed from: a */
    private final String f51252a;

    /* JADX INFO: renamed from: b */
    private final boolean f51253b;

    /* JADX INFO: renamed from: c */
    private final List f51254c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final ShapeTrimPath.Type f51255d;

    /* JADX INFO: renamed from: e */
    private final BaseKeyframeAnimation f51256e;

    /* JADX INFO: renamed from: f */
    private final BaseKeyframeAnimation f51257f;

    /* JADX INFO: renamed from: g */
    private final BaseKeyframeAnimation f51258g;

    public TrimPathContent(BaseLayer baseLayer, ShapeTrimPath shapeTrimPath) {
        this.f51252a = shapeTrimPath.m44052c();
        this.f51253b = shapeTrimPath.m44056g();
        this.f51255d = shapeTrimPath.m44055f();
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m = shapeTrimPath.m44054e().mo43944m();
        this.f51256e = baseKeyframeAnimationMo43944m;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m2 = shapeTrimPath.m44051b().mo43944m();
        this.f51257f = baseKeyframeAnimationMo43944m2;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m3 = shapeTrimPath.m44053d().mo43944m();
        this.f51258g = baseKeyframeAnimationMo43944m3;
        baseLayer.m44084i(baseKeyframeAnimationMo43944m);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m2);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m3);
        baseKeyframeAnimationMo43944m.m43842a(this);
        baseKeyframeAnimationMo43944m2.m43842a(this);
        baseKeyframeAnimationMo43944m3.m43842a(this);
    }

    /* JADX INFO: renamed from: b */
    void m43834b(BaseKeyframeAnimation.AnimationListener animationListener) {
        this.f51254c.add(animationListener);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        for (int i3 = 0; i3 < this.f51254c.size(); i3++) {
            ((BaseKeyframeAnimation.AnimationListener) this.f51254c.get(i3)).mo43798d();
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
    }

    /* JADX INFO: renamed from: g */
    public BaseKeyframeAnimation m43835g() {
        return this.f51257f;
    }

    /* JADX INFO: renamed from: h */
    public BaseKeyframeAnimation m43836h() {
        return this.f51258g;
    }

    /* JADX INFO: renamed from: i */
    public BaseKeyframeAnimation m43837i() {
        return this.f51256e;
    }

    /* JADX INFO: renamed from: j */
    ShapeTrimPath.Type m43838j() {
        return this.f51255d;
    }

    /* JADX INFO: renamed from: k */
    public boolean m43839k() {
        return this.f51253b;
    }
}
