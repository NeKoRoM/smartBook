package com.airbnb.lottie.model.layer;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.airbnb.lottie.C3826L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.content.DrawingContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.MaskKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.DropShadowEffect;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public abstract class BaseLayer implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {

    /* JADX INFO: renamed from: A */
    private Paint f51535A;

    /* JADX INFO: renamed from: B */
    float f51536B;

    /* JADX INFO: renamed from: C */
    BlurMaskFilter f51537C;

    /* JADX INFO: renamed from: a */
    private final Path f51538a = new Path();

    /* JADX INFO: renamed from: b */
    private final Matrix f51539b = new Matrix();

    /* JADX INFO: renamed from: c */
    private final Matrix f51540c = new Matrix();

    /* JADX INFO: renamed from: d */
    private final Paint f51541d = new LPaint(1);

    /* JADX INFO: renamed from: e */
    private final Paint f51542e;

    /* JADX INFO: renamed from: f */
    private final Paint f51543f;

    /* JADX INFO: renamed from: g */
    private final Paint f51544g;

    /* JADX INFO: renamed from: h */
    private final Paint f51545h;

    /* JADX INFO: renamed from: i */
    private final RectF f51546i;

    /* JADX INFO: renamed from: j */
    private final RectF f51547j;

    /* JADX INFO: renamed from: k */
    private final RectF f51548k;

    /* JADX INFO: renamed from: l */
    private final RectF f51549l;

    /* JADX INFO: renamed from: m */
    private final RectF f51550m;

    /* JADX INFO: renamed from: n */
    private final String f51551n;

    /* JADX INFO: renamed from: o */
    final Matrix f51552o;

    /* JADX INFO: renamed from: p */
    final LottieDrawable f51553p;

    /* JADX INFO: renamed from: q */
    final Layer f51554q;

    /* JADX INFO: renamed from: r */
    private MaskKeyframeAnimation f51555r;

    /* JADX INFO: renamed from: s */
    private FloatKeyframeAnimation f51556s;

    /* JADX INFO: renamed from: t */
    private BaseLayer f51557t;

    /* JADX INFO: renamed from: u */
    private BaseLayer f51558u;

    /* JADX INFO: renamed from: v */
    private List f51559v;

    /* JADX INFO: renamed from: w */
    private final List f51560w;

    /* JADX INFO: renamed from: x */
    final TransformKeyframeAnimation f51561x;

    /* JADX INFO: renamed from: y */
    private boolean f51562y;

    /* JADX INFO: renamed from: z */
    private boolean f51563z;

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.BaseLayer$1 */
    static /* synthetic */ class C38581 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f51564a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f51565b;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            f51565b = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51565b[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f51565b[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f51565b[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            f51564a = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f51564a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f51564a[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f51564a[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f51564a[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f51564a[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f51564a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    BaseLayer(LottieDrawable lottieDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f51542e = new LPaint(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f51543f = new LPaint(1, mode2);
        LPaint lPaint = new LPaint(1);
        this.f51544g = lPaint;
        this.f51545h = new LPaint(PorterDuff.Mode.CLEAR);
        this.f51546i = new RectF();
        this.f51547j = new RectF();
        this.f51548k = new RectF();
        this.f51549l = new RectF();
        this.f51550m = new RectF();
        this.f51552o = new Matrix();
        this.f51560w = new ArrayList();
        this.f51562y = true;
        this.f51536B = 0.0f;
        this.f51553p = lottieDrawable;
        this.f51554q = layer;
        this.f51551n = layer.m44101i() + "#draw";
        if (layer.m44100h() == Layer.MatteType.INVERT) {
            lPaint.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            lPaint.setXfermode(new PorterDuffXfermode(mode));
        }
        TransformKeyframeAnimation transformKeyframeAnimationM43949b = layer.m44115w().m43949b();
        this.f51561x = transformKeyframeAnimationM43949b;
        transformKeyframeAnimationM43949b.m43898b(this);
        if (layer.m44099g() != null && !layer.m44099g().isEmpty()) {
            MaskKeyframeAnimation maskKeyframeAnimation = new MaskKeyframeAnimation(layer.m44099g());
            this.f51555r = maskKeyframeAnimation;
            Iterator it = maskKeyframeAnimation.m43878a().iterator();
            while (it.hasNext()) {
                ((BaseKeyframeAnimation) it.next()).m43842a(this);
            }
            for (BaseKeyframeAnimation baseKeyframeAnimation : this.f51555r.m43880c()) {
                m44084i(baseKeyframeAnimation);
                baseKeyframeAnimation.m43842a(this);
            }
        }
        m44064O();
    }

    /* JADX INFO: renamed from: B */
    private void m44058B(RectF rectF, Matrix matrix) {
        this.f51548k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m44090z()) {
            int size = this.f51555r.m43879b().size();
            for (int i3 = 0; i3 < size; i3++) {
                Mask mask = (Mask) this.f51555r.m43879b().get(i3);
                Path path = (Path) ((BaseKeyframeAnimation) this.f51555r.m43878a().get(i3)).mo43848h();
                if (path != null) {
                    this.f51538a.set(path);
                    this.f51538a.transform(matrix);
                    int i4 = C38581.f51565b[mask.m43990a().ordinal()];
                    if (i4 == 1 || i4 == 2) {
                        return;
                    }
                    if ((i4 == 3 || i4 == 4) && mask.m43993d()) {
                        return;
                    }
                    this.f51538a.computeBounds(this.f51550m, false);
                    if (i3 == 0) {
                        this.f51548k.set(this.f51550m);
                    } else {
                        RectF rectF2 = this.f51548k;
                        rectF2.set(Math.min(rectF2.left, this.f51550m.left), Math.min(this.f51548k.top, this.f51550m.top), Math.max(this.f51548k.right, this.f51550m.right), Math.max(this.f51548k.bottom, this.f51550m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f51548k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m44059C(RectF rectF, Matrix matrix) {
        if (m44077A() && this.f51554q.m44100h() != Layer.MatteType.INVERT) {
            this.f51549l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f51557t.mo43796a(this.f51549l, matrix, true);
            if (rectF.intersect(this.f51549l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m44060D() {
        this.f51553p.invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public /* synthetic */ void m44061E() {
        m44063N(this.f51556s.m43871p() == 1.0f);
    }

    /* JADX INFO: renamed from: G */
    private void m44062G(float f3) {
        this.f51553p.m43710F().m43614n().m43786a(this.f51554q.m44101i(), f3);
    }

    /* JADX INFO: renamed from: N */
    private void m44063N(boolean z2) {
        if (z2 != this.f51562y) {
            this.f51562y = z2;
            m44060D();
        }
    }

    /* JADX INFO: renamed from: O */
    private void m44064O() {
        if (this.f51554q.m44097e().isEmpty()) {
            m44063N(true);
            return;
        }
        FloatKeyframeAnimation floatKeyframeAnimation = new FloatKeyframeAnimation(this.f51554q.m44097e());
        this.f51556s = floatKeyframeAnimation;
        floatKeyframeAnimation.m43852l();
        this.f51556s.m43842a(new BaseKeyframeAnimation.AnimationListener() { // from class: com.airbnb.lottie.model.layer.a
            @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
            /* JADX INFO: renamed from: d */
            public final void mo43798d() {
                this.f51649a.m44061E();
            }
        });
        m44063N(((Float) this.f51556s.mo43848h()).floatValue() == 1.0f);
        m44084i(this.f51556s);
    }

    /* JADX INFO: renamed from: j */
    private void m44066j(Canvas canvas, Matrix matrix, BaseKeyframeAnimation baseKeyframeAnimation, BaseKeyframeAnimation baseKeyframeAnimation2) {
        this.f51538a.set((Path) baseKeyframeAnimation.mo43848h());
        this.f51538a.transform(matrix);
        this.f51541d.setAlpha((int) (((Integer) baseKeyframeAnimation2.mo43848h()).intValue() * 2.55f));
        canvas.drawPath(this.f51538a, this.f51541d);
    }

    /* JADX INFO: renamed from: k */
    private void m44067k(Canvas canvas, Matrix matrix, BaseKeyframeAnimation baseKeyframeAnimation, BaseKeyframeAnimation baseKeyframeAnimation2) {
        Utils.m44358m(canvas, this.f51546i, this.f51542e);
        this.f51538a.set((Path) baseKeyframeAnimation.mo43848h());
        this.f51538a.transform(matrix);
        this.f51541d.setAlpha((int) (((Integer) baseKeyframeAnimation2.mo43848h()).intValue() * 2.55f));
        canvas.drawPath(this.f51538a, this.f51541d);
        canvas.restore();
    }

    /* JADX INFO: renamed from: l */
    private void m44068l(Canvas canvas, Matrix matrix, BaseKeyframeAnimation baseKeyframeAnimation, BaseKeyframeAnimation baseKeyframeAnimation2) {
        Utils.m44358m(canvas, this.f51546i, this.f51541d);
        canvas.drawRect(this.f51546i, this.f51541d);
        this.f51538a.set((Path) baseKeyframeAnimation.mo43848h());
        this.f51538a.transform(matrix);
        this.f51541d.setAlpha((int) (((Integer) baseKeyframeAnimation2.mo43848h()).intValue() * 2.55f));
        canvas.drawPath(this.f51538a, this.f51543f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: m */
    private void m44069m(Canvas canvas, Matrix matrix, BaseKeyframeAnimation baseKeyframeAnimation, BaseKeyframeAnimation baseKeyframeAnimation2) {
        Utils.m44358m(canvas, this.f51546i, this.f51542e);
        canvas.drawRect(this.f51546i, this.f51541d);
        this.f51543f.setAlpha((int) (((Integer) baseKeyframeAnimation2.mo43848h()).intValue() * 2.55f));
        this.f51538a.set((Path) baseKeyframeAnimation.mo43848h());
        this.f51538a.transform(matrix);
        canvas.drawPath(this.f51538a, this.f51543f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: n */
    private void m44070n(Canvas canvas, Matrix matrix, BaseKeyframeAnimation baseKeyframeAnimation, BaseKeyframeAnimation baseKeyframeAnimation2) {
        Utils.m44358m(canvas, this.f51546i, this.f51543f);
        canvas.drawRect(this.f51546i, this.f51541d);
        this.f51543f.setAlpha((int) (((Integer) baseKeyframeAnimation2.mo43848h()).intValue() * 2.55f));
        this.f51538a.set((Path) baseKeyframeAnimation.mo43848h());
        this.f51538a.transform(matrix);
        canvas.drawPath(this.f51538a, this.f51543f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: o */
    private void m44071o(Canvas canvas, Matrix matrix) {
        C3826L.m43569a("Layer#saveLayer");
        Utils.m44359n(canvas, this.f51546i, this.f51542e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            m44075s(canvas);
        }
        C3826L.m43570b("Layer#saveLayer");
        for (int i3 = 0; i3 < this.f51555r.m43879b().size(); i3++) {
            Mask mask = (Mask) this.f51555r.m43879b().get(i3);
            BaseKeyframeAnimation baseKeyframeAnimation = (BaseKeyframeAnimation) this.f51555r.m43878a().get(i3);
            BaseKeyframeAnimation baseKeyframeAnimation2 = (BaseKeyframeAnimation) this.f51555r.m43880c().get(i3);
            int i4 = C38581.f51565b[mask.m43990a().ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    if (i3 == 0) {
                        this.f51541d.setColor(-16777216);
                        this.f51541d.setAlpha(255);
                        canvas.drawRect(this.f51546i, this.f51541d);
                    }
                    if (mask.m43993d()) {
                        m44070n(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                    } else {
                        m44072p(canvas, matrix, baseKeyframeAnimation);
                    }
                } else if (i4 != 3) {
                    if (i4 == 4) {
                        if (mask.m43993d()) {
                            m44068l(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                        } else {
                            m44066j(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                        }
                    }
                } else if (mask.m43993d()) {
                    m44069m(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                } else {
                    m44067k(canvas, matrix, baseKeyframeAnimation, baseKeyframeAnimation2);
                }
            } else if (m44073q()) {
                this.f51541d.setAlpha(255);
                canvas.drawRect(this.f51546i, this.f51541d);
            }
        }
        C3826L.m43569a("Layer#restoreLayer");
        canvas.restore();
        C3826L.m43570b("Layer#restoreLayer");
    }

    /* JADX INFO: renamed from: p */
    private void m44072p(Canvas canvas, Matrix matrix, BaseKeyframeAnimation baseKeyframeAnimation) {
        this.f51538a.set((Path) baseKeyframeAnimation.mo43848h());
        this.f51538a.transform(matrix);
        canvas.drawPath(this.f51538a, this.f51543f);
    }

    /* JADX INFO: renamed from: q */
    private boolean m44073q() {
        if (this.f51555r.m43878a().isEmpty()) {
            return false;
        }
        for (int i3 = 0; i3 < this.f51555r.m43879b().size(); i3++) {
            if (((Mask) this.f51555r.m43879b().get(i3)).m43990a() != Mask.MaskMode.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    private void m44074r() {
        if (this.f51559v != null) {
            return;
        }
        if (this.f51558u == null) {
            this.f51559v = Collections.emptyList();
            return;
        }
        this.f51559v = new ArrayList();
        for (BaseLayer baseLayer = this.f51558u; baseLayer != null; baseLayer = baseLayer.f51558u) {
            this.f51559v.add(baseLayer);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m44075s(Canvas canvas) {
        C3826L.m43569a("Layer#clearLayer");
        RectF rectF = this.f51546i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f51545h);
        C3826L.m43570b("Layer#clearLayer");
    }

    /* JADX INFO: renamed from: u */
    static BaseLayer m44076u(CompositionLayer compositionLayer, Layer layer, LottieDrawable lottieDrawable, LottieComposition lottieComposition) {
        switch (C38581.f51564a[layer.m44098f().ordinal()]) {
            case 1:
                return new ShapeLayer(lottieDrawable, layer, compositionLayer);
            case 2:
                return new CompositionLayer(lottieDrawable, layer, lottieComposition.m43615o(layer.m44105m()), lottieComposition);
            case 3:
                return new SolidLayer(lottieDrawable, layer);
            case 4:
                return new ImageLayer(lottieDrawable, layer);
            case 5:
                return new NullLayer(lottieDrawable, layer);
            case 6:
                return new TextLayer(lottieDrawable, layer);
            default:
                Logger.m44309c("Unknown layer type " + layer.m44098f());
                return null;
        }
    }

    /* JADX INFO: renamed from: A */
    boolean m44077A() {
        return this.f51557t != null;
    }

    /* JADX INFO: renamed from: H */
    public void m44078H(BaseKeyframeAnimation baseKeyframeAnimation) {
        this.f51560w.remove(baseKeyframeAnimation);
    }

    /* JADX INFO: renamed from: I */
    void mo44079I(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
    }

    /* JADX INFO: renamed from: J */
    void m44080J(BaseLayer baseLayer) {
        this.f51557t = baseLayer;
    }

    /* JADX INFO: renamed from: K */
    void mo44081K(boolean z2) {
        if (z2 && this.f51535A == null) {
            this.f51535A = new LPaint();
        }
        this.f51563z = z2;
    }

    /* JADX INFO: renamed from: L */
    void m44082L(BaseLayer baseLayer) {
        this.f51558u = baseLayer;
    }

    /* JADX INFO: renamed from: M */
    void mo44083M(float f3) {
        this.f51561x.m43905j(f3);
        if (this.f51555r != null) {
            for (int i3 = 0; i3 < this.f51555r.m43878a().size(); i3++) {
                ((BaseKeyframeAnimation) this.f51555r.m43878a().get(i3)).mo43853m(f3);
            }
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f51556s;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.mo43853m(f3);
        }
        BaseLayer baseLayer = this.f51557t;
        if (baseLayer != null) {
            baseLayer.mo44083M(f3);
        }
        for (int i4 = 0; i4 < this.f51560w.size(); i4++) {
            ((BaseKeyframeAnimation) this.f51560w.get(i4)).mo43853m(f3);
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        this.f51546i.set(0.0f, 0.0f, 0.0f, 0.0f);
        m44074r();
        this.f51552o.set(matrix);
        if (z2) {
            List list = this.f51559v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f51552o.preConcat(((BaseLayer) this.f51559v.get(size)).f51561x.m43901f());
                }
            } else {
                BaseLayer baseLayer = this.f51558u;
                if (baseLayer != null) {
                    this.f51552o.preConcat(baseLayer.f51561x.m43901f());
                }
            }
        }
        this.f51552o.preConcat(this.f51561x.m43901f());
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: c */
    public void mo43797c(Canvas canvas, Matrix matrix, int i3) {
        Paint paint;
        C3826L.m43569a(this.f51551n);
        if (!this.f51562y || this.f51554q.m44116x()) {
            C3826L.m43570b(this.f51551n);
            return;
        }
        m44074r();
        C3826L.m43569a("Layer#parentMatrix");
        this.f51539b.reset();
        this.f51539b.set(matrix);
        for (int size = this.f51559v.size() - 1; size >= 0; size--) {
            this.f51539b.preConcat(((BaseLayer) this.f51559v.get(size)).f51561x.m43901f());
        }
        C3826L.m43570b("Layer#parentMatrix");
        int iIntValue = (int) ((((i3 / 255.0f) * (this.f51561x.m43903h() == null ? 100 : ((Integer) this.f51561x.m43903h().mo43848h()).intValue())) / 100.0f) * 255.0f);
        if (!m44077A() && !m44090z()) {
            this.f51539b.preConcat(this.f51561x.m43901f());
            C3826L.m43569a("Layer#drawLayer");
            mo44085t(canvas, this.f51539b, iIntValue);
            C3826L.m43570b("Layer#drawLayer");
            m44062G(C3826L.m43570b(this.f51551n));
            return;
        }
        C3826L.m43569a("Layer#computeBounds");
        mo43796a(this.f51546i, this.f51539b, false);
        m44059C(this.f51546i, matrix);
        this.f51539b.preConcat(this.f51561x.m43901f());
        m44058B(this.f51546i, this.f51539b);
        this.f51547j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f51540c);
        if (!this.f51540c.isIdentity()) {
            Matrix matrix2 = this.f51540c;
            matrix2.invert(matrix2);
            this.f51540c.mapRect(this.f51547j);
        }
        if (!this.f51546i.intersect(this.f51547j)) {
            this.f51546i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        C3826L.m43570b("Layer#computeBounds");
        if (this.f51546i.width() >= 1.0f && this.f51546i.height() >= 1.0f) {
            C3826L.m43569a("Layer#saveLayer");
            this.f51541d.setAlpha(255);
            Utils.m44358m(canvas, this.f51546i, this.f51541d);
            C3826L.m43570b("Layer#saveLayer");
            m44075s(canvas);
            C3826L.m43569a("Layer#drawLayer");
            mo44085t(canvas, this.f51539b, iIntValue);
            C3826L.m43570b("Layer#drawLayer");
            if (m44090z()) {
                m44071o(canvas, this.f51539b);
            }
            if (m44077A()) {
                C3826L.m43569a("Layer#drawMatte");
                C3826L.m43569a("Layer#saveLayer");
                Utils.m44359n(canvas, this.f51546i, this.f51544g, 19);
                C3826L.m43570b("Layer#saveLayer");
                m44075s(canvas);
                this.f51557t.mo43797c(canvas, matrix, iIntValue);
                C3826L.m43569a("Layer#restoreLayer");
                canvas.restore();
                C3826L.m43570b("Layer#restoreLayer");
                C3826L.m43570b("Layer#drawMatte");
            }
            C3826L.m43569a("Layer#restoreLayer");
            canvas.restore();
            C3826L.m43570b("Layer#restoreLayer");
        }
        if (this.f51563z && (paint = this.f51535A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f51535A.setColor(-251901);
            this.f51535A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f51546i, this.f51535A);
            this.f51535A.setStyle(Paint.Style.FILL);
            this.f51535A.setColor(1357638635);
            canvas.drawRect(this.f51546i, this.f51535A);
        }
        m44062G(C3826L.m43570b(this.f51551n));
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    /* JADX INFO: renamed from: d */
    public void mo43798d() {
        m44060D();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    /* JADX INFO: renamed from: e */
    public void mo43799e(List list, List list2) {
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        this.f51561x.m43899c(obj, lottieValueCallback);
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.f51554q.m44101i();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: h */
    public void mo43801h(KeyPath keyPath, int i3, List list, KeyPath keyPath2) {
        BaseLayer baseLayer = this.f51557t;
        if (baseLayer != null) {
            KeyPath keyPathM43930a = keyPath2.m43930a(baseLayer.getName());
            if (keyPath.m43931c(this.f51557t.getName(), i3)) {
                list.add(keyPathM43930a.m43936i(this.f51557t));
            }
            if (keyPath.m43935h(getName(), i3)) {
                this.f51557t.mo44079I(keyPath, keyPath.m43933e(this.f51557t.getName(), i3) + i3, list, keyPathM43930a);
            }
        }
        if (keyPath.m43934g(getName(), i3)) {
            if (!"__container".equals(getName())) {
                keyPath2 = keyPath2.m43930a(getName());
                if (keyPath.m43931c(getName(), i3)) {
                    list.add(keyPath2.m43936i(this));
                }
            }
            if (keyPath.m43935h(getName(), i3)) {
                mo44079I(keyPath, i3 + keyPath.m43933e(getName(), i3), list, keyPath2);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m44084i(BaseKeyframeAnimation baseKeyframeAnimation) {
        if (baseKeyframeAnimation == null) {
            return;
        }
        this.f51560w.add(baseKeyframeAnimation);
    }

    /* JADX INFO: renamed from: t */
    abstract void mo44085t(Canvas canvas, Matrix matrix, int i3);

    /* JADX INFO: renamed from: v */
    public BlurEffect mo44086v() {
        return this.f51554q.m44093a();
    }

    /* JADX INFO: renamed from: w */
    public BlurMaskFilter m44087w(float f3) {
        if (this.f51536B == f3) {
            return this.f51537C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f3 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f51537C = blurMaskFilter;
        this.f51536B = f3;
        return blurMaskFilter;
    }

    /* JADX INFO: renamed from: x */
    public DropShadowEffect mo44088x() {
        return this.f51554q.m44095c();
    }

    /* JADX INFO: renamed from: y */
    Layer m44089y() {
        return this.f51554q;
    }

    /* JADX INFO: renamed from: z */
    boolean m44090z() {
        MaskKeyframeAnimation maskKeyframeAnimation = this.f51555r;
        return (maskKeyframeAnimation == null || maskKeyframeAnimation.m43878a().isEmpty()) ? false : true;
    }
}
