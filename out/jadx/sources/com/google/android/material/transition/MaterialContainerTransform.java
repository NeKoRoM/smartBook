package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.transition.ArcMotion;
import androidx.transition.PathMotion;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes9.dex */
public final class MaterialContainerTransform extends Transition {

    /* JADX INFO: renamed from: r0 */
    private static final String f85226r0 = "MaterialContainerTransform";

    /* JADX INFO: renamed from: u0 */
    private static final ProgressThresholdsGroup f85229u0;

    /* JADX INFO: renamed from: w0 */
    private static final ProgressThresholdsGroup f85231w0;

    /* JADX INFO: renamed from: S */
    private boolean f85232S;

    /* JADX INFO: renamed from: T */
    private boolean f85233T;

    /* JADX INFO: renamed from: U */
    private boolean f85234U;

    /* JADX INFO: renamed from: V */
    private boolean f85235V;

    /* JADX INFO: renamed from: W */
    private int f85236W;

    /* JADX INFO: renamed from: X */
    private int f85237X;

    /* JADX INFO: renamed from: Y */
    private int f85238Y;

    /* JADX INFO: renamed from: Z */
    private int f85239Z;

    /* JADX INFO: renamed from: a0 */
    private int f85240a0;

    /* JADX INFO: renamed from: b0 */
    private int f85241b0;

    /* JADX INFO: renamed from: c0 */
    private int f85242c0;

    /* JADX INFO: renamed from: d0 */
    private int f85243d0;

    /* JADX INFO: renamed from: e0 */
    private int f85244e0;

    /* JADX INFO: renamed from: f0 */
    private int f85245f0;

    /* JADX INFO: renamed from: g0 */
    private View f85246g0;

    /* JADX INFO: renamed from: h0 */
    private View f85247h0;

    /* JADX INFO: renamed from: i0 */
    private ShapeAppearanceModel f85248i0;

    /* JADX INFO: renamed from: j0 */
    private ShapeAppearanceModel f85249j0;

    /* JADX INFO: renamed from: k0 */
    private ProgressThresholds f85250k0;

    /* JADX INFO: renamed from: l0 */
    private ProgressThresholds f85251l0;

    /* JADX INFO: renamed from: m0 */
    private ProgressThresholds f85252m0;

    /* JADX INFO: renamed from: n0 */
    private ProgressThresholds f85253n0;

    /* JADX INFO: renamed from: o0 */
    private boolean f85254o0;

    /* JADX INFO: renamed from: p0 */
    private float f85255p0;

    /* JADX INFO: renamed from: q0 */
    private float f85256q0;

