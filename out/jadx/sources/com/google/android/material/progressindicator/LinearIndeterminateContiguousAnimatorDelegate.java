package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

/* JADX INFO: loaded from: classes.dex */
final class LinearIndeterminateContiguousAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {

    /* JADX INFO: renamed from: i */
    private static final Property f84055i = new Property<LinearIndeterminateContiguousAnimatorDelegate, Float>(Float.class, "animationFraction") { // from class: com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.2
        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate) {
            return Float.valueOf(linearIndeterminateContiguousAnimatorDelegate.m77310n());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate, Float f3) {
            linearIndeterminateContiguousAnimatorDelegate.m77315r(f3.floatValue());
        }
    };

    /* JADX INFO: renamed from: c */
    private ObjectAnimator f84056c;

    /* JADX INFO: renamed from: d */
    private FastOutSlowInInterpolator f84057d;

    /* JADX INFO: renamed from: e */
    private final BaseProgressIndicatorSpec f84058e;

    /* JADX INFO: renamed from: f */
    private int f84059f;

    /* JADX INFO: renamed from: g */
    private boolean f84060g;

    /* JADX INFO: renamed from: h */
    private float f84061h;

    public LinearIndeterminateContiguousAnimatorDelegate(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.f84059f = 1;
        this.f84058e = linearProgressIndicatorSpec;
        this.f84057d = new FastOutSlowInInterpolator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public float m77310n() {
        return this.f84061h;
    }

    /* JADX INFO: renamed from: o */
    private void m77311o() {
        if (this.f84056c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<LinearIndeterminateContiguousAnimatorDelegate, Float>) f84055i, 0.0f, 1.0f);
            this.f84056c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f84056c.setInterpolator(null);
            this.f84056c.setRepeatCount(-1);
            this.f84056c.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    super.onAnimationRepeat(animator);
                    LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate = LinearIndeterminateContiguousAnimatorDelegate.this;
                    linearIndeterminateContiguousAnimatorDelegate.f84059f = (linearIndeterminateContiguousAnimatorDelegate.f84059f + 1) % LinearIndeterminateContiguousAnimatorDelegate.this.f84058e.f83988c.length;
                    LinearIndeterminateContiguousAnimatorDelegate.this.f84060g = true;
                }
            });
        }
    }

    /* JADX INFO: renamed from: p */
    private void m77312p() {
        if (!this.f84060g || ((DrawingDelegate.ActiveIndicator) this.f84046b.get(1)).f84042b >= 1.0f) {
            return;
        }
        ((DrawingDelegate.ActiveIndicator) this.f84046b.get(2)).f84043c = ((DrawingDelegate.ActiveIndicator) this.f84046b.get(1)).f84043c;
        ((DrawingDelegate.ActiveIndicator) this.f84046b.get(1)).f84043c = ((DrawingDelegate.ActiveIndicator) this.f84046b.get(0)).f84043c;
        ((DrawingDelegate.ActiveIndicator) this.f84046b.get(0)).f84043c = this.f84058e.f83988c[this.f84059f];
        this.f84060g = false;
    }

    /* JADX INFO: renamed from: s */
    private void m77313s(int i3) {
        ((DrawingDelegate.ActiveIndicator) this.f84046b.get(0)).f84041a = 0.0f;
        float fM77296b = m77296b(i3, 0, 667);
        DrawingDelegate.ActiveIndicator activeIndicator = (DrawingDelegate.ActiveIndicator) this.f84046b.get(0);
        DrawingDelegate.ActiveIndicator activeIndicator2 = (DrawingDelegate.ActiveIndicator) this.f84046b.get(1);
        float interpolation = this.f84057d.getInterpolation(fM77296b);
        activeIndicator2.f84041a = interpolation;
        activeIndicator.f84042b = interpolation;
        DrawingDelegate.ActiveIndicator activeIndicator3 = (DrawingDelegate.ActiveIndicator) this.f84046b.get(1);
        DrawingDelegate.ActiveIndicator activeIndicator4 = (DrawingDelegate.ActiveIndicator) this.f84046b.get(2);
        float interpolation2 = this.f84057d.getInterpolation(fM77296b + 0.49925038f);
        activeIndicator4.f84041a = interpolation2;
        activeIndicator3.f84042b = interpolation2;
        ((DrawingDelegate.ActiveIndicator) this.f84046b.get(2)).f84042b = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: a */
    public void mo77254a() {
        ObjectAnimator objectAnimator = this.f84056c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: c */
    public void mo77255c() {
        m77314q();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: d */
    public void mo77256d(Animatable2Compat.AnimationCallback animationCallback) {
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: f */
    public void mo77257f() {
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: g */
    public void mo77258g() {
        m77311o();
        m77314q();
        this.f84056c.start();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: h */
    public void mo77259h() {
    }

    /* JADX INFO: renamed from: q */
    void m77314q() {
        this.f84060g = true;
        this.f84059f = 1;
        for (DrawingDelegate.ActiveIndicator activeIndicator : this.f84046b) {
            BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f84058e;
            activeIndicator.f84043c = baseProgressIndicatorSpec.f83988c[0];
            activeIndicator.f84044d = baseProgressIndicatorSpec.f83992g / 2;
        }
    }

    /* JADX INFO: renamed from: r */
    void m77315r(float f3) {
        this.f84061h = f3;
        m77313s((int) (f3 * 333.0f));
        m77312p();
        this.f84045a.invalidateSelf();
    }
}
