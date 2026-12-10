package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.C6493tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6710GA;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6825vc;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.nc */
/* JADX INFO: loaded from: classes3.dex */
public class C6572nc {
    final Wwa AlY;
    View DSW;

    /* JADX INFO: renamed from: EH */
    public rkt f65960EH;

    /* JADX INFO: renamed from: Ne */
    private C6573tN f65962Ne;
    PAGLogoView NjR;

    /* JADX INFO: renamed from: Sg */
    final Activity f65963Sg;
    private final boolean Wwa;
    com.bytedance.sdk.openadsdk.component.reward.YFl.rkt YoT;
    private int aIu;

    /* JADX INFO: renamed from: eT */
    RelativeLayout f65964eT;

    /* JADX INFO: renamed from: nc */
    ImageView f65966nc;

    /* JADX INFO: renamed from: qO */
    private final String f65967qO;
    View qsH;
    C6825vc rkt;

    /* JADX INFO: renamed from: tN */
    protected final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl f65968tN;

    /* JADX INFO: renamed from: vc */
    FrameLayout f65969vc;

    /* JADX INFO: renamed from: wN */
    ImageView f65970wN;
    private boolean wXo;
    int YFl = 3;

    /* JADX INFO: renamed from: GA */
    protected int f65961GA = 0;
    protected final AtomicBoolean pDU = new AtomicBoolean(false);

