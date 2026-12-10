package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class DrawableWithAnimatedVisibilityChange extends Drawable implements Animatable2Compat {

    /* JADX INFO: renamed from: q */
    private static final Property f84023q = new Property<DrawableWithAnimatedVisibilityChange, Float>(Float.class, "growFraction") { // from class: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.3
        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange) {
            return Float.valueOf(drawableWithAnimatedVisibilityChange.m77291h());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange, Float f3) {
            drawableWithAnimatedVisibilityChange.m77292n(f3.floatValue());
        }
    };

    /* JADX INFO: renamed from: b */
    final Context f84024b;

    /* JADX INFO: renamed from: c */
    final BaseProgressIndicatorSpec f84025c;

    /* JADX INFO: renamed from: d */
    AnimatorDurationScaleProvider f84026d;

    /* JADX INFO: renamed from: f */
    private ValueAnimator f84027f;

    /* JADX INFO: renamed from: g */
    private ValueAnimator f84028g;

    /* JADX INFO: renamed from: h */
    private boolean f84029h;

    /* JADX INFO: renamed from: i */
    private boolean f84030i;

    /* JADX INFO: renamed from: j */
    private float f84031j;

    /* JADX INFO: renamed from: k */
    private List f84032k;

    /* JADX INFO: renamed from: l */
    private Animatable2Compat.AnimationCallback f84033l;

    /* JADX INFO: renamed from: m */
    private boolean f84034m;

    /* JADX INFO: renamed from: n */
    private float f84035n;

    /* JADX INFO: renamed from: o */
    final Paint f84036o;

    /* JADX INFO: renamed from: p */
    private int f84037p;

    /* JADX INFO: renamed from: d */
    private void m77284d(ValueAnimator... valueAnimatorArr) {
        boolean z2 = this.f84034m;
        this.f84034m = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.f84034m = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m77285e() {
        Animatable2Compat.AnimationCallback animationCallback = this.f84033l;
        if (animationCallback != null) {
            animationCallback.mo41135b(this);
        }
        List list = this.f84032k;
        if (list == null || this.f84034m) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Animatable2Compat.AnimationCallback) it.next()).mo41135b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m77286f() {
        Animatable2Compat.AnimationCallback animationCallback = this.f84033l;
        if (animationCallback != null) {
            animationCallback.mo41136c(this);
        }
        List list = this.f84032k;
        if (list == null || this.f84034m) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Animatable2Compat.AnimationCallback) it.next()).mo41136c(this);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m77287g(ValueAnimator... valueAnimatorArr) {
        boolean z2 = this.f84034m;
        this.f84034m = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f84034m = z2;
    }

    /* JADX INFO: renamed from: l */
    private void m77288l() {
        if (this.f84027f == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<DrawableWithAnimatedVisibilityChange, Float>) f84023q, 0.0f, 1.0f);
            this.f84027f = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f84027f.setInterpolator(AnimationUtils.f82172b);
            m77290p(this.f84027f);
        }
        if (this.f84028g == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<DrawableWithAnimatedVisibilityChange, Float>) f84023q, 1.0f, 0.0f);
            this.f84028g = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f84028g.setInterpolator(AnimationUtils.f82172b);
            m77289o(this.f84028g);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m77289o(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f84028g;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.f84028g = valueAnimator;
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                DrawableWithAnimatedVisibilityChange.super.setVisible(false, false);
                DrawableWithAnimatedVisibilityChange.this.m77285e();
            }
        });
    }

    /* JADX INFO: renamed from: p */
    private void m77290p(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f84027f;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.f84027f = valueAnimator;
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                DrawableWithAnimatedVisibilityChange.this.m77286f();
            }
        });
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f84037p;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h */
    float m77291h() {
        if (this.f84025c.m77230b() || this.f84025c.m77229a()) {
            return (this.f84030i || this.f84029h) ? this.f84031j : this.f84035n;
        }
        return 1.0f;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo77270i() {
        return mo77274q(false, false, false);
    }

    public boolean isRunning() {
        return mo77272k() || mo77271j();
    }

    /* JADX INFO: renamed from: j */
    public boolean mo77271j() {
        ValueAnimator valueAnimator = this.f84028g;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f84030i;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo77272k() {
        ValueAnimator valueAnimator = this.f84027f;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f84029h;
    }

    /* JADX INFO: renamed from: m */
    public void mo77273m(Animatable2Compat.AnimationCallback animationCallback) {
        if (this.f84032k == null) {
            this.f84032k = new ArrayList();
        }
        if (this.f84032k.contains(animationCallback)) {
            return;
        }
        this.f84032k.add(animationCallback);
    }

    /* JADX INFO: renamed from: n */
    void m77292n(float f3) {
        if (this.f84035n != f3) {
            this.f84035n = f3;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: q */
    public boolean mo77274q(boolean z2, boolean z3, boolean z4) {
        return mo77275r(z2, z3, z4 && this.f84026d.m77212a(this.f84024b.getContentResolver()) > 0.0f);
    }

    /* JADX INFO: renamed from: r */
    boolean mo77275r(boolean z2, boolean z3, boolean z4) {
        m77288l();
        if (!isVisible() && !z2) {
            return false;
        }
        ValueAnimator valueAnimator = z2 ? this.f84027f : this.f84028g;
        ValueAnimator valueAnimator2 = z2 ? this.f84028g : this.f84027f;
        if (!z4) {
            if (valueAnimator2.isRunning()) {
                m77284d(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                m77287g(valueAnimator);
            }
            return super.setVisible(z2, false);
        }
        if (valueAnimator.isRunning()) {
            return false;
        }
        boolean z5 = !z2 || super.setVisible(z2, false);
        if (!(z2 ? this.f84025c.m77230b() : this.f84025c.m77229a())) {
            m77287g(valueAnimator);
            return z5;
        }
        if (z3 || !valueAnimator.isPaused()) {
            valueAnimator.start();
        } else {
            valueAnimator.resume();
        }
        return z5;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo77276s(Animatable2Compat.AnimationCallback animationCallback) {
        List list = this.f84032k;
        if (list == null || !list.contains(animationCallback)) {
            return false;
        }
        this.f84032k.remove(animationCallback);
        if (!this.f84032k.isEmpty()) {
            return true;
        }
        this.f84032k = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f84037p = i3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f84036o.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        return mo77274q(z2, z3, true);
    }

    public void start() {
        mo77275r(true, true, false);
    }

    public void stop() {
        mo77275r(false, true, false);
    }
}
