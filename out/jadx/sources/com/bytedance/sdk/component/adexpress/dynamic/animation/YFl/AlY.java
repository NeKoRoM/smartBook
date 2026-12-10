package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC6029GS;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes13.dex */
public abstract class AlY implements InterfaceC6029GS {

    /* JADX INFO: renamed from: Sg */
    com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl f64289Sg;

    /* JADX INFO: renamed from: tN */
    public View f64290tN;
    private Set<ScheduledFuture<?>> AlY = new HashSet();
    public List<ObjectAnimator> YFl = YFl();

    /* JADX INFO: loaded from: classes8.dex */
    public class YFl implements Runnable {

        /* JADX INFO: renamed from: Sg */
        ScheduledFuture<?> f64293Sg;
        ObjectAnimator YFl;

        YFl(ObjectAnimator objectAnimator) {
            this.YFl = objectAnimator;
        }

        public void YFl(ScheduledFuture<?> scheduledFuture) {
            this.f64293Sg = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN() != null) {
                com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN().mo57056tN().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY.YFl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        YFl.this.YFl.resume();
                    }
                });
                if (this.f64293Sg != null) {
                    AlY.this.AlY.remove(this.f64293Sg);
                }
            }
        }
    }

    public AlY(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        this.f64290tN = view;
        this.f64289Sg = yFl;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC6029GS
    /* JADX INFO: renamed from: Sg */
    public void mo57304Sg() {
        List<ObjectAnimator> list = this.YFl;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        Iterator<ScheduledFuture<?>> it = this.AlY.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
    }

    ObjectAnimator YFl(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.f64289Sg.pDU() * 1000.0d));
        if (this.f64289Sg.m57127EH() > 0) {
            objectAnimator.setRepeatCount(this.f64289Sg.m57127EH() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals(this.f64289Sg.rkt())) {
            if ("alternate".equals(this.f64289Sg.rkt()) || "alternate-reverse".equals(this.f64289Sg.rkt())) {
                objectAnimator.setRepeatMode(2);
            } else {
                objectAnimator.setRepeatMode(1);
            }
        }
        if ("ease-in-out".equals(this.f64289Sg.m57128GA())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals(this.f64289Sg.rkt())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if ("ease-out".equals(this.f64289Sg.rkt())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    AlY.this.f64290tN.setVisibility(0);
                    if (AlY.this.f64290tN.getParent() instanceof C6043vc) {
                        ((View) AlY.this.f64290tN.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }

    abstract List<ObjectAnimator> YFl();

    /* JADX INFO: renamed from: tN */
    public void m57305tN() {
        List<ObjectAnimator> list = this.YFl;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (this.f64289Sg.m57134lG() > 0.0d) {
                objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        objectAnimator.pause();
                        YFl yFl = AlY.this.new YFl(objectAnimator);
                        ScheduledFuture<?> scheduledFutureYFl = com.bytedance.sdk.component.adexpress.AlY.AlY.YFl(yFl, (long) (AlY.this.f64289Sg.m57134lG() * 1000.0d), TimeUnit.MILLISECONDS);
                        yFl.YFl(scheduledFutureYFl);
                        AlY.this.AlY.add(scheduledFutureYFl);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
        }
    }
}
