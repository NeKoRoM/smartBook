package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.InterfaceC6075tN;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5987tN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.activity.AbstractC6421vc;
import com.bytedance.sdk.openadsdk.core.model.C6719qO;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6682Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.C6700tN;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.core.qsH.VOe;
import com.bytedance.sdk.openadsdk.core.qsH.pDU;
import com.bytedance.sdk.openadsdk.core.qsH.rkt;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.Sg */
/* JADX INFO: loaded from: classes12.dex */
public class C6568Sg extends C6766qO {
    public static float YFl = 100.0f;
    private final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl AlY;

    /* JADX INFO: renamed from: Sg */
    pDU f65953Sg;

    /* JADX INFO: renamed from: tN */
    rkt f65954tN;

    public C6568Sg(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl, AdSlot adSlot, String str) {
        super(yFl.f65810UI, yFl.f65809Sg, adSlot, str, yFl.f65820iY, !yFl.uGS);
        this.AlY = yFl;
    }

    private void DSW() {
        setBackupListener(new InterfaceC5987tN() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.Sg.1
            @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5987tN
            public boolean YFl(ViewGroup viewGroup, int i3) {
                try {
                    ((C6766qO) viewGroup).YoT();
                    C6568Sg.this.f65954tN = new rkt(viewGroup.getContext());
                    C6568Sg c6568Sg = C6568Sg.this;
                    c6568Sg.f65954tN.YFl(((C6766qO) c6568Sg).f66890eT, (C6766qO) viewGroup, C6568Sg.this.AlY.f65827mB);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m58563tN(com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
        if (pdu == null) {
            return;
        }
        double dM57005vc = pdu.m57005vc();
        double dDSW = pdu.DSW();
        double dQsH = pdu.qsH();
        double dNjR = pdu.NjR();
        int iM60090tN = C6957GS.m60090tN(this.qsH, (float) dM57005vc);
        int iM60090tN2 = C6957GS.m60090tN(this.qsH, (float) dDSW);
        int iM60090tN3 = C6957GS.m60090tN(this.qsH, (float) dQsH);
        int iM60090tN4 = C6957GS.m60090tN(this.qsH, (float) dNjR);
        if ((dNjR == 0.0d || dQsH == 0.0d) && this.dXO.mo56938tN() != 7) {
            return;
        }
        if (this.dXO.mo56938tN() == 7 && (pdu instanceof C6682Sg)) {
            FrameLayout frameLayoutRkt = ((C6682Sg) pdu).rkt();
            if (frameLayoutRkt != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                frameLayoutRkt.addView(this.YoT, layoutParams);
                return;
            }
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.YoT.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iM60090tN3, iM60090tN4);
        }
        layoutParams2.width = iM60090tN3;
        layoutParams2.height = iM60090tN4;
        layoutParams2.topMargin = iM60090tN2;
        layoutParams2.leftMargin = iM60090tN;
        layoutParams2.setMarginStart(iM60090tN);
        layoutParams2.setMarginEnd(layoutParams2.rightMargin);
        this.YoT.setLayoutParams(layoutParams2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public int AlY() {
        pDU pdu = this.f65953Sg;
        if (pdu != null) {
            return pdu.AlY();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    /* JADX INFO: renamed from: Sg */
    public void mo58301Sg() {
        pDU pdu = this.f65953Sg;
        if (pdu != null) {
            pdu.mo58301Sg();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    /* JADX INFO: renamed from: Sg */
    public void mo58533Sg(int i3) {
        pDU pdu = this.f65953Sg;
        if (pdu != null) {
            pdu.mo58533Sg(i3);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58564Sg(final com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
        if (pdu == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.Sg.2
            @Override // java.lang.Runnable
            public void run() {
                C6568Sg.this.m58563tN(pdu);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl() {
        pDU pdu = this.f65953Sg;
        if (pdu != null) {
            pdu.YFl();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl(int i3) {
        pDU pdu = this.f65953Sg;
        if (pdu != null) {
            pdu.YFl(i3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl(int i3, String str) {
        pDU pdu = this.f65953Sg;
        if (pdu != null) {
            pdu.YFl(i3, str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.component.adexpress.p116Sg.qsH
    public void YFl(View view, int i3, InterfaceC6075tN interfaceC6075tN) {
        if (i3 == -1 || interfaceC6075tN == null || i3 != 3) {
            super.YFl(view, i3, interfaceC6075tN);
        } else {
            mo58304wN();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5981EH
    public void YFl(com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY, com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
        this.dXO = alY;
        Wwa wwa = this.f66890eT;
        if (wwa != null && wwa.mo59270Pj()) {
            super.YFl(alY, pdu);
            return;
        }
        if (alY instanceof VOe) {
            VOe vOe = (VOe) alY;
            if (vOe.rkt() != null) {
                vOe.rkt().YFl((pDU) this);
            }
        }
        if (pdu != null && pdu.m57004tN()) {
            m58564Sg(pdu);
        }
        super.YFl(alY, pdu);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl(boolean z2) {
        pDU pdu = this.f65953Sg;
        if (pdu != null) {
            pdu.YFl(z2);
        }
        setSoundMute(z2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO
    protected boolean YFl(com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
        Wwa wwa = this.f66890eT;
        if ((wwa instanceof C6719qO) && ((C6719qO) wwa).m59469Wm() && pdu.m57004tN() && pdu.m56995Sg() == 1) {
            return false;
        }
        return super.YFl(pdu);
    }

    public View getBackupContainerBackgroundView() {
        if (m59579GA()) {
            return this.f65954tN.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        return m59579GA() ? this.f65954tN.getVideoContainer() : this.YoT;
    }

    public void setExpressVideoListenerProxy(pDU pdu) {
        this.f65953Sg = pdu;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    /* JADX INFO: renamed from: tN */
    public long mo58534tN() {
        pDU pdu = this.f65953Sg;
        if (pdu != null) {
            return pdu.mo58534tN();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO
    /* JADX INFO: renamed from: tN */
    protected C6287wN.YFl mo58565tN(int i3) {
        AbstractC6421vc abstractC6421vc;
        C6287wN.YFl yFlMo58565tN = super.mo58565tN(i3);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.AlY;
        if (yFl.uGS && (abstractC6421vc = yFl.f65811UT) != null) {
            yFlMo58565tN.f65265Sg = abstractC6421vc.NjR;
        }
        return yFlMo58565tN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO
    /* JADX INFO: renamed from: vc */
    protected void mo58303vc() {
        this.pDU = true;
        this.YoT = new FrameLayout(this.qsH);
        if (!C6700tN.YFl(this.f66890eT)) {
            addView(this.YoT, new FrameLayout.LayoutParams(-1, -1));
        }
        super.mo58303vc();
        com.bytedance.sdk.component.NjR.AlY webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        DSW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    /* JADX INFO: renamed from: wN */
    public void mo58304wN() {
        pDU pdu = this.f65953Sg;
        if (pdu != null) {
            pdu.mo58304wN();
        }
    }
}
