package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C3826L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CompositionLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    private BaseKeyframeAnimation f51566D;

    /* JADX INFO: renamed from: E */
    private final List f51567E;

    /* JADX INFO: renamed from: F */
    private final RectF f51568F;

    /* JADX INFO: renamed from: G */
    private final RectF f51569G;

    /* JADX INFO: renamed from: H */
    private final Paint f51570H;

    /* JADX INFO: renamed from: I */
    private boolean f51571I;

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.CompositionLayer$1 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C38591 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f51572a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f51572a = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51572a[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public CompositionLayer(LottieDrawable lottieDrawable, Layer layer, List list, LottieComposition lottieComposition) {
        int i3;
        BaseLayer baseLayer;
        super(lottieDrawable, layer);
        this.f51567E = new ArrayList();
        this.f51568F = new RectF();
        this.f51569G = new RectF();
        this.f51570H = new Paint();
        this.f51571I = true;
        AnimatableFloatValue animatableFloatValueM44113u = layer.m44113u();
        if (animatableFloatValueM44113u != null) {
            BaseKeyframeAnimation baseKeyframeAnimationMo43944m = animatableFloatValueM44113u.mo43944m();
            this.f51566D = baseKeyframeAnimationMo43944m;
            m44084i(baseKeyframeAnimationMo43944m);
            this.f51566D.m43842a(this);
        } else {
            this.f51566D = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(lottieComposition.m43611k().size());
        int size = list.size() - 1;
        BaseLayer baseLayer2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = (Layer) list.get(size);
            BaseLayer baseLayerM44076u = BaseLayer.m44076u(this, layer2, lottieDrawable, lottieComposition);
            if (baseLayerM44076u != null) {
                longSparseArray.m2336m(baseLayerM44076u.m44089y().m44096d(), baseLayerM44076u);
                if (baseLayer2 != null) {
                    baseLayer2.m44080J(baseLayerM44076u);
                    baseLayer2 = null;
                } else {
                    this.f51567E.add(0, baseLayerM44076u);
                    int i4 = C38591.f51572a[layer2.m44100h().ordinal()];
                    if (i4 == 1 || i4 == 2) {
                        baseLayer2 = baseLayerM44076u;
                    }
                }
            }
            size--;
        }
        for (i3 = 0; i3 < longSparseArray.m2339p(); i3++) {
            BaseLayer baseLayer3 = (BaseLayer) longSparseArray.m2331e(longSparseArray.m2335l(i3));
            if (baseLayer3 != null && (baseLayer = (BaseLayer) longSparseArray.m2331e(baseLayer3.m44089y().m44102j())) != null) {
                baseLayer3.m44082L(baseLayer);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: I */
    protected void mo44079I(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        for (int i4 = 0; i4 < this.f51567E.size(); i4++) {
            ((BaseLayer) this.f51567E.get(i4)).mo43801h(keyPath, i3, list, keyPath2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: K */
    public void mo44081K(boolean z2) {
        super.mo44081K(z2);
        Iterator it = this.f51567E.iterator();
        while (it.hasNext()) {
            ((BaseLayer) it.next()).mo44081K(z2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: M */
    public void mo44083M(float f3) {
        super.mo44083M(f3);
        if (this.f51566D != null) {
            f3 = ((((Float) this.f51566D.mo43848h()).floatValue() * this.f51554q.m44094b().m43609i()) - this.f51554q.m44094b().m43616p()) / (this.f51553p.m43710F().m43605e() + 0.01f);
        }
        if (this.f51566D == null) {
            f3 -= this.f51554q.m44110r();
        }
        if (this.f51554q.m44114v() != 0.0f && !"__container".equals(this.f51554q.m44101i())) {
            f3 /= this.f51554q.m44114v();
        }
        for (int size = this.f51567E.size() - 1; size >= 0; size--) {
            ((BaseLayer) this.f51567E.get(size)).mo44083M(f3);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m44091P(boolean z2) {
        this.f51571I = z2;
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        super.mo43796a(rectF, matrix, z2);
        for (int size = this.f51567E.size() - 1; size >= 0; size--) {
            this.f51568F.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((BaseLayer) this.f51567E.get(size)).mo43796a(this.f51568F, this.f51552o, true);
            rectF.union(this.f51568F);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        super.mo43800g(obj, lottieValueCallback);
        if (obj == LottieProperty.f50985E) {
            if (lottieValueCallback == null) {
                BaseKeyframeAnimation baseKeyframeAnimation = this.f51566D;
                if (baseKeyframeAnimation != null) {
                    baseKeyframeAnimation.m43854n(null);
                    return;
                }
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f51566D = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m43842a(this);
            m44084i(this.f51566D);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: t */
    void mo44085t(Canvas canvas, Matrix matrix, int i3) {
        C3826L.m43569a("CompositionLayer#draw");
        this.f51569G.set(0.0f, 0.0f, this.f51554q.m44104l(), this.f51554q.m44103k());
        matrix.mapRect(this.f51569G);
        boolean z2 = this.f51553p.m43744a0() && this.f51567E.size() > 1 && i3 != 255;
        if (z2) {
            this.f51570H.setAlpha(i3);
            Utils.m44358m(canvas, this.f51569G, this.f51570H);
        } else {
            canvas.save();
        }
        if (z2) {
            i3 = 255;
        }
        for (int size = this.f51567E.size() - 1; size >= 0; size--) {
            if (((this.f51571I || !"__container".equals(this.f51554q.m44101i())) && !this.f51569G.isEmpty()) ? canvas.clipRect(this.f51569G) : true) {
                ((BaseLayer) this.f51567E.get(size)).mo43797c(canvas, matrix, i3);
            }
        }
        canvas.restore();
        C3826L.m43570b("CompositionLayer#draw");
    }
}
