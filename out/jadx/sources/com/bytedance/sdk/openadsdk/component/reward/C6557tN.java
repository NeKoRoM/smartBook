package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5493Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.core.model.Wwa;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.tN */
/* JADX INFO: loaded from: classes6.dex */
public class C6557tN implements InterfaceC5494tN {
    private final com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl DSW;
    private final YFl YFl;
    private com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl.InterfaceC28297YFl qsH;

    /* JADX INFO: renamed from: vc */
    private final Wwa f65937vc;

    /* JADX INFO: renamed from: wN */
    private boolean f65938wN;

    /* JADX INFO: renamed from: Sg */
    private boolean f65935Sg = true;

    /* JADX INFO: renamed from: tN */
    private long f65936tN = 0;
    private boolean AlY = false;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.tN$YFl */
    /* JADX INFO: loaded from: classes10.dex */
    private static class YFl implements com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl {
        private CountDownTimer AlY;
        private final com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl DSW;

        /* JADX INFO: renamed from: Sg */
        private long f65939Sg;
        private final long YFl;
        private final com.bytedance.sdk.openadsdk.AlY.DSW qsH;

        /* JADX INFO: renamed from: tN */
        private int f65940tN = 0;

        /* JADX INFO: renamed from: vc */
        private long f65941vc;

        /* JADX INFO: renamed from: wN */
        private InterfaceC5494tN.YFl f65942wN;

        public YFl(long j3, com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl, com.bytedance.sdk.openadsdk.AlY.DSW dsw) {
            this.YFl = j3;
            this.DSW = yFl;
            this.qsH = dsw;
        }

        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
        public int AlY() {
            return 0;
        }

        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
        public boolean DSW() {
            return this.f65940tN == 2;
        }

        /* JADX INFO: renamed from: EH */
        public long m58555EH() {
            return this.f65941vc;
        }

        /* JADX INFO: renamed from: GA */
        public int m58556GA() {
            return 0;
        }

        public void NjR() {
            if (this.f65940tN == 1) {
                return;
            }
            this.f65940tN = 1;
            final long jPDU = pDU();
            final long j3 = jPDU - this.f65939Sg;
            CountDownTimer countDownTimer = new CountDownTimer(j3, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.tN.YFl.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    YFl.this.f65940tN = 4;
                    YFl.this.f65941vc = jPDU;
                    if (YFl.this.f65942wN != null) {
                        YFl.this.f65942wN.YFl(YFl.this.m58555EH(), 100);
                    }
                    C6250EH.YFl yFl = new C6250EH.YFl();
                    yFl.YFl(jPDU);
                    yFl.m57933tN(jPDU);
                    yFl.m57928Sg(YFl.this.YoT());
                    yFl.AlY(YFl.this.m58556GA());
                    com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.m57953Sg(YFl.this.DSW, yFl, YFl.this.qsH);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j4) {
                    long j5 = (j3 - j4) + YFl.this.f65939Sg;
                    YFl.this.f65941vc = j5;
                    if (YFl.this.f65942wN != null) {
                        YFl.this.f65942wN.YFl(j5, jPDU);
                    }
                }
            };
            this.AlY = countDownTimer;
            countDownTimer.start();
        }

        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
        /* JADX INFO: renamed from: Sg */
        public boolean mo55353Sg() {
            return false;
        }

        public void YFl(long j3) {
            this.f65939Sg = j3;
        }

        public void YFl(InterfaceC5494tN.YFl yFl) {
            this.f65942wN = yFl;
        }

        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
        public boolean YFl() {
            return false;
        }

        public long YoT() {
            return 0L;
        }

