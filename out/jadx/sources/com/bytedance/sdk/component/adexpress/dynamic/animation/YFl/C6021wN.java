package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.wN */
/* JADX INFO: loaded from: classes13.dex */
public class C6021wN extends AlY {
    public C6021wN(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        super(view, yFl);
    }

    private void AlY(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.f64289Sg.aIu())).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        list.add(YFl(duration));
    }

    /* JADX INFO: renamed from: Sg */
    private void m57307Sg(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.f64289Sg.aIu())).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.wN.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C6021wN.this.f64290tN.setTranslationY(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        list.add(YFl(duration));
    }

    private void YFl(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.f64289Sg.aIu())).setDuration(((int) (this.f64289Sg.m57135nc() * 1000.0d)) / 2);
        duration.setInterpolator(new LinearInterpolator());
        duration.setRepeatMode(2);
        com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl = this.f64289Sg;
        yFl.m57142vc(yFl.m57127EH() * 2);
        list.add(YFl(duration));
    }

    /* JADX INFO: renamed from: tN */
    private void m57308tN(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "translationY", 0.0f, -com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.f64289Sg.aIu())).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.wN.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C6021wN.this.f64290tN.setTranslationY(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        list.add(YFl(duration));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY
    List<ObjectAnimator> YFl() {
        byte b3;
        ArrayList arrayList = new ArrayList();
        switch (this.f64289Sg.wXo()) {
            case "both":
                b3 = 0;
                break;
            case "none":
                b3 = 3;
                break;
            case "forwards":
                b3 = 1;
                break;
            case "backwards":
                b3 = 2;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            YFl(arrayList);
        } else if (b3 == 1) {
            AlY(arrayList);
        } else if (b3 != 2) {
            m57308tN(arrayList);
        } else {
            m57307Sg(arrayList);
        }
        return arrayList;
    }
}
