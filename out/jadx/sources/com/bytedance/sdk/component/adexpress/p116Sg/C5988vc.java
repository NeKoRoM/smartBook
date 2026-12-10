package com.bytedance.sdk.component.adexpress.p116Sg;

import android.content.Context;
import android.view.View;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.Sg.vc */
/* JADX INFO: loaded from: classes6.dex */
public class C5988vc implements InterfaceC5985nc {

    /* JADX INFO: renamed from: Sg */
    private YFl f64131Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private C5982GA f64132tN;

    public C5988vc(Context context, C5982GA c5982ga, YFl yFl) {
        this.YFl = context;
        this.f64131Sg = yFl;
        this.f64132tN = c5982ga;
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc
    public void YFl() {
    }

    public void YFl(InterfaceC5987tN interfaceC5987tN) {
        this.f64131Sg.YFl(interfaceC5987tN);
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc
    public boolean YFl(final InterfaceC5985nc.YFl yFl) {
        this.f64132tN.m56952wN().mo56983vc();
        this.f64131Sg.YFl(new DSW() { // from class: com.bytedance.sdk.component.adexpress.Sg.vc.1
            @Override // com.bytedance.sdk.component.adexpress.p116Sg.DSW
            public void YFl(int i3, String str) {
                InterfaceC5981EH interfaceC5981EHMo56990Sg = yFl.mo56990Sg();
                if (interfaceC5981EHMo56990Sg != null) {
                    interfaceC5981EHMo56990Sg.mo56940a_(i3);
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.p116Sg.DSW
            public void YFl(View view, pDU pdu) {
                if (yFl.mo56992tN()) {
                    return;
                }
                InterfaceC5981EH interfaceC5981EHMo56990Sg = yFl.mo56990Sg();
                if (interfaceC5981EHMo56990Sg != null) {
                    interfaceC5981EHMo56990Sg.YFl(C5988vc.this.f64131Sg, pdu);
                }
                yFl.YFl(true);
            }
        });
        return true;
    }
}
