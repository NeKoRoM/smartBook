package com.bytedance.sdk.openadsdk.core.qsH;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.vc */
/* JADX INFO: loaded from: classes10.dex */
public class C6768vc extends com.bytedance.sdk.component.adexpress.dynamic.YFl.YFl {
    private final Runnable AlY;

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.sdk.component.adexpress.p116Sg.DSW f66925Sg;
    private final C5982GA YFl;

    /* JADX INFO: renamed from: tN */
    private final com.bytedance.sdk.component.qsH.qsH f66926tN;

    public C6768vc(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z2, com.bytedance.sdk.component.adexpress.dynamic.p122wN.qsH qsh, C5982GA c5982ga, com.bytedance.sdk.component.adexpress.dynamic.p121vc.YFl yFl) {
        super(context, themeStatusBroadcastReceiver, z2, qsh, c5982ga, yFl);
        this.f66926tN = new com.bytedance.sdk.component.qsH.qsH("dynamic_render_template") { // from class: com.bytedance.sdk.openadsdk.core.qsH.vc.1
            @Override // java.lang.Runnable
            public void run() {
                C6768vc.this.YFl.m56950tN();
                com.bytedance.sdk.openadsdk.core.pDU.m59523tN().post(C6768vc.this.AlY);
            }
        };
        this.AlY = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.vc.2
            @Override // java.lang.Runnable
            public void run() {
                if (C6768vc.this.f66925Sg != null) {
                    C6768vc c6768vc = C6768vc.this;
                    C6768vc.super.YFl(c6768vc.f66925Sg);
                }
            }
        };
        this.YFl = c5982ga;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.YFl.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo57303Sg() {
        super.mo57303Sg();
        com.bytedance.sdk.openadsdk.core.pDU.m59523tN().removeCallbacks(this.AlY);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.YFl.YFl, com.bytedance.sdk.component.adexpress.p116Sg.AlY
    public void YFl(com.bytedance.sdk.component.adexpress.p116Sg.DSW dsw) {
        this.f66925Sg = dsw;
        C6979mn.m60174Sg(this.f66926tN);
    }
}