    /* JADX INFO: renamed from: s0 */
    private static final String[] f85227s0 = {"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};

    /* JADX INFO: renamed from: t0 */
    private static final ProgressThresholdsGroup f85228t0 = new ProgressThresholdsGroup(new ProgressThresholds(0.0f, 0.25f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 0.75f));

    /* JADX INFO: renamed from: v0 */
    private static final ProgressThresholdsGroup f85230v0 = new ProgressThresholdsGroup(new ProgressThresholds(0.1f, 0.4f), new ProgressThresholds(0.1f, 1.0f), new ProgressThresholds(0.1f, 1.0f), new ProgressThresholds(0.1f, 0.9f));

    /* JADX INFO: loaded from: classes12.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FadeMode {
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FitMode {
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class ProgressThresholds {

        /* JADX INFO: renamed from: a */
        private final float f85264a;

        /* JADX INFO: renamed from: b */
        private final float f85265b;

        public ProgressThresholds(float f3, float f4) {
            this.f85264a = f3;
            this.f85265b = f4;
        }

        /* JADX INFO: renamed from: c */
        public float m78741c() {
            return this.f85265b;
        }

        /* JADX INFO: renamed from: d */
        public float m78742d() {
            return this.f85264a;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class ProgressThresholdsGroup {

        /* JADX INFO: renamed from: a */
        private final ProgressThresholds f85266a;

        /* JADX INFO: renamed from: b */
        private final ProgressThresholds f85267b;

        /* JADX INFO: renamed from: c */
        private final ProgressThresholds f85268c;

        /* JADX INFO: renamed from: d */
        private final ProgressThresholds f85269d;

        private ProgressThresholdsGroup(ProgressThresholds progressThresholds, ProgressThresholds progressThresholds2, ProgressThresholds progressThresholds3, ProgressThresholds progressThresholds4) {
            this.f85266a = progressThresholds;
            this.f85267b = progressThresholds2;
            this.f85268c = progressThresholds3;
            this.f85269d = progressThresholds4;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TransitionDirection {
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class TransitionDrawable extends Drawable {

        /* JADX INFO: renamed from: A */
        private final ProgressThresholdsGroup f85270A;

        /* JADX INFO: renamed from: B */
        private final FadeModeEvaluator f85271B;

        /* JADX INFO: renamed from: C */
        private final FitModeEvaluator f85272C;

        /* JADX INFO: renamed from: D */
        private final boolean f85273D;

        /* JADX INFO: renamed from: E */
        private final Paint f85274E;

        /* JADX INFO: renamed from: F */
        private final Path f85275F;

        /* JADX INFO: renamed from: G */
        private FadeModeResult f85276G;

        /* JADX INFO: renamed from: H */
        private FitModeResult f85277H;

        /* JADX INFO: renamed from: I */
        private RectF f85278I;

        /* JADX INFO: renamed from: J */
        private float f85279J;

        /* JADX INFO: renamed from: K */
        private float f85280K;

        /* JADX INFO: renamed from: L */
        private float f85281L;

        /* JADX INFO: renamed from: a */
        private final View f85282a;

        /* JADX INFO: renamed from: b */
        private final RectF f85283b;

        /* JADX INFO: renamed from: c */
        private final ShapeAppearanceModel f85284c;

        /* JADX INFO: renamed from: d */
        private final float f85285d;

        /* JADX INFO: renamed from: e */
        private final View f85286e;

        /* JADX INFO: renamed from: f */
        private final RectF f85287f;

        /* JADX INFO: renamed from: g */
        private final ShapeAppearanceModel f85288g;

        /* JADX INFO: renamed from: h */
        private final float f85289h;

        /* JADX INFO: renamed from: i */
        private final Paint f85290i;

        /* JADX INFO: renamed from: j */
        private final Paint f85291j;

        /* JADX INFO: renamed from: k */
        private final Paint f85292k;

        /* JADX INFO: renamed from: l */
        private final Paint f85293l;

        /* JADX INFO: renamed from: m */
        private final Paint f85294m;

        /* JADX INFO: renamed from: n */
        private final MaskEvaluator f85295n;

        /* JADX INFO: renamed from: o */
        private final PathMeasure f85296o;

        /* JADX INFO: renamed from: p */
        private final float f85297p;

        /* JADX INFO: renamed from: q */
        private final float[] f85298q;

        /* JADX INFO: renamed from: r */
        private final boolean f85299r;

        /* JADX INFO: renamed from: s */
        private final float f85300s;

        /* JADX INFO: renamed from: t */
        private final float f85301t;

        /* JADX INFO: renamed from: u */
        private final boolean f85302u;

        /* JADX INFO: renamed from: v */
        private final MaterialShapeDrawable f85303v;

        /* JADX INFO: renamed from: w */
        private final RectF f85304w;

        /* JADX INFO: renamed from: x */
        private final RectF f85305x;

        /* JADX INFO: renamed from: y */
        private final RectF f85306y;

        /* JADX INFO: renamed from: z */
        private final RectF f85307z;

        private TransitionDrawable(PathMotion pathMotion, View view, RectF rectF, ShapeAppearanceModel shapeAppearanceModel, float f3, View view2, RectF rectF2, ShapeAppearanceModel shapeAppearanceModel2, float f4, int i3, int i4, int i5, int i6, boolean z2, boolean z3, FadeModeEvaluator fadeModeEvaluator, FitModeEvaluator fitModeEvaluator, ProgressThresholdsGroup progressThresholdsGroup, boolean z4) {
            Paint paint = new Paint();
            this.f85290i = paint;
            Paint paint2 = new Paint();
            this.f85291j = paint2;
            Paint paint3 = new Paint();
            this.f85292k = paint3;
            this.f85293l = new Paint();
            Paint paint4 = new Paint();
            this.f85294m = paint4;
            this.f85295n = new MaskEvaluator();
            this.f85298q = new float[]{rectF.centerX(), rectF.top};
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            this.f85303v = materialShapeDrawable;
            Paint paint5 = new Paint();
            this.f85274E = paint5;
            this.f85275F = new Path();
            this.f85282a = view;
            this.f85283b = rectF;
            this.f85284c = shapeAppearanceModel;
            this.f85285d = f3;
            this.f85286e = view2;
            this.f85287f = rectF2;
            this.f85288g = shapeAppearanceModel2;
            this.f85289h = f4;
            this.f85299r = z2;
            this.f85302u = z3;
            this.f85271B = fadeModeEvaluator;
            this.f85272C = fitModeEvaluator;
            this.f85270A = progressThresholdsGroup;
            this.f85273D = z4;
            WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            this.f85300s = displayMetrics.widthPixels;
            this.f85301t = displayMetrics.heightPixels;
            paint.setColor(i3);
            paint2.setColor(i4);
            paint3.setColor(i5);
            materialShapeDrawable.m77560a0(ColorStateList.valueOf(0));
            materialShapeDrawable.m77568h0(2);
            materialShapeDrawable.m77564e0(false);
            materialShapeDrawable.m77565f0(-7829368);
            RectF rectF3 = new RectF(rectF);
            this.f85304w = rectF3;
            this.f85305x = new RectF(rectF3);
            RectF rectF4 = new RectF(rectF3);
            this.f85306y = rectF4;
            this.f85307z = new RectF(rectF4);
            PointF pointFM78759m = m78759m(rectF);
            PointF pointFM78759m2 = m78759m(rectF2);
            PathMeasure pathMeasure = new PathMeasure(pathMotion.mo40843a(pointFM78759m.x, pointFM78759m.y, pointFM78759m2.x, pointFM78759m2.y), false);
            this.f85296o = pathMeasure;
            this.f85297p = pathMeasure.getLength();
            paint4.setStyle(Paint.Style.FILL);
            paint4.setShader(TransitionUtils.m78779d(i6));
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeWidth(10.0f);
            m78762p(0.0f);
        }

        /* JADX INFO: renamed from: d */
        private static float m78750d(RectF rectF, float f3) {
            return ((rectF.centerX() / (f3 / 2.0f)) - 1.0f) * 0.3f;
        }

        /* JADX INFO: renamed from: e */
        private static float m78751e(RectF rectF, float f3) {
            return (rectF.centerY() / f3) * 1.5f;
        }

        /* JADX INFO: renamed from: f */
        private void m78752f(Canvas canvas, RectF rectF, Path path, int i3) {
            PointF pointFM78759m = m78759m(rectF);
            if (this.f85281L == 0.0f) {
                path.reset();
                path.moveTo(pointFM78759m.x, pointFM78759m.y);
            } else {
                path.lineTo(pointFM78759m.x, pointFM78759m.y);
                this.f85274E.setColor(i3);
                canvas.drawPath(path, this.f85274E);
            }
        }

        /* JADX INFO: renamed from: g */
        private void m78753g(Canvas canvas, RectF rectF, int i3) {
            this.f85274E.setColor(i3);
            canvas.drawRect(rectF, this.f85274E);
        }

        /* JADX INFO: renamed from: h */
        private void m78754h(Canvas canvas) {
            canvas.save();
            canvas.clipPath(this.f85295n.m78726d(), Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                m78756j(canvas);
            } else {
                m78755i(canvas);
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: i */
        private void m78755i(Canvas canvas) {
            MaterialShapeDrawable materialShapeDrawable = this.f85303v;
            RectF rectF = this.f85278I;
            materialShapeDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.f85303v.m77559Z(this.f85279J);
            this.f85303v.m77569i0((int) this.f85280K);
            this.f85303v.setShapeAppearanceModel(this.f85295n.m78725c());
            this.f85303v.draw(canvas);
        }

        /* JADX INFO: renamed from: j */
        private void m78756j(Canvas canvas) {
            ShapeAppearanceModel shapeAppearanceModelM78725c = this.f85295n.m78725c();
            if (!shapeAppearanceModelM78725c.m77614u(this.f85278I)) {
                canvas.drawPath(this.f85295n.m78726d(), this.f85293l);
            } else {
                float fMo77508a = shapeAppearanceModelM78725c.m77611r().mo77508a(this.f85278I);
                canvas.drawRoundRect(this.f85278I, fMo77508a, fMo77508a, this.f85293l);
            }
        }

        /* JADX INFO: renamed from: k */
        private void m78757k(Canvas canvas) {
            m78760n(canvas, this.f85292k);
            Rect bounds = getBounds();
            RectF rectF = this.f85306y;
            TransitionUtils.m78797v(canvas, bounds, rectF.left, rectF.top, this.f85277H.f85216b, this.f85276G.f85195b, new CanvasCompat.CanvasOperation() { // from class: com.google.android.material.transition.MaterialContainerTransform.TransitionDrawable.2
                @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
                /* JADX INFO: renamed from: a */
                public void mo75372a(Canvas canvas2) {
                    TransitionDrawable.this.f85286e.draw(canvas2);
                }
            });
        }

        /* JADX INFO: renamed from: l */
        private void m78758l(Canvas canvas) {
            m78760n(canvas, this.f85291j);
            Rect bounds = getBounds();
            RectF rectF = this.f85304w;
            TransitionUtils.m78797v(canvas, bounds, rectF.left, rectF.top, this.f85277H.f85215a, this.f85276G.f85194a, new CanvasCompat.CanvasOperation() { // from class: com.google.android.material.transition.MaterialContainerTransform.TransitionDrawable.1
                @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
                /* JADX INFO: renamed from: a */
                public void mo75372a(Canvas canvas2) {
                    TransitionDrawable.this.f85282a.draw(canvas2);
                }
            });
        }

        /* JADX INFO: renamed from: m */
        private static PointF m78759m(RectF rectF) {
            return new PointF(rectF.centerX(), rectF.top);
        }

        /* JADX INFO: renamed from: n */
        private void m78760n(Canvas canvas, Paint paint) {
            if (paint.getColor() == 0 || paint.getAlpha() <= 0) {
                return;
            }
            canvas.drawRect(getBounds(), paint);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public void m78761o(float f3) {
            if (this.f85281L != f3) {
                m78762p(f3);
            }
        }

        /* JADX INFO: renamed from: p */
        private void m78762p(float f3) {
            float f4;
            float f5;
            this.f85281L = f3;
            this.f85294m.setAlpha((int) (this.f85299r ? TransitionUtils.m78787l(0.0f, 255.0f, f3) : TransitionUtils.m78787l(255.0f, 0.0f, f3)));
            this.f85296o.getPosTan(this.f85297p * f3, this.f85298q, null);
            float[] fArr = this.f85298q;
            float f6 = fArr[0];
            float f7 = fArr[1];
            if (f3 > 1.0f || f3 < 0.0f) {
                if (f3 > 1.0f) {
                    f5 = (f3 - 1.0f) / 0.00999999f;
                    f4 = 0.99f;
                } else {
                    f4 = 0.01f;
                    f5 = (f3 / 0.01f) * (-1.0f);
                }
                this.f85296o.getPosTan(this.f85297p * f4, fArr, null);
                float[] fArr2 = this.f85298q;
                f6 += (f6 - fArr2[0]) * f5;
                f7 += (f7 - fArr2[1]) * f5;
            }
            float f8 = f6;
            float f9 = f7;
            FitModeResult fitModeResultMo78718a = this.f85272C.mo78718a(f3, ((Float) Preconditions.m27670h(Float.valueOf(this.f85270A.f85267b.f85264a))).floatValue(), ((Float) Preconditions.m27670h(Float.valueOf(this.f85270A.f85267b.f85265b))).floatValue(), this.f85283b.width(), this.f85283b.height(), this.f85287f.width(), this.f85287f.height());
            this.f85277H = fitModeResultMo78718a;
            RectF rectF = this.f85304w;
            float f10 = fitModeResultMo78718a.f85217c;
            rectF.set(f8 - (f10 / 2.0f), f9, (f10 / 2.0f) + f8, fitModeResultMo78718a.f85218d + f9);
            RectF rectF2 = this.f85306y;
            FitModeResult fitModeResult = this.f85277H;
            float f11 = fitModeResult.f85219e;
            rectF2.set(f8 - (f11 / 2.0f), f9, f8 + (f11 / 2.0f), fitModeResult.f85220f + f9);
            this.f85305x.set(this.f85304w);
            this.f85307z.set(this.f85306y);
            float fFloatValue = ((Float) Preconditions.m27670h(Float.valueOf(this.f85270A.f85268c.f85264a))).floatValue();
            float fFloatValue2 = ((Float) Preconditions.m27670h(Float.valueOf(this.f85270A.f85268c.f85265b))).floatValue();
            boolean zMo78719b = this.f85272C.mo78719b(this.f85277H);
            RectF rectF3 = zMo78719b ? this.f85305x : this.f85307z;
            float fM78788m = TransitionUtils.m78788m(0.0f, 1.0f, fFloatValue, fFloatValue2, f3);
            if (!zMo78719b) {
                fM78788m = 1.0f - fM78788m;
            }
            this.f85272C.mo78720c(rectF3, fM78788m, this.f85277H);
            this.f85278I = new RectF(Math.min(this.f85305x.left, this.f85307z.left), Math.min(this.f85305x.top, this.f85307z.top), Math.max(this.f85305x.right, this.f85307z.right), Math.max(this.f85305x.bottom, this.f85307z.bottom));
            this.f85295n.m78724b(f3, this.f85284c, this.f85288g, this.f85304w, this.f85305x, this.f85307z, this.f85270A.f85269d);
            this.f85279J = TransitionUtils.m78787l(this.f85285d, this.f85289h, f3);
            float fM78750d = m78750d(this.f85278I, this.f85300s);
            float fM78751e = m78751e(this.f85278I, this.f85301t);
            float f12 = this.f85279J;
            float f13 = (int) (fM78751e * f12);
            this.f85280K = f13;
            this.f85293l.setShadowLayer(f12, (int) (fM78750d * f12), f13, 754974720);
            this.f85276G = this.f85271B.mo78710a(f3, ((Float) Preconditions.m27670h(Float.valueOf(this.f85270A.f85266a.f85264a))).floatValue(), ((Float) Preconditions.m27670h(Float.valueOf(this.f85270A.f85266a.f85265b))).floatValue(), 0.35f);
            if (this.f85291j.getColor() != 0) {
                this.f85291j.setAlpha(this.f85276G.f85194a);
            }
            if (this.f85292k.getColor() != 0) {
                this.f85292k.setAlpha(this.f85276G.f85195b);
            }
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f85294m.getAlpha() > 0) {
                canvas.drawRect(getBounds(), this.f85294m);
            }
            int iSave = this.f85273D ? canvas.save() : -1;
            if (this.f85302u && this.f85279J > 0.0f) {
                m78754h(canvas);
            }
            this.f85295n.m78723a(canvas);
            m78760n(canvas, this.f85290i);
            if (this.f85276G.f85196c) {
                m78758l(canvas);
                m78757k(canvas);
            } else {
                m78757k(canvas);
                m78758l(canvas);
            }
            if (this.f85273D) {
                canvas.restoreToCount(iSave);
                m78752f(canvas, this.f85304w, this.f85275F, -65281);
                m78753g(canvas, this.f85305x, -256);
                m78753g(canvas, this.f85304w, -16711936);
                m78753g(canvas, this.f85307z, -16711681);
                m78753g(canvas, this.f85306y, -16776961);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i3) {
            throw new UnsupportedOperationException("Setting alpha on is not supported");
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            throw new UnsupportedOperationException("Setting a color filter is not supported");
        }
    }

    static {
        f85229u0 = new ProgressThresholdsGroup(new ProgressThresholds(0.6f, 0.9f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.3f, 0.9f));
        f85231w0 = new ProgressThresholdsGroup(new ProgressThresholds(0.6f, 0.9f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.2f, 0.9f));
    }

    /* JADX INFO: renamed from: A0 */
    private static int m78728A0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.f81179H0});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: B0 */
    private boolean m78729B0(RectF rectF, RectF rectF2) {
        int i3 = this.f85243d0;
        if (i3 == 0) {
            return TransitionUtils.m78777b(rectF2) > TransitionUtils.m78777b(rectF);
        }
        if (i3 == 1) {
            return true;
        }
        if (i3 == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.f85243d0);
    }

    /* JADX INFO: renamed from: C0 */
    private void m78730C0(Context context, boolean z2) {
        TransitionUtils.m78793r(this, context, R.attr.f81209f0, AnimationUtils.f82172b);
        TransitionUtils.m78792q(this, context, z2 ? R.attr.f81193V : R.attr.f81196Y);
        if (this.f85234U) {
            return;
        }
        TransitionUtils.m78794s(this, context, R.attr.f81219k0);
    }

    /* JADX INFO: renamed from: t0 */
    private ProgressThresholdsGroup m78732t0(boolean z2) {
        PathMotion pathMotionM40984D = m40984D();
        return ((pathMotionM40984D instanceof ArcMotion) || (pathMotionM40984D instanceof MaterialArcMotion)) ? m78738z0(z2, f85230v0, f85231w0) : m78738z0(z2, f85228t0, f85229u0);
    }

    /* JADX INFO: renamed from: u0 */
    private static RectF m78733u0(View view, View view2, float f3, float f4) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        }
        RectF rectFM78783h = TransitionUtils.m78783h(view2);
        rectFM78783h.offset(f3, f4);
        return rectFM78783h;
    }

    /* JADX INFO: renamed from: v0 */
    private static ShapeAppearanceModel m78734v0(View view, RectF rectF, ShapeAppearanceModel shapeAppearanceModel) {
        return TransitionUtils.m78778c(m78737y0(view, shapeAppearanceModel), rectF);
    }

    /* JADX INFO: renamed from: w0 */
    private static void m78735w0(TransitionValues transitionValues, View view, int i3, ShapeAppearanceModel shapeAppearanceModel) {
        if (i3 != -1) {
            transitionValues.f47881b = TransitionUtils.m78782g(transitionValues.f47881b, i3);
        } else if (view != null) {
            transitionValues.f47881b = view;
        } else if (transitionValues.f47881b.getTag(R.id.f81413S) instanceof View) {
            View view2 = (View) transitionValues.f47881b.getTag(R.id.f81413S);
            transitionValues.f47881b.setTag(R.id.f81413S, null);
            transitionValues.f47881b = view2;
        }
        View view3 = transitionValues.f47881b;
        if (!ViewCompat.m27910Z(view3) && view3.getWidth() == 0 && view3.getHeight() == 0) {
            return;
        }
        RectF rectFM78784i = view3.getParent() == null ? TransitionUtils.m78784i(view3) : TransitionUtils.m78783h(view3);
        transitionValues.f47880a.put("materialContainerTransition:bounds", rectFM78784i);
        transitionValues.f47880a.put("materialContainerTransition:shapeAppearance", m78734v0(view3, rectFM78784i, shapeAppearanceModel));
    }

    /* JADX INFO: renamed from: x0 */
    private static float m78736x0(float f3, View view) {
        return f3 != -1.0f ? f3 : ViewCompat.m27963z(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y0 */
    private static ShapeAppearanceModel m78737y0(View view, ShapeAppearanceModel shapeAppearanceModel) {
        if (shapeAppearanceModel != null) {
            return shapeAppearanceModel;
        }
        if (view.getTag(R.id.f81413S) instanceof ShapeAppearanceModel) {
            return (ShapeAppearanceModel) view.getTag(R.id.f81413S);
        }
        Context context = view.getContext();
        int iM78728A0 = m78728A0(context);
        if (iM78728A0 != -1) {
            return ShapeAppearanceModel.m77595b(context, iM78728A0, 0).m77641m();
        }
        return view instanceof Shapeable ? ((Shapeable) view).getShapeAppearanceModel() : ShapeAppearanceModel.m77594a().m77641m();
    }

    /* JADX INFO: renamed from: z0 */
    private ProgressThresholdsGroup m78738z0(boolean z2, ProgressThresholdsGroup progressThresholdsGroup, ProgressThresholdsGroup progressThresholdsGroup2) {
        if (!z2) {
            progressThresholdsGroup = progressThresholdsGroup2;
        }
        return new ProgressThresholdsGroup((ProgressThresholds) TransitionUtils.m78780e(this.f85250k0, progressThresholdsGroup.f85266a), (ProgressThresholds) TransitionUtils.m78780e(this.f85251l0, progressThresholdsGroup.f85267b), (ProgressThresholds) TransitionUtils.m78780e(this.f85252m0, progressThresholdsGroup.f85268c), (ProgressThresholds) TransitionUtils.m78780e(this.f85253n0, progressThresholdsGroup.f85269d));
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: N */
    public String[] mo40849N() {
        return f85227s0;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        m78735w0(transitionValues, this.f85247h0, this.f85238Y, this.f85249j0);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        m78735w0(transitionValues, this.f85246g0, this.f85237X, this.f85248i0);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: n0 */
    public void mo41016n0(PathMotion pathMotion) {
        super.mo41016n0(pathMotion);
        this.f85234U = true;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: q */
    public Animator mo40852q(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        final View viewM78781f;
        View view;
        if (transitionValues != null && transitionValues2 != null) {
            RectF rectF = (RectF) transitionValues.f47880a.get("materialContainerTransition:bounds");
            ShapeAppearanceModel shapeAppearanceModel = (ShapeAppearanceModel) transitionValues.f47880a.get("materialContainerTransition:shapeAppearance");
            if (rectF != null && shapeAppearanceModel != null) {
                RectF rectF2 = (RectF) transitionValues2.f47880a.get("materialContainerTransition:bounds");
                ShapeAppearanceModel shapeAppearanceModel2 = (ShapeAppearanceModel) transitionValues2.f47880a.get("materialContainerTransition:shapeAppearance");
                if (rectF2 == null || shapeAppearanceModel2 == null) {
                    Log.w(f85226r0, "Skipping due to null end bounds. Ensure end view is laid out and measured.");
                    return null;
                }
                final View view2 = transitionValues.f47881b;
                final View view3 = transitionValues2.f47881b;
                View view4 = view3.getParent() != null ? view3 : view2;
                if (this.f85236W == view4.getId()) {
                    viewM78781f = (View) view4.getParent();
                    view = view4;
                } else {
                    viewM78781f = TransitionUtils.m78781f(view4, this.f85236W);
                    view = null;
                }
                RectF rectFM78783h = TransitionUtils.m78783h(viewM78781f);
                float f3 = -rectFM78783h.left;
                float f4 = -rectFM78783h.top;
                RectF rectFM78733u0 = m78733u0(viewM78781f, view, f3, f4);
                rectF.offset(f3, f4);
                rectF2.offset(f3, f4);
                boolean zM78729B0 = m78729B0(rectF, rectF2);
                if (!this.f85235V) {
                    m78730C0(view4.getContext(), zM78729B0);
                }
                final TransitionDrawable transitionDrawable = new TransitionDrawable(m40984D(), view2, rectF, shapeAppearanceModel, m78736x0(this.f85255p0, view2), view3, rectF2, shapeAppearanceModel2, m78736x0(this.f85256q0, view3), this.f85239Z, this.f85240a0, this.f85241b0, this.f85242c0, zM78729B0, this.f85254o0, FadeModeEvaluators.m78711a(this.f85244e0, zM78729B0), FitModeEvaluators.m78721a(this.f85245f0, zM78729B0, rectF, rectF2), m78732t0(zM78729B0), this.f85232S);
                transitionDrawable.setBounds(Math.round(rectFM78733u0.left), Math.round(rectFM78733u0.top), Math.round(rectFM78733u0.right), Math.round(rectFM78733u0.bottom));
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.transition.MaterialContainerTransform.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        transitionDrawable.m78761o(valueAnimator.getAnimatedFraction());
                    }
                });
                mo40998a(new TransitionListenerAdapter() { // from class: com.google.android.material.transition.MaterialContainerTransform.2
                    @Override // com.google.android.material.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    /* JADX INFO: renamed from: c */
                    public void mo40864c(Transition transition) {
                        ViewUtils.m77047l(viewM78781f).mo77030b(transitionDrawable);
                        view2.setAlpha(0.0f);
                        view3.setAlpha(0.0f);
                    }

                    @Override // com.google.android.material.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    /* JADX INFO: renamed from: f */
                    public void mo40867f(Transition transition) {
                        MaterialContainerTransform.this.mo41004d0(this);
                        if (MaterialContainerTransform.this.f85233T) {
                            return;
                        }
                        view2.setAlpha(1.0f);
                        view3.setAlpha(1.0f);
                        ViewUtils.m77047l(viewM78781f).mo77029a(transitionDrawable);
                    }
                });
                return valueAnimatorOfFloat;
            }
            Log.w(f85226r0, "Skipping due to null start bounds. Ensure start view is laid out and measured.");
        }
        return null;
    }
}
