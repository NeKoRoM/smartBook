package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PolystarContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {

    /* JADX INFO: renamed from: b */
    private final String f51200b;

    /* JADX INFO: renamed from: c */
    private final LottieDrawable f51201c;

    /* JADX INFO: renamed from: d */
    private final PolystarShape.Type f51202d;

    /* JADX INFO: renamed from: e */
    private final boolean f51203e;

    /* JADX INFO: renamed from: f */
    private final boolean f51204f;

    /* JADX INFO: renamed from: g */
    private final BaseKeyframeAnimation f51205g;

    /* JADX INFO: renamed from: h */
    private final BaseKeyframeAnimation f51206h;

    /* JADX INFO: renamed from: i */
    private final BaseKeyframeAnimation f51207i;

    /* JADX INFO: renamed from: j */
    private final BaseKeyframeAnimation f51208j;

    /* JADX INFO: renamed from: k */
    private final BaseKeyframeAnimation f51209k;

    /* JADX INFO: renamed from: l */
    private final BaseKeyframeAnimation f51210l;

    /* JADX INFO: renamed from: m */
    private final BaseKeyframeAnimation f51211m;

    /* JADX INFO: renamed from: o */
    private boolean f51213o;

    /* JADX INFO: renamed from: a */
    private final Path f51199a = new Path();

    /* JADX INFO: renamed from: n */
    private final CompoundTrimPathContent f51212n = new CompoundTrimPathContent();

    /* JADX INFO: renamed from: com.airbnb.lottie.animation.content.PolystarContent$1 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C38421 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f51214a;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            f51214a = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51214a[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public PolystarContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, PolystarShape polystarShape) {
        this.f51201c = lottieDrawable;
        this.f51200b = polystarShape.m44000d();
        PolystarShape.Type typeM44006j = polystarShape.m44006j();
        this.f51202d = typeM44006j;
        this.f51203e = polystarShape.m44007k();
        this.f51204f = polystarShape.m44008l();
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m = polystarShape.m44003g().mo43944m();
        this.f51205g = baseKeyframeAnimationMo43944m;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m2 = polystarShape.m44004h().mo43944m();
        this.f51206h = baseKeyframeAnimationMo43944m2;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m3 = polystarShape.m44005i().mo43944m();
        this.f51207i = baseKeyframeAnimationMo43944m3;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m4 = polystarShape.m44001e().mo43944m();
        this.f51209k = baseKeyframeAnimationMo43944m4;
        BaseKeyframeAnimation baseKeyframeAnimationMo43944m5 = polystarShape.m44002f().mo43944m();
        this.f51211m = baseKeyframeAnimationMo43944m5;
        PolystarShape.Type type = PolystarShape.Type.STAR;
        if (typeM44006j == type) {
            this.f51208j = polystarShape.m43998b().mo43944m();
            this.f51210l = polystarShape.m43999c().mo43944m();
        } else {
            this.f51208j = null;
            this.f51210l = null;
        }
        baseLayer.m44084i(baseKeyframeAnimationMo43944m);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m2);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m3);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m4);
        baseLayer.m44084i(baseKeyframeAnimationMo43944m5);
        if (typeM44006j == type) {
            baseLayer.m44084i(this.f51208j);
            baseLayer.m44084i(this.f51210l);
        }
        baseKeyframeAnimationMo43944m.m43842a(this);
        baseKeyframeAnimationMo43944m2.m43842a(this);
        baseKeyframeAnimationMo43944m3.m43842a(this);
        baseKeyframeAnimationMo43944m4.m43842a(this);
        baseKeyframeAnimationMo43944m5.m43842a(this);
        if (typeM44006j == type) {
            this.f51208j.m43842a(this);
            this.f51210l.m43842a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m43824b() {
        int iFloor = (int) Math.floor(((Float) this.f51205g.mo43848h()).floatValue());
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51207i;
        double radians = Math.toRadians((baseKeyframeAnimation == null ? 0.0d : ((Float) baseKeyframeAnimation.mo43848h()).floatValue()) - 90.0d);
        double d3 = iFloor;
        float fFloatValue = ((Float) this.f51211m.mo43848h()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) this.f51209k.mo43848h()).floatValue();
        double d4 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d4);
        float fSin = (float) (Math.sin(radians) * d4);
        this.f51199a.moveTo(fCos, fSin);
        double d5 = (float) (6.283185307179586d / d3);
        double d6 = radians + d5;
        double dCeil = Math.ceil(d3);
        int i3 = 0;
        while (i3 < dCeil) {
            float fCos2 = (float) (Math.cos(d6) * d4);
            double d7 = dCeil;
            float fSin2 = (float) (d4 * Math.sin(d6));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f3 = fFloatValue2 * fFloatValue * 0.25f;
                this.f51199a.cubicTo(fCos - (fCos3 * f3), fSin - (fSin3 * f3), fCos2 + (((float) Math.cos(dAtan3)) * f3), fSin2 + (f3 * ((float) Math.sin(dAtan3))), fCos2, fSin2);
            } else {
                this.f51199a.lineTo(fCos2, fSin2);
            }
            d6 += d5;
            i3++;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d7;
            d4 = d4;
            d5 = d5;
        }
        PointF pointF = (PointF) this.f51206h.mo43848h();
        this.f51199a.offset(pointF.x, pointF.y);
        this.f51199a.close();
    }

    /* JADX INFO: renamed from: i */
    private void m43825i() {
        float f3;
        float f4;
        double d3;
        float fSin;
        float f5;
        float f6;
        float f7;
        float fFloatValue = ((Float) this.f51205g.mo43848h()).floatValue();
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51207i;
        double radians = Math.toRadians((baseKeyframeAnimation == null ? 0.0d : ((Float) baseKeyframeAnimation.mo43848h()).floatValue()) - 90.0d);
        double d4 = fFloatValue;
        float f8 = (float) (6.283185307179586d / d4);
        if (this.f51204f) {
            f8 *= -1.0f;
        }
        float f9 = f8 / 2.0f;
        float f10 = fFloatValue - ((int) fFloatValue);
        if (f10 != 0.0f) {
            radians += (double) ((1.0f - f10) * f9);
        }
        float fFloatValue2 = ((Float) this.f51209k.mo43848h()).floatValue();
        float fFloatValue3 = ((Float) this.f51208j.mo43848h()).floatValue();
        BaseKeyframeAnimation baseKeyframeAnimation2 = this.f51210l;
        float fFloatValue4 = baseKeyframeAnimation2 != null ? ((Float) baseKeyframeAnimation2.mo43848h()).floatValue() / 100.0f : 0.0f;
        BaseKeyframeAnimation baseKeyframeAnimation3 = this.f51211m;
        float fFloatValue5 = baseKeyframeAnimation3 != null ? ((Float) baseKeyframeAnimation3.mo43848h()).floatValue() / 100.0f : 0.0f;
        if (f10 != 0.0f) {
            f5 = ((fFloatValue2 - fFloatValue3) * f10) + fFloatValue3;
            double d5 = f5;
            float fCos = (float) (d5 * Math.cos(radians));
            fSin = (float) (d5 * Math.sin(radians));
            this.f51199a.moveTo(fCos, fSin);
            d3 = radians + ((double) ((f8 * f10) / 2.0f));
            f3 = fCos;
            f4 = f9;
        } else {
            double d6 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d6);
            float fSin2 = (float) (d6 * Math.sin(radians));
            this.f51199a.moveTo(fCos2, fSin2);
            f3 = fCos2;
            f4 = f9;
            d3 = radians + ((double) f4);
            fSin = fSin2;
            f5 = 0.0f;
        }
        double dCeil = Math.ceil(d4) * 2.0d;
        int i3 = 0;
        float f11 = f4;
        float f12 = f3;
        boolean z2 = false;
        while (true) {
            double d7 = i3;
            if (d7 >= dCeil) {
                PointF pointF = (PointF) this.f51206h.mo43848h();
                this.f51199a.offset(pointF.x, pointF.y);
                this.f51199a.close();
                return;
            }
            float f13 = z2 ? fFloatValue2 : fFloatValue3;
            float f14 = (f5 == 0.0f || d7 != dCeil - 2.0d) ? f11 : (f8 * f10) / 2.0f;
            if (f5 == 0.0f || d7 != dCeil - 1.0d) {
                f5 = f13;
            }
            double d8 = f5;
            double d9 = dCeil;
            float fCos3 = (float) (d8 * Math.cos(d3));
            float fSin3 = (float) (d8 * Math.sin(d3));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.f51199a.lineTo(fCos3, fSin3);
                f6 = fFloatValue4;
                f7 = fFloatValue5;
            } else {
                f6 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f12) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f7 = fFloatValue5;
                double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin5 = (float) Math.sin(dAtan3);
                float f15 = z2 ? f6 : f7;
                float f16 = z2 ? f7 : f6;
                float f17 = (z2 ? fFloatValue3 : fFloatValue2) * f15 * 0.47829f;
                float f18 = fCos4 * f17;
                float f19 = f17 * fSin4;
                float f20 = (z2 ? fFloatValue2 : fFloatValue3) * f16 * 0.47829f;
                float f21 = fCos5 * f20;
                float f22 = f20 * fSin5;
                if (f10 != 0.0f) {
                    if (i3 == 0) {
                        f18 *= f10;
                        f19 *= f10;
                    } else if (d7 == d9 - 1.0d) {
                        f21 *= f10;
                        f22 *= f10;
                    }
                }
                this.f51199a.cubicTo(f12 - f18, fSin - f19, fCos3 + f21, fSin3 + f22, fCos3, fSin3);
            }
            d3 += (double) f14;
            z2 = !z2;
            i3++;
            f12 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f7;
            fFloatValue4 = f6;
            f5 = f5;
            f8 = f8;
            dCeil = d9;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m43826j() {
        this.f51213o = false;
        this.f51201c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    /* JADX INFO: renamed from: F */
    public Path mo43809F() {
        if (this.f51213o) {
            return this.f51199a;
        }
        this.f51199a.reset();
        if (this.f51203e) {
            this.f51213o = true;
            return this.f51199a;
        }
        int i3 = C38421.f51214a[this.f51202d.ordinal()];
        if (i3 == 1) {
            m43825i();
        } else if (i3 == 2) {
            m43824b();
        }
        this.f51199a.close();
        this.f51212n.m43805b(this.f51199a);
        this.f51213o = true;
        return this.f51199a;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        m43826j();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            Content content = (Content) list.get(i3);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.m43838j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f51212n.m43804a(trimPathContent);
                    trimPathContent.m43834b(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        BaseKeyframeAnimation baseKeyframeAnimation;
        BaseKeyframeAnimation baseKeyframeAnimation2;
        if (obj == LottieProperty.f51018w) {
            this.f51205g.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f51019x) {
            this.f51207i.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f51009n) {
            this.f51206h.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f51020y && (baseKeyframeAnimation2 = this.f51208j) != null) {
            baseKeyframeAnimation2.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f51021z) {
            this.f51209k.m43854n(lottieValueCallback);
            return;
        }
        if (obj == LottieProperty.f50981A && (baseKeyframeAnimation = this.f51210l) != null) {
            baseKeyframeAnimation.m43854n(lottieValueCallback);
        } else if (obj == LottieProperty.f50982B) {
            this.f51211m.m43854n(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f51200b;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: h */
    public void mo43801h(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        MiscUtils.m44345k(keyPath, i3, list, keyPath2, this);
    }
}