        /* JADX INFO: renamed from: eT */
        public void m58557eT() {
            this.f65940tN = 0;
            CountDownTimer countDownTimer = this.AlY;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.AlY = null;
            }
            if (this.f65942wN != null) {
                this.f65942wN = null;
            }
        }

        /* JADX INFO: renamed from: nc */
        public void m58558nc() {
            this.f65940tN = 2;
            this.f65939Sg = this.f65941vc;
            CountDownTimer countDownTimer = this.AlY;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.AlY = null;
            }
        }

        public long pDU() {
            return this.YFl;
        }

        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
        public boolean qsH() {
            return this.f65940tN == 0;
        }

        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
        /* JADX INFO: renamed from: tN */
        public boolean mo55360tN() {
            return false;
        }

        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
        /* JADX INFO: renamed from: vc */
        public boolean mo55361vc() {
            return this.f65940tN == 1;
        }

        @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl
        /* JADX INFO: renamed from: wN */
        public int mo55362wN() {
            return 0;
        }
    }

    public C6557tN(Wwa wwa, com.bytedance.sdk.openadsdk.AlY.DSW dsw) {
        com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl yFl = new com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.tN.1
        };
        this.DSW = yFl;
        this.f65937vc = wwa;
        C5500Sg c5500SgBPI = wwa.BPI();
        long j3 = 10;
        long jM55713H = c5500SgBPI != null ? (long) c5500SgBPI.m55713H() : 10L;
        if (jM55713H <= 0) {
            c5500SgBPI.m55735p(10.0d);
        } else {
            j3 = jM55713H;
        }
        this.YFl = new YFl(j3 * 1000, yFl, dsw);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void AlY() {
        mo55668tN();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void AlY(boolean z2) {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public int DSW() {
        return 0;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: EH */
    public boolean mo55659EH() {
        return this.f65938wN;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: GA */
    public InterfaceC5493Sg mo55660GA() {
        return null;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public long NjR() {
        return mo55672wN();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Sg */
    public void mo55661Sg() {
        this.YFl.NjR();
        C6250EH.YFl yFl = new C6250EH.YFl();
        yFl.YFl(mo55672wN());
        yFl.m57933tN(qsH());
        yFl.m57928Sg(mo55671vc());
        com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.m57952Sg(this.DSW, yFl);
        com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl.InterfaceC28297YFl interfaceC28297YFl = this.qsH;
        if (interfaceC28297YFl != null) {
            interfaceC28297YFl.YFl(1);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Sg */
    public void mo55662Sg(long j3) {
        this.f65936tN = j3;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Sg */
    public void mo55663Sg(C5501tN c5501tN) {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: Sg */
    public void mo55664Sg(boolean z2) {
        this.AlY = z2;
    }

    public com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl Wwa() {
        return this.DSW;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl() {
        this.YFl.m58558nc();
        C6250EH.YFl yFl = new C6250EH.YFl();
        yFl.YFl(mo55672wN());
        yFl.m57933tN(qsH());
        yFl.m57928Sg(mo55671vc());
        com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(this.DSW, yFl);
        com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl.InterfaceC28297YFl interfaceC28297YFl = this.qsH;
        if (interfaceC28297YFl != null) {
            interfaceC28297YFl.YFl(2);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(long j3) {
        this.YFl.YFl(j3);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(InterfaceC5494tN.AlY alY) {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(InterfaceC5494tN.Sg sg) {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(InterfaceC5494tN.YFl yFl) {
        this.YFl.YFl(yFl);
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl.InterfaceC28297YFl interfaceC28297YFl) {
        this.qsH = interfaceC28297YFl;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(boolean z2) {
        this.f65935Sg = z2;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public void YFl(boolean z2, int i3) {
        mo55668tN();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public boolean YFl(C5501tN c5501tN) {
        this.AlY = c5501tN.qsH();
        if (c5501tN.DSW() > 0) {
            this.YFl.YFl(c5501tN.DSW());
        }
        com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(this.f65937vc, this.DSW, c5501tN);
        this.YFl.NjR();
        return true;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl YoT() {
        return this.YFl;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: eT */
    public boolean mo55665eT() {
        return false;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: lG */
    public boolean mo55666lG() {
        return false;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: nc */
    public int mo55667nc() {
        return com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.YFl.m55653a(this.YFl.f65941vc, this.YFl.YFl);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public boolean pDU() {
        return this.AlY;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public long qsH() {
        return this.YFl.pDU();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    public boolean rkt() {
        return false;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: tN */
    public void mo55668tN() {
        this.YFl.m58557eT();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: tN */
    public void mo55669tN(long j3) {
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: tN */
    public void mo55670tN(boolean z2) {
        this.f65938wN = z2;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: vc */
    public long mo55671vc() {
        return 0L;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: wN */
    public long mo55672wN() {
        return this.YFl.m58555EH();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN
    /* JADX INFO: renamed from: wN */
    public void mo55673wN(boolean z2) {
    }
}
