package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes13.dex */
public final class SlideDistanceProvider implements VisibilityAnimatorProvider {

    /* JADX INFO: renamed from: a */
    private int f85330a;

    /* JADX INFO: renamed from: b */
    private int f85331b;

    /* JADX INFO: loaded from: classes7.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface GravityFlag {
    }

    /* JADX INFO: renamed from: c */
    private static Animator m78770c(View view, View view2, int i3, int i4) {
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i3 == 3) {
            return m78772e(view2, i4 + translationX, translationX, translationX);
        }
        if (i3 == 5) {
            return m78772e(view2, translationX - i4, translationX, translationX);
        }
        if (i3 == 48) {
            return m78773f(view2, translationY - i4, translationY, translationY);
        }
        if (i3 == 80) {
            return m78773f(view2, i4 + translationY, translationY, translationY);
        }
        if (i3 == 8388611) {
            return m78772e(view2, m78775h(view) ? i4 + translationX : translationX - i4, translationX, translationX);
        }
        if (i3 == 8388613) {
            return m78772e(view2, m78775h(view) ? translationX - i4 : i4 + translationX, translationX, translationX);
        }
        throw new IllegalArgumentException("Invalid slide direction: " + i3);
    }

    /* JADX INFO: renamed from: d */
    private static Animator m78771d(View view, View view2, int i3, int i4) {
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i3 == 3) {
            return m78772e(view2, translationX, translationX - i4, translationX);
        }
        if (i3 == 5) {
            return m78772e(view2, translationX, i4 + translationX, translationX);
        }
        if (i3 == 48) {
            return m78773f(view2, translationY, i4 + translationY, translationY);
        }
        if (i3 == 80) {
            return m78773f(view2, translationY, translationY - i4, translationY);
        }
        if (i3 == 8388611) {
            return m78772e(view2, translationX, m78775h(view) ? translationX - i4 : i4 + translationX, translationX);
        }
        if (i3 == 8388613) {
            return m78772e(view2, translationX, m78775h(view) ? i4 + translationX : translationX - i4, translationX);
        }
        throw new IllegalArgumentException("Invalid slide direction: " + i3);
    }

    /* JADX INFO: renamed from: e */
    private static Animator m78772e(final View view, float f3, float f4, final float f5) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f3, f4));
        objectAnimatorOfPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transition.SlideDistanceProvider.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setTranslationX(f5);
            }
        });
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: renamed from: f */
    private static Animator m78773f(final View view, float f3, float f4, final float f5) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f3, f4));
        objectAnimatorOfPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transition.SlideDistanceProvider.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setTranslationY(f5);
            }
        });
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: renamed from: g */
    private int m78774g(Context context) {
        int i3 = this.f85331b;
        return i3 != -1 ? i3 : context.getResources().getDimensionPixelSize(R.dimen.f81330N0);
    }

    /* JADX INFO: renamed from: h */
    private static boolean m78775h(View view) {
        return ViewCompat.m27870F(view) == 1;
    }

    @Override // com.google.android.material.transition.VisibilityAnimatorProvider
    /* JADX INFO: renamed from: a */
    public Animator mo78715a(ViewGroup viewGroup, View view) {
        return m78771d(viewGroup, view, this.f85330a, m78774g(view.getContext()));
    }

    @Override // com.google.android.material.transition.VisibilityAnimatorProvider
    /* JADX INFO: renamed from: b */
    public Animator mo78716b(ViewGroup viewGroup, View view) {
        return m78770c(viewGroup, view, this.f85330a, m78774g(view.getContext()));
    }
}
