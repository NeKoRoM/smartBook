package com.bytedance.sdk.openadsdk.core.p168eT.p169Sg;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.pDU;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.bytedance.sdk.component.adexpress.p116Sg.DSW;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5981EH;
import com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc;
import com.bytedance.sdk.component.adexpress.p116Sg.qsH;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.p168eT.AlY.C6683tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class AlY implements InterfaceC5985nc {
    private ScheduledFuture<?> AlY;

    /* JADX INFO: renamed from: Sg */
    private C6683tN f66505Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private C5982GA f66506tN;

    /* JADX INFO: renamed from: wN */
    private AtomicBoolean f66507wN = new AtomicBoolean(false);

    /* JADX INFO: loaded from: classes13.dex */
    private class YFl implements Runnable {
        InterfaceC5985nc.YFl YFl;

        /* JADX INFO: renamed from: tN */
        private int f66510tN;

        YFl(int i3, InterfaceC5985nc.YFl yFl) {
            this.f66510tN = i3;
            this.YFl = yFl;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f66510tN == 1) {
                AlY.this.f66505Sg.YFl(true);
                AlY.this.YFl(this.YFl, 137, "real time out" + AlY.this.f66506tN.m56951vc());
            }
        }
    }

    public AlY(Context context, C6683tN c6683tN, qsH qsh, C5982GA c5982ga) {
        this.YFl = context;
        this.f66505Sg = c6683tN;
        this.f66506tN = c5982ga;
        this.f66505Sg.YFl(qsh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m59114Sg() {
        try {
            ScheduledFuture<?> scheduledFuture = this.AlY;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.AlY.cancel(false);
            this.AlY = null;
        } catch (Throwable th) {
            YoT.YFl("RenderInterceptor", "remove ugen time out task fail", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(InterfaceC5985nc.YFl yFl, int i3, String str) {
        InterfaceC5981EH interfaceC5981EHMo56990Sg;
        if (yFl.mo56992tN() || this.f66507wN.get()) {
            return;
        }
        m59114Sg();
        pDU pdu = new pDU();
        pdu.YFl(i3);
        pdu.YFl(str);
        ((com.bytedance.sdk.openadsdk.core.p168eT.AlY.YFl) this.f66506tN).Cfr().YFl(pdu);
        if (yFl.mo56991Sg(this)) {
            yFl.YFl(this);
        } else {
            if (yFl.mo56992tN() || (interfaceC5981EHMo56990Sg = yFl.mo56990Sg()) == null) {
                return;
            }
            yFl.YFl(true);
            interfaceC5981EHMo56990Sg.mo56940a_(i3);
        }
        this.f66507wN.getAndSet(true);
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc
    public void YFl() {
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc
    public boolean YFl(final InterfaceC5985nc.YFl yFl) {
        int iM56951vc = this.f66506tN.m56951vc();
        if (iM56951vc < 0) {
            YFl(yFl, 137, "time is ".concat(String.valueOf(iM56951vc)));
        } else {
            this.AlY = C6979mn.YFl().schedule(new YFl(1, yFl), iM56951vc, TimeUnit.MILLISECONDS);
            this.f66505Sg.YFl(new DSW() { // from class: com.bytedance.sdk.openadsdk.core.eT.Sg.AlY.1
                @Override // com.bytedance.sdk.component.adexpress.p116Sg.DSW
                public void YFl(int i3, String str) {
                    AlY.this.YFl(yFl, i3, str);
                }

                @Override // com.bytedance.sdk.component.adexpress.p116Sg.DSW
                public void YFl(View view, com.bytedance.sdk.component.adexpress.p116Sg.pDU pdu) {
                    AlY.this.m59114Sg();
                    if (yFl.mo56992tN()) {
                        return;
                    }
                    pDU pdu2 = new pDU();
                    pdu2.YFl(0);
                    ((com.bytedance.sdk.openadsdk.core.p168eT.AlY.YFl) AlY.this.f66506tN).Cfr().YFl(pdu2);
                    AlY.this.f66506tN.m56952wN().mo56981nc();
                    InterfaceC5981EH interfaceC5981EHMo56990Sg = yFl.mo56990Sg();
                    if (interfaceC5981EHMo56990Sg == null) {
                        return;
                    }
                    interfaceC5981EHMo56990Sg.YFl(AlY.this.f66505Sg, pdu);
                    yFl.YFl(true);
                }
            });
        }
        return true;
    }
}
