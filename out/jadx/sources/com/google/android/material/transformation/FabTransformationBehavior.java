package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.google.android.material.animation.ChildrenAlphaProperty;
import com.google.android.material.animation.DrawableAlphaProperty;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.animation.MotionTiming;
import com.google.android.material.animation.Positioning;
import com.google.android.material.circularreveal.CircularRevealCompat;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.math.MathUtils;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: d */
    private final Rect f85165d;

    /* JADX INFO: renamed from: f */
    private final RectF f85166f;

    /* JADX INFO: renamed from: g */
    private final RectF f85167g;

    /* JADX INFO: renamed from: h */
    private final int[] f85168h;

    /* JADX INFO: renamed from: i */
    private float f85169i;

    /* JADX INFO: renamed from: j */
    private float f85170j;

    /* JADX INFO: loaded from: classes5.dex */
    protected static class FabTransformationSpec {

        /* JADX INFO: renamed from: a */
        public MotionSpec f85182a;

        /* JADX INFO: renamed from: b */
        public Positioning f85183b;

        protected FabTransformationSpec() {
        }
    }

    public FabTransformationBehavior() {
        this.f85165d = new Rect();
        this.f85166f = new RectF();
        this.f85167g = new RectF();
        this.f85168h = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f85165d = new Rect();
        this.f85166f = new RectF();
        this.f85167g = new RectF();
        this.f85168h = new int[2];
    }

    /* JADX INFO: renamed from: Q */
    private ViewGroup m78686Q(View view) {
        View viewFindViewById = view.findViewById(R.id.f81411Q);
        if (viewFindViewById != null) {
            return m78706l0(viewFindViewById);
        }
        return ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? m78706l0(((ViewGroup) view).getChildAt(0)) : m78706l0(view);
    }

    /* JADX INFO: renamed from: R */
    private void m78687R(View view, FabTransformationSpec fabTransformationSpec, MotionTiming motionTiming, MotionTiming motionTiming2, float f3, float f4, float f5, float f6, RectF rectF) {
        float fM78694Y = m78694Y(fabTransformationSpec, motionTiming, f3, f5);
        float fM78694Y2 = m78694Y(fabTransformationSpec, motionTiming2, f4, f6);
        Rect rect = this.f85165d;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f85166f;
        rectF2.set(rect);
        RectF rectF3 = this.f85167g;
        m78695Z(view, rectF3);
        rectF3.offset(fM78694Y, fM78694Y2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* JADX INFO: renamed from: S */
    private void m78688S(View view, RectF rectF) {
        m78695Z(view, rectF);
        rectF.offset(this.f85169i, this.f85170j);
    }

    /* JADX INFO: renamed from: T */
    private Pair m78689T(float f3, float f4, boolean z2, FabTransformationSpec fabTransformationSpec) {
        MotionTiming motionTimingM74741h;
        MotionTiming motionTimingM74741h2;
        if (f3 == 0.0f || f4 == 0.0f) {
            motionTimingM74741h = fabTransformationSpec.f85182a.m74741h("translationXLinear");
            motionTimingM74741h2 = fabTransformationSpec.f85182a.m74741h("translationYLinear");
        } else if ((!z2 || f4 >= 0.0f) && (z2 || f4 <= 0.0f)) {
            motionTimingM74741h = fabTransformationSpec.f85182a.m74741h("translationXCurveDownwards");
            motionTimingM74741h2 = fabTransformationSpec.f85182a.m74741h("translationYCurveDownwards");
        } else {
            motionTimingM74741h = fabTransformationSpec.f85182a.m74741h("translationXCurveUpwards");
            motionTimingM74741h2 = fabTransformationSpec.f85182a.m74741h("translationYCurveUpwards");
        }
        return new Pair(motionTimingM74741h, motionTimingM74741h2);
    }

    /* JADX INFO: renamed from: U */
    private float m78690U(View view, View view2, Positioning positioning) {
        RectF rectF = this.f85166f;
        RectF rectF2 = this.f85167g;
        m78688S(view, rectF);
        m78695Z(view2, rectF2);
        rectF2.offset(-m78692W(view, view2, positioning), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* JADX INFO: renamed from: V */
    private float m78691V(View view, View view2, Positioning positioning) {
        RectF rectF = this.f85166f;
        RectF rectF2 = this.f85167g;
        m78688S(view, rectF);
        m78695Z(view2, rectF2);
        rectF2.offset(0.0f, -m78693X(view, view2, positioning));
        return rectF.centerY() - rectF2.top;
    }

    /* JADX INFO: renamed from: W */
    private float m78692W(View view, View view2, Positioning positioning) {
        float fCenterX;
        float fCenterX2;
        float f3;
        RectF rectF = this.f85166f;
        RectF rectF2 = this.f85167g;
        m78688S(view, rectF);
        m78695Z(view2, rectF2);
        int i3 = positioning.f82191a & 7;
        if (i3 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else {
            if (i3 != 3) {
                if (i3 != 5) {
                    f3 = 0.0f;
                } else {
                    fCenterX = rectF2.right;
                    fCenterX2 = rectF.right;
                }
                return f3 + positioning.f82192b;
            }
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        }
        f3 = fCenterX - fCenterX2;
        return f3 + positioning.f82192b;
    }

    /* JADX INFO: renamed from: X */
    private float m78693X(View view, View view2, Positioning positioning) {
        float fCenterY;
        float fCenterY2;
        float f3;
        RectF rectF = this.f85166f;
        RectF rectF2 = this.f85167g;
        m78688S(view, rectF);
        m78695Z(view2, rectF2);
        int i3 = positioning.f82191a & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
        if (i3 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else {
            if (i3 != 48) {
                if (i3 != 80) {
                    f3 = 0.0f;
                } else {
                    fCenterY = rectF2.bottom;
                    fCenterY2 = rectF.bottom;
                }
                return f3 + positioning.f82193c;
            }
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        }
        f3 = fCenterY - fCenterY2;
        return f3 + positioning.f82193c;
    }

    /* JADX INFO: renamed from: Y */
    private float m78694Y(FabTransformationSpec fabTransformationSpec, MotionTiming motionTiming, float f3, float f4) {
        long jM74750c = motionTiming.m74750c();
        long jM74751d = motionTiming.m74751d();
        MotionTiming motionTimingM74741h = fabTransformationSpec.f85182a.m74741h("expansion");
        return AnimationUtils.m74721a(f3, f4, motionTiming.m74752e().getInterpolation((((motionTimingM74741h.m74750c() + motionTimingM74741h.m74751d()) + 17) - jM74750c) / jM74751d));
    }

    /* JADX INFO: renamed from: Z */
    private void m78695Z(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f85168h;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* JADX INFO: renamed from: a0 */
    private void m78696a0(View view, View view2, boolean z2, boolean z3, FabTransformationSpec fabTransformationSpec, List list, List list2) {
        ViewGroup viewGroupM78686Q;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof CircularRevealWidget) && CircularRevealHelper.f82883j == 0) || (viewGroupM78686Q = m78686Q(view2)) == null) {
                return;
            }
            if (z2) {
                if (!z3) {
                    ChildrenAlphaProperty.f82177a.set(viewGroupM78686Q, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM78686Q, (Property<ViewGroup, Float>) ChildrenAlphaProperty.f82177a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupM78686Q, (Property<ViewGroup, Float>) ChildrenAlphaProperty.f82177a, 0.0f);
            }
            fabTransformationSpec.f85182a.m74741h("contentFade").m74749a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b0 */
    private void m78697b0(View view, View view2, boolean z2, boolean z3, FabTransformationSpec fabTransformationSpec, List list, List list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof CircularRevealWidget) {
            CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
            int iM78705j0 = m78705j0(view);
            int i3 = 16777215 & iM78705j0;
            if (z2) {
                if (!z3) {
                    circularRevealWidget.setCircularRevealScrimColor(iM78705j0);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(circularRevealWidget, (Property<CircularRevealWidget, Integer>) CircularRevealWidget.CircularRevealScrimColorProperty.f82898a, i3);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(circularRevealWidget, (Property<CircularRevealWidget, Integer>) CircularRevealWidget.CircularRevealScrimColorProperty.f82898a, iM78705j0);
            }
            objectAnimatorOfInt.setEvaluator(ArgbEvaluatorCompat.m74725b());
            fabTransformationSpec.f85182a.m74741h("color").m74749a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m78698c0(View view, View view2, boolean z2, FabTransformationSpec fabTransformationSpec, List list) {
        float fM78692W = m78692W(view, view2, fabTransformationSpec.f85183b);
        float fM78693X = m78693X(view, view2, fabTransformationSpec.f85183b);
        Pair pairM78689T = m78689T(fM78692W, fM78693X, z2, fabTransformationSpec);
        MotionTiming motionTiming = (MotionTiming) pairM78689T.first;
        MotionTiming motionTiming2 = (MotionTiming) pairM78689T.second;
        Property property = View.TRANSLATION_X;
        if (!z2) {
            fM78692W = this.f85169i;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fM78692W);
        Property property2 = View.TRANSLATION_Y;
        if (!z2) {
            fM78693X = this.f85170j;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fM78693X);
        motionTiming.m74749a(objectAnimatorOfFloat);
        motionTiming2.m74749a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: d0 */
    private void m78699d0(View view, View view2, boolean z2, boolean z3, FabTransformationSpec fabTransformationSpec, List list, List list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float fM27963z = ViewCompat.m27963z(view2) - ViewCompat.m27963z(view);
        if (z2) {
            if (!z3) {
                view2.setTranslationZ(-fM27963z);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fM27963z);
        }
        fabTransformationSpec.f85182a.m74741h("elevation").m74749a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e0 */
    private void m78700e0(View view, View view2, boolean z2, boolean z3, FabTransformationSpec fabTransformationSpec, float f3, float f4, List list, List list2) {
        Animator animatorM75810a;
        if (view2 instanceof CircularRevealWidget) {
            final CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
            float fM78690U = m78690U(view, view2, fabTransformationSpec.f85183b);
            float fM78691V = m78691V(view, view2, fabTransformationSpec.f85183b);
            ((FloatingActionButton) view).m76657i(this.f85165d);
            float fWidth = this.f85165d.width() / 2.0f;
            MotionTiming motionTimingM74741h = fabTransformationSpec.f85182a.m74741h("expansion");
            if (z2) {
                if (!z3) {
                    circularRevealWidget.setRevealInfo(new CircularRevealWidget.RevealInfo(fM78690U, fM78691V, fWidth));
                }
                if (z3) {
                    fWidth = circularRevealWidget.getRevealInfo().f82901c;
                }
                animatorM75810a = CircularRevealCompat.m75810a(circularRevealWidget, fM78690U, fM78691V, MathUtils.m77068b(fM78690U, fM78691V, 0.0f, 0.0f, f3, f4));
                animatorM75810a.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.FabTransformationBehavior.4
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        CircularRevealWidget.RevealInfo revealInfo = circularRevealWidget.getRevealInfo();
                        revealInfo.f82901c = Float.MAX_VALUE;
                        circularRevealWidget.setRevealInfo(revealInfo);
                    }
                });
                m78703h0(view2, motionTimingM74741h.m74750c(), (int) fM78690U, (int) fM78691V, fWidth, list);
            } else {
                float f5 = circularRevealWidget.getRevealInfo().f82901c;
                Animator animatorM75810a2 = CircularRevealCompat.m75810a(circularRevealWidget, fM78690U, fM78691V, fWidth);
                int i3 = (int) fM78690U;
                int i4 = (int) fM78691V;
                m78703h0(view2, motionTimingM74741h.m74750c(), i3, i4, f5, list);
                m78702g0(view2, motionTimingM74741h.m74750c(), motionTimingM74741h.m74751d(), fabTransformationSpec.f85182a.m74742i(), i3, i4, fWidth, list);
                animatorM75810a = animatorM75810a2;
            }
            motionTimingM74741h.m74749a(animatorM75810a);
            list.add(animatorM75810a);
            list2.add(CircularRevealCompat.m75811b(circularRevealWidget));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f0 */
    private void m78701f0(View view, final View view2, boolean z2, boolean z3, FabTransformationSpec fabTransformationSpec, List list, List list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof CircularRevealWidget) && (view instanceof ImageView)) {
            final CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
            final Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z2) {
                if (!z3) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) DrawableAlphaProperty.f82178b, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) DrawableAlphaProperty.f82178b, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.transformation.FabTransformationBehavior.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    view2.invalidate();
                }
            });
            fabTransformationSpec.f85182a.m74741h("iconFade").m74749a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.FabTransformationBehavior.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    circularRevealWidget.setCircularRevealOverlayDrawable(null);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    circularRevealWidget.setCircularRevealOverlayDrawable(drawable);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m78702g0(View view, long j3, long j4, long j5, int i3, int i4, float f3, List list) {
        long j6 = j3 + j4;
        if (j6 < j5) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i3, i4, f3, f3);
            animatorCreateCircularReveal.setStartDelay(j6);
            animatorCreateCircularReveal.setDuration(j5 - j6);
            list.add(animatorCreateCircularReveal);
        }
    }

    /* JADX INFO: renamed from: h0 */
    private void m78703h0(View view, long j3, int i3, int i4, float f3, List list) {
        if (j3 > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i3, i4, f3, f3);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j3);
            list.add(animatorCreateCircularReveal);
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m78704i0(View view, View view2, boolean z2, boolean z3, FabTransformationSpec fabTransformationSpec, List list, List list2, RectF rectF) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fM78692W = m78692W(view, view2, fabTransformationSpec.f85183b);
        float fM78693X = m78693X(view, view2, fabTransformationSpec.f85183b);
        Pair pairM78689T = m78689T(fM78692W, fM78693X, z2, fabTransformationSpec);
        MotionTiming motionTiming = (MotionTiming) pairM78689T.first;
        MotionTiming motionTiming2 = (MotionTiming) pairM78689T.second;
        if (z2) {
            if (!z3) {
                view2.setTranslationX(-fM78692W);
                view2.setTranslationY(-fM78693X);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            m78687R(view2, fabTransformationSpec, motionTiming, motionTiming2, -fM78692W, -fM78693X, 0.0f, 0.0f, rectF);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fM78692W);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fM78693X);
        }
        motionTiming.m74749a(objectAnimatorOfFloat);
        motionTiming2.m74749a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: j0 */
    private int m78705j0(View view) {
        ColorStateList colorStateListM27957w = ViewCompat.m27957w(view);
        if (colorStateListM27957w != null) {
            return colorStateListM27957w.getColorForState(view.getDrawableState(), colorStateListM27957w.getDefaultColor());
        }
        return 0;
    }

    /* JADX INFO: renamed from: l0 */
    private ViewGroup m78706l0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* JADX INFO: renamed from: P */
    protected AnimatorSet mo78685P(final View view, final View view2, final boolean z2, boolean z3) {
        FabTransformationSpec fabTransformationSpecMo78707k0 = mo78707k0(view2.getContext(), z2);
        if (z2) {
            this.f85169i = view.getTranslationX();
            this.f85170j = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m78699d0(view, view2, z2, z3, fabTransformationSpecMo78707k0, arrayList, arrayList2);
        RectF rectF = this.f85166f;
        m78704i0(view, view2, z2, z3, fabTransformationSpecMo78707k0, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        m78698c0(view, view2, z2, fabTransformationSpecMo78707k0, arrayList);
        m78701f0(view, view2, z2, z3, fabTransformationSpecMo78707k0, arrayList, arrayList2);
        m78700e0(view, view2, z2, z3, fabTransformationSpecMo78707k0, fWidth, fHeight, arrayList, arrayList2);
        m78697b0(view, view2, z2, z3, fabTransformationSpecMo78707k0, arrayList, arrayList2);
        m78696a0(view, view2, z2, z3, fabTransformationSpecMo78707k0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m74724a(animatorSet, arrayList);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.FabTransformationBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (z2) {
                    return;
                }
                view2.setVisibility(4);
                view.setAlpha(1.0f);
                view.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (z2) {
                    view2.setVisibility(0);
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                }
            }
        });
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i3));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: k */
    public boolean mo26280k(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    /* JADX INFO: renamed from: k0 */
    protected abstract FabTransformationSpec mo78707k0(Context context, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: m */
    public void mo26282m(CoordinatorLayout.LayoutParams layoutParams) {
        if (layoutParams.f34931h == 0) {
            layoutParams.f34931h = 80;
        }
    }
}
