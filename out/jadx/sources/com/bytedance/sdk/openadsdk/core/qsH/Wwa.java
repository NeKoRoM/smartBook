package com.bytedance.sdk.openadsdk.core.qsH;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.adexpress.InterfaceC6075tN;
import com.bytedance.sdk.component.adexpress.p116Sg.C5983Sg;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.InterfaceC6308tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc;
import com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6682Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6683tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;

/* JADX INFO: loaded from: classes7.dex */
public class Wwa extends C6766qO implements InterfaceC5494tN.AlY, InterfaceC5494tN.tN {
    int AlY;
    private ViewOnClickListenerC6744EH Cfr;
    int DSW;

    /* JADX INFO: renamed from: Sg */
    boolean f66848Sg;
    int YFl;

    /* JADX INFO: renamed from: hQ */
    private com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl f66849hQ;

    /* JADX INFO: renamed from: mn */
    private long f66850mn;

    /* JADX INFO: renamed from: pq */
    private long f66851pq;

    /* JADX INFO: renamed from: tN */
    boolean f66852tN;

    /* JADX INFO: renamed from: vc */
    boolean f66853vc;

    /* JADX INFO: renamed from: wN */
    boolean f66854wN;

    /* JADX INFO: renamed from: zB */
    private InterfaceC6308tN f66855zB;

    public Wwa(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, AdSlot adSlot, String str) {
        super(context, wwa, adSlot, str, false, true);
        this.YFl = 1;
        this.f66848Sg = false;
        this.f66852tN = true;
        this.f66854wN = true;
        this.f66853vc = true;
        this.DSW = -1;
        DSW();
    }

