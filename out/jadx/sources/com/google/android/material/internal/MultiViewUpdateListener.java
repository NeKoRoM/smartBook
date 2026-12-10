package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class MultiViewUpdateListener implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    private final Listener f83667a;

    /* JADX INFO: renamed from: b */
    private final View[] f83668b;

    interface Listener {
        /* JADX INFO: renamed from: a */
        void mo76909a(ValueAnimator valueAnimator, View view);
    }

    public MultiViewUpdateListener(Listener listener, View... viewArr) {
        this.f83667a = listener;
        this.f83668b = viewArr;
    }

    /* JADX INFO: renamed from: e */
    public static MultiViewUpdateListener m76901e(View... viewArr) {
        return new MultiViewUpdateListener(new Listener() { // from class: com.google.android.material.internal.d
            @Override // com.google.android.material.internal.MultiViewUpdateListener.Listener
            /* JADX INFO: renamed from: a */
            public final void mo76909a(ValueAnimator valueAnimator, View view) {
                MultiViewUpdateListener.m76903g(valueAnimator, view);
            }
        }, viewArr);
    }

    /* JADX INFO: renamed from: f */
    public static MultiViewUpdateListener m76902f(View... viewArr) {
        return new MultiViewUpdateListener(new Listener() { // from class: com.google.android.material.internal.c
            @Override // com.google.android.material.internal.MultiViewUpdateListener.Listener
            /* JADX INFO: renamed from: a */
            public final void mo76909a(ValueAnimator valueAnimator, View view) {
                MultiViewUpdateListener.m76904h(valueAnimator, view);
            }
        }, viewArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static void m76903g(ValueAnimator valueAnimator, View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static void m76904h(ValueAnimator valueAnimator, View view) {
        Float f3 = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f3.floatValue());
        view.setScaleY(f3.floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static void m76905i(ValueAnimator valueAnimator, View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static void m76906j(ValueAnimator valueAnimator, View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: k */
    public static MultiViewUpdateListener m76907k(View... viewArr) {
        return new MultiViewUpdateListener(new Listener() { // from class: com.google.android.material.internal.a
            @Override // com.google.android.material.internal.MultiViewUpdateListener.Listener
            /* JADX INFO: renamed from: a */
            public final void mo76909a(ValueAnimator valueAnimator, View view) {
                MultiViewUpdateListener.m76905i(valueAnimator, view);
            }
        }, viewArr);
    }

    /* JADX INFO: renamed from: l */
    public static MultiViewUpdateListener m76908l(View... viewArr) {
        return new MultiViewUpdateListener(new Listener() { // from class: com.google.android.material.internal.b
            @Override // com.google.android.material.internal.MultiViewUpdateListener.Listener
            /* JADX INFO: renamed from: a */
            public final void mo76909a(ValueAnimator valueAnimator, View view) {
                MultiViewUpdateListener.m76906j(valueAnimator, view);
            }
        }, viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.f83668b) {
            this.f83667a.mo76909a(valueAnimator, view);
        }
    }
}