    /* JADX INFO: renamed from: lG */
    Runnable f65965lG = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.nc.2
        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView;
            try {
                Wwa wwa = C6572nc.this.AlY;
                if ((wwa == null || !wwa.mo59270Pj()) && (imageView = C6572nc.this.f65970wN) != null) {
                    int[] iArr = new int[2];
                    imageView.getLocationOnScreen(iArr);
                    C6572nc.this.f65968tN.Sco.YFl(iArr[0]);
                }
            } catch (Exception unused) {
            }
        }
    };

    public C6572nc(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.f65968tN = yFl;
        this.f65963Sg = yFl.f65810UI;
        this.AlY = yFl.f65809Sg;
        this.f65967qO = yFl.f65835wN;
        this.Wwa = yFl.AlY;
    }

    private void Wwa() {
        RelativeLayout relativeLayout;
        C6573tN c6573tN = (C6573tN) this.f65968tN.f65827mB.findViewById(C6956GA.YoT);
        this.f65962Ne = c6573tN;
        c6573tN.YFl(this.f65968tN);
        this.NjR = (PAGLogoView) this.f65968tN.f65827mB.findViewById(520093757);
        this.f65966nc = (ImageView) this.f65968tN.f65827mB.findViewById(C6956GA.f67456Pj);
        this.f65970wN = (ImageView) this.f65968tN.f65827mB.findViewById(520093708);
        this.f65969vc = (FrameLayout) this.f65968tN.f65827mB.findViewById(C6956GA.f67475eT);
        this.DSW = this.f65968tN.f65827mB.findViewById(C6956GA.f67489lG);
        this.qsH = this.f65968tN.f65827mB.findViewById(C6956GA.f67484jz);
        this.f65964eT = (RelativeLayout) this.f65968tN.f65827mB.findViewById(C6956GA.ivp);
        com.bytedance.sdk.openadsdk.component.reward.YFl.rkt rktVar = this.YoT;
        if (rktVar == null || rktVar.AlY() == null || (relativeLayout = this.f65964eT) == null) {
            return;
        }
        relativeLayout.addView(this.YoT.AlY(), new LinearLayout.LayoutParams(-1, -1));
        this.YoT.m58526Sg();
    }

    private int YFl(String str) {
        Resources resources = this.f65963Sg.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", "android"));
        }
        return 0;
    }

    private void YFl(AbstractViewOnClickListenerC6640tN abstractViewOnClickListenerC6640tN) {
        C6957GS.YFl((View) this.f65969vc, (View.OnTouchListener) abstractViewOnClickListenerC6640tN, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void AlY() {
        C6957GS.YFl((View) this.f65969vc, 8);
        C6957GS.YFl(this.DSW, 8);
        C6957GS.YFl(this.qsH, 8);
        mo58582Sg(8);
        C6957GS.YFl((View) this.f65970wN, 8);
        C6957GS.YFl((View) this.NjR, 8);
        C6957GS.YFl((View) this.f65964eT, 8);
        C6957GS.YFl((View) this.f65966nc, 8);
    }

    public void AlY(int i3) {
        int i4 = this.YFl;
        if (i4 == -1 || i3 != i4 || this.pDU.get()) {
            return;
        }
        mo58582Sg(0);
        this.pDU.set(true);
        qsH();
    }

    public void DSW() {
        if (this.f65966nc.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f65966nc.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.f65966nc.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: EH */
    public void mo58579EH() {
        rkt rktVar = this.f65960EH;
        if (rktVar != null) {
            rktVar.m59500vc();
        }
    }

    /* JADX INFO: renamed from: GA */
    public void mo58580GA() {
        try {
            Activity activity = this.f65968tN.f65810UI;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, C6133qO.NjR(activity, "tt_fade_out"));
            if (animationLoadAnimation == null) {
                this.f65968tN.f65826lu.YoT();
            } else {
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.nc.3
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        C6572nc.this.f65968tN.f65826lu.YoT();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                this.f65968tN.f65826lu.YFl(animationLoadAnimation);
            }
        } catch (Throwable unused) {
            this.f65968tN.f65826lu.YoT();
        }
    }

    public boolean NjR() {
        ImageView imageView = this.f65970wN;
        return imageView != null && imageView.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58581Sg() {
        if (this.wXo) {
            return;
        }
        this.wXo = true;
        this.aIu = this.f65968tN.Cqy;
        if (YFl()) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.rkt rktVar = new com.bytedance.sdk.openadsdk.component.reward.YFl.rkt(this.f65968tN);
            this.YoT = rktVar;
            rktVar.YFl();
        }
        Wwa();
        Activity activity = this.f65963Sg;
        Wwa wwa = this.AlY;
        String str = this.f65967qO;
        FrameLayout frameLayout = this.f65969vc;
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65968tN;
        rkt rktVar2 = new rkt(activity, wwa, str, frameLayout, yFl.f65815ZU, yFl.f65827mB);
        this.f65960EH = rktVar2;
        rktVar2.YFl();
    }

    /* JADX INFO: renamed from: Sg */
    public void mo58582Sg(int i3) {
        Wwa wwa = this.AlY;
        if (wwa != null && wwa.mo59368yn() && C6710GA.YFl(this.AlY)) {
            C6957GS.YFl((View) this.f65962Ne, 8);
        } else {
            C6957GS.YFl((View) this.f65962Ne, i3);
        }
    }

    /* JADX INFO: renamed from: Sg */
    void mo58583Sg(boolean z2) {
        ImageView imageView;
        int iYFl;
        if (this.aIu != 1 && (imageView = this.f65970wN) != null && z2) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (iYFl = YFl("navigation_bar_height")) > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (iYFl > marginLayoutParams.rightMargin) {
                    marginLayoutParams.rightMargin = iYFl;
                }
            }
        }
        if (this.f65968tN.Vmj instanceof C6493tN) {
            return;
        }
        mo58582Sg(0);
    }

    public void YFl(float f3) {
        C6957GS.YFl(this.f65970wN, f3);
    }

    public void YFl(int i3) {
        if (this.rkt == null) {
            this.rkt = new C6825vc(this.f65968tN.f65810UI);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.rkt.setLayoutParams(layoutParams);
            this.rkt.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(this.f65968tN.f65810UI, "tt_video_loading_progress_bar"));
            this.f65968tN.f65826lu.mo58588vc().addView(this.rkt);
        }
        this.rkt.setVisibility(i3);
    }

    public void YFl(int i3, int i4) {
        FrameLayout frameLayout;
        if (this.AlY.Cfr() == 1 && (frameLayout = this.f65969vc) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int iM60089tN = C6957GS.m60089tN((Context) this.f65963Sg);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f65969vc.getLayoutParams();
            layoutParams.width = iM60089tN;
            int i5 = (iM60089tN * 9) / 16;
            layoutParams.height = i5;
            this.f65969vc.setLayoutParams(layoutParams);
            this.f65961GA = (C6957GS.AlY((Context) this.f65963Sg) - i5) / 2;
            YoT.YFl("TTAD.RFullVideoLayout", "NonContentAreaHeight:" + this.f65961GA);
        }
    }

    public void YFl(View.OnClickListener onClickListener) {
        C6957GS.YFl(this.f65969vc, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void YFl(Animation animation) {
        RelativeLayout relativeLayout = this.f65964eT;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }

    public void YFl(AbstractViewOnClickListenerC6640tN abstractViewOnClickListenerC6640tN, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        Wwa wwa;
        if (this.f65969vc != null && (wwa = this.AlY) != null && wwa.mo59308hQ() != null) {
            if (!this.AlY.mo59308hQ().f66618vc || rkt.m59483Sg(this.AlY)) {
                YFl(onClickListener);
            } else {
                YFl((View.OnClickListener) abstractViewOnClickListenerC6640tN);
                YFl(abstractViewOnClickListenerC6640tN);
            }
        }
        Wwa wwa2 = this.AlY;
        if (wwa2 != null && wwa2.Cfr() == 1) {
            if (this.AlY.mo59308hQ() != null && (view2 = this.DSW) != null) {
                C6957GS.YFl(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.DSW.getLayoutParams();
                layoutParams.height = this.f65961GA;
                this.DSW.setLayoutParams(layoutParams);
                if (this.AlY.mo59308hQ().f66616Sg) {
                    this.DSW.setOnClickListener(abstractViewOnClickListenerC6640tN);
                    this.DSW.setOnTouchListener(onTouchListener);
                } else {
                    this.DSW.setOnClickListener(onClickListener);
                }
            }
            if (this.AlY.mo59308hQ() != null && (view = this.qsH) != null) {
                C6957GS.YFl(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.qsH.getLayoutParams();
                layoutParams2.height = this.f65961GA;
                this.qsH.setLayoutParams(layoutParams2);
                if (this.AlY.mo59308hQ().AlY) {
                    this.qsH.setOnClickListener(abstractViewOnClickListenerC6640tN);
                    this.qsH.setOnTouchListener(onTouchListener);
                } else {
                    this.qsH.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.NjR;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.nc.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    try {
                        C6572nc c6572nc = C6572nc.this;
                        TTWebsiteActivity.YFl(c6572nc.f65963Sg, c6572nc.AlY, c6572nc.f65967qO);
                    } catch (Throwable th) {
                        YoT.YFl("TTAD.RFullVideoLayout", th.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.f65966nc;
        if (imageView != null) {
            imageView.setClickable(true);
            C6859tN.YFl().YFl((int) C6957GS.YFl(C6707lG.YFl(), 14.0f, true), this.f65966nc, this.f65968tN.f65809Sg);
        }
    }

    public void YFl(boolean z2) {
        C6957GS.YFl((View) this.NjR, C6711Ne.m59219tN(this.AlY) ? 8 : 0);
        C6957GS.YFl((View) this.f65966nc, (this.AlY.mo59368yn() && this.AlY.qsH()) ? 0 : 8);
        mo58583Sg(z2);
        if (this.Wwa) {
            mo58589wN();
        }
    }

    protected boolean YFl() {
        return true;
    }

    public void YoT() {
        try {
            com.bytedance.sdk.openadsdk.component.reward.YFl.rkt rktVar = this.YoT;
            if (rktVar != null) {
                rktVar.m58527tN();
            }
            RelativeLayout relativeLayout = this.f65964eT;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable unused) {
            RelativeLayout relativeLayout2 = this.f65964eT;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: eT */
    public View mo58584eT() {
        return this.f65962Ne;
    }

    /* JADX INFO: renamed from: lG */
    public void m58591lG() {
        AbstractC6642wN abstractC6642wNM58468wN = this.f65968tN.dXO.m58468wN();
        View view = this.f65962Ne;
        if (view == null) {
            view = this.f65968tN.f65827mB;
        }
        abstractC6642wNM58468wN.onClick(view);
    }

    /* JADX INFO: renamed from: nc */
    public View mo58585nc() {
        return this.f65970wN;
    }

    public void pDU() {
        rkt rktVar = this.f65960EH;
        if (rktVar != null) {
            rktVar.m59501wN();
        }
        ImageView imageView = this.f65970wN;
        if (imageView != null) {
            imageView.removeCallbacks(this.f65965lG);
        }
    }

    protected void qsH() {
        C6573tN c6573tN = this.f65962Ne;
        if (c6573tN == null) {
            return;
        }
        c6573tN.YFl();
    }

    public void rkt() {
        rkt rktVar = this.f65960EH;
        if (rktVar != null) {
            rktVar.DSW();
        }
    }

    /* JADX INFO: renamed from: tN */
    public void mo58586tN() {
        this.f65969vc.removeAllViews();
    }

    /* JADX INFO: renamed from: tN */
    public void mo58587tN(int i3) {
        C6957GS.YFl((View) this.NjR, i3);
    }

    /* JADX INFO: renamed from: vc */
    public FrameLayout mo58588vc() {
        return this.f65969vc;
    }

    /* JADX INFO: renamed from: wN */
    void mo58589wN() {
        int iMo59331mn = this.AlY.mo59331mn();
        this.YFl = iMo59331mn;
        if (iMo59331mn == -200) {
            this.YFl = C6707lG.AlY().mo59625EH(String.valueOf(this.AlY.mo59319kU()));
        }
        if (this.YFl != -1 || YFl() || (this.f65968tN.Vmj instanceof C6493tN)) {
            return;
        }
        mo58582Sg(0);
    }

    /* JADX INFO: renamed from: wN */
    public void mo58590wN(int i3) {
        C6957GS.YFl((View) this.f65970wN, i3);
        if (i3 == 0 && !this.f65968tN.f65829nc.get() && C6711Ne.DSW(this.f65968tN.f65809Sg)) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65968tN;
            C6247tN.YFl(yFl.f65809Sg, yFl.f65835wN, "show_close_button", (JSONObject) null, System.currentTimeMillis() - this.f65968tN.f65817dd);
        }
    }
}
