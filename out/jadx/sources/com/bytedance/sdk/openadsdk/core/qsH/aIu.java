package com.bytedance.sdk.openadsdk.core.qsH;

import android.view.View;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5987tN;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class aIu extends com.bytedance.sdk.component.adexpress.p116Sg.YFl<YFl> {
    private InterfaceC5987tN AlY;

    /* JADX INFO: renamed from: Sg */
    private YFl f66865Sg;
    AtomicBoolean YFl = new AtomicBoolean(false);

    /* JADX INFO: renamed from: tN */
    private final View f66866tN;

    /* JADX INFO: renamed from: vc */
    private final C5982GA f66867vc;

    /* JADX INFO: renamed from: wN */
    private com.bytedance.sdk.component.adexpress.p116Sg.DSW f66868wN;

    public aIu(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, C5982GA c5982ga) {
        this.f66866tN = view;
        this.f66867vc = c5982ga;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59568Sg() {
        if (this.YFl.get()) {
            return;
        }
        InterfaceC5987tN interfaceC5987tN = this.AlY;
        if (interfaceC5987tN == null || !interfaceC5987tN.YFl((C6766qO) this.f66866tN, 0)) {
            this.f66868wN.YFl(107, "backup false");
            return;
        }
        this.f66867vc.m56952wN().DSW();
        YFl yFl = (YFl) this.f66866tN.findViewWithTag("tt_express_backup_fl_tag_26");
        this.f66865Sg = yFl;
        if (yFl == null) {
            this.f66868wN.YFl(107, "backupview is null");
            return;
        }
        com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu = new com.bytedance.sdk.component.adexpress.p116Sg.pDU();
        YFl yFl2 = this.f66865Sg;
        float realWidth = yFl2 == null ? 0.0f : yFl2.getRealWidth();
        YFl yFl3 = this.f66865Sg;
        float realHeight = yFl3 != null ? yFl3.getRealHeight() : 0.0f;
        pdu.YFl(true);
        pdu.YFl(realWidth);
        pdu.m56996Sg(realHeight);
        this.f66868wN.YFl(this.f66865Sg, pdu);
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public YFl mo56939wN() {
        return this.f66865Sg;
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.AlY
    public void YFl(com.bytedance.sdk.component.adexpress.p116Sg.DSW dsw) {
        this.f66868wN = dsw;
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.qsH.aIu.1
            @Override // java.lang.Runnable
            public void run() {
                aIu.this.m59568Sg();
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.YFl
    public void YFl(InterfaceC5987tN interfaceC5987tN) {
        this.AlY = interfaceC5987tN;
    }
}
