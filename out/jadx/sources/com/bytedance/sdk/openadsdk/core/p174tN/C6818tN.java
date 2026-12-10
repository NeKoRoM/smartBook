package com.bytedance.sdk.openadsdk.core.p174tN;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p168eT.C6700tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6984tN;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.tN.tN */
/* JADX INFO: loaded from: classes10.dex */
public class C6818tN extends C6824tN {
    protected AdSlot AlY;

    /* JADX INFO: renamed from: Sg */
    protected C6766qO f67053Sg;
    protected final Context YFl;

    /* JADX INFO: renamed from: tN */
    protected Wwa f67054tN;

    /* JADX INFO: renamed from: vc */
    protected String f67055vc;

    /* JADX INFO: renamed from: wN */
    protected PAGBannerAdWrapperListener f67056wN;

    public C6818tN(@NonNull Context context, Wwa wwa, AdSlot adSlot) {
        super(context);
        this.f67055vc = "banner_ad";
        this.YFl = context;
        this.f67054tN = wwa;
        this.AlY = adSlot;
        YFl();
        AdSlot adSlot2 = this.AlY;
        if (adSlot2 != null) {
            YFl(adSlot2.getExpressViewAcceptedWidth(), this.AlY.getExpressViewAcceptedHeight());
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m59733Sg() {
        C6766qO c6766qO = this.f67053Sg;
        if (c6766qO != null) {
            c6766qO.NjR();
        }
    }

    protected void YFl() {
        C6766qO c6766qO = new C6766qO(this.YFl, this.f67054tN, this.AlY, this.f67055vc);
        this.f67053Sg = c6766qO;
        addView(c6766qO, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.f67056wN;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    protected void YFl(float f3, float f4) {
        int iM60090tN = C6957GS.m60090tN(this.YFl, f3);
        int iM60090tN2 = C6957GS.m60090tN(this.YFl, f4);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iM60090tN, iM60090tN2);
        }
        layoutParams.width = iM60090tN;
        layoutParams.height = iM60090tN2;
        setLayoutParams(layoutParams);
    }

    public C6766qO getCurView() {
        return this.f67053Sg;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f67053Sg == null) {
            YFl();
        }
        C6984tN.YFl(this, this.f67054tN);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.f67056wN = pAGBannerAdWrapperListener;
        C6766qO c6766qO = this.f67053Sg;
        if (c6766qO != null) {
            c6766qO.setJsbLandingPageOpenListener(new InterfaceC6844vc() { // from class: com.bytedance.sdk.openadsdk.core.tN.tN.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc
                public void YFl() {
                    C6818tN.this.f67056wN.onAdClicked();
                }
            });
            this.f67053Sg.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.tN.tN.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2;
                    Wwa wwa = C6818tN.this.f67054tN;
                    if (wwa == null || !wwa.mo59290ZS() || (pAGBannerAdWrapperListener2 = C6818tN.this.f67056wN) == null) {
                        return;
                    }
                    pAGBannerAdWrapperListener2.onAdClicked();
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i3) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i3) {
                    C6818tN c6818tN = C6818tN.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = c6818tN.f67056wN;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderFail(c6818tN, str, i3);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f3, float f4) {
                    C6766qO c6766qO2 = C6818tN.this.f67053Sg;
                    if (c6766qO2 != null) {
                        c6766qO2.setSoundMute(true);
                    }
                    C6766qO c6766qO3 = C6818tN.this.f67053Sg;
                    if (c6766qO3 != null && !C6700tN.YFl(c6766qO3.getDynamicShowType())) {
                        C6818tN.this.YFl(f3, f4);
                    }
                    C6818tN c6818tN = C6818tN.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = c6818tN.f67056wN;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderSuccess(c6818tN, f3, f4);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m59734tN() {
        if (this.f67053Sg != null) {
            NjR.m58904Sg().m58925vc(this.f67053Sg.getClosedListenerKey());
            removeView(this.f67053Sg);
            this.f67053Sg.m59582eT();
            this.f67053Sg = null;
        }
        NjR.m58904Sg().wXo();
    }
}
