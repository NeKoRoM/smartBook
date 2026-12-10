package com.bytedance.adsdk.p085Sg.p091vc;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public abstract class YFl extends ValueAnimator {
    private final Set<ValueAnimator.AnimatorUpdateListener> YFl = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: Sg */
    private final Set<Animator.AnimatorListener> f63354Sg = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: tN */
    private final Set<Animator.AnimatorPauseListener> f63355tN = new CopyOnWriteArraySet();

    void AlY() {
        Iterator<Animator.AnimatorPauseListener> it = this.f63355tN.iterator();
        while (it.hasNext()) {
            it.next().onAnimationPause(this);
        }
    }

    /* JADX INFO: renamed from: Sg */
    void mo56406Sg() {
        Iterator<Animator.AnimatorListener> it = this.f63354Sg.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
    }

    /* JADX INFO: renamed from: Sg */
    void m56407Sg(boolean z2) {
        for (Animator.AnimatorListener animatorListener : this.f63354Sg) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationEnd(this, z2);
            } else {
                animatorListener.onAnimationEnd(this);
            }
        }
    }

    void YFl() {
        Iterator<Animator.AnimatorListener> it = this.f63354Sg.iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(this);
        }
    }

    void YFl(boolean z2) {
        for (Animator.AnimatorListener animatorListener : this.f63354Sg) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationStart(this, z2);
            } else {
                animatorListener.onAnimationStart(this);
            }
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.f63354Sg.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f63355tN.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.YFl.add(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.f63354Sg.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.YFl.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.f63354Sg.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f63355tN.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.YFl.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j3) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j3) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    /* JADX INFO: renamed from: tN */
    void m56408tN() {
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.YFl.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }

    /* JADX INFO: renamed from: wN */
    void m56409wN() {
        Iterator<Animator.AnimatorPauseListener> it = this.f63355tN.iterator();
        while (it.hasNext()) {
            it.next().onAnimationResume(this);
        }
    }
}
