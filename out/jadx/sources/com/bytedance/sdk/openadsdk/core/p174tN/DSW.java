package com.bytedance.sdk.openadsdk.core.p174tN;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.pDU;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6610tN;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.qsH.C6764lG;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YoT;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.p188tN.C6947tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes11.dex */
public class DSW extends com.bytedance.sdk.openadsdk.core.qsH.YFl implements InterfaceC5494tN.AlY, InterfaceC5494tN.tN {

    /* JADX INFO: renamed from: EH */
    private C6611vc f67039EH;

    /* JADX INFO: renamed from: GA */
    private C6766qO f67040GA;
    private long Wwa;
    public boolean YFl;

    /* JADX INFO: renamed from: lG */
    private String f67041lG;
    private InterfaceC6291vc pDU;

    /* JADX INFO: renamed from: qO */
    private PAGBannerAdWrapperListener f67042qO;
    private ImageView rkt;

    /* JADX INFO: loaded from: classes8.dex */
    private static class YFl {
        public AlY AlY;

        /* JADX INFO: renamed from: Sg */
        public YoT f67043Sg;
        public FrameLayout YFl;

        /* JADX INFO: renamed from: tN */
        public AlY f67044tN;

        /* JADX INFO: renamed from: vc */
        public AlY f67045vc;

        /* JADX INFO: renamed from: wN */
        public PAGLogoView f67046wN;

        private YFl() {
        }
    }

    public DSW(@NonNull Context context) {
        super(context);
        this.YFl = true;
        this.f66857Sg = context;
    }

