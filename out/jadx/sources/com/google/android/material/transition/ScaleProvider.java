package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public final class ScaleProvider implements VisibilityAnimatorProvider {

    /* JADX INFO: renamed from: a */
    private float f85321a;

    /* JADX INFO: renamed from: b */
    private float f85322b;

    /* JADX INFO: renamed from: c */
    private float f85323c;

    /* JADX INFO: renamed from: d */
    private float f85324d;

    /* JADX INFO: renamed from: e */
    private boolean f85325e;

    /* JADX INFO: renamed from: f */
    private boolean f85326f;

    /* JADX INFO: renamed from: c */
    private static Animator m78769c(final View view, float f3, float f4) {
        final float scaleX = view.getScaleX();
        final float scaleY = view.getScaleY();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, scaleX * f3, scaleX * f4), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f3 * scaleY, f4 * scaleY));
        objectAnimatorOfPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transition.ScaleProvider.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setScaleX(scaleX);
                view.setScaleY(scaleY);
            }
        });
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // com.google.android.material.transition.VisibilityAnimatorProvider
    /* JADX INFO: renamed from: a */
    public Animator mo78715a(ViewGroup viewGroup, View view) {
        if (this.f85326f) {
            return this.f85325e ? m78769c(view, this.f85321a, this.f85322b) : m78769c(view, this.f85324d, this.f85323c);
        }
        return null;
    }

    @Override // com.google.android.material.transition.VisibilityAnimatorProvider
    /* JADX INFO: renamed from: b */
    public Animator mo78716b(ViewGroup viewGroup, View view) {
        return this.f85325e ? m78769c(view, this.f85323c, this.f85324d) : m78769c(view, this.f85322b, this.f85321a);
    }
}