    /* JADX INFO: renamed from: Sg */
    private void m59559Sg(long j3, long j4) {
        int iAbs = (int) Math.abs(((long) this.Wwa) - j3);
        int i3 = this.Wwa;
        if (i3 < 0 || iAbs > 500 || i3 > j4 || iAbs >= 500 || this.aIu.contains(this.f66903qO)) {
            return;
        }
        if (this.Wwa > j3) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.Wwa.3
                @Override // java.lang.Runnable
                public void run() {
                    Wwa.this.Cfr.setCanInterruptVideoPlay(true);
                    Wwa.this.Cfr.performClick();
                    Wwa wwa = Wwa.this;
                    wwa.m59581Sg(wwa.Wwa, wwa.f66903qO);
                }
            }, iAbs);
        } else {
            this.Cfr.setCanInterruptVideoPlay(true);
            this.Cfr.performClick();
            m59581Sg(this.Wwa, this.f66903qO);
        }
        this.aIu.add(this.f66903qO);
    }

    /* JADX INFO: renamed from: Sg */
    private void m59560Sg(final com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
        if (pdu == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.Wwa.2
            @Override // java.lang.Runnable
            public void run() {
                Wwa.this.m59561tN(pdu);
            }
        });
    }

    private void rkt() {
        try {
            this.f66849hQ = new com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl();
            ViewOnClickListenerC6744EH viewOnClickListenerC6744EH = new ViewOnClickListenerC6744EH(this.qsH, this.f66890eT, this.NjR, this.UZM);
            this.Cfr = viewOnClickListenerC6744EH;
            viewOnClickListenerC6744EH.setShouldCheckNetChange(false);
            this.Cfr.setControllerStatusCallBack(new C6611vc.Sg() { // from class: com.bytedance.sdk.openadsdk.core.qsH.Wwa.1
                @Override // com.bytedance.sdk.openadsdk.core.p161GA.p162Sg.C6611vc.Sg
                public void YFl(boolean z2, long j3, long j4, long j5, boolean z3) {
                    Wwa.this.f66849hQ.YFl = z2;
                    Wwa.this.f66849hQ.f67179wN = j3;
                    Wwa.this.f66849hQ.f67178vc = j4;
                    Wwa.this.f66849hQ.DSW = j5;
                    Wwa.this.f66849hQ.AlY = z3;
                }
            });
            this.Cfr.setVideoAdLoadListener(this);
            this.Cfr.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.NjR)) {
                this.Cfr.setIsAutoPlay(this.f66848Sg ? this.f66901nc.isAutoPlay() : this.f66852tN);
            } else if ("open_ad".equals(this.NjR)) {
                this.Cfr.setIsAutoPlay(true);
            } else {
                this.Cfr.setIsAutoPlay(this.f66852tN);
            }
            if ("open_ad".equals(this.NjR)) {
                this.Cfr.setIsQuiet(true);
            } else {
                boolean zMo59678tN = C6707lG.AlY().mo59678tN(String.valueOf(this.AlY));
                this.f66881Ne = zMo59678tN;
                this.Cfr.setIsQuiet(zMo59678tN);
            }
            this.Cfr.AlY();
        } catch (Exception unused) {
            this.Cfr = null;
        }
    }

    private void setShowAdInteractionView(boolean z2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m59561tN(@NonNull com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
        double dM57005vc = pdu.m57005vc();
        double dDSW = pdu.DSW();
        double dQsH = pdu.qsH();
        double dNjR = pdu.NjR();
        if ((dQsH == 0.0d || dNjR == 0.0d) && this.DSW != 7) {
            return;
        }
        int iM60090tN = C6957GS.m60090tN(this.qsH, (float) dM57005vc);
        int iM60090tN2 = C6957GS.m60090tN(this.qsH, (float) dDSW);
        int iM60090tN3 = C6957GS.m60090tN(this.qsH, (float) dQsH);
        int iM60090tN4 = C6957GS.m60090tN(this.qsH, (float) dNjR);
        float fMin = Math.min(Math.min(C6957GS.m60090tN(this.qsH, pdu.YoT()), C6957GS.m60090tN(this.qsH, pdu.m56994GA())), Math.min(C6957GS.m60090tN(this.qsH, pdu.pDU()), C6957GS.m60090tN(this.qsH, pdu.m56993EH())));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.YoT.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iM60090tN3, iM60090tN4);
        }
        layoutParams.width = iM60090tN3;
        layoutParams.height = iM60090tN4;
        layoutParams.topMargin = iM60090tN2;
        layoutParams.leftMargin = iM60090tN;
        layoutParams.setMarginStart(iM60090tN);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.YoT.setLayoutParams(layoutParams);
        this.YoT.removeAllViews();
        if (this.Cfr != null) {
            if (this.DSW == 7 && (pdu instanceof C6682Sg)) {
                FrameLayout frameLayoutRkt = ((C6682Sg) pdu).rkt();
                if (frameLayoutRkt != null) {
                    frameLayoutRkt.removeAllViews();
                    frameLayoutRkt.addView(this.Cfr, new FrameLayout.LayoutParams(-1, -1));
                }
            } else if (pdu.YFl() == null) {
                this.YoT.addView(this.Cfr);
            } else if (this.f66853vc) {
                pdu.YFl().setTag(com.bytedance.sdk.component.adexpress.dynamic.YFl.f64281vc, 1);
                ((FrameLayout) pdu.YFl()).removeAllViews();
                ((FrameLayout) pdu.YFl()).addView(this.Cfr, new FrameLayout.LayoutParams(-1, -1));
                this.f66853vc = false;
            }
            C6957GS.m60082Sg(this.YoT, fMin);
            this.Cfr.YFl(0L, true, false);
            AlY(this.AlY);
            if (!C6122EH.AlY(this.qsH) && !this.f66852tN && this.f66854wN) {
                this.Cfr.m59543wN();
            }
            if (TextUtils.equals("embeded_ad", this.NjR)) {
                return;
            }
            setShowAdInteractionView(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public int AlY() {
        ViewOnClickListenerC6744EH viewOnClickListenerC6744EH;
        if (this.YFl == 3 && (viewOnClickListenerC6744EH = this.Cfr) != null) {
            viewOnClickListenerC6744EH.AlY();
        }
        ViewOnClickListenerC6744EH viewOnClickListenerC6744EH2 = this.Cfr;
        if (viewOnClickListenerC6744EH2 == null || !viewOnClickListenerC6744EH2.getNativeVideoController().rkt()) {
            return this.YFl;
        }
        return 1;
    }

    void AlY(int i3) {
        int iMo59637Sg = C6707lG.AlY().mo59637Sg(i3);
        if (3 == iMo59637Sg) {
            this.f66848Sg = false;
            this.f66852tN = false;
        } else if (4 == iMo59637Sg) {
            this.f66848Sg = true;
        } else {
            int iM57470tN = C6122EH.m57470tN(C6707lG.YFl());
            if (1 == iMo59637Sg) {
                this.f66848Sg = false;
                this.f66852tN = Sco.AlY(iM57470tN);
            } else if (2 == iMo59637Sg) {
                if (Sco.m60134wN(iM57470tN) || Sco.AlY(iM57470tN) || Sco.m60129vc(iM57470tN)) {
                    this.f66848Sg = false;
                    this.f66852tN = true;
                }
            } else if (5 == iMo59637Sg && (Sco.AlY(iM57470tN) || Sco.m60129vc(iM57470tN))) {
                this.f66848Sg = false;
                this.f66852tN = true;
            }
        }
        if (this.f66852tN) {
            return;
        }
        this.YFl = 3;
    }

    protected void DSW() {
        this.YoT = new FrameLayout(this.qsH);
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.f66890eT;
        int iMo59319kU = wwa != null ? wwa.mo59319kU() : 0;
        this.AlY = iMo59319kU;
        AlY(iMo59319kU);
        rkt();
        addView(this.YoT, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    /* JADX INFO: renamed from: Sg */
    public void mo58301Sg() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl(int i3) {
        ViewOnClickListenerC6744EH viewOnClickListenerC6744EH = this.Cfr;
        if (viewOnClickListenerC6744EH == null) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.NativeExpressVideoView", "onChangeVideoState,ExpressVideoView is null !!!!!!!!!!!!");
            return;
        }
        if (i3 == 1) {
            viewOnClickListenerC6744EH.YFl(0L, true, false);
            return;
        }
        if (i3 == 2 || i3 == 3) {
            viewOnClickListenerC6744EH.setCanInterruptVideoPlay(true);
            this.Cfr.performClick();
        } else if (i3 == 4) {
            viewOnClickListenerC6744EH.getNativeVideoController().AlY();
        } else {
            if (i3 != 5) {
                return;
            }
            viewOnClickListenerC6744EH.YFl(0L, true, false);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.AlY
    public void YFl(int i3, int i4) {
        this.f66851pq = this.f66850mn;
        this.YFl = 4;
        InterfaceC6308tN interfaceC6308tN = this.f66855zB;
        if (interfaceC6308tN != null) {
            interfaceC6308tN.YFl(i3, i4);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl(int i3, String str) {
        this.Wwa = i3;
        this.f66903qO = str;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    public void YFl(long j3, long j4) {
        this.f66854wN = false;
        int i3 = this.YFl;
        if (i3 != 5 && i3 != 3 && j3 > this.f66851pq) {
            this.YFl = 2;
        }
        this.f66851pq = j3;
        this.f66850mn = j4;
        C5983Sg c5983Sg = this.f66878Ga;
        if (c5983Sg != null && c5983Sg.m56989Sg() != null) {
            this.f66878Ga.m56989Sg().setTimeUpdate(((int) (j4 - j3)) / 1000);
        }
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if (alY instanceof C6683tN) {
            ((C6683tN) alY).setTimeUpdate(((int) (j4 - j3)) / 1000);
        }
        m59559Sg(j3, j4);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.component.adexpress.p116Sg.qsH
    public void YFl(View view, int i3, InterfaceC6075tN interfaceC6075tN) {
        if (i3 == -1 || interfaceC6075tN == null) {
            return;
        }
        if (i3 != 11) {
            super.YFl(view, i3, interfaceC6075tN);
            return;
        }
        try {
            ViewOnClickListenerC6744EH viewOnClickListenerC6744EH = this.Cfr;
            if (viewOnClickListenerC6744EH != null) {
                viewOnClickListenerC6744EH.setCanInterruptVideoPlay(true);
                this.Cfr.performClick();
                if (this.f66876GA) {
                    this.Cfr.findViewById(C6956GA.f67451Lx).setVisibility(0);
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5981EH
    public void YFl(com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY, com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
        this.dXO = alY;
        this.DSW = alY.mo56938tN();
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY2 = this.dXO;
        if ((alY2 instanceof VOe) && ((VOe) alY2).rkt() != null) {
            ((VOe) this.dXO).rkt().YFl((pDU) this);
        }
        if (pdu != null && pdu.m57004tN()) {
            m59560Sg(pdu);
        }
        super.YFl(alY, pdu);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl(boolean z2) {
        ViewOnClickListenerC6744EH viewOnClickListenerC6744EH = this.Cfr;
        if (viewOnClickListenerC6744EH != null) {
            viewOnClickListenerC6744EH.setIsQuiet(z2);
            setSoundMute(z2);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: d_ */
    public void mo55675d_() {
        this.f66854wN = false;
        this.YFl = 2;
        InterfaceC6308tN interfaceC6308tN = this.f66855zB;
        if (interfaceC6308tN != null) {
            interfaceC6308tN.YFl(null);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: g_ */
    public void mo55676g_() {
        this.f66854wN = false;
        this.f66876GA = true;
        this.YFl = 3;
        InterfaceC6308tN interfaceC6308tN = this.f66855zB;
        if (interfaceC6308tN != null) {
            interfaceC6308tN.mo58029Sg(null);
        }
    }

    protected ViewOnClickListenerC6744EH getExpressVideoView() {
        return this.Cfr;
    }

    public InterfaceC6308tN getVideoAdListener() {
        return this.f66855zB;
    }

    @Nullable
    public InterfaceC5494tN getVideoController() {
        ViewOnClickListenerC6744EH viewOnClickListenerC6744EH = this.Cfr;
        if (viewOnClickListenerC6744EH != null) {
            return viewOnClickListenerC6744EH.getNativeVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl getVideoModel() {
        return this.f66849hQ;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: h_ */
    public void mo55677h_() {
        this.f66854wN = false;
        this.f66876GA = false;
        this.YFl = 2;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.tN
    /* JADX INFO: renamed from: i_ */
    public void mo55678i_() {
        this.f66854wN = false;
        this.YFl = 5;
        C5983Sg c5983Sg = this.f66878Ga;
        if (c5983Sg != null && c5983Sg.m56989Sg() != null) {
            this.f66878Ga.m56989Sg().onvideoComplate();
        }
        InterfaceC6308tN interfaceC6308tN = this.f66855zB;
        if (interfaceC6308tN != null) {
            interfaceC6308tN.mo58030tN(null);
        }
        com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY = this.dXO;
        if (alY instanceof C6683tN) {
            ((C6683tN) alY).onvideoComplate();
        }
    }

    public void setVideoAdListener(InterfaceC6308tN interfaceC6308tN) {
        this.f66855zB = interfaceC6308tN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    /* JADX INFO: renamed from: tN */
    public long mo58534tN() {
        return this.f66851pq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    /* JADX INFO: renamed from: wN */
    public void mo58304wN() {
    }
}
