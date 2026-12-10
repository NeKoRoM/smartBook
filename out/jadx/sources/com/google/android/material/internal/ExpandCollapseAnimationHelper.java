package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public class ExpandCollapseAnimationHelper {

    /* JADX INFO: renamed from: a */
    private final View f83647a;

    /* JADX INFO: renamed from: com.google.android.material.internal.ExpandCollapseAnimationHelper$1 */
    class C106861 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpandCollapseAnimationHelper f83648a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f83648a.f83647a.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ExpandCollapseAnimationHelper$2 */
    class C106872 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ExpandCollapseAnimationHelper f83649a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f83649a.f83647a.setVisibility(8);
        }
    }
}