    /* JADX INFO: renamed from: Sg */
    private YFl m59717Sg(C6764lG c6764lG) {
        YFl yFl = new YFl();
        yFl.YFl = new FrameLayout(this.f66857Sg);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        yFl.YFl.setLayoutParams(layoutParams);
        yFl.f67043Sg = new YoT(this.f66857Sg);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        yFl.f67043Sg.setLayoutParams(layoutParams2);
        yFl.YFl.addView(yFl.f67043Sg);
        int iM60090tN = C6957GS.m60090tN(this.f66857Sg, 28.0f);
        int iM60090tN2 = C6957GS.m60090tN(this.f66857Sg, 12.0f);
        int iM60090tN3 = C6957GS.m60090tN(this.f66857Sg, 2.25f);
        int iM60090tN4 = C6957GS.m60090tN(this.f66857Sg, 5.0f);
        if (c6764lG != null && c6764lG.YFl == 1) {
            iM60090tN = iM60090tN2;
        }
        if (c6764lG == null || c6764lG.YFl != 1) {
            iM60090tN3 = iM60090tN4;
        }
        AlY alY = new AlY(getContext());
        yFl.f67044tN = alY;
        alY.setPadding(iM60090tN3, iM60090tN3, iM60090tN3, iM60090tN3);
        yFl.f67044tN.setBackground(com.bytedance.sdk.openadsdk.core.widget.AlY.YFl());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iM60090tN, iM60090tN);
        layoutParams3.setMargins(iM60090tN4, iM60090tN4, iM60090tN4, iM60090tN4);
        AlY alY2 = yFl.f67044tN;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        alY2.setScaleType(scaleType);
        yFl.f67044tN.setImageDrawable(C6133qO.m57505tN(getContext(), "tt_reward_full_mute"));
        yFl.f67044tN.setLayoutParams(layoutParams3);
        yFl.YFl.addView(yFl.f67044tN);
        if (c6764lG == null || c6764lG.YFl != 1) {
            yFl.AlY = com.bytedance.sdk.openadsdk.core.widget.DSW.m59747Sg(getContext());
        } else {
            yFl.AlY = com.bytedance.sdk.openadsdk.core.widget.DSW.YFl(getContext());
        }
        yFl.AlY.setId(520093697);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388613;
        layoutParams4.setMargins(iM60090tN4, iM60090tN4, iM60090tN4, iM60090tN4);
        yFl.AlY.setLayoutParams(layoutParams4);
        yFl.YFl.addView(yFl.AlY);
        yFl.f67046wN = new PAGLogoView(this.f66857Sg);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 8388691;
        layoutParams5.setMargins(iM60090tN4, iM60090tN4, iM60090tN4, iM60090tN4);
        yFl.f67046wN.setLayoutParams(layoutParams5);
        yFl.YFl.addView(yFl.f67046wN);
        yFl.f67045vc = new AlY(this.f66857Sg);
        int iM60090tN5 = C6957GS.m60090tN(this.f66857Sg, 11.0f);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(iM60090tN5, iM60090tN5);
        layoutParams6.gravity = 8388693;
        layoutParams6.rightMargin = iM60090tN4;
        layoutParams6.bottomMargin = iM60090tN4;
        yFl.f67045vc.setVisibility(8);
        yFl.f67045vc.setScaleType(scaleType);
        yFl.f67045vc.setLayoutParams(layoutParams6);
        yFl.YFl.addView(yFl.f67045vc);
        return yFl;
    }

    private void YFl(C6764lG c6764lG) {
        View view;
        Wwa wwa = this.f66860tN;
        if (wwa != null) {
            int iZLB = wwa.ZLB();
            YFl yFlM59717Sg = m59717Sg(c6764lG);
            if (yFlM59717Sg == null || (view = yFlM59717Sg.YFl) == null) {
                return;
            }
            addView(view);
            AlY alY = yFlM59717Sg.AlY;
            PAGLogoView pAGLogoView = yFlM59717Sg.f67046wN;
            AlY alY2 = yFlM59717Sg.f67045vc;
            if (alY2 != null && this.f66860tN.qsH()) {
                C6957GS.YFl((View) alY2, 0);
                C6859tN.YFl().YFl((int) C6957GS.YFl(C6707lG.YFl(), 11.0f, true), alY2, this.f66860tN);
            }
            this.rkt = yFlM59717Sg.f67044tN;
            C6611vc videoView = getVideoView();
            if (videoView instanceof C6611vc) {
                this.f67039EH = videoView;
                videoView.setVideoAdLoadListener(this);
                this.f67039EH.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(alY, FriendlyObstructionPurpose.CLOSE_AD));
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                arrayList.add(new Pair(pAGLogoView, friendlyObstructionPurpose));
                arrayList.add(new Pair(alY2, friendlyObstructionPurpose));
                arrayList.add(new Pair(this.rkt, FriendlyObstructionPurpose.VIDEO_CONTROLS));
                this.f67039EH.YFl(arrayList);
                this.f67039EH.setAdCreativeClickListener(new C6611vc.YFl() { // from class: com.bytedance.sdk.openadsdk.core.tN.DSW.1
                    @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc.YFl
                    public void YFl(View view2, int i3) {
                        if (DSW.this.f67042qO != null) {
                            DSW.this.f67042qO.onAdClicked();
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.tN.DSW.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.YFl(((com.bytedance.sdk.openadsdk.core.qsH.YFl) DSW.this).f66857Sg, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) DSW.this).f66860tN, ((com.bytedance.sdk.openadsdk.core.qsH.YFl) DSW.this).f66861vc);
                    }
                });
            }
            if (alY != null) {
                alY.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.tN.DSW.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        DSW.this.YFl();
                    }
                });
                C6766qO c6766qO = this.f67040GA;
                if (c6766qO != null) {
                    if (c6766qO.getClickListener() != null) {
                        this.f67040GA.getClickListener().m58958Sg(alY);
                    }
                    if (this.f67040GA.getClickCreativeListener() != null) {
                        this.f67040GA.getClickCreativeListener().m58958Sg(alY);
                    }
                }
            }
            ImageView imageView = this.rkt;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.tN.DSW.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (DSW.this.f67039EH != null) {
                            boolean zNjR = DSW.this.f67039EH.NjR();
                            boolean z2 = !zNjR;
                            DSW dsw = DSW.this;
                            Drawable drawableM57505tN = !zNjR ? C6133qO.m57505tN(dsw.getContext(), "tt_reward_full_mute") : C6133qO.m57505tN(dsw.getContext(), "tt_reward_full_unmute");
                            DSW.this.f67039EH.setIsQuiet(z2);
                            DSW.this.rkt.setImageDrawable(drawableM57505tN);
                            if (((com.bytedance.sdk.openadsdk.core.qsH.YFl) DSW.this).f66860tN == null || ((com.bytedance.sdk.openadsdk.core.qsH.YFl) DSW.this).f66860tN.mo59235Af() == null || ((com.bytedance.sdk.openadsdk.core.qsH.YFl) DSW.this).f66860tN.mo59235Af().YFl() == null) {
                                return;
                            }
                            if (zNjR) {
                                ((com.bytedance.sdk.openadsdk.core.qsH.YFl) DSW.this).f66860tN.mo59235Af().YFl().NjR(DSW.this.Wwa);
                            } else {
                                ((com.bytedance.sdk.openadsdk.core.qsH.YFl) DSW.this).f66860tN.mo59235Af().YFl().qsH(DSW.this.Wwa);
                            }
                        }
                    }
                });
            }
            YoT yoT = yFlM59717Sg.f67043Sg;
            Wwa wwa2 = this.f66860tN;
            if (wwa2 != null && wwa2.mo59235Af() != null && yoT != null) {
                int iYoT = this.f66860tN.mo59235Af().YoT();
                float fM59009GA = this.f66860tN.mo59235Af().m59009GA();
                if (iYoT > 0 && fM59009GA > 0.0f) {
                    yoT.setRatio(iYoT / fM59009GA);
                } else if (iZLB == 15) {
                    yoT.setRatio(0.5625f);
                } else if (iZLB == 5) {
                    yoT.setRatio(1.7777778f);
                } else {
                    yoT.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && yoT != null) {
                yoT.addView(videoView, layoutParams);
                videoView.setTag(520093762, Boolean.TRUE);
            }
            YFl((View) videoView, true);
            YFl((View) this, true);
            YFl(yoT);
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m59723wN() {
        C6764lG c6764lGYFl = com.bytedance.sdk.openadsdk.core.p174tN.YFl.YFl(this.f67040GA.getExpectExpressWidth(), this.f67040GA.getExpectExpressHeight());
        if (this.f67040GA.getExpectExpressWidth() <= 0 || this.f67040GA.getExpectExpressHeight() <= 0) {
            int iM60089tN = C6957GS.m60089tN(this.f66857Sg);
            this.DSW = iM60089tN;
            this.qsH = Float.valueOf(iM60089tN / c6764lGYFl.f66869Sg).intValue();
        } else {
            this.DSW = C6957GS.m60090tN(this.f66857Sg, this.f67040GA.getExpectExpressWidth());
            this.qsH = C6957GS.m60090tN(this.f66857Sg, this.f67040GA.getExpectExpressHeight());
        }
        int i3 = this.DSW;
        if (i3 > 0 && i3 > C6957GS.m60089tN(this.f66857Sg)) {
            float fM60089tN = C6957GS.m60089tN(this.f66857Sg) / this.DSW;
            this.DSW = C6957GS.m60089tN(this.f66857Sg);
            this.qsH = Float.valueOf(this.qsH * fM60089tN).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.DSW, this.qsH);
        }
        layoutParams.width = this.DSW;
        layoutParams.height = this.qsH;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        YFl(c6764lGYFl);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.YFl
    public void YFl() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f66862wN;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        C6947tN c6947tN = this.AlY;
        if (c6947tN != null) {
            c6947tN.YFl();
        } else {
            TTDelegateActivity.YFl(this.f66860tN, this.f67041lG);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.AlY
    public void YFl(int i3, int i4) {
        ImageView imageView = this.rkt;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    public void YFl(long j3, long j4) {
        this.Wwa = j3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.YFl
    protected void YFl(View view, int i3, pDU pdu) {
        C6766qO c6766qO = this.f67040GA;
        if (c6766qO != null) {
            c6766qO.YFl(view, i3, pdu);
            C6611vc c6611vc = this.f67039EH;
            if (c6611vc == null || !(c6611vc.getNativeVideoController() instanceof C6610tN)) {
                return;
            }
            ((C6610tN) this.f67039EH.getNativeVideoController()).m58832zB();
        }
    }

    public void YFl(Wwa wwa, C6766qO c6766qO, InterfaceC6291vc interfaceC6291vc) {
        setBackgroundColor(-16777216);
        this.f66860tN = wwa;
        this.f67040GA = c6766qO;
        this.pDU = interfaceC6291vc;
        this.f66861vc = "banner_ad";
        c6766qO.addView(this, new ViewGroup.LayoutParams(-2, -2));
        m59723wN();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: d_ */
    public void mo55675d_() {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: g_ */
    public void mo55676g_() {
    }

    public long getVideoProgress() {
        return this.Wwa;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: h_ */
    public void mo55677h_() {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: i_ */
    public void mo55678i_() {
        ImageView imageView = this.rkt;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.f67042qO = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.f67041lG = str;
    }
}
