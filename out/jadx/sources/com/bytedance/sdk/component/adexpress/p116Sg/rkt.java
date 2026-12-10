package com.bytedance.sdk.component.adexpress.p116Sg;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.AlY.AlY;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class rkt implements InterfaceC5985nc {
    private C5982GA AlY;

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.sdk.component.adexpress.p125wN.YFl f64124Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private qsH f64125tN;

    /* JADX INFO: renamed from: vc */
    private AtomicBoolean f64126vc = new AtomicBoolean(false);

    /* JADX INFO: renamed from: wN */
    private ScheduledFuture<?> f64127wN;

    /* JADX INFO: loaded from: classes4.dex */
    private class YFl implements Runnable {
        InterfaceC5985nc.YFl YFl;

        /* JADX INFO: renamed from: tN */
        private int f64130tN;

        public YFl(int i3, InterfaceC5985nc.YFl yFl) {
            this.f64130tN = i3;
            this.YFl = yFl;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f64130tN == 1) {
                rkt.this.f64124Sg.YFl(true);
                rkt.this.YFl(this.YFl, 107, null);
            }
        }
    }

    public rkt(Context context, C5982GA c5982ga, com.bytedance.sdk.component.adexpress.p125wN.YFl yFl, qsH qsh) {
        this.YFl = context;
        this.AlY = c5982ga;
        this.f64125tN = qsh;
        this.f64124Sg = yFl;
        yFl.YFl(this.f64125tN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(InterfaceC5985nc.YFl yFl, int i3, String str) {
        InterfaceC5981EH interfaceC5981EHMo56990Sg;
        if (yFl.mo56992tN() || this.f64126vc.get()) {
            return;
        }
        m57010tN();
        this.AlY.m56952wN().YFl(i3, str);
        if (yFl.mo56991Sg(this)) {
            yFl.YFl(this);
        } else {
            if (yFl.mo56992tN() || (interfaceC5981EHMo56990Sg = yFl.mo56990Sg()) == null) {
                return;
            }
            yFl.YFl(true);
            interfaceC5981EHMo56990Sg.mo56940a_(i3);
        }
        this.f64126vc.getAndSet(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m57010tN() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f64127wN;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.f64127wN.cancel(false);
            this.f64127wN = null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    public com.bytedance.sdk.component.adexpress.p125wN.YFl m57011Sg() {
        return this.f64124Sg;
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc
    public void YFl() {
        this.f64124Sg.AlY();
        m57010tN();
    }

    @Override // com.bytedance.sdk.component.adexpress.p116Sg.InterfaceC5985nc
    public boolean YFl(final InterfaceC5985nc.YFl yFl) {
        int iM56951vc = this.AlY.m56951vc();
        if (iM56951vc < 0) {
            YFl(yFl, 107, "time is ".concat(String.valueOf(iM56951vc)));
        } else {
            this.f64127wN = AlY.YFl(new YFl(1, yFl), iM56951vc, TimeUnit.MILLISECONDS);
            this.f64124Sg.YFl(new DSW() { // from class: com.bytedance.sdk.component.adexpress.Sg.rkt.1
                @Override // com.bytedance.sdk.component.adexpress.p116Sg.DSW
                public void YFl(int i3, String str) {
                    rkt.this.YFl(yFl, i3, str);
                }

                @Override // com.bytedance.sdk.component.adexpress.p116Sg.DSW
                public void YFl(View view, pDU pdu) {
                    InterfaceC5981EH interfaceC5981EHMo56990Sg;
                    rkt.this.m57010tN();
                    if (yFl.mo56992tN() || (interfaceC5981EHMo56990Sg = yFl.mo56990Sg()) == null) {
                        return;
                    }
                    interfaceC5981EHMo56990Sg.YFl(rkt.this.f64124Sg, pdu);
                    yFl.YFl(true);
                }
            });
        }
        return true;
    }
}
