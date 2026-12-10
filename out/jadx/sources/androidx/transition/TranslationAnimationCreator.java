package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: classes12.dex */
class TranslationAnimationCreator {

    /* JADX INFO: loaded from: classes4.dex */
    private static class TransitionPositionListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        private final View f47887a;

        /* JADX INFO: renamed from: b */
        private final View f47888b;

        /* JADX INFO: renamed from: c */
        private int[] f47889c;

        /* JADX INFO: renamed from: d */
        private float f47890d;

        /* JADX INFO: renamed from: e */
        private float f47891e;

        /* JADX INFO: renamed from: f */
        private final float f47892f;

        /* JADX INFO: renamed from: g */
        private final float f47893g;

        /* JADX INFO: renamed from: h */
        private boolean f47894h;

        TransitionPositionListener(View view, View view2, float f3, float f4) {
            this.f47888b = view;
            this.f47887a = view2;
            this.f47892f = f3;
            this.f47893g = f4;
            int[] iArr = (int[]) view2.getTag(R.id.f47764i);
            this.f47889c = iArr;
            if (iArr != null) {
                view2.setTag(R.id.f47764i, null);
            }
        }

        /* JADX INFO: renamed from: b */
        private void m41072b() {
            if (this.f47889c == null) {
                this.f47889c = new int[2];
            }
            this.f47888b.getLocationOnScreen(this.f47889c);
            this.f47887a.setTag(R.id.f47764i, this.f47889c);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: a */
        public void mo40863a(Transition transition) {
            this.f47888b.setTranslationX(this.f47890d);
            this.f47888b.setTranslationY(this.f47891e);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: c */
        public void mo40864c(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: d */
        public void mo40865d(Transition transition) {
            m41072b();
            this.f47890d = this.f47888b.getTranslationX();
            this.f47891e = this.f47888b.getTranslationY();
            this.f47888b.setTranslationX(this.f47892f);
            this.f47888b.setTranslationY(this.f47893g);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: e */
        public void mo40866e(Transition transition, boolean z2) {
            if (this.f47894h) {
                return;
            }
            this.f47887a.setTag(R.id.f47764i, null);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: f */
        public void mo40867f(Transition transition) {
            mo40866e(transition, false);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: g */
        public void mo40868g(Transition transition) {
            this.f47894h = true;
            this.f47888b.setTranslationX(this.f47892f);
            this.f47888b.setTranslationY(this.f47893g);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo40869h(Transition transition, boolean z2) {
            AbstractC3455d.m41124b(this, transition, z2);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f47894h = true;
            this.f47888b.setTranslationX(this.f47892f);
            this.f47888b.setTranslationY(this.f47893g);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z2) {
            if (z2) {
                return;
            }
            this.f47888b.setTranslationX(this.f47892f);
            this.f47888b.setTranslationY(this.f47893g);
        }
    }

    /* JADX INFO: renamed from: a */
    static Animator m41071a(View view, TransitionValues transitionValues, int i3, int i4, float f3, float f4, float f5, float f6, TimeInterpolator timeInterpolator, Transition transition) {
        float f7;
        float f8;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) transitionValues.f47881b.getTag(R.id.f47764i);
        if (iArr != null) {
            f7 = (iArr[0] - i3) + translationX;
            f8 = (iArr[1] - i4) + translationY;
        } else {
            f7 = f3;
            f8 = f4;
        }
        view.setTranslationX(f7);
        view.setTranslationY(f8);
        if (f7 == f5 && f8 == f6) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f7, f5), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f8, f6));
        TransitionPositionListener transitionPositionListener = new TransitionPositionListener(view, transitionValues.f47881b, translationX, translationY);
        transition.mo40998a(transitionPositionListener);
        objectAnimatorOfPropertyValuesHolder.addListener(transitionPositionListener);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }
}
