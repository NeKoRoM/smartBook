package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5500Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.reward.C6557tN;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6716lG;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.core.p161GA.YFl.C6613Sg;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.lG */
/* JADX INFO: loaded from: classes7.dex */
public class C6535lG {
    final boolean AlY;
    private final Activity DSW;
    private FrameLayout NjR;
    private boolean Wwa;
    private long YoT;
    private com.bytedance.sdk.openadsdk.AlY.DSW aIu;

    /* JADX INFO: renamed from: eT */
    private long f65853eT;

    /* JADX INFO: renamed from: lG */
    private final YFl f65854lG;

    /* JADX INFO: renamed from: nc */
    private final String f65855nc;
    private String pDU;

    /* JADX INFO: renamed from: qO */
    private com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl.InterfaceC28297YFl f65856qO;
    private final com.bytedance.sdk.openadsdk.core.model.Wwa qsH;
    private boolean rkt;

    /* JADX INFO: renamed from: tN */
    boolean f65857tN;

    /* JADX INFO: renamed from: vc */
    InterfaceC5494tN f65858vc;
    protected boolean YFl = false;

    /* JADX INFO: renamed from: Sg */
    boolean f65852Sg = false;

    /* JADX INFO: renamed from: wN */
    protected boolean f65859wN = false;

    /* JADX INFO: renamed from: GA */
    private int f65851GA = -1;

    /* JADX INFO: renamed from: EH */
    private HashSet<String> f65850EH = new HashSet<>();

    public C6535lG(YFl yFl) {
        this.f65854lG = yFl;
        this.DSW = yFl.f65810UI;
        this.qsH = yFl.f65809Sg;
        this.AlY = yFl.AlY;
        this.f65855nc = yFl.f65835wN;
    }

