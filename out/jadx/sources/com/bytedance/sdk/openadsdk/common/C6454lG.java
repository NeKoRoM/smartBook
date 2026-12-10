package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p176wN.C6825vc;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.lG */
/* JADX INFO: loaded from: classes11.dex */
public class C6454lG {
    private final Context DSW;
    private TextView NjR;

    /* JADX INFO: renamed from: Sg */
    TTAdDislikeToast f65613Sg;
    pDU YFl;
    private boolean YoT;

    /* JADX INFO: renamed from: nc */
    private C6825vc f65615nc;
    private ImageView qsH;

    /* JADX INFO: renamed from: vc */
    private final Wwa f65617vc;

    /* JADX INFO: renamed from: wN */
    private final RelativeLayout f65618wN;

    /* JADX INFO: renamed from: tN */
    final AtomicBoolean f65616tN = new AtomicBoolean(false);
    final AtomicBoolean AlY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: eT */
    private final int f65614eT = C6957GS.m60090tN(C6707lG.YFl(), 44.0f);

    public C6454lG(Context context, RelativeLayout relativeLayout, Wwa wwa) {
        this.DSW = context;
        this.f65618wN = relativeLayout;
        this.f65617vc = wwa;
        m58264wN();
    }

    private void DSW() {
        this.f65613Sg.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: renamed from: vc */
    private void m58263vc() {
        try {
            if (this.YFl == null) {
                pDU pdu = new pDU(this.DSW, this.f65617vc);
                this.YFl = pdu;
                pdu.setDislikeSource("landing_page");
                this.YFl.setCallback(new pDU.YFl() { // from class: com.bytedance.sdk.openadsdk.common.lG.6
                    @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                    /* JADX INFO: renamed from: Sg */
                    public void mo58110Sg(View view) {
                        C6454lG.this.f65616tN.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                    public void YFl(View view) {
                        C6454lG.this.f65616tN.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.pDU.YFl
                    public void YFl(FilterWord filterWord) {
                        if (C6454lG.this.AlY.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        C6454lG.this.AlY.set(true);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) this.f65618wN.getRootView().findViewById(R.id.content);
            frameLayout.addView(this.YFl);
            if (this.f65613Sg == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.DSW);
                this.f65613Sg = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTTitleNewStyleManager", th);
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m58264wN() {
        this.qsH = (ImageView) this.f65618wN.findViewById(C6956GA.Vmj);
        this.NjR = (TextView) this.f65618wN.findViewById(C6956GA.f67482in);
        ImageView imageView = (ImageView) this.f65618wN.findViewById(C6956GA.f67438Bn);
        this.f65615nc = (C6825vc) this.f65618wN.findViewById(C6956GA.uGS);
        Wwa wwa = this.f65617vc;
        if (wwa != null) {
            this.NjR.setText(TextUtils.isEmpty(wwa.Hjb()) ? C6133qO.YFl(this.DSW, "tt_web_title_default") : this.f65617vc.Hjb());
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.lG.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C6454lG.this.AlY();
            }
        });
    }

    protected void AlY() {
        if (this.AlY.get()) {
            DSW();
            return;
        }
        if (this.YFl == null) {
            m58263vc();
        }
        pDU pdu = this.YFl;
        if (pdu != null) {
            pdu.YFl();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58265Sg() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f65618wN.getLayoutParams();
            if (this.YoT || marginLayoutParams.topMargin != 0) {
                return;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -this.f65614eT);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.lG.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    C6454lG.this.f65618wN.setLayoutParams(marginLayoutParams);
                }
            });
            valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.lG.5
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    C6454lG.this.YoT = false;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    C6454lG.this.YoT = true;
                }
            });
            valueAnimatorOfInt.start();
        } catch (Throwable unused) {
        }
    }

    public void YFl() {
        try {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f65618wN.getLayoutParams();
            if (this.YoT) {
                return;
            }
            int i3 = marginLayoutParams.topMargin;
            int i4 = this.f65614eT;
            if (i3 == (-i4)) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-i4, 0);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.lG.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        C6454lG.this.f65618wN.setLayoutParams(marginLayoutParams);
                    }
                });
                valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.lG.3
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        C6454lG.this.YoT = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        C6454lG.this.YoT = true;
                    }
                });
                valueAnimatorOfInt.start();
            }
        } catch (Throwable unused) {
        }
    }

    public void YFl(int i3) {
        if (i3 == 100) {
            this.f65615nc.setVisibility(8);
        } else {
            this.f65615nc.setVisibility(0);
            this.f65615nc.setProgress(i3);
        }
    }

    /* JADX INFO: renamed from: tN */
    public ImageView m58266tN() {
        return this.qsH;
    }
}
