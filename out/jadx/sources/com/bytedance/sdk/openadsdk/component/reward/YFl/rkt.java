package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;

/* JADX INFO: loaded from: classes11.dex */
public class rkt {
    private final int AlY;
    private AnimatorSet DSW;

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.sdk.openadsdk.core.model.Wwa f65882Sg;
    com.bytedance.sdk.openadsdk.core.widget.NjR YFl;

    /* JADX INFO: renamed from: tN */
    private final Context f65883tN;

    /* JADX INFO: renamed from: vc */
    private com.bytedance.sdk.openadsdk.core.widget.qsH f65884vc;

    /* JADX INFO: renamed from: wN */
    private final YFl f65885wN;

    public rkt(YFl yFl) {
        this.f65883tN = yFl.BPI;
        this.f65882Sg = yFl.f65809Sg;
        this.AlY = yFl.Cqy;
        this.f65885wN = yFl;
    }

    public View AlY() {
        return this.f65884vc;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58526Sg() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, 80);
        valueAnimatorOfInt.setDuration(2000L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.rkt.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.NjR njR = rkt.this.YFl;
                if (njR != null) {
                    njR.setProgress(iIntValue);
                }
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(81, 99);
        valueAnimatorOfInt2.setDuration(3000L);
        valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.rkt.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.NjR njR = rkt.this.YFl;
                if (njR != null) {
                    njR.setProgress(iIntValue);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.DSW = animatorSet;
        animatorSet.play(valueAnimatorOfInt).before(valueAnimatorOfInt2);
        this.DSW.start();
    }

    public void YFl() {
        try {
            if (C6711Ne.m59219tN(this.f65882Sg)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.widget.qsH qsh = new com.bytedance.sdk.openadsdk.core.widget.qsH(this.f65883tN);
            this.f65884vc = qsh;
            this.YFl = qsh.getLoadingProgressBar();
            com.bytedance.sdk.openadsdk.core.p176wN.qsH downloadButton = this.f65884vc.getDownloadButton();
            if (downloadButton != null) {
                downloadButton.setOnClickListener(this.f65885wN.dXO.m58468wN());
            }
            this.f65884vc.YFl(this.f65882Sg, this.AlY);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58527tN() {
        AnimatorSet animatorSet = this.DSW;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
