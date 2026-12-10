package com.bytedance.sdk.openadsdk.component.reward.p157Sg;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.p116Sg.pDU;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6320vc;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6542wN;
import com.bytedance.sdk.openadsdk.component.reward.YFl.YFl;
import com.bytedance.sdk.openadsdk.component.reward.view.C6568Sg;
import com.bytedance.sdk.openadsdk.component.reward.view.DSW;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.model.C6719qO;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.Sg.wN */
/* JADX INFO: loaded from: classes10.dex */
public class C6495wN extends AbstractC6491Sg implements InterfaceC6320vc {

    /* JADX INFO: renamed from: EH */
    private final C6719qO f65719EH;
    private boolean rkt;

    public C6495wN(YFl yFl) {
        super(yFl);
        this.f65719EH = (C6719qO) yFl.f65809Sg;
    }

    public static void YFl(Wwa wwa, boolean z2, String str) {
        HashMap map = new HashMap();
        map.put("is_backup", Boolean.valueOf(z2));
        C6247tN.YFl("choose_ad_start_show", wwa, str, map);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("req_id", wwa.ivp());
            jSONObject.put("is_backup", z2);
        } catch (JSONException unused) {
        }
        C6897tN.YFl().YFl("choose_ad_start_show", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void DSW() {
    }

    /* JADX INFO: renamed from: Sg */
    public void m58349Sg(boolean z2) {
        if (this.rkt) {
            return;
        }
        HashMap map = new HashMap();
        map.put("has_focus", Boolean.valueOf(z2));
        C6247tN.YFl("choose_ad_focus_changed", this.f65719EH, this.YFl.f65835wN, map);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public boolean mo58342Sg() {
        return this.rkt;
    }

    @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6320vc
    public void YFl(int i3, long j3) {
        this.rkt = true;
        int i4 = i3 - 1;
        this.f65719EH.m59470ko(i4);
        C6247tN.YFl(this.f65719EH, this.YFl.f65835wN, i3, j3);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl(this.f65719EH.m59471rQ(), i4, this.YFl.AlY);
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.Sg.wN.1
            @Override // java.lang.Runnable
            public void run() {
                C6495wN.this.mo58338YI();
                C6495wN c6495wN = C6495wN.this;
                YFl yFl = c6495wN.YFl;
                if (yFl.f65823ko) {
                    c6495wN.m58336Ga();
                    C6495wN.this.YFl.f65803GS.m58535Sg();
                } else {
                    C6542wN.YFl yFlM58539vc = yFl.f65803GS.m58539vc();
                    if (yFlM58539vc != null) {
                        yFlM58539vc.rkt();
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void YFl(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6320vc
    public void YFl(pDU pdu) {
        this.YFl.f65813YI.YFl().m58564Sg(pdu);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    public void YFl(DSW dsw) {
        if (C6493tN.YFl(this.f65719EH)) {
            C6493tN.YFl(this.f65719EH, dsw, this.YFl);
        } else {
            super.YFl(dsw);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: YI */
    public void mo58338YI() {
        C6706hQ jsObject;
        if (this.YFl.f65810UI.isFinishing()) {
            return;
        }
        if (this.YFl.f65813YI.qsH() || this.rkt) {
            super.mo58338YI();
            if (this.YFl.f65813YI.qsH()) {
                m58336Ga();
                this.YFl.f65803GS.m58535Sg();
                return;
            }
            return;
        }
        C6568Sg c6568SgYFl = this.YFl.f65813YI.YFl();
        if (c6568SgYFl == null || (jsObject = c6568SgYFl.getJsObject()) == null) {
            return;
        }
        jsObject.YFl(this);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    protected boolean dXO() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: vc */
    public boolean mo58325vc() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg
    /* JADX INFO: renamed from: wN */
    public boolean mo58326wN() {
        return true;
    }
}
