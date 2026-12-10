package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes6.dex */
public class MotionTiming {

    /* JADX INFO: renamed from: a */
    private long f82186a;

    /* JADX INFO: renamed from: b */
    private long f82187b;

    /* JADX INFO: renamed from: c */
    private TimeInterpolator f82188c;

    /* JADX INFO: renamed from: d */
    private int f82189d;

    /* JADX INFO: renamed from: e */
    private int f82190e;

    public MotionTiming(long j3, long j4) {
        this.f82188c = null;
        this.f82189d = 0;
        this.f82190e = 1;
        this.f82186a = j3;
        this.f82187b = j4;
    }

    public MotionTiming(long j3, long j4, TimeInterpolator timeInterpolator) {
        this.f82189d = 0;
        this.f82190e = 1;
        this.f82186a = j3;
        this.f82187b = j4;
        this.f82188c = timeInterpolator;
    }

    /* JADX INFO: renamed from: b */
    static MotionTiming m74747b(ValueAnimator valueAnimator) {
        MotionTiming motionTiming = new MotionTiming(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m74748f(valueAnimator));
        motionTiming.f82189d = valueAnimator.getRepeatCount();
        motionTiming.f82190e = valueAnimator.getRepeatMode();
        return motionTiming;
    }

    /* JADX INFO: renamed from: f */
    private static TimeInterpolator m74748f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return AnimationUtils.f82172b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return AnimationUtils.f82173c;
        }
        return interpolator instanceof DecelerateInterpolator ? AnimationUtils.f82174d : interpolator;
    }

    /* JADX INFO: renamed from: a */
    public void m74749a(Animator animator) {
        animator.setStartDelay(m74750c());
        animator.setDuration(m74751d());
        animator.setInterpolator(m74752e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m74753g());
            valueAnimator.setRepeatMode(m74754h());
        }
    }

    /* JADX INFO: renamed from: c */
    public long m74750c() {
        return this.f82186a;
    }

    /* JADX INFO: renamed from: d */
    public long m74751d() {
        return this.f82187b;
    }

    /* JADX INFO: renamed from: e */
    public TimeInterpolator m74752e() {
        TimeInterpolator timeInterpolator = this.f82188c;
        return timeInterpolator != null ? timeInterpolator : AnimationUtils.f82172b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionTiming)) {
            return false;
        }
        MotionTiming motionTiming = (MotionTiming) obj;
        if (m74750c() == motionTiming.m74750c() && m74751d() == motionTiming.m74751d() && m74753g() == motionTiming.m74753g() && m74754h() == motionTiming.m74754h()) {
            return m74752e().getClass().equals(motionTiming.m74752e().getClass());
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public int m74753g() {
        return this.f82189d;
    }

    /* JADX INFO: renamed from: h */
    public int m74754h() {
        return this.f82190e;
    }

    public int hashCode() {
        return (((((((((int) (m74750c() ^ (m74750c() >>> 32))) * 31) + ((int) (m74751d() ^ (m74751d() >>> 32)))) * 31) + m74752e().getClass().hashCode()) * 31) + m74753g()) * 31) + m74754h();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m74750c() + " duration: " + m74751d() + " interpolator: " + m74752e().getClass() + " repeatCount: " + m74753g() + " repeatMode: " + m74754h() + "}\n";
    }
}
