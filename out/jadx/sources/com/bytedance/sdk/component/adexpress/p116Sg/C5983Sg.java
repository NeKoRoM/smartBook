package com.bytedance.sdk.component.adexpress.p116Sg;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.AlY;
import com.bytedance.sdk.component.adexpress.dynamic.YFl.YFl;
import com.bytedance.sdk.component.adexpress.dynamic.p122wN.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.p122wN.qsH;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.Sg.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C5983Sg implements InterfaceC5985nc {
    private qsH AlY;

    /* JADX INFO: renamed from: Sg */
    private YFl f64109Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private ThemeStatusBroadcastReceiver f64110tN;

    /* JADX INFO: renamed from: vc */
    private int f64111vc;

    /* JADX INFO: renamed from: wN */
    private C5982GA f64112wN;

    public C5983Sg(Context context, C5982GA c5982ga, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z2, qsH qsh, qsH qsh2, com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl yFl, YFl yFl2) {
        this.YFl = context;
        this.f64112wN = c5982ga;
        this.f64110tN = themeStatusBroadcastReceiver;
        this.AlY = qsh2;
        if (yFl2 != null) {
            this.f64109Sg = yFl2;
        } else {
            this.f64109Sg = new YFl(context, themeStatusBroadcastReceiver, z2, qsh, c5982ga, yFl);
        }
        this.f64109Sg.YFl(this.AlY);
        if (qsh instanceof DSW) {
            this.f64111vc = 3;
        } else {
            this.f64111vc = 2;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public AlY m56989Sg() {
        YFl yFl = this.f64109Sg;
        if (yFl != null) {
            return yFl.AlY();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc
    public void YFl() {
        YFl yFl = this.f64109Sg;
        if (yFl != null) {
            yFl.mo57303Sg();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc
    public boolean YFl(final InterfaceC5985nc.YFl yFl) {
        this.f64112wN.m56952wN().YFl(this.f64111vc);
        this.f64109Sg.YFl(new DSW() { // from class: com.bytedance.sdk.component.adexpress.Sg.Sg.1
            @Override // com.bytedance.sdk.component.adexpress.p116Sg.DSW
            public void YFl(int i3, String str) {
                C5983Sg.this.f64112wN.m56952wN().YFl(C5983Sg.this.f64111vc, i3, str, yFl.mo56991Sg(C5983Sg.this));
                if (yFl.mo56991Sg(C5983Sg.this)) {
                    yFl.YFl(C5983Sg.this);
                    return;
                }
                InterfaceC5981EH interfaceC5981EHMo56990Sg = yFl.mo56990Sg();
                if (interfaceC5981EHMo56990Sg == null) {
                    return;
                }
                interfaceC5981EHMo56990Sg.mo56940a_(i3);
            }

            @Override // com.bytedance.sdk.component.adexpress.p116Sg.DSW
            public void YFl(View view, pDU pdu) {
                if (yFl.mo56992tN()) {
                    return;
                }
                C5983Sg.this.f64112wN.m56952wN().mo56986wN(C5983Sg.this.f64111vc);
                C5983Sg.this.f64112wN.m56952wN().mo56984vc(C5983Sg.this.f64111vc);
                C5983Sg.this.f64112wN.m56952wN().mo56981nc();
                InterfaceC5981EH interfaceC5981EHMo56990Sg = yFl.mo56990Sg();
                if (interfaceC5981EHMo56990Sg == null) {
                    return;
                }
                interfaceC5981EHMo56990Sg.YFl(C5983Sg.this.f64109Sg, pdu);
                yFl.YFl(true);
            }
        });
        return true;
    }
}
