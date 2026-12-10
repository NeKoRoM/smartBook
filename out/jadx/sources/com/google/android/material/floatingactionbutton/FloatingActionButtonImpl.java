package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.ImageMatrixProperty;
import com.google.android.material.animation.MatrixEvaluator;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.internal.StateListAnimator;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.ripple.RippleDrawableCompat;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
class FloatingActionButtonImpl {

    /* JADX INFO: renamed from: D */
    static final TimeInterpolator f83464D = AnimationUtils.f82173c;

    /* JADX INFO: renamed from: E */
    private static final int f83465E = R.attr.f81193V;

    /* JADX INFO: renamed from: F */
    private static final int f83466F = R.attr.f81209f0;

    /* JADX INFO: renamed from: G */
    private static final int f83467G = R.attr.f81194W;

    /* JADX INFO: renamed from: H */
    private static final int f83468H = R.attr.f81205d0;

    /* JADX INFO: renamed from: I */
    static final int[] f83469I = {android.R.attr.state_pressed, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: J */
    static final int[] f83470J = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: K */
    static final int[] f83471K = {android.R.attr.state_focused, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: L */
    static final int[] f83472L = {android.R.attr.state_hovered, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: M */
    static final int[] f83473M = {android.R.attr.state_enabled};

    /* JADX INFO: renamed from: N */
    static final int[] f83474N = new int[0];

    /* JADX INFO: renamed from: C */
    private ViewTreeObserver.OnPreDrawListener f83477C;

    /* JADX INFO: renamed from: a */
    ShapeAppearanceModel f83478a;

    /* JADX INFO: renamed from: b */
    MaterialShapeDrawable f83479b;

    /* JADX INFO: renamed from: c */
    Drawable f83480c;

    /* JADX INFO: renamed from: d */
    BorderDrawable f83481d;

    /* JADX INFO: renamed from: e */
    Drawable f83482e;

    /* JADX INFO: renamed from: f */
    boolean f83483f;

    /* JADX INFO: renamed from: h */
    float f83485h;

    /* JADX INFO: renamed from: i */
    float f83486i;

    /* JADX INFO: renamed from: j */
    float f83487j;

    /* JADX INFO: renamed from: k */
    int f83488k;

    /* JADX INFO: renamed from: l */
    private final StateListAnimator f83489l;

    /* JADX INFO: renamed from: m */
    private Animator f83490m;

    /* JADX INFO: renamed from: n */
    private MotionSpec f83491n;

    /* JADX INFO: renamed from: o */
    private MotionSpec f83492o;

    /* JADX INFO: renamed from: p */
    private float f83493p;

    /* JADX INFO: renamed from: r */
    private int f83495r;

    /* JADX INFO: renamed from: t */
    private ArrayList f83497t;

    /* JADX INFO: renamed from: u */
    private ArrayList f83498u;

    /* JADX INFO: renamed from: v */
    private ArrayList f83499v;

    /* JADX INFO: renamed from: w */
    final FloatingActionButton f83500w;

    /* JADX INFO: renamed from: x */
    final ShadowViewDelegate f83501x;

    /* JADX INFO: renamed from: g */
    boolean f83484g = true;

    /* JADX INFO: renamed from: q */
    private float f83494q = 1.0f;

    /* JADX INFO: renamed from: s */
    private int f83496s = 0;

    /* JADX INFO: renamed from: y */
    private final Rect f83502y = new Rect();

    /* JADX INFO: renamed from: z */
    private final RectF f83503z = new RectF();

    /* JADX INFO: renamed from: A */
    private final RectF f83475A = new RectF();

    /* JADX INFO: renamed from: B */
    private final Matrix f83476B = new Matrix();

    /* JADX INFO: loaded from: classes12.dex */
    private class DisabledElevationAnimation extends ShadowAnimatorImpl {
        DisabledElevationAnimation() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        /* JADX INFO: renamed from: a */
        protected float mo76742a() {
            return 0.0f;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class ElevateToHoveredFocusedTranslationZAnimation extends ShadowAnimatorImpl {
        ElevateToHoveredFocusedTranslationZAnimation() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        /* JADX INFO: renamed from: a */
        protected float mo76742a() {
            FloatingActionButtonImpl floatingActionButtonImpl = FloatingActionButtonImpl.this;
            return floatingActionButtonImpl.f83485h + floatingActionButtonImpl.f83486i;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class ElevateToPressedTranslationZAnimation extends ShadowAnimatorImpl {
        ElevateToPressedTranslationZAnimation() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        /* JADX INFO: renamed from: a */
        protected float mo76742a() {
            FloatingActionButtonImpl floatingActionButtonImpl = FloatingActionButtonImpl.this;
            return floatingActionButtonImpl.f83485h + floatingActionButtonImpl.f83487j;
        }
    }

    interface InternalTransformationCallback {
        /* JADX INFO: renamed from: a */
        void mo76678a();

        /* JADX INFO: renamed from: b */
        void mo76679b();
    }

    /* JADX INFO: loaded from: classes8.dex */
    interface InternalVisibilityChangedListener {
        /* JADX INFO: renamed from: a */
        void mo76665a();

        /* JADX INFO: renamed from: b */
        void mo76666b();
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class ResetElevationAnimation extends ShadowAnimatorImpl {
        ResetElevationAnimation() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        /* JADX INFO: renamed from: a */
        protected float mo76742a() {
            return FloatingActionButtonImpl.this.f83485h;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private abstract class ShadowAnimatorImpl extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        private boolean f83528a;

        /* JADX INFO: renamed from: b */
        private float f83529b;

        /* JADX INFO: renamed from: c */
        private float f83530c;

        private ShadowAnimatorImpl() {
        }

        /* JADX INFO: renamed from: a */
        protected abstract float mo76742a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FloatingActionButtonImpl.this.m76726h0((int) this.f83530c);
            this.f83528a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f83528a) {
                MaterialShapeDrawable materialShapeDrawable = FloatingActionButtonImpl.this.f83479b;
                this.f83529b = materialShapeDrawable == null ? 0.0f : materialShapeDrawable.m77580w();
                this.f83530c = mo76742a();
                this.f83528a = true;
            }
            FloatingActionButtonImpl floatingActionButtonImpl = FloatingActionButtonImpl.this;
            float f3 = this.f83529b;
            floatingActionButtonImpl.m76726h0((int) (f3 + ((this.f83530c - f3) * valueAnimator.getAnimatedFraction())));
        }
    }

    FloatingActionButtonImpl(FloatingActionButton floatingActionButton, ShadowViewDelegate shadowViewDelegate) {
        this.f83500w = floatingActionButton;
        this.f83501x = shadowViewDelegate;
        StateListAnimator stateListAnimator = new StateListAnimator();
        this.f83489l = stateListAnimator;
        stateListAnimator.m76980a(f83469I, m76689k(new ElevateToPressedTranslationZAnimation()));
        stateListAnimator.m76980a(f83470J, m76689k(new ElevateToHoveredFocusedTranslationZAnimation()));
        stateListAnimator.m76980a(f83471K, m76689k(new ElevateToHoveredFocusedTranslationZAnimation()));
        stateListAnimator.m76980a(f83472L, m76689k(new ElevateToHoveredFocusedTranslationZAnimation()));
        stateListAnimator.m76980a(f83473M, m76689k(new ResetElevationAnimation()));
        stateListAnimator.m76980a(f83474N, m76689k(new DisabledElevationAnimation()));
        this.f83493p = floatingActionButton.getRotation();
    }

    /* JADX INFO: renamed from: b0 */
    private boolean m76682b0() {
        return ViewCompat.m27910Z(this.f83500w) && !this.f83500w.isInEditMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m76685h(float f3, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f83500w.getDrawable();
        if (drawable == null || this.f83495r == 0) {
            return;
        }
        RectF rectF = this.f83503z;
        RectF rectF2 = this.f83475A;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i3 = this.f83495r;
        rectF2.set(0.0f, 0.0f, i3, i3);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i4 = this.f83495r;
        matrix.postScale(f3, f3, i4 / 2.0f, i4 / 2.0f);
    }

    /* JADX INFO: renamed from: i */
    private AnimatorSet m76686i(MotionSpec motionSpec, float f3, float f4, float f5) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f83500w, (Property<FloatingActionButton, Float>) View.ALPHA, f3);
        motionSpec.m74741h("opacity").m74749a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f83500w, (Property<FloatingActionButton, Float>) View.SCALE_X, f4);
        motionSpec.m74741h("scale").m74749a(objectAnimatorOfFloat2);
        m76687i0(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f83500w, (Property<FloatingActionButton, Float>) View.SCALE_Y, f4);
        motionSpec.m74741h("scale").m74749a(objectAnimatorOfFloat3);
        m76687i0(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        m76685h(f5, this.f83476B);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f83500w, new ImageMatrixProperty(), new MatrixEvaluator() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.3
            @Override // com.google.android.material.animation.MatrixEvaluator, android.animation.TypeEvaluator
            /* JADX INFO: renamed from: a */
            public Matrix evaluate(float f6, Matrix matrix, Matrix matrix2) {
                FloatingActionButtonImpl.this.f83494q = f6;
                return super.evaluate(f6, matrix, matrix2);
            }
        }, new Matrix(this.f83476B));
        motionSpec.m74741h("iconScale").m74749a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m74724a(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: i0 */
    private void m76687i0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new TypeEvaluator<Float>() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.5

            /* JADX INFO: renamed from: a */
            FloatEvaluator f83521a = new FloatEvaluator();

            @Override // android.animation.TypeEvaluator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float evaluate(float f3, Float f4, Float f5) {
                float fFloatValue = this.f83521a.evaluate(f3, (Number) f4, (Number) f5).floatValue();
                if (fFloatValue < 0.1f) {
                    fFloatValue = 0.0f;
                }
                return Float.valueOf(fFloatValue);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    private AnimatorSet m76688j(final float f3, final float f4, final float f5, int i3, int i4) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float alpha = this.f83500w.getAlpha();
        final float scaleX = this.f83500w.getScaleX();
        final float scaleY = this.f83500w.getScaleY();
        final float f6 = this.f83494q;
        final Matrix matrix = new Matrix(this.f83476B);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FloatingActionButtonImpl.this.f83500w.setAlpha(AnimationUtils.m74722b(alpha, f3, 0.0f, 0.2f, fFloatValue));
                FloatingActionButtonImpl.this.f83500w.setScaleX(AnimationUtils.m74721a(scaleX, f4, fFloatValue));
                FloatingActionButtonImpl.this.f83500w.setScaleY(AnimationUtils.m74721a(scaleY, f4, fFloatValue));
                FloatingActionButtonImpl.this.f83494q = AnimationUtils.m74721a(f6, f5, fFloatValue);
                FloatingActionButtonImpl.this.m76685h(AnimationUtils.m74721a(f6, f5, fFloatValue), matrix);
                FloatingActionButtonImpl.this.f83500w.setImageMatrix(matrix);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        AnimatorSetCompat.m74724a(animatorSet, arrayList);
        animatorSet.setDuration(MotionUtils.m77123f(this.f83500w.getContext(), i3, this.f83500w.getContext().getResources().getInteger(R.integer.f81468b)));
        animatorSet.setInterpolator(MotionUtils.m77124g(this.f83500w.getContext(), i4, AnimationUtils.f82172b));
        return animatorSet;
    }

    /* JADX INFO: renamed from: k */
    private ValueAnimator m76689k(ShadowAnimatorImpl shadowAnimatorImpl) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f83464D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(shadowAnimatorImpl);
        valueAnimator.addUpdateListener(shadowAnimatorImpl);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* JADX INFO: renamed from: r */
    private ViewTreeObserver.OnPreDrawListener m76690r() {
        if (this.f83477C == null) {
            this.f83477C = new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.6
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    FloatingActionButtonImpl.this.m76699I();
                    return true;
                }
            };
        }
        return this.f83477C;
    }

    /* JADX INFO: renamed from: A */
    boolean m76691A() {
        if (this.f83500w.getVisibility() != 0) {
            return this.f83496s == 2;
        }
        return this.f83496s != 1;
    }

    /* JADX INFO: renamed from: B */
    void mo76692B() {
        this.f83489l.m76981c();
    }

    /* JADX INFO: renamed from: C */
    void m76693C() {
        MaterialShapeDrawable materialShapeDrawable = this.f83479b;
        if (materialShapeDrawable != null) {
            MaterialShapeUtils.m77591f(this.f83500w, materialShapeDrawable);
        }
        if (mo76702L()) {
            this.f83500w.getViewTreeObserver().addOnPreDrawListener(m76690r());
        }
    }

    /* JADX INFO: renamed from: D */
    void mo76694D() {
    }

    /* JADX INFO: renamed from: E */
    void m76695E() {
        ViewTreeObserver viewTreeObserver = this.f83500w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f83477C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f83477C = null;
        }
    }

    /* JADX INFO: renamed from: F */
    void mo76696F(int[] iArr) {
        this.f83489l.m76982d(iArr);
    }

    /* JADX INFO: renamed from: G */
    void mo76697G(float f3, float f4, float f5) {
        mo76692B();
        m76725g0();
        m76726h0(f3);
    }

    /* JADX INFO: renamed from: H */
    void m76698H(Rect rect) {
        Preconditions.m27671i(this.f83482e, "Didn't initialize content background");
        if (!mo76717a0()) {
            this.f83501x.mo76677c(this.f83482e);
        } else {
            this.f83501x.mo76677c(new InsetDrawable(this.f83482e, rect.left, rect.top, rect.right, rect.bottom));
        }
    }

    /* JADX INFO: renamed from: I */
    void m76699I() {
        float rotation = this.f83500w.getRotation();
        if (this.f83493p != rotation) {
            this.f83493p = rotation;
            mo76721e0();
        }
    }

    /* JADX INFO: renamed from: J */
    void m76700J() {
        ArrayList arrayList = this.f83499v;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InternalTransformationCallback) it.next()).mo76678a();
            }
        }
    }

    /* JADX INFO: renamed from: K */
    void m76701K() {
        ArrayList arrayList = this.f83499v;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InternalTransformationCallback) it.next()).mo76679b();
            }
        }
    }

    /* JADX INFO: renamed from: L */
    boolean mo76702L() {
        return true;
    }

    /* JADX INFO: renamed from: M */
    void m76703M(ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f83479b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintList(colorStateList);
        }
        BorderDrawable borderDrawable = this.f83481d;
        if (borderDrawable != null) {
            borderDrawable.m76597c(colorStateList);
        }
    }

    /* JADX INFO: renamed from: N */
    void m76704N(PorterDuff.Mode mode) {
        MaterialShapeDrawable materialShapeDrawable = this.f83479b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: O */
    final void m76705O(float f3) {
        if (this.f83485h != f3) {
            this.f83485h = f3;
            mo76697G(f3, this.f83486i, this.f83487j);
        }
    }

    /* JADX INFO: renamed from: P */
    void m76706P(boolean z2) {
        this.f83483f = z2;
    }

    /* JADX INFO: renamed from: Q */
    final void m76707Q(MotionSpec motionSpec) {
        this.f83492o = motionSpec;
    }

    /* JADX INFO: renamed from: R */
    final void m76708R(float f3) {
        if (this.f83486i != f3) {
            this.f83486i = f3;
            mo76697G(this.f83485h, f3, this.f83487j);
        }
    }

    /* JADX INFO: renamed from: S */
    final void m76709S(float f3) {
        this.f83494q = f3;
        Matrix matrix = this.f83476B;
        m76685h(f3, matrix);
        this.f83500w.setImageMatrix(matrix);
    }

    /* JADX INFO: renamed from: T */
    final void m76710T(int i3) {
        if (this.f83495r != i3) {
            this.f83495r = i3;
            m76723f0();
        }
    }

    /* JADX INFO: renamed from: U */
    void m76711U(int i3) {
        this.f83488k = i3;
    }

    /* JADX INFO: renamed from: V */
    final void m76712V(float f3) {
        if (this.f83487j != f3) {
            this.f83487j = f3;
            mo76697G(this.f83485h, this.f83486i, f3);
        }
    }

    /* JADX INFO: renamed from: W */
    void mo76713W(ColorStateList colorStateList) {
        Drawable drawable = this.f83480c;
        if (drawable != null) {
            DrawableCompat.m27196o(drawable, RippleUtils.m77377e(colorStateList));
        }
    }

    /* JADX INFO: renamed from: X */
    void m76714X(boolean z2) {
        this.f83484g = z2;
        m76725g0();
    }

    /* JADX INFO: renamed from: Y */
    final void m76715Y(ShapeAppearanceModel shapeAppearanceModel) {
        this.f83478a = shapeAppearanceModel;
        MaterialShapeDrawable materialShapeDrawable = this.f83479b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
        Object obj = this.f83480c;
        if (obj instanceof Shapeable) {
            ((Shapeable) obj).setShapeAppearanceModel(shapeAppearanceModel);
        }
        BorderDrawable borderDrawable = this.f83481d;
        if (borderDrawable != null) {
            borderDrawable.m76600f(shapeAppearanceModel);
        }
    }

    /* JADX INFO: renamed from: Z */
    final void m76716Z(MotionSpec motionSpec) {
        this.f83491n = motionSpec;
    }

    /* JADX INFO: renamed from: a0 */
    boolean mo76717a0() {
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    final boolean m76718c0() {
        return !this.f83483f || this.f83500w.getSizeDimension() >= this.f83488k;
    }

    /* JADX INFO: renamed from: d0 */
    void m76719d0(final InternalVisibilityChangedListener internalVisibilityChangedListener, final boolean z2) {
        if (m76691A()) {
            return;
        }
        Animator animator = this.f83490m;
        if (animator != null) {
            animator.cancel();
        }
        boolean z3 = this.f83491n == null;
        if (!m76682b0()) {
            this.f83500w.m77059b(0, z2);
            this.f83500w.setAlpha(1.0f);
            this.f83500w.setScaleY(1.0f);
            this.f83500w.setScaleX(1.0f);
            m76709S(1.0f);
            if (internalVisibilityChangedListener != null) {
                internalVisibilityChangedListener.mo76665a();
                return;
            }
            return;
        }
        if (this.f83500w.getVisibility() != 0) {
            this.f83500w.setAlpha(0.0f);
            this.f83500w.setScaleY(z3 ? 0.4f : 0.0f);
            this.f83500w.setScaleX(z3 ? 0.4f : 0.0f);
            m76709S(z3 ? 0.4f : 0.0f);
        }
        MotionSpec motionSpec = this.f83491n;
        AnimatorSet animatorSetM76686i = motionSpec != null ? m76686i(motionSpec, 1.0f, 1.0f, 1.0f) : m76688j(1.0f, 1.0f, 1.0f, f83465E, f83466F);
        animatorSetM76686i.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                FloatingActionButtonImpl.this.f83496s = 0;
                FloatingActionButtonImpl.this.f83490m = null;
                InternalVisibilityChangedListener internalVisibilityChangedListener2 = internalVisibilityChangedListener;
                if (internalVisibilityChangedListener2 != null) {
                    internalVisibilityChangedListener2.mo76665a();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                FloatingActionButtonImpl.this.f83500w.m77059b(0, z2);
                FloatingActionButtonImpl.this.f83496s = 2;
                FloatingActionButtonImpl.this.f83490m = animator2;
            }
        });
        ArrayList arrayList = this.f83497t;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM76686i.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSetM76686i.start();
    }

    /* JADX INFO: renamed from: e */
    public void m76720e(Animator.AnimatorListener animatorListener) {
        if (this.f83498u == null) {
            this.f83498u = new ArrayList();
        }
        this.f83498u.add(animatorListener);
    }

    /* JADX INFO: renamed from: e0 */
    void mo76721e0() {
        MaterialShapeDrawable materialShapeDrawable = this.f83479b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m77566g0((int) this.f83493p);
        }
    }

    /* JADX INFO: renamed from: f */
    void m76722f(Animator.AnimatorListener animatorListener) {
        if (this.f83497t == null) {
            this.f83497t = new ArrayList();
        }
        this.f83497t.add(animatorListener);
    }

    /* JADX INFO: renamed from: f0 */
    final void m76723f0() {
        m76709S(this.f83494q);
    }

    /* JADX INFO: renamed from: g */
    void m76724g(InternalTransformationCallback internalTransformationCallback) {
        if (this.f83499v == null) {
            this.f83499v = new ArrayList();
        }
        this.f83499v.add(internalTransformationCallback);
    }

    /* JADX INFO: renamed from: g0 */
    final void m76725g0() {
        Rect rect = this.f83502y;
        mo76733s(rect);
        m76698H(rect);
        this.f83501x.mo76675a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: h0 */
    void m76726h0(float f3) {
        MaterialShapeDrawable materialShapeDrawable = this.f83479b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m77559Z(f3);
        }
    }

    /* JADX INFO: renamed from: l */
    MaterialShapeDrawable mo76727l() {
        return new MaterialShapeDrawable((ShapeAppearanceModel) Preconditions.m27670h(this.f83478a));
    }

    /* JADX INFO: renamed from: m */
    final Drawable m76728m() {
        return this.f83482e;
    }

    /* JADX INFO: renamed from: n */
    float mo76729n() {
        return this.f83485h;
    }

    /* JADX INFO: renamed from: o */
    boolean m76730o() {
        return this.f83483f;
    }

    /* JADX INFO: renamed from: p */
    final MotionSpec m76731p() {
        return this.f83492o;
    }

    /* JADX INFO: renamed from: q */
    float m76732q() {
        return this.f83486i;
    }

    /* JADX INFO: renamed from: s */
    void mo76733s(Rect rect) {
        int iM76737w = m76737w();
        float fMo76729n = this.f83484g ? mo76729n() + this.f83487j : 0.0f;
        int iMax = Math.max(iM76737w, (int) Math.ceil(fMo76729n));
        int iMax2 = Math.max(iM76737w, (int) Math.ceil(fMo76729n * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    /* JADX INFO: renamed from: t */
    float m76734t() {
        return this.f83487j;
    }

    /* JADX INFO: renamed from: u */
    final ShapeAppearanceModel m76735u() {
        return this.f83478a;
    }

    /* JADX INFO: renamed from: v */
    final MotionSpec m76736v() {
        return this.f83491n;
    }

    /* JADX INFO: renamed from: w */
    int m76737w() {
        if (this.f83483f) {
            return Math.max((this.f83488k - this.f83500w.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: x */
    void m76738x(final InternalVisibilityChangedListener internalVisibilityChangedListener, final boolean z2) {
        if (m76740z()) {
            return;
        }
        Animator animator = this.f83490m;
        if (animator != null) {
            animator.cancel();
        }
        if (!m76682b0()) {
            this.f83500w.m77059b(z2 ? 8 : 4, z2);
            if (internalVisibilityChangedListener != null) {
                internalVisibilityChangedListener.mo76666b();
                return;
            }
            return;
        }
        MotionSpec motionSpec = this.f83492o;
        AnimatorSet animatorSetM76686i = motionSpec != null ? m76686i(motionSpec, 0.0f, 0.0f, 0.0f) : m76688j(0.0f, 0.4f, 0.4f, f83467G, f83468H);
        animatorSetM76686i.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.1

            /* JADX INFO: renamed from: a */
            private boolean f83504a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                this.f83504a = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                FloatingActionButtonImpl.this.f83496s = 0;
                FloatingActionButtonImpl.this.f83490m = null;
                if (this.f83504a) {
                    return;
                }
                FloatingActionButton floatingActionButton = FloatingActionButtonImpl.this.f83500w;
                boolean z3 = z2;
                floatingActionButton.m77059b(z3 ? 8 : 4, z3);
                InternalVisibilityChangedListener internalVisibilityChangedListener2 = internalVisibilityChangedListener;
                if (internalVisibilityChangedListener2 != null) {
                    internalVisibilityChangedListener2.mo76666b();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                FloatingActionButtonImpl.this.f83500w.m77059b(0, z2);
                FloatingActionButtonImpl.this.f83496s = 1;
                FloatingActionButtonImpl.this.f83490m = animator2;
                this.f83504a = false;
            }
        });
        ArrayList arrayList = this.f83498u;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetM76686i.addListener((Animator.AnimatorListener) it.next());
            }
        }
        animatorSetM76686i.start();
    }

    /* JADX INFO: renamed from: y */
    void mo76739y(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i3) {
        MaterialShapeDrawable materialShapeDrawableMo76727l = mo76727l();
        this.f83479b = materialShapeDrawableMo76727l;
        materialShapeDrawableMo76727l.setTintList(colorStateList);
        if (mode != null) {
            this.f83479b.setTintMode(mode);
        }
        this.f83479b.m77565f0(-12303292);
        this.f83479b.m77553P(this.f83500w.getContext());
        RippleDrawableCompat rippleDrawableCompat = new RippleDrawableCompat(this.f83479b.getShapeAppearanceModel());
        rippleDrawableCompat.setTintList(RippleUtils.m77377e(colorStateList2));
        this.f83480c = rippleDrawableCompat;
        this.f83482e = new LayerDrawable(new Drawable[]{(Drawable) Preconditions.m27670h(this.f83479b), rippleDrawableCompat});
    }

    /* JADX INFO: renamed from: z */
    boolean m76740z() {
        if (this.f83500w.getVisibility() == 0) {
            return this.f83496s == 1;
        }
        return this.f83496s != 2;
    }
}
