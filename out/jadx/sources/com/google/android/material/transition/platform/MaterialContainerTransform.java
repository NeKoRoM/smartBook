package com.google.android.material.transition.platform;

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
import android.transition.ArcMotion;
import android.transition.PathMotion;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
public final class MaterialContainerTransform extends Transition {

    /* JADX INFO: renamed from: B */
    private static final String f85379B = "MaterialContainerTransform";

    /* JADX INFO: renamed from: E */
    private static final ProgressThresholdsGroup f85382E;

    /* JADX INFO: renamed from: G */
    private static final ProgressThresholdsGroup f85384G;

    /* JADX INFO: renamed from: A */
    private float f85385A;

    /* JADX INFO: renamed from: b */
    private boolean f85386b;

    /* JADX INFO: renamed from: c */
    private boolean f85387c;

    /* JADX INFO: renamed from: d */
    private boolean f85388d;

    /* JADX INFO: renamed from: f */
    private boolean f85389f;

    /* JADX INFO: renamed from: g */
    private int f85390g;

    /* JADX INFO: renamed from: h */
    private int f85391h;

    /* JADX INFO: renamed from: i */
    private int f85392i;

    /* JADX INFO: renamed from: j */
    private int f85393j;

    /* JADX INFO: renamed from: k */
    private int f85394k;

    /* JADX INFO: renamed from: l */
    private int f85395l;

    /* JADX INFO: renamed from: m */
    private int f85396m;

    /* JADX INFO: renamed from: n */
    private int f85397n;

    /* JADX INFO: renamed from: o */
    private int f85398o;

    /* JADX INFO: renamed from: p */
    private int f85399p;

    /* JADX INFO: renamed from: q */
    private View f85400q;

    /* JADX INFO: renamed from: r */
    private View f85401r;

    /* JADX INFO: renamed from: s */
    private ShapeAppearanceModel f85402s;

    /* JADX INFO: renamed from: t */
    private ShapeAppearanceModel f85403t;

    /* JADX INFO: renamed from: u */
    private ProgressThresholds f85404u;

    /* JADX INFO: renamed from: v */
    private ProgressThresholds f85405v;

    /* JADX INFO: renamed from: w */
    private ProgressThresholds f85406w;

    /* JADX INFO: renamed from: x */
    private ProgressThresholds f85407x;

    /* JADX INFO: renamed from: y */
    private boolean f85408y;

    /* JADX INFO: renamed from: z */
    private float f85409z;