    /* JADX INFO: renamed from: Sg */
    private void m58470Sg(long j3, long j4) {
        int iAbs = (int) Math.abs(((long) this.f65851GA) - j3);
        int i3 = this.f65851GA;
        if (i3 < 0 || iAbs > 500 || i3 > j4 || iAbs >= 500 || this.f65850EH.contains(this.pDU)) {
            return;
        }
        if (this.f65851GA > j3) {
            com.bytedance.sdk.openadsdk.core.pDU.m59523tN().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.lG.1
                @Override // java.lang.Runnable
                public void run() {
                    C6535lG.this.m58480YI();
                    C6535lG.this.f65854lG.f65813YI.YFl(C6535lG.this.f65851GA, C6535lG.this.pDU);
                }
            }, iAbs);
        } else {
            m58480YI();
            this.f65854lG.f65813YI.YFl(this.f65851GA, this.pDU);
        }
        this.f65850EH.add(this.pDU);
    }

    private boolean YFl(long j3, boolean z2) {
        if (this.f65858vc == null || this.qsH.BPI() == null) {
            return false;
        }
        String strYFl = CacheDirFactory.getICacheDir(this.qsH.dBO()).YFl();
        File file = new File(strYFl, this.qsH.BPI().m55745z());
        if (file.exists() && file.length() > 0) {
            this.f65852Sg = true;
        }
        C6613Sg c6613SgYFl = com.bytedance.sdk.openadsdk.core.model.Wwa.YFl(strYFl, this.qsH);
        c6613SgYFl.m55754Sg(this.qsH.mo59374zz());
        c6613SgYFl.YFl(this.NjR.getWidth());
        c6613SgYFl.m55753Sg(this.NjR.getHeight());
        c6613SgYFl.m55761tN(this.qsH.uGS());
        c6613SgYFl.YFl(j3);
        c6613SgYFl.YFl(z2);
        if (this.f65854lG.f65809Sg.YFl() && !this.f65854lG.f65813YI.qsH() && com.bytedance.sdk.openadsdk.core.model.Wwa.m59383wN(this.qsH)) {
            c6613SgYFl.AlY = 1;
        }
        return this.f65858vc.YFl(c6613SgYFl);
    }

    /* JADX INFO: renamed from: zB */
    private void m58472zB() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN == null || interfaceC5494tN.YoT() == null) {
            return;
        }
        this.f65853eT = this.f65858vc.mo55672wN();
        if (this.f65858vc.YoT().mo55360tN() || !this.f65858vc.YoT().mo55353Sg()) {
            this.f65858vc.YFl();
            this.f65858vc.mo55668tN();
            this.YFl = true;
        }
    }

    public void AlY(boolean z2) {
        this.Wwa = z2;
        if (this.f65858vc instanceof com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) {
            if (z2) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) this.f65858vc).m58873Sg(this.qsH.BPI().m55727h());
            } else {
                this.qsH.BPI().m55744y(1);
                ((com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) this.f65858vc).m58873Sg(1);
            }
        }
    }

    public boolean AlY() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        return (interfaceC5494tN == null || interfaceC5494tN.YoT() == null || !this.f65858vc.YoT().DSW()) ? false : true;
    }

    public void Cfr() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN instanceof com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) {
            ((com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) interfaceC5494tN).m58746mn();
        }
    }

    public long DSW() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        return interfaceC5494tN != null ? interfaceC5494tN.mo55672wN() : this.f65853eT;
    }

    /* JADX INFO: renamed from: EH */
    public void m58473EH() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.YFl();
        }
    }

    /* JADX INFO: renamed from: GA */
    public void m58474GA() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.AlY();
        }
    }

    /* JADX INFO: renamed from: Ga */
    public boolean m58475Ga() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN == null || interfaceC5494tN.YoT() == null) {
            return false;
        }
        return this.f65858vc.YoT().YFl();
    }

    /* JADX INFO: renamed from: Ne */
    public boolean m58476Ne() {
        return this.f65858vc != null;
    }

    public long NjR() {
        return this.f65853eT;
    }

    /* JADX INFO: renamed from: Sg */
    protected void m58477Sg(InterfaceC6596Sg interfaceC6596Sg) {
        if (!wXo() || interfaceC6596Sg == null) {
            return;
        }
        interfaceC6596Sg.YFl(NjR(), true);
    }

    /* JADX INFO: renamed from: Sg */
    public void m58478Sg(boolean z2) {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.mo55664Sg(z2);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m58479Sg() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        return (interfaceC5494tN == null || interfaceC5494tN.YoT() == null || !this.f65858vc.YoT().mo55361vc()) ? false : true;
    }

    public void UZM() {
        YoT();
    }

    public boolean VOe() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        return interfaceC5494tN != null && interfaceC5494tN.YoT() == null;
    }

    public int Wwa() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            return interfaceC5494tN.DSW();
        }
        return 0;
    }

    public com.bytedance.sdk.openadsdk.AlY.DSW YFl() {
        return this.aIu;
    }

    public void YFl(int i3, int i4) {
        if (this.f65858vc != null) {
            C6250EH.YFl yFl = new C6250EH.YFl();
            yFl.m57928Sg(m58482eT());
            yFl.m57933tN(m58488qO());
            yFl.YFl(DSW());
            yFl.YFl(i3);
            yFl.m57927Sg(i4);
            com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.AlY(this.f65858vc.mo55660GA(), yFl);
        }
    }

    public void YFl(int i3, String str) {
        this.f65851GA = i3;
        this.pDU = str;
    }

    public void YFl(long j3) {
        this.f65853eT = j3;
    }

    public void YFl(long j3, long j4) {
        this.YoT = j3;
        m58470Sg(j3, j4);
    }

    public void YFl(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.AlY.DSW dsw) {
        if (this.rkt) {
            return;
        }
        this.rkt = true;
        this.NjR = frameLayout;
        this.aIu = dsw;
        if (com.bytedance.sdk.openadsdk.core.model.Wwa.m59383wN(this.qsH)) {
            this.f65858vc = new com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl(this.DSW, this.NjR, this.qsH, dsw);
            AlY(this.Wwa);
            com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl.InterfaceC28297YFl interfaceC28297YFl = this.f65856qO;
            if (interfaceC28297YFl != null) {
                ((com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) this.f65858vc).YFl(interfaceC28297YFl);
                return;
            }
            return;
        }
        C6557tN c6557tN = new C6557tN(this.qsH, dsw);
        this.f65858vc = c6557tN;
        com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl.InterfaceC28297YFl interfaceC28297YFl2 = this.f65856qO;
        if (interfaceC28297YFl2 != null) {
            c6557tN.YFl(interfaceC28297YFl2);
        }
    }

    public void YFl(InterfaceC5494tN.YFl yFl) {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.YFl(yFl);
        }
    }

    public void YFl(AbstractC6491Sg abstractC6491Sg) {
        if (this.f65854lG.f65829nc.get()) {
            return;
        }
        YFl yFl = this.f65854lG;
        if (!yFl.f65799Bh || C6711Ne.m59219tN(yFl.f65809Sg)) {
            return;
        }
        if ((!com.bytedance.sdk.openadsdk.core.model.Wwa.m59383wN(this.f65854lG.f65809Sg) && C6707lG.AlY().mo59626GA(String.valueOf(this.f65854lG.f65834vc)) == 1 && this.f65854lG.f65813YI.AlY()) || com.bytedance.sdk.openadsdk.core.model.rkt.m59493tN(this.f65854lG.f65809Sg) || com.bytedance.sdk.openadsdk.core.model.rkt.AlY(this.f65854lG.f65809Sg) || this.f65859wN || !abstractC6491Sg.mo58325vc()) {
            return;
        }
        this.f65854lG.f65837zG.removeMessages(300);
        Message messageObtain = Message.obtain();
        messageObtain.what = 300;
        this.f65854lG.f65837zG.sendMessageDelayed(messageObtain, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public void YFl(InterfaceC6596Sg interfaceC6596Sg) {
        try {
            this.f65859wN = false;
            if (m58491vc()) {
                m58472zB();
                m58477Sg(interfaceC6596Sg);
            } else if (AlY()) {
                pDU();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl.InterfaceC28297YFl interfaceC28297YFl) {
        this.f65856qO = interfaceC28297YFl;
    }

    public void YFl(String str, boolean z2) {
        if (this.f65858vc != null) {
            long jDSW = DSW();
            if (this.qsH.Xns()) {
                jDSW = this.f65854lG.m58457tN();
            }
            long j3 = jDSW;
            JSONObject jSONObjectYFl = Sco.YFl(this.qsH, this.f65858vc.mo55671vc(), this.f65858vc.YoT());
            try {
                jSONObjectYFl.put("auto_click", z2);
            } catch (Exception unused) {
            }
            C6247tN.YFl(this.qsH, this.f65855nc, str, j3, m58484lG(), jSONObjectYFl, this.aIu);
            m58488qO();
            m58484lG();
        }
        m58487pq();
    }

    public void YFl(boolean z2) {
        this.YFl = z2;
    }

    public void YFl(boolean z2, InterfaceC6596Sg interfaceC6596Sg, boolean z3) {
        if (!z3 || z2 || this.f65859wN) {
            return;
        }
        if (AlY()) {
            pDU();
            Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
        } else {
            m58472zB();
            m58477Sg(interfaceC6596Sg);
            Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
        }
    }

    public boolean YFl(long j3, boolean z2, Map<String, Object> map, AbstractC6491Sg abstractC6491Sg) {
        boolean zYFl = false;
        if (!m58476Ne()) {
            return false;
        }
        if (com.bytedance.sdk.openadsdk.core.model.rkt.m59493tN(this.f65854lG.f65809Sg) || com.bytedance.sdk.openadsdk.core.model.rkt.AlY(this.f65854lG.f65809Sg)) {
            return true;
        }
        if (!z2 || !VOe()) {
            YFl(abstractC6491Sg);
        }
        try {
            zYFl = YFl(j3, this.f65854lG.f65820iY);
        } catch (Exception e3) {
            Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e3);
        }
        if (zYFl && !z2) {
            this.f65854lG.dXO.YFl(map);
        }
        return zYFl;
    }

    /* JADX INFO: renamed from: YI */
    public void m58480YI() {
        try {
            if (m58479Sg()) {
                this.f65859wN = true;
                m58473EH();
            }
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e3.getMessage());
        }
    }

    public void YoT() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN == null) {
            return;
        }
        interfaceC5494tN.mo55668tN();
        this.f65858vc = null;
    }

    public long aIu() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            return interfaceC5494tN.qsH();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: bZ */
    public boolean m58481bZ() {
        return this.f65857tN;
    }

    public double dXO() {
        long jAlY;
        C6716lG c6716lGNjR = this.qsH.NjR();
        if (com.bytedance.sdk.openadsdk.core.model.rkt.m59493tN(this.qsH) && c6716lGNjR != null) {
            jAlY = c6716lGNjR.m59423Sg();
        } else {
            if (!com.bytedance.sdk.openadsdk.core.model.rkt.AlY(this.qsH) || c6716lGNjR == null) {
                C5500Sg c5500SgBPI = this.qsH.BPI();
                if (c5500SgBPI != null) {
                    return c5500SgBPI.m55713H() * ((double) c5500SgBPI.m55727h());
                }
                return 0.0d;
            }
            jAlY = c6716lGNjR.AlY();
        }
        return jAlY;
    }

    /* JADX INFO: renamed from: eT */
    public long m58482eT() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            return interfaceC5494tN.mo55671vc();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: hQ */
    public View m58483hQ() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN instanceof com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) {
            return (View) ((com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) interfaceC5494tN).Sco();
        }
        return null;
    }

    /* JADX INFO: renamed from: lG */
    public int m58484lG() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            return interfaceC5494tN.mo55667nc();
        }
        return 0;
    }

    /* JADX INFO: renamed from: mn */
    public void m58485mn() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN instanceof com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) {
            ((com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) interfaceC5494tN).m58745lu();
        }
    }

    /* JADX INFO: renamed from: nc */
    public void m58486nc() {
        try {
            if (m58479Sg()) {
                this.f65858vc.YFl();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage());
        }
    }

    public void pDU() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            interfaceC5494tN.mo55661Sg();
        }
    }

    /* JADX INFO: renamed from: pq */
    public void m58487pq() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN instanceof com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) {
            ((com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) interfaceC5494tN).m58743GS();
        }
    }

    /* JADX INFO: renamed from: qO */
    public long m58488qO() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            return interfaceC5494tN.qsH() + this.f65858vc.mo55671vc();
        }
        return 0L;
    }

    public long qsH() {
        return this.YoT;
    }

    public long rkt() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            return interfaceC5494tN.qsH();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: tN */
    public com.bykv.p040vk.openvk.YFl.YFl.YFl.p050Sg.YFl m58489tN() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            return interfaceC5494tN instanceof C6557tN ? ((C6557tN) interfaceC5494tN).Wwa() : interfaceC5494tN.mo55660GA();
        }
        return null;
    }

    /* JADX INFO: renamed from: tN */
    public void m58490tN(boolean z2) {
        this.f65857tN = z2;
    }

    /* JADX INFO: renamed from: vc */
    public boolean m58491vc() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m58492wN() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        return interfaceC5494tN != null && interfaceC5494tN.rkt();
    }

    public boolean wXo() {
        InterfaceC5494tN interfaceC5494tN = this.f65858vc;
        if (interfaceC5494tN != null) {
            if (interfaceC5494tN.YoT() != null) {
                com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl yFlYoT = this.f65858vc.YoT();
                if (yFlYoT.DSW() || yFlYoT.qsH()) {
                    InterfaceC5494tN interfaceC5494tN2 = this.f65858vc;
                    if (interfaceC5494tN2 instanceof com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) {
                        ((com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) interfaceC5494tN2).m58747zB();
                    }
                    return true;
                }
            } else if (m58491vc()) {
                YFl(false);
                InterfaceC5494tN interfaceC5494tN3 = this.f65858vc;
                if (interfaceC5494tN3 instanceof com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) {
                    ((com.bytedance.sdk.openadsdk.core.p161GA.AlY.YFl) interfaceC5494tN3).m58747zB();
                }
                return true;
            }
        }
        return false;
    }
}
