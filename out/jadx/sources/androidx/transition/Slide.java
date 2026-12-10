package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes10.dex */
public class Slide extends Visibility {

    /* JADX INFO: renamed from: V */
    private static final TimeInterpolator f47775V = new DecelerateInterpolator();

    /* JADX INFO: renamed from: W */
    private static final TimeInterpolator f47776W = new AccelerateInterpolator();

    /* JADX INFO: renamed from: X */
    private static final CalculateSlide f47777X = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.1
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: b */
        public float mo40966b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* JADX INFO: renamed from: Y */
    private static final CalculateSlide f47778Y = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.2
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: b */
        public float mo40966b(ViewGroup viewGroup, View view) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* JADX INFO: renamed from: Z */
    private static final CalculateSlide f47779Z = new CalculateSlideVertical() { // from class: androidx.transition.Slide.3
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: a */
        public float mo40967a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };

    /* JADX INFO: renamed from: a0 */
    private static final CalculateSlide f47780a0 = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.4
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: b */
        public float mo40966b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* JADX INFO: renamed from: b0 */
    private static final CalculateSlide f47781b0 = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.5
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: b */
        public float mo40966b(ViewGroup viewGroup, View view) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* JADX INFO: renamed from: c0 */
    private static final CalculateSlide f47782c0 = new CalculateSlideVertical() { // from class: androidx.transition.Slide.6
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: a */
        public float mo40967a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    /* JADX INFO: renamed from: U */
    private CalculateSlide f47783U;

    private interface CalculateSlide {
        /* JADX INFO: renamed from: a */
        float mo40967a(ViewGroup viewGroup, View view);

        /* JADX INFO: renamed from: b */
        float mo40966b(ViewGroup viewGroup, View view);
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static abstract class CalculateSlideHorizontal implements CalculateSlide {
        private CalculateSlideHorizontal() {
        }

        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: a */
        public float mo40967a(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static abstract class CalculateSlideVertical implements CalculateSlide {
        private CalculateSlideVertical() {
        }

        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: b */
        public float mo40966b(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface GravityFlag {
    }

    /* JADX INFO: renamed from: s0 */
    private void m40965s0(TransitionValues transitionValues) {
        int[] iArr = new int[2];
        transitionValues.f47881b.getLocationOnScreen(iArr);
        transitionValues.f47880a.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        super.mo40850h(transitionValues);
        m40965s0(transitionValues);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        super.mo40851m(transitionValues);
        m40965s0(transitionValues);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: v0 */
    public Animator mo40909v0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues2 == null) {
            return null;
        }
        int[] iArr = (int[]) transitionValues2.f47880a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return TranslationAnimationCreator.m41071a(view, transitionValues2, iArr[0], iArr[1], this.f47783U.mo40966b(viewGroup, view), this.f47783U.mo40967a(viewGroup, view), translationX, translationY, f47775V, this);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: x0 */
    public Animator mo40910x0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null) {
            return null;
        }
        int[] iArr = (int[]) transitionValues.f47880a.get("android:slide:screenPosition");
        return TranslationAnimationCreator.m41071a(view, transitionValues, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f47783U.mo40966b(viewGroup, view), this.f47783U.mo40967a(viewGroup, view), f47776W, this);
    }
}
