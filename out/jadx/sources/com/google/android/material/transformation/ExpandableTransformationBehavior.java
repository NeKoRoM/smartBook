package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* JADX INFO: renamed from: c */
    private AnimatorSet f85163c;

    public ExpandableTransformationBehavior() {
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    /* JADX INFO: renamed from: N */
    protected boolean mo78683N(View view, View view2, boolean z2, boolean z3) {
        AnimatorSet animatorSet = this.f85163c;
        boolean z4 = animatorSet != null;
        if (z4) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetMo78685P = mo78685P(view, view2, z2, z4);
        this.f85163c = animatorSetMo78685P;
        animatorSetMo78685P.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transformation.ExpandableTransformationBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ExpandableTransformationBehavior.this.f85163c = null;
            }
        });
        this.f85163c.start();
        if (!z3) {
            this.f85163c.end();
        }
        return true;
    }

    /* JADX INFO: renamed from: P */
    protected abstract AnimatorSet mo78685P(View view, View view2, boolean z2, boolean z3);
}
