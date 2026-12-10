package com.bytedance.sdk.openadsdk.core.qsH;

import com.bytedance.adsdk.ugeno.core.InterfaceC5870EH;
import com.bytedance.sdk.openadsdk.AlY.AlY.InterfaceC6225wN;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.GA */
/* JADX INFO: loaded from: classes8.dex */
public class C6745GA implements InterfaceC5870EH, com.bytedance.sdk.component.adexpress.p116Sg.NjR {
    private final String AlY;

    /* JADX INFO: renamed from: Sg */
    private final String f66836Sg;
    private final InterfaceC6225wN YFl;

    /* JADX INFO: renamed from: tN */
    private final com.bytedance.sdk.openadsdk.core.model.Wwa f66837tN;

    /* JADX INFO: renamed from: wN */
    private long f66838wN;

    public C6745GA(InterfaceC6225wN interfaceC6225wN, String str, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str2) {
        this.YFl = interfaceC6225wN;
        this.f66836Sg = str;
        this.AlY = str2;
        this.f66837tN = wwa;
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    public void AlY() {
        this.YFl.YFl();
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    public void AlY(int i3) {
        if (i3 == 3) {
            this.YFl.AlY("dynamic_sub_render2_start");
        } else {
            this.YFl.AlY("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    public void DSW() {
        this.YFl.YFl(true);
        this.YFl.mo57823GA();
        C6979mn.m60175Sg(new com.bytedance.sdk.component.qsH.qsH("native_success") { // from class: com.bytedance.sdk.openadsdk.core.qsH.GA.2
            @Override // java.lang.Runnable
            public void run() {
                C6247tN.m57909Sg(C6745GA.this.f66837tN, C6745GA.this.f66836Sg, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    public void NjR() {
        this.YFl.mo57821EH();
    }

    @Override // com.bytedance.adsdk.ugeno.core.InterfaceC5870EH
    /* JADX INFO: renamed from: Sg */
    public void mo56570Sg() {
        this.YFl.mo57829wN("ugen_sub_analysis_end");
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    /* JADX INFO: renamed from: Sg */
    public void mo56980Sg(int i3) {
        if (i3 == 3) {
            this.YFl.AlY("dynamic_sub_analysis2_start");
        } else {
            this.YFl.AlY("dynamic_sub_analysis_start");
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.InterfaceC5870EH
    public void YFl() {
        this.YFl.mo57829wN("ugen_render_start");
        this.YFl.mo57829wN("ugen_sub_analysis_start");
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    public void YFl(int i3) {
        this.f66838wN = System.currentTimeMillis();
        if (i3 == 3) {
            this.YFl.mo57827tN("dynamic_render2_start");
        } else {
            this.YFl.mo57827tN("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    public void YFl(int i3, int i4, String str, boolean z2) {
        if (!z2) {
            this.YFl.YFl(true);
        }
        if (i3 == 3) {
            this.YFl.mo57825Sg(i4, "dynamic_render2_error");
        } else {
            this.YFl.mo57825Sg(i4, "dynamic_render_error");
        }
        C6763eT.YFl("NDR", i4, str, this.f66836Sg, this.AlY, this.f66837tN);
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    public void YFl(int i3, String str) {
        this.YFl.YFl(i3, str);
        C6763eT.YFl("Web", i3, str, this.f66836Sg, this.AlY, this.f66837tN);
    }

    @Override // com.bytedance.adsdk.ugeno.core.InterfaceC5870EH
    public void YFl(com.bytedance.adsdk.ugeno.core.pDU pdu) {
        if (pdu.YFl() == 0) {
            this.YFl.mo57829wN("ugen_sub_render_end");
            this.YFl.mo57828vc("ugen_render_success");
        } else {
            this.YFl.mo57826tN(pdu.YFl(), "ugen_render_error");
            C6763eT.YFl("UGen", pdu.YFl(), pdu.m56598Sg(), this.f66836Sg, this.AlY, this.f66837tN);
        }
        this.YFl.YFl(true);
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    public void YFl(boolean z2) {
        this.YFl.YFl(z2 ? 1 : 0);
    }

    /* JADX INFO: renamed from: eT */
    public void m59545eT() {
        this.YFl.mo57836eT();
        this.YFl.YoT();
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    /* JADX INFO: renamed from: nc */
    public void mo56981nc() {
        this.YFl.mo57822Sg();
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    public void qsH() {
        this.YFl.pDU();
    }

    @Override // com.bytedance.adsdk.ugeno.core.InterfaceC5870EH
    /* JADX INFO: renamed from: tN */
    public void mo56571tN() {
        this.YFl.mo57829wN("ugen_sub_render_start");
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    /* JADX INFO: renamed from: tN */
    public void mo56982tN(int i3) {
        if (i3 == 3) {
            this.YFl.AlY("dynamic_sub_analysis2_end");
        } else {
            this.YFl.AlY("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    /* JADX INFO: renamed from: vc */
    public void mo56983vc() {
        this.YFl.mo57824tN();
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    /* JADX INFO: renamed from: vc */
    public void mo56984vc(int i3) {
        final String str;
        System.currentTimeMillis();
        if (i3 == 3) {
            this.YFl.DSW("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.YFl.DSW("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.YFl.YFl(true);
        C6979mn.m60175Sg(new com.bytedance.sdk.component.qsH.qsH("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.qsH.GA.1
            @Override // java.lang.Runnable
            public void run() {
                C6247tN.m57909Sg(C6745GA.this.f66837tN, C6745GA.this.f66836Sg, str, (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    /* JADX INFO: renamed from: wN */
    public void mo56985wN() {
        this.YFl.mo57822Sg();
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.NjR
    /* JADX INFO: renamed from: wN */
    public void mo56986wN(int i3) {
        if (i3 == 3) {
            this.YFl.AlY("dynamic_sub_render2_end");
        } else {
            this.YFl.AlY("dynamic_sub_render_end");
        }
    }
}
