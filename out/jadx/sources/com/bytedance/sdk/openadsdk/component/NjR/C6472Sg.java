package com.bytedance.sdk.openadsdk.component.NjR;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.adexpress.InterfaceC6075tN;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.p116Sg.pDU;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6682Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.C6700tN;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.NjR.Sg */
/* JADX INFO: loaded from: classes2.dex */
public class C6472Sg extends C6766qO {
    private InterfaceC5494tN.YFl AlY;

    /* JADX INFO: renamed from: Sg */
    private FrameLayout f65672Sg;
    boolean YFl;

    /* JADX INFO: renamed from: tN */
    private com.bytedance.sdk.openadsdk.component.p159vc.YFl f65673tN;

    public C6472Sg(@NonNull Context context, Wwa wwa, AdSlot adSlot, String str) {
        super(context, wwa, adSlot, str, true, true);
        this.YFl = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m58300tN(pDU pdu) {
        if (pdu == null) {
            return;
        }
        if (pdu.YFl() != null) {
            if (this.YFl) {
                pdu.YFl().setTag(com.bytedance.sdk.component.adexpress.dynamic.YFl.f64281vc, 1);
                ((FrameLayout) pdu.YFl()).removeAllViews();
                FrameLayout frameLayout = (FrameLayout) pdu.YFl();
                this.f65672Sg = frameLayout;
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).gravity = 17;
                this.YFl = false;
                return;
            }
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
                frameLayoutRkt.addView(this.f65672Sg, layoutParams);
                return;
            }
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f65672Sg.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iM60090tN3, iM60090tN4);
        }
        layoutParams2.width = iM60090tN3;
        layoutParams2.height = iM60090tN4;
        layoutParams2.topMargin = iM60090tN2;
        layoutParams2.leftMargin = iM60090tN;
        layoutParams2.setMarginStart(iM60090tN);
        layoutParams2.setMarginEnd(layoutParams2.rightMargin);
        this.f65672Sg.setLayoutParams(layoutParams2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    /* JADX INFO: renamed from: Sg */
    public void mo58301Sg() {
        super.mo58301Sg();
    }

    /* JADX INFO: renamed from: Sg */
    public void m58302Sg(final pDU pdu) {
        if (pdu == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.NjR.Sg.1
            @Override // java.lang.Runnable
            public void run() {
                C6472Sg.this.m58300tN(pdu);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl() {
        com.bytedance.sdk.openadsdk.component.p159vc.YFl yFl = this.f65673tN;
        if (yFl != null) {
            yFl.YFl(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl(int i3) {
        super.YFl(i3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    public void YFl(int i3, String str) {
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
    public void YFl(com.bytedance.sdk.component.adexpress.p116Sg.AlY<? extends View> alY, pDU pdu) {
        this.dXO = alY;
        if (pdu != null && pdu.m57004tN()) {
            m58302Sg(pdu);
        }
        super.YFl(alY, pdu);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO
    protected void YFl(C5982GA.YFl yFl) {
        yFl.m56978wN(com.bytedance.sdk.openadsdk.component.DSW.YFl.m58299Sg());
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO
    protected void YFl(JSONObject jSONObject) {
        Wwa wwa = this.f66890eT;
        com.bytedance.sdk.openadsdk.component.DSW.YFl.YFl(jSONObject, wwa == null ? 0 : wwa.mo59319kU());
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO
    public int getDynamicShowType() {
        if (this.dXO == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO
    protected int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.component.DSW.YFl.YFl(this.f66890eT, C6707lG.AlY().DSW(String.valueOf(this.f66890eT.mo59319kU())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.f65672Sg;
    }

    public void setExpressVideoListenerProxy(InterfaceC5494tN.YFl yFl) {
        this.AlY = yFl;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.p159vc.YFl yFl) {
        this.f65673tN = yFl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO
    /* JADX INFO: renamed from: vc */
    protected void mo58303vc() {
        this.pDU = true;
        this.f65672Sg = new FrameLayout(this.qsH);
        if (!C6700tN.YFl(this.f66890eT)) {
            addView(this.f65672Sg, new FrameLayout.LayoutParams(-1, -1));
        }
        super.mo58303vc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.C6766qO, com.bytedance.sdk.openadsdk.core.qsH.pDU
    /* JADX INFO: renamed from: wN */
    public void mo58304wN() {
        com.bytedance.sdk.openadsdk.component.p159vc.YFl yFl = this.f65673tN;
        if (yFl != null) {
            yFl.mo58107Sg(this);
        }
    }
}
