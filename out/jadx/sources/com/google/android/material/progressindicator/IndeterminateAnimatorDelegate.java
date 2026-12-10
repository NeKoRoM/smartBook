package com.google.android.material.progressindicator;

import android.animation.Animator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class IndeterminateAnimatorDelegate<T extends Animator> {

    /* JADX INFO: renamed from: a */
    protected IndeterminateDrawable f84045a;

    /* JADX INFO: renamed from: b */
    protected final List f84046b = new ArrayList();

    protected IndeterminateAnimatorDelegate(int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            this.f84046b.add(new DrawingDelegate.ActiveIndicator());
        }
    }

    /* JADX INFO: renamed from: a */
    abstract void mo77254a();

    /* JADX INFO: renamed from: b */
    protected float m77296b(int i3, int i4, int i5) {
        return (i3 - i4) / i5;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo77255c();

    /* JADX INFO: renamed from: d */
    public abstract void mo77256d(Animatable2Compat.AnimationCallback animationCallback);

    /* JADX INFO: renamed from: e */
    protected void m77297e(IndeterminateDrawable indeterminateDrawable) {
        this.f84045a = indeterminateDrawable;
    }

    /* JADX INFO: renamed from: f */
    abstract void mo77257f();

    /* JADX INFO: renamed from: g */
    abstract void mo77258g();

    /* JADX INFO: renamed from: h */
    public abstract void mo77259h();
}
