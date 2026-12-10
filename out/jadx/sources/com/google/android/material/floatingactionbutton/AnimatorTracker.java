package com.google.android.material.floatingactionbutton;

import android.animation.Animator;

/* JADX INFO: loaded from: classes8.dex */
class AnimatorTracker {

    /* JADX INFO: renamed from: a */
    private Animator f83370a;

    AnimatorTracker() {
    }

    /* JADX INFO: renamed from: a */
    public void m76581a() {
        Animator animator = this.f83370a;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m76582b() {
        this.f83370a = null;
    }

    /* JADX INFO: renamed from: c */
    public void m76583c(Animator animator) {
        m76581a();
        this.f83370a = animator;
    }
}
