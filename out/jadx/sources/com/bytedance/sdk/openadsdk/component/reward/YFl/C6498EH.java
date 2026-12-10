package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.p168eT.p170tN.C6701Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6704Sg;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.EH */
/* JADX INFO: loaded from: classes14.dex */
public class C6498EH {
    private volatile long DSW;

    /* JADX INFO: renamed from: GA */
    private AbstractViewOnTouchListenerC5858Sg f65731GA;
    private String NjR;

    /* JADX INFO: renamed from: Sg */
    private final YFl f65732Sg;
    final com.bytedance.sdk.openadsdk.core.model.Wwa YFl;

    /* JADX INFO: renamed from: lG */
    private boolean f65734lG;
    private AbstractViewOnTouchListenerC5858Sg pDU;
    private volatile long qsH;

    /* JADX INFO: renamed from: tN */
    private FrameLayout f65736tN;

    /* JADX INFO: renamed from: vc */
    private volatile long f65737vc;
    private final AtomicBoolean AlY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: wN */
    private final AtomicBoolean f65738wN = new AtomicBoolean(false);

    /* JADX INFO: renamed from: nc */
    private final AtomicBoolean f65735nc = new AtomicBoolean(false);

    /* JADX INFO: renamed from: eT */
    private long f65733eT = 0;
    private long YoT = 0;

    /* JADX INFO: renamed from: EH */
    private String f65730EH = null;
    private boolean rkt = false;

