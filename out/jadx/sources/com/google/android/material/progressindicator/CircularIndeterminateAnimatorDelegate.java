package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.animation.ArgbEvaluatorCompat;

/* JADX INFO: loaded from: classes4.dex */
final class CircularIndeterminateAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {

    /* JADX INFO: renamed from: k */
    private static final int[] f83998k = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: l */
    private static final int[] f83999l = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: m */
    private static final int[] f84000m = {1000, 2350, 3700, 5050};

    /* JADX INFO: renamed from: n */
    private static final Property f84001n;

    /* JADX INFO: renamed from: o */
    private static final Property f84002o;

    /* JADX INFO: renamed from: c */
    private ObjectAnimator f84003c;

    /* JADX INFO: renamed from: d */
    private ObjectAnimator f84004d;

    /* JADX INFO: renamed from: e */
    private final FastOutSlowInInterpolator f84005e;

    /* JADX INFO: renamed from: f */
    private final BaseProgressIndicatorSpec f84006f;

    /* JADX INFO: renamed from: g */
    private int f84007g;

    /* JADX INFO: renamed from: h */
    private float f84008h;

    /* JADX INFO: renamed from: i */
    private float f84009i;

    /* JADX INFO: renamed from: j */
    Animatable2Compat.AnimationCallback f84010j;

    static {
        Class<Float> cls = Float.class;
        f84001n = new Property<CircularIndeterminateAnimatorDelegate, Float>(cls, "animationFraction") { // from class: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.3
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate) {
                return Float.valueOf(circularIndeterminateAnimatorDelegate.m77248o());
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate, Float f3) {
                circularIndeterminateAnimatorDelegate.m77261t(f3.floatValue());
            }
        };
        f84002o = new Property<CircularIndeterminateAnimatorDelegate, Float>(cls, "completeEndFraction") { // from class: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.4
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate) {
                return Float.valueOf(circularIndeterminateAnimatorDelegate.m77249p());
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate, Float f3) {
                circularIndeterminateAnimatorDelegate.m77252u(f3.floatValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public float m77248o() {
        return this.f84008h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public float m77249p() {
        return this.f84009i;
    }

    /* JADX INFO: renamed from: q */
    private void m77250q() {
        if (this.f84003c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<CircularIndeterminateAnimatorDelegate, Float>) f84001n, 0.0f, 1.0f);
            this.f84003c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.f84003c.setInterpolator(null);
            this.f84003c.setRepeatCount(-1);
            this.f84003c.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    super.onAnimationRepeat(animator);
                    CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate = CircularIndeterminateAnimatorDelegate.this;
                    circularIndeterminateAnimatorDelegate.f84007g = (circularIndeterminateAnimatorDelegate.f84007g + 4) % CircularIndeterminateAnimatorDelegate.this.f84006f.f83988c.length;
                }
            });
        }
        if (this.f84004d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<CircularIndeterminateAnimatorDelegate, Float>) f84002o, 0.0f, 1.0f);
            this.f84004d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.f84004d.setInterpolator(this.f84005e);
            this.f84004d.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    CircularIndeterminateAnimatorDelegate.this.mo77254a();
                    CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate = CircularIndeterminateAnimatorDelegate.this;
                    Animatable2Compat.AnimationCallback animationCallback = circularIndeterminateAnimatorDelegate.f84010j;
                    if (animationCallback != null) {
                        animationCallback.mo41135b(circularIndeterminateAnimatorDelegate.f84045a);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: r */
    private void m77251r(int i3) {
        for (int i4 = 0; i4 < 4; i4++) {
            float fM77296b = m77296b(i3, f84000m[i4], 333);
            if (fM77296b >= 0.0f && fM77296b <= 1.0f) {
                int i5 = i4 + this.f84007g;
                int[] iArr = this.f84006f.f83988c;
                int length = i5 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                int i6 = iArr[length];
                int i7 = iArr[length2];
                float interpolation = this.f84005e.getInterpolation(fM77296b);
                ((DrawingDelegate.ActiveIndicator) this.f84046b.get(0)).f84043c = ArgbEvaluatorCompat.m74725b().evaluate(interpolation, Integer.valueOf(i6), Integer.valueOf(i7)).intValue();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m77252u(float f3) {
        this.f84009i = f3;
    }

    /* JADX INFO: renamed from: v */
    private void m77253v(int i3) {
        DrawingDelegate.ActiveIndicator activeIndicator = (DrawingDelegate.ActiveIndicator) this.f84046b.get(0);
        float f3 = this.f84008h;
        activeIndicator.f84041a = (f3 * 1520.0f) - 20.0f;
        activeIndicator.f84042b = f3 * 1520.0f;
        for (int i4 = 0; i4 < 4; i4++) {
            activeIndicator.f84042b += this.f84005e.getInterpolation(m77296b(i3, f83998k[i4], 667)) * 250.0f;
            activeIndicator.f84041a += this.f84005e.getInterpolation(m77296b(i3, f83999l[i4], 667)) * 250.0f;
        }
        float f4 = activeIndicator.f84041a;
        float f5 = activeIndicator.f84042b;
        activeIndicator.f84041a = (f4 + ((f5 - f4) * this.f84009i)) / 360.0f;
        activeIndicator.f84042b = f5 / 360.0f;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: a */
    void mo77254a() {
        ObjectAnimator objectAnimator = this.f84003c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: c */
    public void mo77255c() {
        m77260s();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: d */
    public void mo77256d(Animatable2Compat.AnimationCallback animationCallback) {
        this.f84010j = animationCallback;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: f */
    void mo77257f() {
        ObjectAnimator objectAnimator = this.f84004d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f84045a.isVisible()) {
            this.f84004d.start();
        } else {
            mo77254a();
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: g */
    void mo77258g() {
        m77250q();
        m77260s();
        this.f84003c.start();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: h */
    public void mo77259h() {
        this.f84010j = null;
    }

    /* JADX INFO: renamed from: s */
    void m77260s() {
        this.f84007g = 0;
        ((DrawingDelegate.ActiveIndicator) this.f84046b.get(0)).f84043c = this.f84006f.f83988c[0];
        this.f84009i = 0.0f;
    }

    /* JADX INFO: renamed from: t */
    void m77261t(float f3) {
        this.f84008h = f3;
        int i3 = (int) (f3 * 5400.0f);
        m77253v(i3);
        m77251r(i3);
        this.f84045a.invalidateSelf();
    }
}