    /* JADX INFO: renamed from: C */
    private static final String[] f85380C = {"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};

    /* JADX INFO: renamed from: D */
    private static final ProgressThresholdsGroup f85381D = new ProgressThresholdsGroup(new ProgressThresholds(0.0f, 0.25f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 0.75f));

    /* JADX INFO: renamed from: F */
    private static final ProgressThresholdsGroup f85383F = new ProgressThresholdsGroup(new ProgressThresholds(0.1f, 0.4f), new ProgressThresholds(0.1f, 1.0f), new ProgressThresholds(0.1f, 1.0f), new ProgressThresholds(0.1f, 0.9f));

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FadeMode {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FitMode {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class ProgressThresholds {

        /* JADX INFO: renamed from: a */
        private final float f85417a;

        /* JADX INFO: renamed from: b */
        private final float f85418b;

        public ProgressThresholds(float f3, float f4) {
            this.f85417a = f3;
            this.f85418b = f4;
        }

        /* JADX INFO: renamed from: c */
        public float m78832c() {
            return this.f85418b;
        }

        /* JADX INFO: renamed from: d */
        public float m78833d() {
            return this.f85417a;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class ProgressThresholdsGroup {

        /* JADX INFO: renamed from: a */
        private final ProgressThresholds f85419a;

        /* JADX INFO: renamed from: b */
        private final ProgressThresholds f85420b;

        /* JADX INFO: renamed from: c */
        private final ProgressThresholds f85421c;

        /* JADX INFO: renamed from: d */
        private final ProgressThresholds f85422d;

        private ProgressThresholdsGroup(ProgressThresholds progressThresholds, ProgressThresholds progressThresholds2, ProgressThresholds progressThresholds3, ProgressThresholds progressThresholds4) {
            this.f85419a = progressThresholds;
            this.f85420b = progressThresholds2;
            this.f85421c = progressThresholds3;
            this.f85422d = progressThresholds4;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TransitionDirection {
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class TransitionDrawable extends Drawable {

        /* JADX INFO: renamed from: A */
        private final ProgressThresholdsGroup f85423A;

        /* JADX INFO: renamed from: B */
        private final FadeModeEvaluator f85424B;

        /* JADX INFO: renamed from: C */
        private final FitModeEvaluator f85425C;

        /* JADX INFO: renamed from: D */
        private final boolean f85426D;

        /* JADX INFO: renamed from: E */
        private final Paint f85427E;

        /* JADX INFO: renamed from: F */
        private final Path f85428F;

        /* JADX INFO: renamed from: G */
        private FadeModeResult f85429G;

        /* JADX INFO: renamed from: H */
        private FitModeResult f85430H;

        /* JADX INFO: renamed from: I */
        private RectF f85431I;

        /* JADX INFO: renamed from: J */
        private float f85432J;

        /* JADX INFO: renamed from: K */
        private float f85433K;

        /* JADX INFO: renamed from: L */
        private float f85434L;

        /* JADX INFO: renamed from: a */
        private final View f85435a;

        /* JADX INFO: renamed from: b */
        private final RectF f85436b;

        /* JADX INFO: renamed from: c */
        private final ShapeAppearanceModel f85437c;

        /* JADX INFO: renamed from: d */
        private final float f85438d;

        /* JADX INFO: renamed from: e */
        private final View f85439e;

        /* JADX INFO: renamed from: f */
        private final RectF f85440f;

        /* JADX INFO: renamed from: g */
        private final ShapeAppearanceModel f85441g;

        /* JADX INFO: renamed from: h */
        private final float f85442h;

        /* JADX INFO: renamed from: i */
        private final Paint f85443i;

        /* JADX INFO: renamed from: j */
        private final Paint f85444j;

        /* JADX INFO: renamed from: k */
        private final Paint f85445k;

        /* JADX INFO: renamed from: l */
        private final Paint f85446l;

        /* JADX INFO: renamed from: m */
        private final Paint f85447m;

        /* JADX INFO: renamed from: n */
        private final MaskEvaluator f85448n;

        /* JADX INFO: renamed from: o */
        private final PathMeasure f85449o;

        /* JADX INFO: renamed from: p */
        private final float f85450p;

        /* JADX INFO: renamed from: q */
        private final float[] f85451q;

        /* JADX INFO: renamed from: r */
        private final boolean f85452r;

        /* JADX INFO: renamed from: s */
        private final float f85453s;

        /* JADX INFO: renamed from: t */
        private final float f85454t;

        /* JADX INFO: renamed from: u */
        private final boolean f85455u;

        /* JADX INFO: renamed from: v */
        private final MaterialShapeDrawable f85456v;

        /* JADX INFO: renamed from: w */
        private final RectF f85457w;

        /* JADX INFO: renamed from: x */
        private final RectF f85458x;

        /* JADX INFO: renamed from: y */
        private final RectF f85459y;

        /* JADX INFO: renamed from: z */
        private final RectF f85460z;

        private TransitionDrawable(PathMotion pathMotion, View view, RectF rectF, ShapeAppearanceModel shapeAppearanceModel, float f3, View view2, RectF rectF2, ShapeAppearanceModel shapeAppearanceModel2, float f4, int i3, int i4, int i5, int i6, boolean z2, boolean z3, FadeModeEvaluator fadeModeEvaluator, FitModeEvaluator fitModeEvaluator, ProgressThresholdsGroup progressThresholdsGroup, boolean z4) {
            Paint paint = new Paint();
            this.f85443i = paint;
            Paint paint2 = new Paint();
            this.f85444j = paint2;
            Paint paint3 = new Paint();
            this.f85445k = paint3;
            this.f85446l = new Paint();
            Paint paint4 = new Paint();
            this.f85447m = paint4;
            this.f85448n = new MaskEvaluator();
            this.f85451q = new float[]{rectF.centerX(), rectF.top};
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            this.f85456v = materialShapeDrawable;
            Paint paint5 = new Paint();
            this.f85427E = paint5;
            this.f85428F = new Path();
            this.f85435a = view;
            this.f85436b = rectF;
            this.f85437c = shapeAppearanceModel;
            this.f85438d = f3;
            this.f85439e = view2;
            this.f85440f = rectF2;
            this.f85441g = shapeAppearanceModel2;
            this.f85442h = f4;
            this.f85452r = z2;
            this.f85455u = z3;
            this.f85424B = fadeModeEvaluator;
            this.f85425C = fitModeEvaluator;
            this.f85423A = progressThresholdsGroup;
            this.f85426D = z4;
            WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            this.f85453s = displayMetrics.widthPixels;
            this.f85454t = displayMetrics.heightPixels;
            paint.setColor(i3);
            paint2.setColor(i4);
            paint3.setColor(i5);
            materialShapeDrawable.m77560a0(ColorStateList.valueOf(0));
            materialShapeDrawable.m77568h0(2);
            materialShapeDrawable.m77564e0(false);
            materialShapeDrawable.m77565f0(-7829368);
            RectF rectF3 = new RectF(rectF);
            this.f85457w = rectF3;
            this.f85458x = new RectF(rectF3);
            RectF rectF4 = new RectF(rectF3);
            this.f85459y = rectF4;
            this.f85460z = new RectF(rectF4);
            PointF pointFM78850m = m78850m(rectF);
            PointF pointFM78850m2 = m78850m(rectF2);
            PathMeasure pathMeasure = new PathMeasure(pathMotion.getPath(pointFM78850m.x, pointFM78850m.y, pointFM78850m2.x, pointFM78850m2.y), false);
            this.f85449o = pathMeasure;
            this.f85450p = pathMeasure.getLength();
            paint4.setStyle(Paint.Style.FILL);
            paint4.setShader(TransitionUtils.m78881d(i6));
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeWidth(10.0f);
            m78853p(0.0f);
        }

        /* JADX INFO: renamed from: d */
        private static float m78841d(RectF rectF, float f3) {
            return ((rectF.centerX() / (f3 / 2.0f)) - 1.0f) * 0.3f;
        }

        /* JADX INFO: renamed from: e */
        private static float m78842e(RectF rectF, float f3) {
            return (rectF.centerY() / f3) * 1.5f;
        }

        /* JADX INFO: renamed from: f */
        private void m78843f(Canvas canvas, RectF rectF, Path path, int i3) {
            PointF pointFM78850m = m78850m(rectF);
            if (this.f85434L == 0.0f) {
                path.reset();
                path.moveTo(pointFM78850m.x, pointFM78850m.y);
            } else {
                path.lineTo(pointFM78850m.x, pointFM78850m.y);
                this.f85427E.setColor(i3);
                canvas.drawPath(path, this.f85427E);
            }
        }

        /* JADX INFO: renamed from: g */
        private void m78844g(Canvas canvas, RectF rectF, int i3) {
            this.f85427E.setColor(i3);
            canvas.drawRect(rectF, this.f85427E);
        }

        /* JADX INFO: renamed from: h */
        private void m78845h(Canvas canvas) {
            canvas.save();
            canvas.clipPath(this.f85448n.m78816d(), Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                m78847j(canvas);
            } else {
                m78846i(canvas);
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: i */
        private void m78846i(Canvas canvas) {
            MaterialShapeDrawable materialShapeDrawable = this.f85456v;
            RectF rectF = this.f85431I;
            materialShapeDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.f85456v.m77559Z(this.f85432J);
            this.f85456v.m77569i0((int) this.f85433K);
            this.f85456v.setShapeAppearanceModel(this.f85448n.m78815c());
            this.f85456v.draw(canvas);
        }

        /* JADX INFO: renamed from: j */
        private void m78847j(Canvas canvas) {
            ShapeAppearanceModel shapeAppearanceModelM78815c = this.f85448n.m78815c();
            if (!shapeAppearanceModelM78815c.m77614u(this.f85431I)) {
                canvas.drawPath(this.f85448n.m78816d(), this.f85446l);
            } else {
                float fMo77508a = shapeAppearanceModelM78815c.m77611r().mo77508a(this.f85431I);
                canvas.drawRoundRect(this.f85431I, fMo77508a, fMo77508a, this.f85446l);
            }
        }

        /* JADX INFO: renamed from: k */
        private void m78848k(Canvas canvas) {
            m78851n(canvas, this.f85445k);
            Rect bounds = getBounds();
            RectF rectF = this.f85459y;
            TransitionUtils.m78900w(canvas, bounds, rectF.left, rectF.top, this.f85430H.f85369b, this.f85429G.f85348b, new CanvasCompat.CanvasOperation() { // from class: com.google.android.material.transition.platform.MaterialContainerTransform.TransitionDrawable.2
                @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
                /* JADX INFO: renamed from: a */
                public void mo75372a(Canvas canvas2) {
                    TransitionDrawable.this.f85439e.draw(canvas2);
                }
            });
        }

        /* JADX INFO: renamed from: l */
        private void m78849l(Canvas canvas) {
            m78851n(canvas, this.f85444j);
            Rect bounds = getBounds();
            RectF rectF = this.f85457w;
            TransitionUtils.m78900w(canvas, bounds, rectF.left, rectF.top, this.f85430H.f85368a, this.f85429G.f85347a, new CanvasCompat.CanvasOperation() { // from class: com.google.android.material.transition.platform.MaterialContainerTransform.TransitionDrawable.1
                @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
                /* JADX INFO: renamed from: a */
                public void mo75372a(Canvas canvas2) {
                    TransitionDrawable.this.f85435a.draw(canvas2);
                }
            });
        }

        /* JADX INFO: renamed from: m */
        private static PointF m78850m(RectF rectF) {
            return new PointF(rectF.centerX(), rectF.top);
        }

        /* JADX INFO: renamed from: n */
        private void m78851n(Canvas canvas, Paint paint) {
            if (paint.getColor() == 0 || paint.getAlpha() <= 0) {
                return;
            }
            canvas.drawRect(getBounds(), paint);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public void m78852o(float f3) {
            if (this.f85434L != f3) {
                m78853p(f3);
            }
        }

        /* JADX INFO: renamed from: p */
        private void m78853p(float f3) {
            float f4;
            float f5;
            this.f85434L = f3;
            this.f85447m.setAlpha((int) (this.f85452r ? TransitionUtils.m78890m(0.0f, 255.0f, f3) : TransitionUtils.m78890m(255.0f, 0.0f, f3)));
            this.f85449o.getPosTan(this.f85450p * f3, this.f85451q, null);
            float[] fArr = this.f85451q;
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
                this.f85449o.getPosTan(this.f85450p * f4, fArr, null);
                float[] fArr2 = this.f85451q;
                f6 += (f6 - fArr2[0]) * f5;
                f7 += (f7 - fArr2[1]) * f5;
            }
            float f8 = f6;
            float f9 = f7;
            FitModeResult fitModeResultMo78808a = this.f85425C.mo78808a(f3, ((Float) Preconditions.m27670h(Float.valueOf(this.f85423A.f85420b.f85417a))).floatValue(), ((Float) Preconditions.m27670h(Float.valueOf(this.f85423A.f85420b.f85418b))).floatValue(), this.f85436b.width(), this.f85436b.height(), this.f85440f.width(), this.f85440f.height());
            this.f85430H = fitModeResultMo78808a;
            RectF rectF = this.f85457w;
            float f10 = fitModeResultMo78808a.f85370c;
            rectF.set(f8 - (f10 / 2.0f), f9, (f10 / 2.0f) + f8, fitModeResultMo78808a.f85371d + f9);
            RectF rectF2 = this.f85459y;
            FitModeResult fitModeResult = this.f85430H;
            float f11 = fitModeResult.f85372e;
            rectF2.set(f8 - (f11 / 2.0f), f9, f8 + (f11 / 2.0f), fitModeResult.f85373f + f9);
            this.f85458x.set(this.f85457w);
            this.f85460z.set(this.f85459y);
            float fFloatValue = ((Float) Preconditions.m27670h(Float.valueOf(this.f85423A.f85421c.f85417a))).floatValue();
            float fFloatValue2 = ((Float) Preconditions.m27670h(Float.valueOf(this.f85423A.f85421c.f85418b))).floatValue();
            boolean zMo78809b = this.f85425C.mo78809b(this.f85430H);
            RectF rectF3 = zMo78809b ? this.f85458x : this.f85460z;
            float fM78891n = TransitionUtils.m78891n(0.0f, 1.0f, fFloatValue, fFloatValue2, f3);
            if (!zMo78809b) {
                fM78891n = 1.0f - fM78891n;
            }
            this.f85425C.mo78810c(rectF3, fM78891n, this.f85430H);
            this.f85431I = new RectF(Math.min(this.f85458x.left, this.f85460z.left), Math.min(this.f85458x.top, this.f85460z.top), Math.max(this.f85458x.right, this.f85460z.right), Math.max(this.f85458x.bottom, this.f85460z.bottom));
            this.f85448n.m78814b(f3, this.f85437c, this.f85441g, this.f85457w, this.f85458x, this.f85460z, this.f85423A.f85422d);
            this.f85432J = TransitionUtils.m78890m(this.f85438d, this.f85442h, f3);
            float fM78841d = m78841d(this.f85431I, this.f85453s);
            float fM78842e = m78842e(this.f85431I, this.f85454t);
            float f12 = this.f85432J;
            float f13 = (int) (fM78842e * f12);
            this.f85433K = f13;
            this.f85446l.setShadowLayer(f12, (int) (fM78841d * f12), f13, 754974720);
            this.f85429G = this.f85424B.mo78800a(f3, ((Float) Preconditions.m27670h(Float.valueOf(this.f85423A.f85419a.f85417a))).floatValue(), ((Float) Preconditions.m27670h(Float.valueOf(this.f85423A.f85419a.f85418b))).floatValue(), 0.35f);
            if (this.f85444j.getColor() != 0) {
                this.f85444j.setAlpha(this.f85429G.f85347a);
            }
            if (this.f85445k.getColor() != 0) {
                this.f85445k.setAlpha(this.f85429G.f85348b);
            }
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f85447m.getAlpha() > 0) {
                canvas.drawRect(getBounds(), this.f85447m);
            }
            int iSave = this.f85426D ? canvas.save() : -1;
            if (this.f85455u && this.f85432J > 0.0f) {
                m78845h(canvas);
            }
            this.f85448n.m78813a(canvas);
            m78851n(canvas, this.f85443i);
            if (this.f85429G.f85349c) {
                m78849l(canvas);
                m78848k(canvas);
            } else {
                m78848k(canvas);
                m78849l(canvas);
            }
            if (this.f85426D) {
                canvas.restoreToCount(iSave);
                m78843f(canvas, this.f85457w, this.f85428F, -65281);
                m78844g(canvas, this.f85458x, -256);
                m78844g(canvas, this.f85457w, -16711936);
                m78844g(canvas, this.f85460z, -16711681);
                m78844g(canvas, this.f85459y, -16776961);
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
        f85382E = new ProgressThresholdsGroup(new ProgressThresholds(0.6f, 0.9f), new ProgressThresholds(0.0f, 1.0f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.3f, 0.9f));
        f85384G = new ProgressThresholdsGroup(new ProgressThresholds(0.6f, 0.9f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.0f, 0.9f), new ProgressThresholds(0.2f, 0.9f));
    }

    /* JADX INFO: renamed from: b */
    private ProgressThresholdsGroup m78819b(boolean z2) {
        PathMotion pathMotion = getPathMotion();
        return ((pathMotion instanceof ArcMotion) || (pathMotion instanceof MaterialArcMotion)) ? m78825i(z2, f85383F, f85384G) : m78825i(z2, f85381D, f85382E);
    }

    /* JADX INFO: renamed from: c */
    private static RectF m78820c(View view, View view2, float f3, float f4) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        }
        RectF rectFM78885h = TransitionUtils.m78885h(view2);
        rectFM78885h.offset(f3, f4);
        return rectFM78885h;
    }

    /* JADX INFO: renamed from: d */
    private static ShapeAppearanceModel m78821d(View view, RectF rectF, ShapeAppearanceModel shapeAppearanceModel) {
        return TransitionUtils.m78880c(m78824h(view, shapeAppearanceModel), rectF);
    }

    /* JADX INFO: renamed from: e */
    private static void m78822e(TransitionValues transitionValues, View view, int i3, ShapeAppearanceModel shapeAppearanceModel) {
        if (i3 != -1) {
            transitionValues.view = TransitionUtils.m78884g(transitionValues.view, i3);
        } else if (view != null) {
            transitionValues.view = view;
        } else if (transitionValues.view.getTag(R.id.f81413S) instanceof View) {
            View view2 = (View) transitionValues.view.getTag(R.id.f81413S);
            transitionValues.view.setTag(R.id.f81413S, null);
            transitionValues.view = view2;
        }
        View view3 = transitionValues.view;
        if (!ViewCompat.m27910Z(view3) && view3.getWidth() == 0 && view3.getHeight() == 0) {
            return;
        }
        RectF rectFM78886i = view3.getParent() == null ? TransitionUtils.m78886i(view3) : TransitionUtils.m78885h(view3);
        transitionValues.values.put("materialContainerTransition:bounds", rectFM78886i);
        transitionValues.values.put("materialContainerTransition:shapeAppearance", m78821d(view3, rectFM78886i, shapeAppearanceModel));
    }

    /* JADX INFO: renamed from: f */
    private static float m78823f(float f3, View view) {
        return f3 != -1.0f ? f3 : ViewCompat.m27963z(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    private static ShapeAppearanceModel m78824h(View view, ShapeAppearanceModel shapeAppearanceModel) {
        if (shapeAppearanceModel != null) {
            return shapeAppearanceModel;
        }
        if (view.getTag(R.id.f81413S) instanceof ShapeAppearanceModel) {
            return (ShapeAppearanceModel) view.getTag(R.id.f81413S);
        }
        Context context = view.getContext();
        int iM78826l = m78826l(context);
        if (iM78826l != -1) {
            return ShapeAppearanceModel.m77595b(context, iM78826l, 0).m77641m();
        }
        return view instanceof Shapeable ? ((Shapeable) view).getShapeAppearanceModel() : ShapeAppearanceModel.m77594a().m77641m();
    }

    /* JADX INFO: renamed from: i */
    private ProgressThresholdsGroup m78825i(boolean z2, ProgressThresholdsGroup progressThresholdsGroup, ProgressThresholdsGroup progressThresholdsGroup2) {
        if (!z2) {
            progressThresholdsGroup = progressThresholdsGroup2;
        }
        return new ProgressThresholdsGroup((ProgressThresholds) TransitionUtils.m78882e(this.f85404u, progressThresholdsGroup.f85419a), (ProgressThresholds) TransitionUtils.m78882e(this.f85405v, progressThresholdsGroup.f85420b), (ProgressThresholds) TransitionUtils.m78882e(this.f85406w, progressThresholdsGroup.f85421c), (ProgressThresholds) TransitionUtils.m78882e(this.f85407x, progressThresholdsGroup.f85422d));
    }

    /* JADX INFO: renamed from: l */
    private static int m78826l(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.f81179H0});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: m */
    private boolean m78827m(RectF rectF, RectF rectF2) {
        int i3 = this.f85397n;
        if (i3 == 0) {
            return TransitionUtils.m78879b(rectF2) > TransitionUtils.m78879b(rectF);
        }
        if (i3 == 1) {
            return true;
        }
        if (i3 == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.f85397n);
    }

    /* JADX INFO: renamed from: n */
    private void m78828n(Context context, boolean z2) {
        TransitionUtils.m78896s(this, context, R.attr.f81209f0, AnimationUtils.f82172b);
        TransitionUtils.m78895r(this, context, z2 ? R.attr.f81193V : R.attr.f81196Y);
        if (this.f85388d) {
            return;
        }
        TransitionUtils.m78897t(this, context, R.attr.f81219k0);
    }

    @Override // android.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        m78822e(transitionValues, this.f85401r, this.f85392i, this.f85403t);
    }

    @Override // android.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        m78822e(transitionValues, this.f85400q, this.f85391h, this.f85402s);
    }

    @Override // android.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        final View viewM78883f;
        View view;
        if (transitionValues != null && transitionValues2 != null) {
            RectF rectF = (RectF) transitionValues.values.get("materialContainerTransition:bounds");
            ShapeAppearanceModel shapeAppearanceModel = (ShapeAppearanceModel) transitionValues.values.get("materialContainerTransition:shapeAppearance");
            if (rectF != null && shapeAppearanceModel != null) {
                RectF rectF2 = (RectF) transitionValues2.values.get("materialContainerTransition:bounds");
                ShapeAppearanceModel shapeAppearanceModel2 = (ShapeAppearanceModel) transitionValues2.values.get("materialContainerTransition:shapeAppearance");
                if (rectF2 == null || shapeAppearanceModel2 == null) {
                    Log.w(f85379B, "Skipping due to null end bounds. Ensure end view is laid out and measured.");
                    return null;
                }
                final View view2 = transitionValues.view;
                final View view3 = transitionValues2.view;
                View view4 = view3.getParent() != null ? view3 : view2;
                if (this.f85390g == view4.getId()) {
                    viewM78883f = (View) view4.getParent();
                    view = view4;
                } else {
                    viewM78883f = TransitionUtils.m78883f(view4, this.f85390g);
                    view = null;
                }
                RectF rectFM78885h = TransitionUtils.m78885h(viewM78883f);
                float f3 = -rectFM78885h.left;
                float f4 = -rectFM78885h.top;
                RectF rectFM78820c = m78820c(viewM78883f, view, f3, f4);
                rectF.offset(f3, f4);
                rectF2.offset(f3, f4);
                boolean zM78827m = m78827m(rectF, rectF2);
                if (!this.f85389f) {
                    m78828n(view4.getContext(), zM78827m);
                }
                final TransitionDrawable transitionDrawable = new TransitionDrawable(getPathMotion(), view2, rectF, shapeAppearanceModel, m78823f(this.f85409z, view2), view3, rectF2, shapeAppearanceModel2, m78823f(this.f85385A, view3), this.f85393j, this.f85394k, this.f85395l, this.f85396m, zM78827m, this.f85408y, FadeModeEvaluators.m78801a(this.f85398o, zM78827m), FitModeEvaluators.m78811a(this.f85399p, zM78827m, rectF, rectF2), m78819b(zM78827m), this.f85386b);
                transitionDrawable.setBounds(Math.round(rectFM78820c.left), Math.round(rectFM78820c.top), Math.round(rectFM78820c.right), Math.round(rectFM78820c.bottom));
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.transition.platform.MaterialContainerTransform.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        transitionDrawable.m78852o(valueAnimator.getAnimatedFraction());
                    }
                });
                addListener(new TransitionListenerAdapter() { // from class: com.google.android.material.transition.platform.MaterialContainerTransform.2
                    @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                    public void onTransitionEnd(Transition transition) {
                        MaterialContainerTransform.this.removeListener(this);
                        if (MaterialContainerTransform.this.f85387c) {
                            return;
                        }
                        view2.setAlpha(1.0f);
                        view3.setAlpha(1.0f);
                        ViewUtils.m77047l(viewM78883f).mo77029a(transitionDrawable);
                    }

                    @Override // com.google.android.material.transition.platform.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                    public void onTransitionStart(Transition transition) {
                        ViewUtils.m77047l(viewM78883f).mo77030b(transitionDrawable);
                        view2.setAlpha(0.0f);
                        view3.setAlpha(0.0f);
                    }
                });
                return valueAnimatorOfFloat;
            }
            Log.w(f85379B, "Skipping due to null start bounds. Ensure start view is laid out and measured.");
        }
        return null;
    }

    @Override // android.transition.Transition
    public String[] getTransitionProperties() {
        return f85380C;
    }

    /* JADX INFO: renamed from: o */
    public void m78829o(boolean z2) {
        this.f85387c = z2;
    }

    @Override // android.transition.Transition
    public void setPathMotion(PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.f85388d = true;
    }
}
