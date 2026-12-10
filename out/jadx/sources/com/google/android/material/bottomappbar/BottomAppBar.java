package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.TransformationCallback;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AttachedBehavior {

    /* JADX INFO: renamed from: W */
    private Integer f82393W;

    /* JADX INFO: renamed from: a0 */
    private final MaterialShapeDrawable f82394a0;

    /* JADX INFO: renamed from: b0 */
    private Animator f82395b0;

    /* JADX INFO: renamed from: c0 */
    private Animator f82396c0;

    /* JADX INFO: renamed from: d0 */
    private int f82397d0;

    /* JADX INFO: renamed from: e0 */
    private int f82398e0;

    /* JADX INFO: renamed from: f0 */
    private int f82399f0;

    /* JADX INFO: renamed from: g0 */
    private final int f82400g0;

    /* JADX INFO: renamed from: h0 */
    private int f82401h0;

    /* JADX INFO: renamed from: i0 */
    private int f82402i0;

    /* JADX INFO: renamed from: j0 */
    private final boolean f82403j0;

    /* JADX INFO: renamed from: k0 */
    private boolean f82404k0;

    /* JADX INFO: renamed from: l0 */
    private final boolean f82405l0;

    /* JADX INFO: renamed from: m0 */
    private final boolean f82406m0;

    /* JADX INFO: renamed from: n0 */
    private final boolean f82407n0;

    /* JADX INFO: renamed from: o0 */
    private int f82408o0;

    /* JADX INFO: renamed from: p0 */
    private ArrayList f82409p0;

    /* JADX INFO: renamed from: q0 */
    private int f82410q0;

    /* JADX INFO: renamed from: r0 */
    private boolean f82411r0;

    /* JADX INFO: renamed from: s0 */
    private boolean f82412s0;

    /* JADX INFO: renamed from: t0 */
    private Behavior f82413t0;

    /* JADX INFO: renamed from: u0 */
    private int f82414u0;

    /* JADX INFO: renamed from: v0 */
    private int f82415v0;

    /* JADX INFO: renamed from: w0 */
    private int f82416w0;

    /* JADX INFO: renamed from: x0 */
    AnimatorListenerAdapter f82417x0;

    /* JADX INFO: renamed from: y0 */
    TransformationCallback f82418y0;

    /* JADX INFO: renamed from: z0 */
    private static final int f82392z0 = R.style.f81564C;

    /* JADX INFO: renamed from: A0 */
    private static final int f82390A0 = R.attr.f81193V;

    /* JADX INFO: renamed from: B0 */
    private static final int f82391B0 = R.attr.f81209f0;

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$1 */
    class C104281 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BottomAppBar f82419a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f82419a.f82411r0) {
                return;
            }
            BottomAppBar bottomAppBar = this.f82419a;
            bottomAppBar.m75091Q0(bottomAppBar.f82397d0, this.f82419a.f82412s0);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$2 */
    class C104292 implements TransformationCallback<FloatingActionButton> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BottomAppBar f82420a;

        @Override // com.google.android.material.animation.TransformationCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo74755a(FloatingActionButton floatingActionButton) {
            this.f82420a.f82394a0.m77561b0((floatingActionButton.getVisibility() == 0 && this.f82420a.f82399f0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // com.google.android.material.animation.TransformationCallback
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo74756b(FloatingActionButton floatingActionButton) {
            if (this.f82420a.f82399f0 != 1) {
                return;
            }
            float translationX = floatingActionButton.getTranslationX();
            if (this.f82420a.getTopEdgeTreatment().m75159i() != translationX) {
                this.f82420a.getTopEdgeTreatment().m75165q(translationX);
                this.f82420a.f82394a0.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (this.f82420a.getTopEdgeTreatment().m75154c() != fMax) {
                this.f82420a.getTopEdgeTreatment().m75160l(fMax);
                this.f82420a.f82394a0.invalidateSelf();
            }
            this.f82420a.f82394a0.m77561b0(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomappbar.BottomAppBar$3 */
    /* JADX INFO: loaded from: classes8.dex */
    class C104303 implements ViewUtils.OnApplyWindowInsetsListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BottomAppBar f82421a;

        @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
        /* JADX INFO: renamed from: a */
        public WindowInsetsCompat mo75140a(View view, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
            boolean z2;
            if (this.f82421a.f82405l0) {
                this.f82421a.f82414u0 = windowInsetsCompat.m28194j();
            }
            boolean z3 = false;
            if (this.f82421a.f82406m0) {
                z2 = this.f82421a.f82416w0 != windowInsetsCompat.m28195k();
                this.f82421a.f82416w0 = windowInsetsCompat.m28195k();
            } else {
                z2 = false;
            }
            if (this.f82421a.f82407n0) {
                boolean z4 = this.f82421a.f82415v0 != windowInsetsCompat.m28196l();
                this.f82421a.f82415v0 = windowInsetsCompat.m28196l();
                z3 = z4;
            }
            if (z2 || z3) {
                this.f82421a.m75081E0();
                this.f82421a.m75099V0();
                this.f82421a.m75097U0();
            }
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    interface AnimationListener {
        /* JADX INFO: renamed from: a */
        void m75143a(BottomAppBar bottomAppBar);

        /* JADX INFO: renamed from: b */
        void m75144b(BottomAppBar bottomAppBar);
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: o */
        private final Rect f82437o;

        /* JADX INFO: renamed from: p */
        private WeakReference f82438p;

        /* JADX INFO: renamed from: q */
        private int f82439q;

        /* JADX INFO: renamed from: r */
        private final View.OnLayoutChangeListener f82440r;

        public Behavior() {
            this.f82440r = new View.OnLayoutChangeListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.Behavior.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f82438p.get();
                    if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                        view.removeOnLayoutChangeListener(this);
                        return;
                    }
                    int height = view.getHeight();
                    if (view instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                        floatingActionButton.m76658j(Behavior.this.f82437o);
                        int iHeight = Behavior.this.f82437o.height();
                        bottomAppBar.m75137X0(iHeight);
                        bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().m77611r().mo77508a(new RectF(Behavior.this.f82437o)));
                        height = iHeight;
                    }
                    CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
                    if (Behavior.this.f82439q == 0) {
                        if (bottomAppBar.f82399f0 == 1) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.f81366l0) - ((view.getMeasuredHeight() - height) / 2));
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = bottomAppBar.getLeftInset();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = bottomAppBar.getRightInset();
                        if (ViewUtils.m77050o(view)) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin += bottomAppBar.f82400g0;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin += bottomAppBar.f82400g0;
                        }
                    }
                    bottomAppBar.m75099V0();
                }
            };
            this.f82437o = new Rect();
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f82440r = new View.OnLayoutChangeListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.Behavior.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f82438p.get();
                    if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                        view.removeOnLayoutChangeListener(this);
                        return;
                    }
                    int height = view.getHeight();
                    if (view instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                        floatingActionButton.m76658j(Behavior.this.f82437o);
                        int iHeight = Behavior.this.f82437o.height();
                        bottomAppBar.m75137X0(iHeight);
                        bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().m77611r().mo77508a(new RectF(Behavior.this.f82437o)));
                        height = iHeight;
                    }
                    CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
                    if (Behavior.this.f82439q == 0) {
                        if (bottomAppBar.f82399f0 == 1) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.f81366l0) - ((view.getMeasuredHeight() - height) / 2));
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = bottomAppBar.getLeftInset();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = bottomAppBar.getRightInset();
                        if (ViewUtils.m77050o(view)) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin += bottomAppBar.f82400g0;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin += bottomAppBar.f82400g0;
                        }
                    }
                    bottomAppBar.m75099V0();
                }
            };
            this.f82437o = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public boolean mo26287r(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i3) {
            this.f82438p = new WeakReference(bottomAppBar);
            View viewM75087L0 = bottomAppBar.m75087L0();
            if (viewM75087L0 != null && !ViewCompat.m27910Z(viewM75087L0)) {
                BottomAppBar.m75107a1(bottomAppBar, viewM75087L0);
                this.f82439q = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) viewM75087L0.getLayoutParams())).bottomMargin;
                if (viewM75087L0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewM75087L0;
                    if (bottomAppBar.f82399f0 == 0 && bottomAppBar.f82403j0) {
                        ViewCompat.m27869E0(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(R.animator.f81161f);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(R.animator.f81160e);
                    }
                    bottomAppBar.m75080D0(floatingActionButton);
                }
                viewM75087L0.addOnLayoutChangeListener(this.f82440r);
                bottomAppBar.m75099V0();
            }
            coordinatorLayout.m26250M(bottomAppBar, i3);
            return super.mo26287r(coordinatorLayout, bottomAppBar, i3);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public boolean mo26272G(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i3, int i4) {
            return bottomAppBar.getHideOnScroll() && super.mo26272G(coordinatorLayout, bottomAppBar, view, view2, i3, i4);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface FabAlignmentMode {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FabAnchorMode {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface FabAnimationMode {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface MenuAlignmentMode {
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.bottomappbar.BottomAppBar.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: d */
        int f82442d;

        /* JADX INFO: renamed from: f */
        boolean f82443f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f82442d = parcel.readInt();
            this.f82443f = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f82442d);
            parcel.writeInt(this.f82443f ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public void m75080D0(FloatingActionButton floatingActionButton) {
        floatingActionButton.m76654e(this.f82417x0);
        floatingActionButton.m76655f(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.9
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BottomAppBar.this.f82417x0.onAnimationStart(animator);
                FloatingActionButton floatingActionButtonM75086K0 = BottomAppBar.this.m75086K0();
                if (floatingActionButtonM75086K0 != null) {
                    floatingActionButtonM75086K0.setTranslationX(BottomAppBar.this.getFabTranslationX());
                }
            }
        });
        floatingActionButton.m76656g(this.f82418y0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public void m75081E0() {
        Animator animator = this.f82396c0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f82395b0;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* JADX INFO: renamed from: G0 */
    private void m75082G0(int i3, List list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(m75086K0(), "translationX", m75088N0(i3));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    /* JADX INFO: renamed from: H0 */
    private void m75083H0(final int i3, final boolean z2, List list) {
        final ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        objectAnimatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - m75134M0(actionMenuView, i3, z2)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(objectAnimatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.7

                /* JADX INFO: renamed from: a */
                public boolean f82427a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    this.f82427a = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (this.f82427a) {
                        return;
                    }
                    boolean z3 = BottomAppBar.this.f82410q0 != 0;
                    BottomAppBar bottomAppBar = BottomAppBar.this;
                    bottomAppBar.m75135T0(bottomAppBar.f82410q0);
                    BottomAppBar.this.m75105Z0(actionMenuView, i3, z2, z3);
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public void m75084I0() {
        ArrayList arrayList;
        int i3 = this.f82408o0 - 1;
        this.f82408o0 = i3;
        if (i3 != 0 || (arrayList = this.f82409p0) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AnimationListener) it.next()).m75143a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public void m75085J0() {
        ArrayList arrayList;
        int i3 = this.f82408o0;
        this.f82408o0 = i3 + 1;
        if (i3 != 0 || (arrayList = this.f82409p0) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AnimationListener) it.next()).m75144b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public FloatingActionButton m75086K0() {
        View viewM75087L0 = m75087L0();
        if (viewM75087L0 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewM75087L0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public View m75087L0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m26263w(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public float m75088N0(int i3) {
        boolean zM77050o = ViewUtils.m77050o(this);
        if (i3 != 1) {
            return 0.0f;
        }
        View viewM75087L0 = m75087L0();
        return ((getMeasuredWidth() / 2) - ((zM77050o ? this.f82416w0 : this.f82415v0) + ((this.f82401h0 == -1 || viewM75087L0 == null) ? this.f82400g0 : (viewM75087L0.getMeasuredWidth() / 2) + this.f82401h0))) * (zM77050o ? -1 : 1);
    }

    /* JADX INFO: renamed from: O0 */
    private boolean m75089O0() {
        FloatingActionButton floatingActionButtonM75086K0 = m75086K0();
        return floatingActionButtonM75086K0 != null && floatingActionButtonM75086K0.m76662p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public void m75091Q0(int i3, boolean z2) {
        if (!ViewCompat.m27910Z(this)) {
            this.f82411r0 = false;
            m75135T0(this.f82410q0);
            return;
        }
        Animator animator = this.f82396c0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m75089O0()) {
            i3 = 0;
            z2 = false;
        }
        m75083H0(i3, z2, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f82396c0 = animatorSet;
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                BottomAppBar.this.m75084I0();
                BottomAppBar.this.f82411r0 = false;
                BottomAppBar.this.f82396c0 = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                BottomAppBar.this.m75085J0();
            }
        });
        this.f82396c0.start();
    }

    /* JADX INFO: renamed from: R0 */
    private void m75092R0(int i3) {
        if (this.f82397d0 == i3 || !ViewCompat.m27910Z(this)) {
            return;
        }
        Animator animator = this.f82395b0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f82398e0 == 1) {
            m75082G0(i3, arrayList);
        } else {
            m75133F0(i3, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(MotionUtils.m77124g(getContext(), f82391B0, AnimationUtils.f82171a));
        this.f82395b0 = animatorSet;
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                BottomAppBar.this.m75084I0();
                BottomAppBar.this.f82395b0 = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                BottomAppBar.this.m75085J0();
            }
        });
        this.f82395b0.start();
    }

    /* JADX INFO: renamed from: S0 */
    private Drawable m75094S0(Drawable drawable) {
        if (drawable == null || this.f82393W == null) {
            return drawable;
        }
        Drawable drawableM27199r = DrawableCompat.m27199r(drawable.mutate());
        DrawableCompat.m27195n(drawableM27199r, this.f82393W.intValue());
        return drawableM27199r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public void m75097U0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f82396c0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (m75089O0()) {
            m75103Y0(actionMenuView, this.f82397d0, this.f82412s0);
        } else {
            m75103Y0(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public void m75099V0() {
        getTopEdgeTreatment().m75165q(getFabTranslationX());
        this.f82394a0.m77561b0((this.f82412s0 && m75089O0() && this.f82399f0 == 1) ? 1.0f : 0.0f);
        View viewM75087L0 = m75087L0();
        if (viewM75087L0 != null) {
            viewM75087L0.setTranslationY(getFabTranslationY());
            viewM75087L0.setTranslationX(getFabTranslationX());
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private void m75103Y0(ActionMenuView actionMenuView, int i3, boolean z2) {
        m75105Z0(actionMenuView, i3, z2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public void m75105Z0(final ActionMenuView actionMenuView, final int i3, final boolean z2, boolean z3) {
        Runnable runnable = new Runnable() { // from class: com.google.android.material.bottomappbar.BottomAppBar.8
            @Override // java.lang.Runnable
            public void run() {
                ActionMenuView actionMenuView2 = actionMenuView;
                actionMenuView2.setTranslationX(BottomAppBar.this.m75134M0(actionMenuView2, i3, z2));
            }
        };
        if (z3) {
            actionMenuView.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static void m75107a1(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        layoutParams.f34927d = 17;
        int i3 = bottomAppBar.f82399f0;
        if (i3 == 1) {
            layoutParams.f34927d = 17 | 48;
        }
        if (i3 == 0) {
            layoutParams.f34927d |= 80;
        }
    }

    @Nullable
    private ActionMenuView getActionMenuView() {
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f82414u0;
    }

    private int getFabAlignmentAnimationDuration() {
        return MotionUtils.m77123f(getContext(), f82390A0, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m75088N0(this.f82397d0);
    }

    private float getFabTranslationY() {
        if (this.f82399f0 == 1) {
            return -getTopEdgeTreatment().m75154c();
        }
        View viewM75087L0 = m75087L0();
        return viewM75087L0 != null ? (-((getMeasuredHeight() + getBottomInset()) - viewM75087L0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f82416w0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f82415v0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public BottomAppBarTopEdgeTreatment getTopEdgeTreatment() {
        return (BottomAppBarTopEdgeTreatment) this.f82394a0.getShapeAppearanceModel().m77609p();
    }

    /* JADX INFO: renamed from: F0 */
    protected void m75133F0(final int i3, List list) {
        FloatingActionButton floatingActionButtonM75086K0 = m75086K0();
        if (floatingActionButtonM75086K0 == null || floatingActionButtonM75086K0.m76661o()) {
            return;
        }
        m75085J0();
        floatingActionButtonM75086K0.m76659m(new FloatingActionButton.OnVisibilityChangedListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.5
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.OnVisibilityChangedListener
            /* JADX INFO: renamed from: a */
            public void mo75141a(FloatingActionButton floatingActionButton) {
                floatingActionButton.setTranslationX(BottomAppBar.this.m75088N0(i3));
                floatingActionButton.m76663s(new FloatingActionButton.OnVisibilityChangedListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.5.1
                    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.OnVisibilityChangedListener
                    /* JADX INFO: renamed from: b */
                    public void mo75142b(FloatingActionButton floatingActionButton2) {
                        BottomAppBar.this.m75084I0();
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: M0 */
    protected int m75134M0(ActionMenuView actionMenuView, int i3, boolean z2) {
        int dimensionPixelOffset = 0;
        if (this.f82402i0 != 1 && (i3 != 1 || !z2)) {
            return 0;
        }
        boolean zM77050o = ViewUtils.m77050o(this);
        int measuredWidth = zM77050o ? getMeasuredWidth() : 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).f2126a & 8388615) == 8388611) {
                measuredWidth = zM77050o ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zM77050o ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i5 = zM77050o ? this.f82415v0 : -this.f82416w0;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.f81393z);
            if (!zM77050o) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i5) + dimensionPixelOffset);
    }

    /* JADX INFO: renamed from: T0 */
    public void m75135T0(int i3) {
        if (i3 != 0) {
            this.f82410q0 = 0;
            getMenu().clear();
            mo1895x(i3);
        }
    }

    /* JADX INFO: renamed from: W0 */
    public void m75136W0(int i3, int i4) {
        this.f82410q0 = i4;
        this.f82411r0 = true;
        m75091Q0(i3, this.f82412s0);
        m75092R0(i3);
        this.f82397d0 = i3;
    }

    /* JADX INFO: renamed from: X0 */
    boolean m75137X0(int i3) {
        float f3 = i3;
        if (f3 == getTopEdgeTreatment().m75158h()) {
            return false;
        }
        getTopEdgeTreatment().m75164p(f3);
        this.f82394a0.invalidateSelf();
        return true;
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.f82394a0.m77548H();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public Behavior getBehavior() {
        if (this.f82413t0 == null) {
            this.f82413t0 = new Behavior();
        }
        return this.f82413t0;
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m75154c();
    }

    public int getFabAlignmentMode() {
        return this.f82397d0;
    }

    @Px
    public int getFabAlignmentModeEndMargin() {
        return this.f82401h0;
    }

    public int getFabAnchorMode() {
        return this.f82399f0;
    }

    public int getFabAnimationMode() {
        return this.f82398e0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().m75156e();
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().m75157f();
    }

    public boolean getHideOnScroll() {
        return this.f82404k0;
    }

    public int getMenuAlignmentMode() {
        return this.f82402i0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m77591f(this, this.f82394a0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        if (z2) {
            m75081E0();
            m75099V0();
            final View viewM75087L0 = m75087L0();
            if (viewM75087L0 != null && ViewCompat.m27910Z(viewM75087L0)) {
                viewM75087L0.post(new Runnable() { // from class: com.google.android.material.bottomappbar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewM75087L0.requestLayout();
                    }
                });
            }
        }
        m75097U0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        this.f82397d0 = savedState.f82442d;
        this.f82412s0 = savedState.f82443f;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f82442d = this.f82397d0;
        savedState.f82443f = this.f82412s0;
        return savedState;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        DrawableCompat.m27196o(this.f82394a0, colorStateList);
    }

    public void setCradleVerticalOffset(@Dimension float f3) {
        if (f3 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m75160l(f3);
            this.f82394a0.invalidateSelf();
            m75099V0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        this.f82394a0.m77559Z(f3);
        getBehavior().m75057O(this, this.f82394a0.m77545D() - this.f82394a0.m77544C());
    }

    public void setFabAlignmentMode(int i3) {
        m75136W0(i3, 0);
    }

    public void setFabAlignmentModeEndMargin(@Px int i3) {
        if (this.f82401h0 != i3) {
            this.f82401h0 = i3;
            m75099V0();
        }
    }

    public void setFabAnchorMode(int i3) {
        this.f82399f0 = i3;
        m75099V0();
        View viewM75087L0 = m75087L0();
        if (viewM75087L0 != null) {
            m75107a1(this, viewM75087L0);
            viewM75087L0.requestLayout();
            this.f82394a0.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i3) {
        this.f82398e0 = i3;
    }

    void setFabCornerSize(@Dimension float f3) {
        if (f3 != getTopEdgeTreatment().m75155d()) {
            getTopEdgeTreatment().m75161m(f3);
            this.f82394a0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(@Dimension float f3) {
        if (f3 != getFabCradleMargin()) {
            getTopEdgeTreatment().m75162n(f3);
            this.f82394a0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f3) {
        if (f3 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().m75163o(f3);
            this.f82394a0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z2) {
        this.f82404k0 = z2;
    }

    public void setMenuAlignmentMode(int i3) {
        if (this.f82402i0 != i3) {
            this.f82402i0 = i3;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                m75103Y0(actionMenuView, this.f82397d0, m75089O0());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(m75094S0(drawable));
    }

    public void setNavigationIconTint(@ColorInt int i3) {
        this.f82393W = Integer.valueOf(i3);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
