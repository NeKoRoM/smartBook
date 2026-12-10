package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.AlY.C6228Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.activity.AbstractC6421vc;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.view.C6574vc;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.core.qsH.C6767tN;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6983qO;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.wN */
/* JADX INFO: loaded from: classes3.dex */
public class C6542wN {

    /* JADX INFO: renamed from: Sg */
    private final C6574vc f65895Sg;
    private final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl YFl;

    /* JADX INFO: renamed from: tN */
    private YFl f65896tN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.wN$YFl */
    /* JADX INFO: loaded from: classes5.dex */
    public interface YFl {
        void YFl(boolean z2, boolean z3, boolean z4, AbstractC6491Sg abstractC6491Sg, int i3);

        void rkt();
    }

    public C6542wN(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.YFl = yFl;
        this.f65895Sg = new C6574vc(yFl);
    }

    private void NjR() {
        if (C6711Ne.m59218qO(this.YFl.f65809Sg)) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
            if (yFl.f65820iY) {
                yFl.Sco.m58497Sg(true);
                this.YFl.f65830pq.YFl(true);
            }
        }
    }

    private int qsH() {
        int iMo59367xg = this.YFl.f65809Sg.mo59367xg();
        if (iMo59367xg <= 5000 && iMo59367xg >= 0) {
            if (iMo59367xg < 1000) {
                iMo59367xg += 1000;
            }
            int iYFl = C6707lG.AlY().YFl(this.YFl.f65809Sg.mo59319kU());
            if (iYFl <= 5000 && iYFl >= 0) {
                if (iYFl < 1000) {
                    iYFl += 1000;
                }
                return Math.min(iMo59367xg, iYFl);
            }
        }
        return -1;
    }

    public void AlY() {
        YFl(true);
    }

    public boolean DSW() {
        return this.f65895Sg.m58606vc();
    }

    /* JADX INFO: renamed from: Sg */
    public void m58535Sg() {
        this.f65895Sg.m58605tN();
    }

    /* JADX INFO: renamed from: Sg */
    public void m58536Sg(AbstractC6491Sg abstractC6491Sg) {
        int iIXB = this.YFl.f65809Sg.IXB();
        if (C6711Ne.Wwa(this.YFl.f65809Sg)) {
            iIXB = (this.YFl.f65809Sg.VJb() + 1) * 1000;
        }
        if (iIXB == -1) {
            if (C6711Ne.qsH(this.YFl.f65809Sg)) {
                if (C6711Ne.VOe(this.YFl.f65809Sg) && this.YFl.UZM.DSW()) {
                    abstractC6491Sg.m58334EH();
                    return;
                } else {
                    abstractC6491Sg.m58339bZ();
                    return;
                }
            }
            abstractC6491Sg.m58334EH();
        } else {
            if (iIXB < 0) {
                return;
            }
            this.YFl.Sco.AlY(false);
            if (!C6711Ne.qsH(this.YFl.f65809Sg)) {
                this.YFl.f65837zG.sendEmptyMessageDelayed(600, iIXB);
            } else {
                if (!C6711Ne.VOe(this.YFl.f65809Sg) || !this.YFl.UZM.DSW()) {
                    this.YFl.f65837zG.sendEmptyMessageDelayed(1, iIXB);
                    return;
                }
                this.YFl.f65837zG.sendEmptyMessageDelayed(600, iIXB);
            }
        }
        InterfaceC6975eT interfaceC6975eT = this.YFl.f65800Bn;
        if (interfaceC6975eT != null) {
            interfaceC6975eT.YFl(iIXB);
        }
    }

    public void YFl() {
        this.f65895Sg.YFl();
    }

    void YFl(AbstractC6491Sg abstractC6491Sg) {
        this.YFl.f65828mn.YFl(0.0f);
        this.YFl.f65826lu.YFl(0.0f);
        if (com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.YFl.f65809Sg)) {
            this.YFl.f65828mn.m58432Sg(8);
            this.YFl.f65836zB.YFl(0);
            this.YFl.f65836zB.DSW();
        } else {
            this.YFl.f65836zB.YFl(8);
            this.YFl.f65828mn.m58432Sg(0);
            this.YFl.f65828mn.m58437ZU();
        }
        if (this.YFl.DSW) {
            C6957GS.YFl((View) abstractC6491Sg.pDU, 0);
            this.YFl.f65826lu.mo58590wN(8);
        }
        this.YFl.f65826lu.mo58587tN(8);
        this.YFl.f65826lu.DSW();
        if (com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.YFl.f65809Sg)) {
            this.YFl.f65837zG.sendEmptyMessageDelayed(800, 100L);
            return;
        }
        this.YFl.f65837zG.sendEmptyMessageDelayed(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 100L);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        yFl.f65828mn.YFl(yFl.f65820iY, true);
        this.YFl.f65828mn.m58448tN(true);
        this.YFl.f65828mn.m58434Sg(true);
        C6706hQ c6706hQYoT = this.YFl.f65828mn.YoT();
        if (c6706hQYoT != null) {
            c6706hQYoT.YFl("prerender_page_show", (JSONObject) null);
        }
    }

    public void YFl(YFl yFl) {
        this.f65896tN = yFl;
    }

    public void YFl(AbstractC6642wN abstractC6642wN) {
        this.f65895Sg.YFl(abstractC6642wN);
    }

    public void YFl(boolean z2) {
        if (!com.bytedance.sdk.openadsdk.core.model.Wwa.AlY(this.YFl.f65809Sg)) {
            this.YFl.f65828mn.YFl(false, 408, "end_card_timeout");
        }
        this.YFl.f65828mn.m58446pq();
        this.YFl.f65828mn.m58432Sg(8);
        this.YFl.f65836zB.YFl(8);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        if (yFl.DSW) {
            C6957GS.YFl((View) yFl.Vmj.pDU, 8);
            this.YFl.f65826lu.mo58590wN(0);
        }
        this.YFl.f65826lu.mo58587tN(8);
        if (!this.YFl.f65809Sg.mo59368yn()) {
            AbstractC6421vc abstractC6421vc = this.YFl.f65811UT;
            if (abstractC6421vc != null) {
                this.f65895Sg.YFl(abstractC6421vc.VOe().m58074vc());
            }
            this.f65895Sg.m58604Sg();
        } else if (!this.f65895Sg.YFl(this.YFl.VOe)) {
            this.YFl.f65810UI.finish();
        }
        this.YFl.f65826lu.DSW();
        if (z2) {
            m58538tN(this.YFl.Vmj);
        }
        this.YFl.Sco.m58499tN(false);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
        yFl2.dXO.YFl(yFl2.f65809Sg.TMt());
    }

    public void YFl(boolean z2, AbstractC6491Sg abstractC6491Sg) {
        C6498EH c6498eh;
        if (C6711Ne.Wwa(this.YFl.f65809Sg)) {
            return;
        }
        this.YFl.Wwa.set(z2);
        abstractC6491Sg.pDU();
        if (this.YFl.f65809Sg.mo59368yn()) {
            this.YFl.Sco.AlY(false);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
            yFl.Sco.AlY(C6711Ne.Wwa(yFl.f65809Sg));
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
        yFl2.Sco.m58499tN(C6711Ne.DSW(yFl2.f65809Sg));
        if (this.YFl.f65809Sg.YFl() && C6711Ne.DSW(this.YFl.f65809Sg) && z2) {
            this.YFl.Sco.AlY(true);
        }
        this.YFl.f65828mn.Cfr();
        com.bytedance.sdk.openadsdk.core.model.rkt rktVar = this.YFl.f65826lu.f65960EH;
        if (rktVar != null) {
            rktVar.AlY();
        }
        this.YFl.f65826lu.mo58586tN();
        com.bytedance.sdk.openadsdk.component.reward.view.qsH qsh = this.YFl.f65813YI;
        if (qsh != null) {
            qsh.m58597vc();
        }
        qsH qsh2 = this.YFl.UZM;
        if (qsh2 != null) {
            qsh2.DSW(qsH.f65878Sg);
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.YFl;
        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.Wwa.YFl(yFl3.BPI, yFl3.f65809Sg))) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = this.YFl;
            C6983qO.YFl(yFl4.f65810UI, C6711Ne.m59210GA(yFl4.f65809Sg), this.YFl.f65809Sg, C6228Sg.YFl.f64943tN);
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.YFl.f65809Sg) && (c6498eh = this.YFl.f65836zB) != null) {
            c6498eh.m58369vc();
        }
        if (!com.bytedance.sdk.openadsdk.core.model.Wwa.YFl(this.YFl.f65809Sg) && (com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.YFl.f65809Sg) || !this.YFl.f65828mn.m58435UI())) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = this.YFl;
            if (com.bytedance.sdk.openadsdk.core.model.Wwa.YFl(yFl5.f65809Sg, yFl5.f65828mn.Wwa(), this.YFl.f65828mn.m58455zG(), this.YFl.f65836zB.YoT(), this.YFl.f65828mn.m58440hQ()) || C6711Ne.DSW(this.YFl.f65809Sg)) {
                if (!com.bytedance.sdk.openadsdk.core.model.Wwa.AlY(this.YFl.f65809Sg) && !C6711Ne.DSW(this.YFl.f65809Sg) && !com.bytedance.sdk.openadsdk.core.model.Wwa.m59380tN(this.YFl.f65809Sg)) {
                    this.YFl.f65828mn.YFl(true, 0, (String) null);
                }
                if (!C6711Ne.DSW(this.YFl.f65809Sg)) {
                    m58538tN(abstractC6491Sg);
                } else {
                    if (C6711Ne.VOe(this.YFl.f65809Sg) && !this.YFl.f65828mn.m58442lu()) {
                        if (!this.YFl.f65828mn.Wwa()) {
                            if (this.YFl.UZM.AlY() != null) {
                                this.YFl.UZM.AlY().YFl(2);
                            }
                            this.YFl.UZM.m58523wN();
                            return;
                        } else {
                            if (this.YFl.UZM.AlY() != null) {
                                this.YFl.UZM.AlY().YFl(-1);
                            }
                            this.YFl.UZM.m58520vc();
                            this.YFl.Sco.AlY(false);
                            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl6 = this.YFl;
                            yFl6.UZM.YFl(yFl6.dXO.m58468wN());
                            return;
                        }
                    }
                    if (this.YFl.f65828mn.m58442lu() && this.YFl.UZM.AlY() != null) {
                        this.YFl.UZM.AlY().YFl(1);
                    }
                    m58536Sg(abstractC6491Sg);
                }
                YFl(abstractC6491Sg);
                return;
            }
        }
        AlY();
    }

    public void YFl(boolean z2, boolean z3, boolean z4, AbstractC6491Sg abstractC6491Sg, int i3) {
        int i4;
        if (this.YFl != null) {
            C6988Sg.YFl().YFl("videoForceBreak", this.YFl.f65809Sg);
        }
        Objects.toString(abstractC6491Sg);
        if (this.YFl.f65810UI.isFinishing() || abstractC6491Sg == null) {
            return;
        }
        this.YFl.f65826lu.YoT();
        if (z3) {
            this.YFl.f65801EH.set(true);
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.YFl;
        boolean z5 = false;
        if (yFl.f65822in && !yFl.rkt.get() && !com.bytedance.sdk.openadsdk.core.model.rkt.qsH(this.YFl.f65809Sg) && (!com.bytedance.sdk.openadsdk.core.model.rkt.m59483Sg(this.YFl.f65809Sg) || !this.YFl.f65801EH.get() || !this.YFl.f65824lG.get())) {
            if (com.bytedance.sdk.openadsdk.core.model.rkt.m59483Sg(this.YFl.f65809Sg) && z4) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.core.model.rkt.m59483Sg(this.YFl.f65809Sg) || com.bytedance.sdk.openadsdk.core.model.rkt.m59493tN(this.YFl.f65809Sg) || com.bytedance.sdk.openadsdk.core.model.rkt.AlY(this.YFl.f65809Sg)) {
                this.YFl.Sco.m58499tN(false);
                abstractC6491Sg.m58334EH();
                return;
            }
        }
        if (this.YFl.f65810UI.isDestroyed() || this.YFl.f65810UI.isFinishing()) {
            return;
        }
        if (this.YFl.f65809Sg.mo59270Pj()) {
            com.bytedance.sdk.openadsdk.component.reward.view.qsH qsh = this.YFl.f65813YI;
            C6767tN brandBannerController = (qsh == null || qsh.YFl() == null) ? null : qsh.YFl().getBrandBannerController();
            if (brandBannerController != null) {
                brandBannerController.m59590Sg();
            }
            this.YFl.f65810UI.finish();
            return;
        }
        YFl yFl2 = this.f65896tN;
        if (yFl2 != null) {
            yFl2.YFl(z2, z3, z4, abstractC6491Sg, i3);
            return;
        }
        this.YFl.VOe.m58474GA();
        this.YFl.f65828mn.dXO();
        this.YFl.f65818eT.set(false);
        this.YFl.YoT.set(false);
        this.YFl.f65819hQ.YFl();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.YFl;
        pDU pdu = yFl3.Sco;
        if (!yFl3.DSW && yFl3.f65809Sg.Gnp()) {
            z5 = true;
        }
        pdu.YFl(z5);
        if (this.YFl.f65829nc.getAndSet(true)) {
            return;
        }
        if (C6711Ne.m59213Sg(this.YFl.f65809Sg)) {
            HashMap map = new HashMap();
            if (this.YFl.f65828mn.m58442lu()) {
                i4 = 1;
            } else {
                i4 = !this.YFl.f65828mn.m58447qO() ? -1 : 2;
            }
            map.put("webview_state", Integer.valueOf(i4));
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = this.YFl;
            C6247tN.YFl(yFl4.f65809Sg, yFl4.f65835wN, z2, z3, z4, yFl4.f65810UI.isFinishing(), i3, map);
        }
        if (this.YFl.f65809Sg.YFl() && C6711Ne.DSW(this.YFl.f65809Sg) && z2) {
            this.YFl.Sco.AlY(true);
        }
        if (C6711Ne.DSW(this.YFl.f65809Sg)) {
            this.YFl.Sco.m58499tN(true);
        }
        NjR();
        if (!C6711Ne.m59221wN(this.YFl.f65809Sg)) {
            YFl(z2, abstractC6491Sg);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = this.YFl;
        if (yFl5.f65820iY) {
            yFl5.Sco.m58499tN(true);
        }
        this.YFl.f65826lu.mo58586tN();
        com.bytedance.sdk.openadsdk.component.reward.view.qsH qsh2 = this.YFl.f65813YI;
        if (qsh2 != null) {
            qsh2.m58597vc();
        }
        this.YFl.UZM.Wwa();
    }

    /* JADX INFO: renamed from: tN */
    public void m58537tN() {
        this.f65895Sg.AlY();
    }

    /* JADX INFO: renamed from: tN */
    public boolean m58538tN(AbstractC6491Sg abstractC6491Sg) {
        boolean z2;
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl;
        InterfaceC6975eT interfaceC6975eT;
        this.YFl.qsH = qsH();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.YFl;
        int i3 = yFl2.qsH;
        if (yFl2.f65809Sg.mo59365wN()) {
            return false;
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.YFl;
        int i4 = yFl3.qsH;
        if (i4 == -1) {
            if (C6711Ne.qsH(yFl3.f65809Sg) && this.YFl.f65828mn.Wwa()) {
                abstractC6491Sg.m58339bZ();
            } else if (C6711Ne.m59217nc(this.YFl.f65809Sg) && this.YFl.f65828mn.Wwa()) {
                abstractC6491Sg.m58339bZ();
            } else {
                abstractC6491Sg.m58334EH();
            }
        } else {
            if (i4 >= 0) {
                yFl3.wXo.set(false);
                Message messageObtain = Message.obtain();
                messageObtain.what = IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED;
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = this.YFl;
                messageObtain.arg1 = yFl4.qsH;
                yFl4.f65837zG.sendMessage(messageObtain);
                z2 = C6711Ne.NjR(this.YFl.f65809Sg) ? false : true;
            }
        }
        if ((this.YFl.f65828mn.m58436YI() ? false : z2) && (interfaceC6975eT = (yFl = this.YFl).f65800Bn) != null) {
            interfaceC6975eT.YFl(yFl.qsH);
        }
        return true;
    }

    /* JADX INFO: renamed from: vc */
    public YFl m58539vc() {
        return this.f65896tN;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m58540wN() {
        C6574vc c6574vc = this.f65895Sg;
        if (c6574vc != null) {
            return c6574vc.m58607wN();
        }
        return false;
    }
}
