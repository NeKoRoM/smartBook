package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.motion.MotionUtils;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes14.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: l */
    private static final int f82359l = R.attr.f81193V;

    /* JADX INFO: renamed from: m */
    private static final int f82360m = R.attr.f81196Y;

    /* JADX INFO: renamed from: n */
    private static final int f82361n = R.attr.f81209f0;

    /* JADX INFO: renamed from: b */
    private final LinkedHashSet f82362b;

    /* JADX INFO: renamed from: c */
    private int f82363c;

    /* JADX INFO: renamed from: d */
    private int f82364d;

    /* JADX INFO: renamed from: f */
    private TimeInterpolator f82365f;

    /* JADX INFO: renamed from: g */
    private TimeInterpolator f82366g;

    /* JADX INFO: renamed from: h */
    private int f82367h;

    /* JADX INFO: renamed from: i */
    private int f82368i;

    /* JADX INFO: renamed from: j */
    private int f82369j;

    /* JADX INFO: renamed from: k */
    private ViewPropertyAnimator f82370k;

    public interface OnScrollStateChangedListener {
        /* JADX INFO: renamed from: a */
        void m75062a(View view, int i3);
    }

    /* JADX INFO: loaded from: classes.dex */
    @RestrictTo
    public @interface ScrollState {
    }

    public HideBottomViewOnScrollBehavior() {
        this.f82362b = new LinkedHashSet();
        this.f82367h = 0;
        this.f82368i = 2;
        this.f82369j = 0;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f82362b = new LinkedHashSet();
        this.f82367h = 0;
        this.f82368i = 2;
        this.f82369j = 0;
    }

    /* JADX INFO: renamed from: L */
    private void m75053L(View view, int i3, long j3, TimeInterpolator timeInterpolator) {
        this.f82370k = view.animate().translationY(i3).setInterpolator(timeInterpolator).setDuration(j3).setListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.behavior.HideBottomViewOnScrollBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                HideBottomViewOnScrollBehavior.this.f82370k = null;
            }
        });
    }

    /* JADX INFO: renamed from: T */
    private void m75054T(View view, int i3) {
        this.f82368i = i3;
        Iterator it = this.f82362b.iterator();
        while (it.hasNext()) {
            ((OnScrollStateChangedListener) it.next()).m75062a(view, this.f82368i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: G */
    public boolean mo26272G(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3, int i4) {
        return i3 == 2;
    }

    /* JADX INFO: renamed from: M */
    public boolean m75055M() {
        return this.f82368i == 1;
    }

    /* JADX INFO: renamed from: N */
    public boolean m75056N() {
        return this.f82368i == 2;
    }

    /* JADX INFO: renamed from: O */
    public void m75057O(View view, int i3) {
        this.f82369j = i3;
        if (this.f82368i == 1) {
            view.setTranslationY(this.f82367h + i3);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m75058P(View view) {
        m75059Q(view, true);
    }

    /* JADX INFO: renamed from: Q */
    public void m75059Q(View view, boolean z2) {
        if (m75055M()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f82370k;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m75054T(view, 1);
        int i3 = this.f82367h + this.f82369j;
        if (z2) {
            m75053L(view, i3, this.f82364d, this.f82366g);
        } else {
            view.setTranslationY(i3);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m75060R(View view) {
        m75061S(view, true);
    }

    /* JADX INFO: renamed from: S */
    public void m75061S(View view, boolean z2) {
        if (m75056N()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f82370k;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        m75054T(view, 2);
        if (z2) {
            m75053L(view, 0, this.f82363c, this.f82365f);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: r */
    public boolean mo26287r(CoordinatorLayout coordinatorLayout, View view, int i3) {
        this.f82367h = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f82363c = MotionUtils.m77123f(view.getContext(), f82359l, 225);
        this.f82364d = MotionUtils.m77123f(view.getContext(), f82360m, 175);
        Context context = view.getContext();
        int i4 = f82361n;
        this.f82365f = MotionUtils.m77124g(context, i4, AnimationUtils.f82174d);
        this.f82366g = MotionUtils.m77124g(view.getContext(), i4, AnimationUtils.f82173c);
        return super.mo26287r(coordinatorLayout, view, i3);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: z */
    public void mo26295z(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        if (i4 > 0) {
            m75058P(view);
        } else if (i4 < 0) {
            m75060R(view);
        }
    }
}
