package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.view.BackEventCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.FadeThroughDrawable;
import com.google.android.material.internal.FadeThroughUpdateListener;
import com.google.android.material.internal.MultiViewUpdateListener;
import com.google.android.material.internal.RectEvaluator;
import com.google.android.material.internal.ReversableAnimatedValueInterpolator;
import com.google.android.material.internal.ToolbarUtils;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MaterialMainContainerBackHelper;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class SearchViewAnimationHelper {

    /* JADX INFO: renamed from: a */
    private final SearchView f84196a;

    /* JADX INFO: renamed from: b */
    private final View f84197b;

    /* JADX INFO: renamed from: c */
    private final ClippableRoundedCornerLayout f84198c;

    /* JADX INFO: renamed from: d */
    private final FrameLayout f84199d;

    /* JADX INFO: renamed from: e */
    private final FrameLayout f84200e;

    /* JADX INFO: renamed from: f */
    private final Toolbar f84201f;

    /* JADX INFO: renamed from: g */
    private final Toolbar f84202g;

    /* JADX INFO: renamed from: h */
    private final TextView f84203h;

    /* JADX INFO: renamed from: i */
    private final EditText f84204i;

    /* JADX INFO: renamed from: j */
    private final ImageButton f84205j;

    /* JADX INFO: renamed from: k */
    private final View f84206k;

    /* JADX INFO: renamed from: l */
    private final TouchObserverFrameLayout f84207l;

    /* JADX INFO: renamed from: m */
    private final MaterialMainContainerBackHelper f84208m;

    /* JADX INFO: renamed from: n */
    private AnimatorSet f84209n;

    /* JADX INFO: renamed from: o */
    private SearchBar f84210o;

    /* JADX INFO: renamed from: A */
    private Animator m77435A(boolean z2) {
        return m77445K(z2, true, this.f84204i);
    }

    /* JADX INFO: renamed from: B */
    private AnimatorSet m77436B(final boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.f84209n == null) {
            animatorSet.playTogether(m77476s(z2), m77477t(z2));
        }
        animatorSet.playTogether(m77442H(z2), m77441G(z2), m77478u(z2), m77480w(z2), m77440F(z2), m77483z(z2), m77475q(z2), m77435A(z2), m77443I(z2));
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SearchViewAnimationHelper.this.m77453U(z2 ? 1.0f : 0.0f);
                SearchViewAnimationHelper.this.f84198c.m76778a();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SearchViewAnimationHelper.this.m77453U(z2 ? 0.0f : 1.0f);
            }
        });
        return animatorSet;
    }

    /* JADX INFO: renamed from: C */
    private int m77437C(View view) {
        int iM27760a = MarginLayoutParamsCompat.m27760a((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        return ViewUtils.m77050o(this.f84210o) ? this.f84210o.getLeft() - iM27760a : (this.f84210o.getRight() - this.f84196a.getWidth()) + iM27760a;
    }

    /* JADX INFO: renamed from: D */
    private int m77438D(View view) {
        int iM27761b = MarginLayoutParamsCompat.m27761b((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        int iM27880K = ViewCompat.m27880K(this.f84210o);
        return ViewUtils.m77050o(this.f84210o) ? ((this.f84210o.getWidth() - this.f84210o.getRight()) + iM27761b) - iM27880K : (this.f84210o.getLeft() - iM27761b) + iM27880K;
    }

    /* JADX INFO: renamed from: E */
    private int m77439E() {
        return ((this.f84210o.getTop() + this.f84210o.getBottom()) / 2) - ((this.f84200e.getTop() + this.f84200e.getBottom()) / 2);
    }

    /* JADX INFO: renamed from: F */
    private Animator m77440F(boolean z2) {
        return m77445K(z2, false, this.f84199d);
    }

    /* JADX INFO: renamed from: G */
    private Animator m77441G(boolean z2) {
        Rect rectM77106m = this.f84208m.m77106m();
        Rect rectM77105l = this.f84208m.m77105l();
        if (rectM77106m == null) {
            rectM77106m = ViewUtils.m77039d(this.f84196a);
        }
        if (rectM77105l == null) {
            rectM77105l = ViewUtils.m77038c(this.f84198c, this.f84210o);
        }
        final Rect rect = new Rect(rectM77105l);
        final float cornerSize = this.f84210o.getCornerSize();
        final float fMax = Math.max(this.f84198c.getCornerRadius(), this.f84208m.m77104k());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new RectEvaluator(rect), rectM77105l, rectM77106m);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.k
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f84221a.m77449P(cornerSize, fMax, rect, valueAnimator);
            }
        });
        valueAnimatorOfObject.setDuration(z2 ? 300L : 250L);
        valueAnimatorOfObject.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, AnimationUtils.f82172b));
        return valueAnimatorOfObject;
    }

    /* JADX INFO: renamed from: H */
    private Animator m77442H(boolean z2) {
        TimeInterpolator timeInterpolator = z2 ? AnimationUtils.f82171a : AnimationUtils.f82172b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z2 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.m76901e(this.f84197b));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: I */
    private Animator m77443I(boolean z2) {
        return m77445K(z2, true, this.f84203h);
    }

    /* JADX INFO: renamed from: J */
    private AnimatorSet m77444J(boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m77446L());
        m77471k(animatorSet);
        animatorSet.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, AnimationUtils.f82172b));
        animatorSet.setDuration(z2 ? 350L : 300L);
        return animatorSet;
    }

    /* JADX INFO: renamed from: K */
    private Animator m77445K(boolean z2, boolean z3, View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z3 ? m77438D(view) : m77437C(view), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.m76907k(view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(m77439E(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(MultiViewUpdateListener.m76908l(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z2 ? 300L : 250L);
        animatorSet.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, AnimationUtils.f82172b));
        return animatorSet;
    }

    /* JADX INFO: renamed from: L */
    private Animator m77446L() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f84198c.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.m76908l(this.f84198c));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static /* synthetic */ void m77447N(DrawerArrowDrawable drawerArrowDrawable, ValueAnimator valueAnimator) {
        drawerArrowDrawable.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static /* synthetic */ void m77448O(FadeThroughDrawable fadeThroughDrawable, ValueAnimator valueAnimator) {
        fadeThroughDrawable.m76888a(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public /* synthetic */ void m77449P(float f3, float f4, Rect rect, ValueAnimator valueAnimator) {
        this.f84198c.m76780c(rect, AnimationUtils.m74721a(f3, f4, valueAnimator.getAnimatedFraction()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public /* synthetic */ void m77450Q() {
        AnimatorSet animatorSetM77436B = m77436B(true);
        animatorSetM77436B.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!SearchViewAnimationHelper.this.f84196a.m77423m()) {
                    SearchViewAnimationHelper.this.f84196a.m77428w();
                }
                SearchViewAnimationHelper.this.f84196a.setTransitionState(SearchView.TransitionState.SHOWN);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SearchViewAnimationHelper.this.f84198c.setVisibility(0);
                SearchViewAnimationHelper.this.f84210o.m77391c0();
            }
        });
        animatorSetM77436B.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public /* synthetic */ void m77451R() {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f84198c;
        clippableRoundedCornerLayout.setTranslationY(clippableRoundedCornerLayout.getHeight());
        AnimatorSet animatorSetM77444J = m77444J(true);
        animatorSetM77444J.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!SearchViewAnimationHelper.this.f84196a.m77423m()) {
                    SearchViewAnimationHelper.this.f84196a.m77428w();
                }
                SearchViewAnimationHelper.this.f84196a.setTransitionState(SearchView.TransitionState.SHOWN);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SearchViewAnimationHelper.this.f84198c.setVisibility(0);
                SearchViewAnimationHelper.this.f84196a.setTransitionState(SearchView.TransitionState.SHOWING);
            }
        });
        animatorSetM77444J.start();
    }

    /* JADX INFO: renamed from: T */
    private void m77452T(float f3) {
        ActionMenuView actionMenuViewM77021b;
        if (!this.f84196a.m77425p() || (actionMenuViewM77021b = ToolbarUtils.m77021b(this.f84201f)) == null) {
            return;
        }
        actionMenuViewM77021b.setAlpha(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m77453U(float f3) {
        this.f84205j.setAlpha(f3);
        this.f84206k.setAlpha(f3);
        this.f84207l.setAlpha(f3);
        m77452T(f3);
    }

    /* JADX INFO: renamed from: V */
    private void m77454V(Drawable drawable) {
        if (drawable instanceof DrawerArrowDrawable) {
            ((DrawerArrowDrawable) drawable).setProgress(1.0f);
        }
        if (drawable instanceof FadeThroughDrawable) {
            ((FadeThroughDrawable) drawable).m76888a(1.0f);
        }
    }

    /* JADX INFO: renamed from: W */
    private void m77455W(Toolbar toolbar) {
        ActionMenuView actionMenuViewM77021b = ToolbarUtils.m77021b(toolbar);
        if (actionMenuViewM77021b != null) {
            for (int i3 = 0; i3 < actionMenuViewM77021b.getChildCount(); i3++) {
                View childAt = actionMenuViewM77021b.getChildAt(i3);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m77456Y() {
        Menu menu = this.f84202g.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (this.f84210o.getMenuResId() == -1 || !this.f84196a.m77425p()) {
            this.f84202g.setVisibility(8);
            return;
        }
        this.f84202g.mo1895x(this.f84210o.getMenuResId());
        m77455W(this.f84202g);
        this.f84202g.setVisibility(0);
    }

    /* JADX INFO: renamed from: b0 */
    private AnimatorSet m77459b0() {
        if (this.f84196a.m77423m()) {
            this.f84196a.m77421k();
        }
        AnimatorSet animatorSetM77436B = m77436B(false);
        animatorSetM77436B.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SearchViewAnimationHelper.this.f84198c.setVisibility(8);
                if (!SearchViewAnimationHelper.this.f84196a.m77423m()) {
                    SearchViewAnimationHelper.this.f84196a.m77421k();
                }
                SearchViewAnimationHelper.this.f84196a.setTransitionState(SearchView.TransitionState.HIDDEN);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SearchViewAnimationHelper.this.f84196a.setTransitionState(SearchView.TransitionState.HIDING);
            }
        });
        animatorSetM77436B.start();
        return animatorSetM77436B;
    }

    /* JADX INFO: renamed from: c0 */
    private AnimatorSet m77461c0() {
        if (this.f84196a.m77423m()) {
            this.f84196a.m77421k();
        }
        AnimatorSet animatorSetM77444J = m77444J(false);
        animatorSetM77444J.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SearchViewAnimationHelper.this.f84198c.setVisibility(8);
                if (!SearchViewAnimationHelper.this.f84196a.m77423m()) {
                    SearchViewAnimationHelper.this.f84196a.m77421k();
                }
                SearchViewAnimationHelper.this.f84196a.setTransitionState(SearchView.TransitionState.HIDDEN);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SearchViewAnimationHelper.this.f84196a.setTransitionState(SearchView.TransitionState.HIDING);
            }
        });
        animatorSetM77444J.start();
        return animatorSetM77444J;
    }

    /* JADX INFO: renamed from: d0 */
    private void m77463d0() {
        if (this.f84196a.m77423m()) {
            this.f84196a.m77428w();
        }
        this.f84196a.setTransitionState(SearchView.TransitionState.SHOWING);
        m77456Y();
        this.f84204i.setText(this.f84210o.getText());
        EditText editText = this.f84204i;
        editText.setSelection(editText.getText().length());
        this.f84198c.setVisibility(4);
        this.f84198c.post(new Runnable() { // from class: com.google.android.material.search.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f84227b.m77450Q();
            }
        });
    }

    /* JADX INFO: renamed from: e0 */
    private void m77465e0() {
        if (this.f84196a.m77423m()) {
            final SearchView searchView = this.f84196a;
            Objects.requireNonNull(searchView);
            searchView.postDelayed(new Runnable() { // from class: com.google.android.material.search.o
                @Override // java.lang.Runnable
                public final void run() {
                    searchView.m77428w();
                }
            }, 150L);
        }
        this.f84198c.setVisibility(4);
        this.f84198c.post(new Runnable() { // from class: com.google.android.material.search.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f84229b.m77451R();
            }
        });
    }

    /* JADX INFO: renamed from: j */
    private void m77470j(AnimatorSet animatorSet) {
        ActionMenuView actionMenuViewM77021b = ToolbarUtils.m77021b(this.f84201f);
        if (actionMenuViewM77021b == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m77437C(actionMenuViewM77021b), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.m76907k(actionMenuViewM77021b));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(m77439E(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(MultiViewUpdateListener.m76908l(actionMenuViewM77021b));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: k */
    private void m77471k(AnimatorSet animatorSet) {
        ImageButton imageButtonM77024e = ToolbarUtils.m77024e(this.f84201f);
        if (imageButtonM77024e == null) {
            return;
        }
        Drawable drawableM27198q = DrawableCompat.m27198q(imageButtonM77024e.getDrawable());
        if (!this.f84196a.m77424n()) {
            m77454V(drawableM27198q);
        } else {
            m77473m(animatorSet, drawableM27198q);
            m77474n(animatorSet, drawableM27198q);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m77472l(AnimatorSet animatorSet) {
        ImageButton imageButtonM77024e = ToolbarUtils.m77024e(this.f84201f);
        if (imageButtonM77024e == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m77438D(imageButtonM77024e), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.m76907k(imageButtonM77024e));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(m77439E(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(MultiViewUpdateListener.m76908l(imageButtonM77024e));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: m */
    private void m77473m(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof DrawerArrowDrawable) {
            final DrawerArrowDrawable drawerArrowDrawable = (DrawerArrowDrawable) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.l
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SearchViewAnimationHelper.m77447N(drawerArrowDrawable, valueAnimator);
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m77474n(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof FadeThroughDrawable) {
            final FadeThroughDrawable fadeThroughDrawable = (FadeThroughDrawable) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.m
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SearchViewAnimationHelper.m77448O(fadeThroughDrawable, valueAnimator);
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    /* JADX INFO: renamed from: q */
    private Animator m77475q(boolean z2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z2 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, AnimationUtils.f82172b));
        if (this.f84196a.m77425p()) {
            valueAnimatorOfFloat.addUpdateListener(new FadeThroughUpdateListener(ToolbarUtils.m77021b(this.f84202g), ToolbarUtils.m77021b(this.f84201f)));
        }
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: s */
    private AnimatorSet m77476s(boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        m77471k(animatorSet);
        animatorSet.setDuration(z2 ? 300L : 250L);
        animatorSet.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, AnimationUtils.f82172b));
        return animatorSet;
    }

    /* JADX INFO: renamed from: t */
    private AnimatorSet m77477t(boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        m77472l(animatorSet);
        m77470j(animatorSet);
        animatorSet.setDuration(z2 ? 300L : 250L);
        animatorSet.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, AnimationUtils.f82172b));
        return animatorSet;
    }

    /* JADX INFO: renamed from: u */
    private Animator m77478u(boolean z2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z2 ? 50L : 42L);
        valueAnimatorOfFloat.setStartDelay(z2 ? 250L : 0L);
        valueAnimatorOfFloat.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, AnimationUtils.f82171a));
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.m76901e(this.f84205j));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: v */
    private Animator m77479v(boolean z2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z2 ? 150L : 83L);
        valueAnimatorOfFloat.setStartDelay(z2 ? 75L : 0L);
        valueAnimatorOfFloat.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, AnimationUtils.f82171a));
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.m76901e(this.f84206k, this.f84207l));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: w */
    private Animator m77480w(boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m77479v(z2), m77482y(z2), m77481x(z2));
        return animatorSet;
    }

    /* JADX INFO: renamed from: x */
    private Animator m77481x(boolean z2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat.setDuration(z2 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, AnimationUtils.f82172b));
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.m76902f(this.f84207l));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: y */
    private Animator m77482y(boolean z2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.f84207l.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(z2 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(ReversableAnimatedValueInterpolator.m76976a(z2, AnimationUtils.f82172b));
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.m76908l(this.f84206k));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: z */
    private Animator m77483z(boolean z2) {
        return m77445K(z2, false, this.f84202g);
    }

    /* JADX INFO: renamed from: M */
    AnimatorSet m77484M() {
        return this.f84210o != null ? m77459b0() : m77461c0();
    }

    /* JADX INFO: renamed from: S */
    public BackEventCompat m77485S() {
        return this.f84208m.m77074c();
    }

    /* JADX INFO: renamed from: X */
    void m77486X(SearchBar searchBar) {
        this.f84210o = searchBar;
    }

    /* JADX INFO: renamed from: Z */
    void m77487Z() {
        if (this.f84210o != null) {
            m77463d0();
        } else {
            m77465e0();
        }
    }

    /* JADX INFO: renamed from: a0 */
    void m77488a0(BackEventCompat backEventCompat) {
        this.f84208m.m77108t(backEventCompat, this.f84210o);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: f0 */
    public void m77489f0(BackEventCompat backEventCompat) {
        if (backEventCompat.getProgress() <= 0.0f) {
            return;
        }
        MaterialMainContainerBackHelper materialMainContainerBackHelper = this.f84208m;
        SearchBar searchBar = this.f84210o;
        materialMainContainerBackHelper.m77110v(backEventCompat, searchBar, searchBar.getCornerSize());
        AnimatorSet animatorSet = this.f84209n;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (backEventCompat.getProgress() * this.f84209n.getDuration()));
            return;
        }
        if (this.f84196a.m77423m()) {
            this.f84196a.m77421k();
        }
        if (this.f84196a.m77424n()) {
            AnimatorSet animatorSetM77476s = m77476s(false);
            this.f84209n = animatorSetM77476s;
            animatorSetM77476s.start();
            this.f84209n.pause();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m77490o() {
        this.f84208m.m77102g(this.f84210o);
        AnimatorSet animatorSet = this.f84209n;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.f84209n = null;
    }

    /* JADX INFO: renamed from: p */
    public void m77491p() {
        this.f84208m.m77103j(m77484M().getTotalDuration(), this.f84210o);
        if (this.f84209n != null) {
            m77477t(false).start();
            this.f84209n.resume();
        }
        this.f84209n = null;
    }

    /* JADX INFO: renamed from: r */
    MaterialMainContainerBackHelper m77492r() {
        return this.f84208m;
    }
}
