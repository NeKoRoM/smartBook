package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes10.dex */
public class Fade extends Visibility {

    /* JADX INFO: loaded from: classes7.dex */
    private static class FadeAnimatorListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        private final View f47710a;

        /* JADX INFO: renamed from: b */
        private boolean f47711b = false;

        FadeAnimatorListener(View view) {
            this.f47710a = view;
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: a */
        public void mo40863a(Transition transition) {
            this.f47710a.setTag(R.id.f47763h, null);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: c */
        public void mo40864c(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: d */
        public void mo40865d(Transition transition) {
            this.f47710a.setTag(R.id.f47763h, Float.valueOf(this.f47710a.getVisibility() == 0 ? ViewUtils.m41079b(this.f47710a) : 0.0f));
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo40866e(Transition transition, boolean z2) {
            AbstractC3455d.m41123a(this, transition, z2);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: f */
        public void mo40867f(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: g */
        public void mo40868g(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: h */
        public void mo40869h(Transition transition, boolean z2) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ViewUtils.m41083f(this.f47710a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z2) {
            if (this.f47711b) {
                this.f47710a.setLayerType(0, null);
            }
            if (z2) {
                return;
            }
            ViewUtils.m41083f(this.f47710a, 1.0f);
            ViewUtils.m41078a(this.f47710a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f47710a.hasOverlappingRendering() && this.f47710a.getLayerType() == 0) {
                this.f47711b = true;
                this.f47710a.setLayerType(2, null);
            }
        }
    }

    public Fade() {
    }

    public Fade(int i3) {
        m41113z0(i3);
    }

    /* JADX INFO: renamed from: A0 */
    private Animator m40911A0(View view, float f3, float f4) {
        if (f3 == f4) {
            return null;
        }
        ViewUtils.m41083f(view, f3);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) ViewUtils.f47899b, f4);
        FadeAnimatorListener fadeAnimatorListener = new FadeAnimatorListener(view);
        objectAnimatorOfFloat.addListener(fadeAnimatorListener);
        m40986F().mo40998a(fadeAnimatorListener);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: B0 */
    private static float m40912B0(TransitionValues transitionValues, float f3) {
        Float f4;
        return (transitionValues == null || (f4 = (Float) transitionValues.f47880a.get("android:fade:transitionAlpha")) == null) ? f3 : f4.floatValue();
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        super.mo40851m(transitionValues);
        Float fValueOf = (Float) transitionValues.f47881b.getTag(R.id.f47763h);
        if (fValueOf == null) {
            fValueOf = transitionValues.f47881b.getVisibility() == 0 ? Float.valueOf(ViewUtils.m41079b(transitionValues.f47881b)) : Float.valueOf(0.0f);
        }
        transitionValues.f47880a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: v0 */
    public Animator mo40909v0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ViewUtils.m41080c(view);
        return m40911A0(view, m40912B0(transitionValues, 0.0f), 1.0f);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: x0 */
    public Animator mo40910x0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ViewUtils.m41080c(view);
        Animator animatorM40911A0 = m40911A0(view, m40912B0(transitionValues, 1.0f), 0.0f);
        if (animatorM40911A0 == null) {
            ViewUtils.m41083f(view, m40912B0(transitionValues2, 1.0f));
        }
        return animatorM40911A0;
    }
}