    public C6498EH(YFl yFl) {
        this.f65732Sg = yFl;
        this.YFl = yFl.f65809Sg;
        this.NjR = yFl.f65835wN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pDU() {
        com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFlMo59238CR;
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl;
        if (wwa == null || (yFlMo59238CR = wwa.mo59238CR()) == null) {
            return;
        }
        C6701Sg c6701Sg = new C6701Sg(this.f65732Sg.f65810UI, this.YFl, yFlMo59238CR, this.NjR, new InterfaceC6704Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.EH.3
            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN
            /* JADX INFO: renamed from: Sg */
            public void mo58371Sg(String str) {
                C6498EH c6498eh = C6498EH.this;
                C6247tN.YFl(c6498eh.YFl, true, c6498eh.NjR, "success", SystemClock.elapsedRealtime() - C6498EH.this.YoT, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6704Sg
            public void YFl() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6704Sg
            public void YFl(int i3, String str) {
                C6498EH.this.f65738wN.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN
            public void YFl(int i3, String str, String str2) {
                C6498EH.this.f65738wN.set(false);
                C6498EH c6498eh = C6498EH.this;
                C6247tN.YFl(c6498eh.YFl, true, c6498eh.NjR, C14170v8.f.f104067e, SystemClock.elapsedRealtime() - C6498EH.this.YoT, str2, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, i3, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6704Sg
            public void YFl(AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg) {
                C6498EH.this.pDU = abstractViewOnTouchListenerC5858Sg;
                C6498EH.this.f65738wN.set(true);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN
            public void YFl(String str) {
                C6498EH.this.YoT = SystemClock.elapsedRealtime();
            }
        });
        c6701Sg.YFl(new com.bytedance.sdk.openadsdk.core.p168eT.p172wN.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.EH.4
            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo58372Sg() {
                C6498EH.this.rkt = true;
                C6498EH.this.f65732Sg.f65826lu.mo58585nc().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.YFl
            public String YFl() {
                return "overlay";
            }
        });
        c6701Sg.YFl();
        c6701Sg.YFl(this.f65732Sg.f65826lu.mo58585nc());
    }

    public boolean AlY() {
        return this.rkt;
    }

    public void DSW() {
        m58367nc();
        NjR();
        AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = this.f65731GA;
        if (abstractViewOnTouchListenerC5858Sg != null) {
            this.f65736tN.addView(abstractViewOnTouchListenerC5858Sg.NjR(), new FrameLayout.LayoutParams(this.f65731GA.m56540pq(), this.f65731GA.m56538mn()));
        }
    }

    /* JADX INFO: renamed from: GA */
    public boolean m58364GA() {
        return this.f65738wN.get();
    }

    public void NjR() {
        if (this.qsH <= 0 || this.DSW <= 0 || this.f65735nc.getAndSet(true)) {
            return;
        }
        C6247tN.m57903Sg(this.DSW - this.qsH, this.YFl, this.NjR, this.f65730EH);
    }

    /* JADX INFO: renamed from: Sg */
    void m58365Sg() {
        this.f65736tN = (FrameLayout) this.f65732Sg.f65827mB.findViewById(C6956GA.f67440EH);
    }

    public void YFl() {
        if (this.f65734lG) {
            return;
        }
        this.f65734lG = true;
        m58365Sg();
    }

    public void YFl(int i3) {
        C6957GS.YFl((View) this.f65736tN, i3);
    }

    public boolean YoT() {
        return this.AlY.get();
    }

    /* JADX INFO: renamed from: eT */
    public void m58366eT() {
        C6247tN.YFl(SystemClock.elapsedRealtime() - this.qsH, this.YFl, this.NjR);
    }

    /* JADX INFO: renamed from: nc */
    public void m58367nc() {
        C6247tN.m57913tN(this.YFl, this.NjR);
    }

    public void qsH() {
        AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg = this.pDU;
        if (abstractViewOnTouchListenerC5858Sg != null) {
            this.f65736tN.addView(abstractViewOnTouchListenerC5858Sg.NjR(), new FrameLayout.LayoutParams(this.pDU.m56540pq(), this.pDU.m56538mn()));
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58368tN() {
        com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFlHaH;
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl;
        if (wwa == null || (yFlHaH = wwa.HaH()) == null) {
            return;
        }
        C6701Sg c6701Sg = new C6701Sg(this.f65732Sg.f65810UI, this.YFl, yFlHaH, this.NjR, new InterfaceC6704Sg() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.EH.1
            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN
            /* JADX INFO: renamed from: Sg */
            public void mo58371Sg(String str) {
                C6498EH.this.f65730EH = str;
                C6498EH c6498eh = C6498EH.this;
                C6247tN.YFl(c6498eh.YFl, false, c6498eh.NjR, "success", SystemClock.elapsedRealtime() - C6498EH.this.f65733eT, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6704Sg
            public void YFl() {
                C6498EH.this.m58370wN();
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6704Sg
            public void YFl(int i3, String str) {
                C6498EH.this.AlY.set(false);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C6498EH c6498eh = C6498EH.this;
                C6247tN.YFl(c6498eh.YFl, c6498eh.NjR, jElapsedRealtime - C6498EH.this.f65737vc, i3, str, (String) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN
            public void YFl(int i3, String str, String str2) {
                C6498EH.this.f65730EH = str2;
                C6498EH.this.AlY.set(false);
                C6498EH c6498eh = C6498EH.this;
                C6247tN.YFl(c6498eh.YFl, false, c6498eh.NjR, C14170v8.f.f104067e, SystemClock.elapsedRealtime() - C6498EH.this.f65733eT, str2, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, i3, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6704Sg
            public void YFl(AbstractViewOnTouchListenerC5858Sg<View> abstractViewOnTouchListenerC5858Sg) {
                C6498EH.this.f65731GA = abstractViewOnTouchListenerC5858Sg;
                C6498EH.this.AlY.set(true);
                C6498EH.this.DSW = SystemClock.elapsedRealtime();
                if (C6498EH.this.f65732Sg.f65828mn.m58436YI()) {
                    View viewMo58585nc = C6498EH.this.f65732Sg.f65826lu.mo58585nc();
                    if (viewMo58585nc instanceof com.bytedance.sdk.openadsdk.core.p176wN.AlY) {
                        ((com.bytedance.sdk.openadsdk.core.p176wN.AlY) viewMo58585nc).setImageResource(C6133qO.AlY(C6498EH.this.f65732Sg.BPI, "tt_skip_btn"));
                    }
                }
                C6498EH.this.pDU();
                C6498EH.this.NjR();
                C6498EH c6498eh = C6498EH.this;
                C6247tN.YFl(c6498eh.YFl, c6498eh.NjR, C6498EH.this.DSW - C6498EH.this.f65737vc);
            }

            @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN
            public void YFl(String str) {
                C6498EH.this.f65733eT = SystemClock.elapsedRealtime();
            }
        });
        if (this.YFl.mo59238CR() != null) {
            c6701Sg.YFl(new com.bytedance.sdk.openadsdk.core.p168eT.p172wN.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.EH.2
                @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.YFl
                /* JADX INFO: renamed from: Sg */
                public void mo58372Sg() {
                }

                @Override // com.bytedance.sdk.openadsdk.core.p168eT.p172wN.YFl
                public String YFl() {
                    return "normal";
                }
            });
        }
        c6701Sg.YFl();
        c6701Sg.YFl(this.f65732Sg.f65826lu.mo58585nc());
    }

    /* JADX INFO: renamed from: vc */
    public void m58369vc() {
        this.qsH = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: wN */
    public void m58370wN() {
        this.f65737vc = SystemClock.elapsedRealtime();
        C6247tN.YFl(this.YFl, this.NjR);
    }
}
