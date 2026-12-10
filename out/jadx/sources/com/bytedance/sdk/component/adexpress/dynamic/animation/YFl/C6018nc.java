package com.bytedance.sdk.component.adexpress.dynamic.animation.YFl;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.nc */
/* JADX INFO: loaded from: classes4.dex */
public class C6018nc extends AlY {
    private YFl AlY;

    /* JADX INFO: renamed from: vc */
    private float f64295vc;

    /* JADX INFO: renamed from: wN */
    private float f64296wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.nc$YFl */
    /* JADX INFO: loaded from: classes2.dex */
    private class YFl {

        /* JADX INFO: renamed from: Sg */
        private View f64298Sg;

        public YFl(View view) {
            this.f64298Sg = view;
        }

        public void YFl(int i3) {
            if (!"top".equals(C6018nc.this.f64289Sg.YFl())) {
                ViewGroup.LayoutParams layoutParams = this.f64298Sg.getLayoutParams();
                layoutParams.height = i3;
                this.f64298Sg.setLayoutParams(layoutParams);
                this.f64298Sg.requestLayout();
                return;
            }
            if (C6018nc.this.f64290tN instanceof ViewGroup) {
                for (int i4 = 0; i4 < ((ViewGroup) C6018nc.this.f64290tN).getChildCount(); i4++) {
                    ((ViewGroup) C6018nc.this.f64290tN).getChildAt(i4).setTranslationY(i3 - C6018nc.this.f64296wN);
                }
            }
            C6018nc c6018nc = C6018nc.this;
            c6018nc.f64290tN.setTranslationY(c6018nc.f64296wN - i3);
        }
    }

    public C6018nc(View view, com.bytedance.sdk.component.adexpress.dynamic.AlY.YFl yFl) {
        super(view, yFl);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.AlY
    List<ObjectAnimator> YFl() {
        int i3;
        String str;
        View view = this.f64290tN;
        if ((view instanceof ImageView) && (view.getParent() instanceof AbstractC6044wN)) {
            this.f64290tN = (View) this.f64290tN.getParent();
        }
        this.f64290tN.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f64290tN, "alpha", 0.0f, 1.0f).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        this.AlY = new YFl(this.f64290tN);
        final int i4 = this.f64290tN.getLayoutParams().height;
        this.f64296wN = i4;
        this.f64295vc = this.f64290tN.getLayoutParams().width;
        if (TtmlNode.LEFT.equals(this.f64289Sg.YFl()) || TtmlNode.RIGHT.equals(this.f64289Sg.YFl())) {
            i3 = (int) this.f64295vc;
            str = "width";
        } else {
            str = "height";
            i3 = i4;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.AlY, str, 0, i3).setDuration((int) (this.f64289Sg.m57135nc() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(YFl(duration));
        arrayList.add(YFl(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.YFl.nc.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C6018nc.this.AlY.YFl(i4);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z2) {
            }
        });
        return arrayList;
    }
}
