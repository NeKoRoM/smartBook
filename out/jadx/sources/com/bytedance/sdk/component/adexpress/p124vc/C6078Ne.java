package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.p123tN.YFl;
import com.bytedance.sdk.component.utils.YoT;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.Ne */
/* JADX INFO: loaded from: classes13.dex */
public class C6078Ne extends RelativeLayout {
    private TextView AlY;
    private AnimatorSet DSW;
    private AnimatorSet NjR;

    /* JADX INFO: renamed from: Sg */
    private ImageView f64459Sg;
    private ImageView YFl;

    /* JADX INFO: renamed from: eT */
    private int f64460eT;

    /* JADX INFO: renamed from: nc */
    private String f64461nc;
    private AnimatorSet qsH;

    /* JADX INFO: renamed from: tN */
    private ImageView f64462tN;

    /* JADX INFO: renamed from: vc */
    private AnimatorSet f64463vc;

    /* JADX INFO: renamed from: wN */
    private TextView f64464wN;

    public C6078Ne(Context context) {
        super(context);
        this.f64463vc = new AnimatorSet();
        this.DSW = new AnimatorSet();
        this.qsH = new AnimatorSet();
        this.NjR = new AnimatorSet();
        this.f64460eT = 100;
        YFl(context);
    }

    public C6078Ne(Context context, String str) {
        super(context);
        this.f64463vc = new AnimatorSet();
        this.DSW = new AnimatorSet();
        this.qsH = new AnimatorSet();
        this.NjR = new AnimatorSet();
        this.f64460eT = 100;
        setClipChildren(false);
        this.f64461nc = str;
        YFl(context);
    }

    /* JADX INFO: renamed from: Sg */
    public void mo57353Sg() {
        try {
            AnimatorSet animatorSet = this.f64463vc;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.qsH;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.DSW;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.NjR;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e3) {
            YoT.m57490Sg(e3.getMessage());
        }
    }

    public void YFl() {
        m57361tN();
        this.f64463vc.start();
        this.f64463vc.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.vc.Ne.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C6078Ne.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.Ne.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C6078Ne.this.f64463vc.start();
                    }
                }, 200L);
            }
        });
    }

    protected void YFl(Context context) {
        if (context == null) {
            context = AlY.YFl();
        }
        if (CampaignEx.CLICKMODE_ON.equals(this.f64461nc)) {
            addView(YFl.m57348vc(context));
            this.f64460eT = (int) (((double) this.f64460eT) * 1.25d);
        } else {
            addView(YFl.m57349wN(context));
        }
        this.YFl = (ImageView) findViewById(2097610734);
        this.f64459Sg = (ImageView) findViewById(2097610735);
        this.AlY = (TextView) findViewById(2097610730);
        this.f64462tN = (ImageView) findViewById(2097610733);
        this.f64464wN = (TextView) findViewById(2097610731);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.f64463vc;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mo57353Sg();
    }

    public void setGuideText(String str) {
        TextView textView = this.AlY;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.f64464wN != null) {
            if (TextUtils.isEmpty(str)) {
                this.f64464wN.setText("");
            } else {
                this.f64464wN.setText(str);
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m57361tN() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.YFl, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.YFl, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.YFl, "translationY", 0.0f, qsH.YFl(getContext(), -this.f64460eT));
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) qsH.YFl(getContext(), this.f64460eT));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.vc.Ne.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (C6078Ne.this.f64462tN != null) {
                    Integer num = (Integer) valueAnimator.getAnimatedValue();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) C6078Ne.this.f64462tN.getLayoutParams();
                    layoutParams.height = num.intValue();
                    C6078Ne.this.f64462tN.setLayoutParams(layoutParams);
                }
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f64462tN, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f64462tN, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f64459Sg, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.f64459Sg, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.f64459Sg, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.f64459Sg, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.f64459Sg, "translationY", 0.0f, qsH.YFl(getContext(), -this.f64460eT));
        objectAnimatorOfFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.DSW.setDuration(50L);
        this.NjR.setDuration(1500L);
        this.qsH.setDuration(50L);
        this.DSW.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat7, objectAnimatorOfFloat5);
        this.qsH.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat4);
        this.NjR.playTogether(objectAnimatorOfFloat3, valueAnimatorOfInt, objectAnimatorOfFloat10);
        this.f64463vc.playSequentially(this.qsH, this.NjR, this.DSW);
    }
}
