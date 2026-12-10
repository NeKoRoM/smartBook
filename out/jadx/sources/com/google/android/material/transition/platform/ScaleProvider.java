package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
public final class ScaleProvider implements VisibilityAnimatorProvider {

    /* JADX INFO: renamed from: a */
    private float f85486a;

    /* JADX INFO: renamed from: b */
    private float f85487b;

    /* JADX INFO: renamed from: c */
    private float f85488c;

    /* JADX INFO: renamed from: d */
    private float f85489d;

    /* JADX INFO: renamed from: e */
    private boolean f85490e;

    /* JADX INFO: renamed from: f */
    private boolean f85491f;

    /* JADX INFO: renamed from: c */
    private static Animator m78871c(final View view, float f3, float f4) {
        final float scaleX = view.getScaleX();
        final float scaleY = view.getScaleY();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, scaleX * f3, scaleX * f4), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f3 * scaleY, f4 * scaleY));
        objectAnimatorOfPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transition.platform.ScaleProvider.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setScaleX(scaleX);
                view.setScaleY(scaleY);
            }
        });
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    /* JADX INFO: renamed from: a */
    public Animator mo78805a(ViewGroup viewGroup, View view) {
        if (this.f85491f) {
            return this.f85490e ? m78871c(view, this.f85486a, this.f85487b) : m78871c(view, this.f85489d, this.f85488c);
        }
        return null;
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    /* JADX INFO: renamed from: b */
    public Animator mo78806b(ViewGroup viewGroup, View view) {
        return this.f85490e ? m78871c(view, this.f85488c, this.f85489d) : m78871c(view, this.f85487b, this.f85486a);
    }
}
