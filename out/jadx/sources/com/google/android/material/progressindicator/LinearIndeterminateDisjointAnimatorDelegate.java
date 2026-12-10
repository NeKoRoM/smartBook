package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.core.math.MathUtils;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat;
import com.google.android.material.R;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
final class LinearIndeterminateDisjointAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {

    /* JADX INFO: renamed from: k */
    private static final int[] f84063k = {533, 567, 850, 750};

    /* JADX INFO: renamed from: l */
    private static final int[] f84064l = {1267, 1000, 333, 0};

    /* JADX INFO: renamed from: m */
    private static final Property f84065m = new Property<LinearIndeterminateDisjointAnimatorDelegate, Float>(Float.class, "animationFraction") { // from class: com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.3
        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate) {
            return Float.valueOf(linearIndeterminateDisjointAnimatorDelegate.m77323n());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate, Float f3) {
            linearIndeterminateDisjointAnimatorDelegate.m77328r(f3.floatValue());
        }
    };

    /* JADX INFO: renamed from: c */
    private ObjectAnimator f84066c;

    /* JADX INFO: renamed from: d */
    private ObjectAnimator f84067d;

    /* JADX INFO: renamed from: e */
    private final Interpolator[] f84068e;

    /* JADX INFO: renamed from: f */
    private final BaseProgressIndicatorSpec f84069f;

    /* JADX INFO: renamed from: g */
    private int f84070g;

    /* JADX INFO: renamed from: h */
    private boolean f84071h;

    /* JADX INFO: renamed from: i */
    private float f84072i;

    /* JADX INFO: renamed from: j */
    Animatable2Compat.AnimationCallback f84073j;

    public LinearIndeterminateDisjointAnimatorDelegate(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(2);
        this.f84070g = 0;
        this.f84073j = null;
        this.f84069f = linearProgressIndicatorSpec;
        this.f84068e = new Interpolator[]{AnimationUtilsCompat.m41147a(context, R.anim.f81152a), AnimationUtilsCompat.m41147a(context, R.anim.f81153b), AnimationUtilsCompat.m41147a(context, R.anim.f81154c), AnimationUtilsCompat.m41147a(context, R.anim.f81155d)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public float m77323n() {
        return this.f84072i;
    }

    /* JADX INFO: renamed from: o */
    private void m77324o() {
        if (this.f84066c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<LinearIndeterminateDisjointAnimatorDelegate, Float>) f84065m, 0.0f, 1.0f);
            this.f84066c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f84066c.setInterpolator(null);
            this.f84066c.setRepeatCount(-1);
            this.f84066c.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    super.onAnimationRepeat(animator);
                    LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate = LinearIndeterminateDisjointAnimatorDelegate.this;
                    linearIndeterminateDisjointAnimatorDelegate.f84070g = (linearIndeterminateDisjointAnimatorDelegate.f84070g + 1) % LinearIndeterminateDisjointAnimatorDelegate.this.f84069f.f83988c.length;
                    LinearIndeterminateDisjointAnimatorDelegate.this.f84071h = true;
                }
            });
        }
        if (this.f84067d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<LinearIndeterminateDisjointAnimatorDelegate, Float>) f84065m, 1.0f);
            this.f84067d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f84067d.setInterpolator(null);
            this.f84067d.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    LinearIndeterminateDisjointAnimatorDelegate.this.mo77254a();
                    LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate = LinearIndeterminateDisjointAnimatorDelegate.this;
                    Animatable2Compat.AnimationCallback animationCallback = linearIndeterminateDisjointAnimatorDelegate.f84073j;
                    if (animationCallback != null) {
                        animationCallback.mo41135b(linearIndeterminateDisjointAnimatorDelegate.f84045a);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: p */
    private void m77325p() {
        if (this.f84071h) {
            Iterator it = this.f84046b.iterator();
            while (it.hasNext()) {
                ((DrawingDelegate.ActiveIndicator) it.next()).f84043c = this.f84069f.f83988c[this.f84070g];
            }
            this.f84071h = false;
        }
    }

    /* JADX INFO: renamed from: s */
    private void m77326s(int i3) {
        for (int i4 = 0; i4 < this.f84046b.size(); i4++) {
            DrawingDelegate.ActiveIndicator activeIndicator = (DrawingDelegate.ActiveIndicator) this.f84046b.get(i4);
            int[] iArr = f84064l;
            int i5 = i4 * 2;
            int i6 = iArr[i5];
            int[] iArr2 = f84063k;
            activeIndicator.f84041a = MathUtils.m27401a(this.f84068e[i5].getInterpolation(m77296b(i3, i6, iArr2[i5])), 0.0f, 1.0f);
            int i7 = i5 + 1;
            activeIndicator.f84042b = MathUtils.m27401a(this.f84068e[i7].getInterpolation(m77296b(i3, iArr[i7], iArr2[i7])), 0.0f, 1.0f);
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: a */
    public void mo77254a() {
        ObjectAnimator objectAnimator = this.f84066c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: c */
    public void mo77255c() {
        m77327q();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: d */
    public void mo77256d(Animatable2Compat.AnimationCallback animationCallback) {
        this.f84073j = animationCallback;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: f */
    public void mo77257f() {
        ObjectAnimator objectAnimator = this.f84067d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        mo77254a();
        if (this.f84045a.isVisible()) {
            this.f84067d.setFloatValues(this.f84072i, 1.0f);
            this.f84067d.setDuration((long) ((1.0f - this.f84072i) * 1800.0f));
            this.f84067d.start();
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: g */
    public void mo77258g() {
        m77324o();
        m77327q();
        this.f84066c.start();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* JADX INFO: renamed from: h */
    public void mo77259h() {
        this.f84073j = null;
    }

    /* JADX INFO: renamed from: q */
    void m77327q() {
        this.f84070g = 0;
        Iterator it = this.f84046b.iterator();
        while (it.hasNext()) {
            ((DrawingDelegate.ActiveIndicator) it.next()).f84043c = this.f84069f.f83988c[0];
        }
    }

    /* JADX INFO: renamed from: r */
    void m77328r(float f3) {
        this.f84072i = f3;
        m77326s((int) (f3 * 1800.0f));
        m77325p();
        this.f84045a.invalidateSelf();
    }
}
