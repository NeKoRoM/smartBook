package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.StateSet;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public final class StateListAnimator {

    /* JADX INFO: renamed from: a */
    private final ArrayList f83735a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private Tuple f83736b = null;

    /* JADX INFO: renamed from: c */
    ValueAnimator f83737c = null;

    /* JADX INFO: renamed from: d */
    private final Animator.AnimatorListener f83738d = new AnimatorListenerAdapter() { // from class: com.google.android.material.internal.StateListAnimator.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            StateListAnimator stateListAnimator = StateListAnimator.this;
            if (stateListAnimator.f83737c == animator) {
                stateListAnimator.f83737c = null;
            }
        }
    };

    /* JADX INFO: loaded from: classes14.dex */
    static class Tuple {

        /* JADX INFO: renamed from: a */
        final int[] f83740a;

        /* JADX INFO: renamed from: b */
        final ValueAnimator f83741b;

        Tuple(int[] iArr, ValueAnimator valueAnimator) {
            this.f83740a = iArr;
            this.f83741b = valueAnimator;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m76978b() {
        ValueAnimator valueAnimator = this.f83737c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f83737c = null;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m76979e(Tuple tuple) {
        ValueAnimator valueAnimator = tuple.f83741b;
        this.f83737c = valueAnimator;
        valueAnimator.start();
    }

    /* JADX INFO: renamed from: a */
    public void m76980a(int[] iArr, ValueAnimator valueAnimator) {
        Tuple tuple = new Tuple(iArr, valueAnimator);
        valueAnimator.addListener(this.f83738d);
        this.f83735a.add(tuple);
    }

    /* JADX INFO: renamed from: c */
    public void m76981c() {
        ValueAnimator valueAnimator = this.f83737c;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f83737c = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m76982d(int[] iArr) {
        Tuple tuple;
        int size = this.f83735a.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                tuple = null;
                break;
            }
            tuple = (Tuple) this.f83735a.get(i3);
            if (StateSet.stateSetMatches(tuple.f83740a, iArr)) {
                break;
            } else {
                i3++;
            }
        }
        Tuple tuple2 = this.f83736b;
        if (tuple == tuple2) {
            return;
        }
        if (tuple2 != null) {
            m76978b();
        }
        this.f83736b = tuple;
        if (tuple != null) {
            m76979e(tuple);
        }
    }
}
