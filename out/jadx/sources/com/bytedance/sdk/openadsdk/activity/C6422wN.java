package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg;
import com.bytedance.sdk.openadsdk.component.reward.view.qsH;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import com.bytedance.sdk.openadsdk.core.VOe;
import com.bytedance.sdk.openadsdk.core.aIu;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.wN */
/* JADX INFO: loaded from: classes5.dex */
public class C6422wN extends YFl {

    /* JADX INFO: renamed from: EH */
    private static String f65545EH;

    /* JADX INFO: renamed from: GA */
    private static String f65546GA;

    /* JADX INFO: renamed from: lG */
    private static String f65547lG;
    private static String pDU;
    private static String rkt;
    int DSW;
    private String Wwa;
    private int aIu;

    /* JADX INFO: renamed from: qO */
    private String f65548qO;

    /* JADX INFO: renamed from: vc */
    protected int f65549vc;

    /* JADX INFO: renamed from: wN */
    protected int f65550wN;

    public C6422wN(C6328Sg c6328Sg, Wwa wwa, int i3) {
        super(c6328Sg, wwa, i3);
        this.aIu = -1;
    }

    private JSONObject Cfr() {
        JSONObject jSONObject = new JSONObject();
        int iAIu = (int) this.f65523tN.VOe.aIu();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, this.f65523tN.f65809Sg.aIu());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, this.f65523tN.f65809Sg.wXo());
            jSONObject.put("network", C6122EH.m57470tN(this.f65523tN.BPI));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int iMo59248GS = this.f65523tN.f65809Sg.mo59248GS();
            String strM60122tN = "unKnow";
            if (iMo59248GS == 2) {
                strM60122tN = Sco.m60106Sg();
            } else if (iMo59248GS == 1) {
                strM60122tN = Sco.m60122tN();
            }
            jSONObject.put("user_agent", strM60122tN);
            jSONObject.put("extra", this.f65523tN.f65809Sg.mo59254JB());
            jSONObject.put("media_extra", this.f65548qO);
            jSONObject.put("video_duration", this.f65523tN.f65809Sg.BPI().m55713H());
            jSONObject.put("play_start_ts", this.f65549vc);
            jSONObject.put("play_end_ts", this.f65550wN);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, iAIu);
            jSONObject.put("user_id", this.Wwa);
            jSONObject.put("trans_id", C6958Ne.YFl().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            YoT.YFl("TTAD.RewardAdScene", "", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final boolean z2, boolean z3) {
        if (!z3 && VOe().NjR().getBoolean("user_has_give_up_reward", false) && C6711Ne.qsH(this.f65523tN.f65809Sg)) {
            m58214hQ();
            return;
        }
        if (!C6707lG.AlY().qsH(String.valueOf(this.f65523tN.f65834vc))) {
            if (z2) {
                UZM();
                return;
            } else {
                m58214hQ();
                return;
            }
        }
        if (VOe().NjR().getBoolean("reward_verify", false)) {
            if (C6711Ne.qsH(this.f65523tN.f65809Sg)) {
                m58214hQ();
                return;
            } else if (z2) {
                UZM();
                return;
            } else {
                m58214hQ();
                return;
            }
        }
        this.f65523tN.aIu.set(true);
        this.f65523tN.VOe.m58473EH();
        if (z2) {
            this.f65523tN.UZM.pDU();
        }
        final DialogC6829Sg dialogC6829Sg = new DialogC6829Sg(m58212bZ());
        this.f65522Sg.f65710GA = dialogC6829Sg;
        if (z2) {
            dialogC6829Sg.YFl(f65546GA).m59749Sg(pDU).m59750tN(f65545EH);
        } else {
            dialogC6829Sg.YFl(rkt).m59749Sg(f65547lG).m59750tN(f65545EH);
        }
        this.f65522Sg.f65710GA.YFl(new DialogC6829Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.wN.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo58165Sg() {
                dialogC6829Sg.dismiss();
                C6422wN.this.VOe().NjR().putBoolean("user_has_give_up_reward", true);
                C6422wN.this.f65523tN.aIu.set(false);
                C6422wN.this.f65523tN.UZM.m58521vc(Integer.MAX_VALUE);
                if (!z2) {
                    C6422wN.this.m58214hQ();
                    return;
                }
                if (C6711Ne.qsH(C6422wN.this.f65523tN.f65809Sg)) {
                    if (C6422wN.this.f65523tN.UZM.YFl()) {
                        C6422wN.this.f65523tN.UZM.YFl(5);
                        return;
                    } else {
                        C6422wN.this.m58214hQ();
                        return;
                    }
                }
                C6422wN.this.f65523tN.dXO.m58467vc();
                if (C6422wN.this.f65523tN.UZM.YFl()) {
                    C6422wN.this.f65523tN.UZM.YFl(4);
                }
                C6422wN.this.UZM();
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg.YFl
            public void YFl() {
                C6422wN.this.f65523tN.VOe.pDU();
                if (z2) {
                    C6422wN.this.f65523tN.UZM.m58524wN(1000);
                }
                dialogC6829Sg.dismiss();
                C6422wN.this.f65523tN.aIu.set(false);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0078  */
    /* JADX INFO: renamed from: hQ */
    public void m58214hQ() {
        C6250EH.YFl yFl = new C6250EH.YFl();
        yFl.YFl(this.f65523tN.VOe.DSW());
        yFl.m57933tN(this.f65523tN.VOe.m58488qO());
        yFl.m57928Sg(this.f65523tN.VOe.m58482eT());
        yFl.m57932tN(3);
        yFl.AlY(this.f65523tN.VOe.Wwa());
        com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(this.f65523tN.VOe.m58489tN(), yFl, this.f65523tN.VOe.YFl());
        VOe.m58968tN(this.f65523tN.f65834vc);
        this.f65523tN.VOe.YFl("skip", false);
        if (this.f65523tN.f65832tN) {
            YFl(true, 4);
            if (rkt.YFl(this.f65523tN.f65809Sg) && !this.f65523tN.rkt.get()) {
                UZM();
            }
        } else {
            UZM();
        }
        com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = this.f65523tN.f65809Sg.mo59235Af();
        if (yFlMo59235Af != null) {
            com.bytedance.sdk.openadsdk.core.YoT.AlY alYYFl = yFlMo59235Af.YFl();
            long jDSW = this.f65523tN.VOe.DSW();
            alYYFl.m58991vc(jDSW);
            alYYFl.m58993wN(jDSW);
        }
        C6287wN.YFl(this.f65523tN.f65809Sg, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl
    protected void DSW() {
        m58210Ga();
        if (this.qsH.YFl()) {
            this.f65523tN.f65813YI.m58595nc();
        }
    }

    /* JADX INFO: renamed from: Ne */
    public void m58215Ne() {
        if (VOe().NjR().getBoolean("reward_verify", false) || VOe().m58066GA()) {
            return;
        }
        VOe().NjR().putBoolean("reward_verify", true);
        if (C6707lG.AlY().rkt(String.valueOf(this.f65523tN.f65834vc))) {
            YFl(true, this.f65523tN.f65809Sg.wXo(), this.f65523tN.f65809Sg.aIu(), 0, "");
        } else {
            C6707lG.m59192tN().YFl(Cfr(), new InterfaceC6741qO.Sg() { // from class: com.bytedance.sdk.openadsdk.activity.wN.6
                @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.Sg
                public void YFl(int i3, String str) {
                    C6422wN.this.YFl(false, 0, "", i3, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.Sg
                public void YFl(aIu.C6673Sg c6673Sg) {
                    boolean z2 = c6673Sg.f66442Sg;
                    C6422wN.this.YFl(c6673Sg.f66442Sg, c6673Sg.f66443tN.YFl(), c6673Sg.f66443tN.m59412Sg(), 0, "");
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl
    /* JADX INFO: renamed from: Sg */
    protected void mo58053Sg() {
        this.f65523tN.Sco.YFl(null, TTAdDislikeToast.getSkipText());
        this.f65523tN.Sco.m58502wN(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(int i3) {
        if (i3 == 10000) {
            m58215Ne();
        }
    }

    protected void YFl(long j3, long j4) {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
        if (yFl.uGS) {
            return;
        }
        long j5 = j3 + (((long) yFl.dGX) * 1000);
        if (this.aIu == -1) {
            this.aIu = C6707lG.AlY().mo59630Ga(String.valueOf(this.f65523tN.f65834vc)).f66990vc;
        }
        if (j4 <= 0) {
            return;
        }
        if (j4 >= 30000 && j5 >= 27000) {
            m58215Ne();
        } else if ((j5 * 100) / j4 >= this.aIu) {
            m58215Ne();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl, com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    public void YFl(Activity activity, C6328Sg.wN wNVar) {
        super.YFl(activity, wNVar);
        if (activity.isFinishing()) {
            return;
        }
        Intent intent = activity.getIntent();
        this.f65548qO = intent.getStringExtra("media_extra");
        this.Wwa = intent.getStringExtra("user_id");
        try {
            if (rkt == null) {
                rkt = C6133qO.YFl(this.f65523tN.BPI, "tt_reward_msg");
                f65546GA = C6133qO.YFl(this.f65523tN.BPI, "tt_msgPlayable");
                f65545EH = C6133qO.YFl(this.f65523tN.BPI, "tt_negtiveBtnBtnText");
                f65547lG = C6133qO.YFl(this.f65523tN.BPI, "tt_postiveBtnText");
                pDU = C6133qO.YFl(this.f65523tN.BPI, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            YoT.YFl("TTAD.RewardAdScene", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public boolean YFl(long j3, boolean z2) {
        if (!this.qsH.YFl()) {
            DSW dsw = new DSW();
            dsw.YFl(System.currentTimeMillis(), 1.0f);
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
            yFl.VOe.YFl(yFl.f65826lu.mo58588vc(), dsw);
            InterfaceC5494tN.YFl yFl2 = new InterfaceC5494tN.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.wN.4
                boolean YFl;

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                /* JADX INFO: renamed from: Sg */
                public void mo55674Sg(long j4, int i3) {
                    ((YFl) C6422wN.this).YFl.removeMessages(300);
                    if (C6422wN.this.f65523tN.VOe.m58479Sg()) {
                        C6422wN.this.m58202wN();
                        return;
                    }
                    C6422wN.this.f65523tN.VOe.m58474GA();
                    C6422wN.this.m58215Ne();
                    C6328Sg c6328SgVOe = C6422wN.this.VOe();
                    C6422wN c6422wN = C6422wN.this;
                    c6328SgVOe.YFl(c6422wN, c6422wN.m58198Sg(3));
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                public void YFl() {
                    ((YFl) C6422wN.this).YFl.removeMessages(300);
                    C6422wN.this.m58197GA();
                    C6422wN.this.m58215Ne();
                    C6328Sg c6328SgVOe = C6422wN.this.VOe();
                    C6422wN c6422wN = C6422wN.this;
                    c6328SgVOe.YFl(c6422wN, c6422wN.m58198Sg(6));
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                public void YFl(long j4, int i3) {
                    InterfaceC6975eT interfaceC6975eT;
                    if (this.YFl) {
                        return;
                    }
                    this.YFl = true;
                    ((YFl) C6422wN.this).YFl.removeMessages(300);
                    C6422wN.this.m58197GA();
                    C6422wN c6422wN = C6422wN.this;
                    if (!c6422wN.f65523tN.uGS) {
                        c6422wN.m58215Ne();
                    }
                    C6422wN.this.f65523tN.VOe.YFl(j4, j4);
                    C6422wN.this.f65523tN.f65831qO.set(true);
                    if (C6422wN.this.f65523tN.f65809Sg.QGo()) {
                        C6422wN.this.f65523tN.f65809Sg.mo59370zB(1);
                        C6422wN.this.f65523tN.f65826lu.m58591lG();
                    }
                    if (C6422wN.this.f65523tN.f65809Sg.rkt() == 21 && !C6422wN.this.f65523tN.f65809Sg.AlY()) {
                        C6422wN.this.f65523tN.f65809Sg.mo59279Sg(true);
                        C6422wN.this.f65523tN.f65826lu.m58591lG();
                    }
                    C6422wN.this.f65550wN = (int) (System.currentTimeMillis() / 1000);
                    C6422wN c6422wN2 = C6422wN.this;
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = c6422wN2.f65523tN;
                    if (yFl3.uGS) {
                        C6328Sg.wN wNVarM58198Sg = c6422wN2.m58198Sg(5);
                        wNVarM58198Sg.AlY = true;
                        C6422wN.this.VOe().YFl(C6422wN.this, wNVarM58198Sg);
                        return;
                    }
                    if (rkt.m59493tN(yFl3.f65809Sg) || rkt.m59483Sg(C6422wN.this.f65523tN.f65809Sg) || rkt.AlY(C6422wN.this.f65523tN.f65809Sg)) {
                        C6422wN.this.YFl(false, 5);
                        if (!rkt.m59483Sg(C6422wN.this.f65523tN.f65809Sg) || (interfaceC6975eT = C6422wN.this.f65523tN.f65800Bn) == null) {
                            return;
                        }
                        interfaceC6975eT.YFl(0L);
                        return;
                    }
                    if (rkt.YFl(C6422wN.this.f65523tN.f65809Sg) && !C6422wN.this.f65523tN.rkt.get()) {
                        C6422wN.this.f65523tN.YFl(true);
                        C6422wN.this.f65523tN.Sco.m58502wN(true);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = C6422wN.this.f65523tN;
                    if (!yFl4.f65832tN) {
                        if (yFl4.f65809Sg.Xns()) {
                            C6422wN.this.f65523tN.Sco.m58498tN();
                            return;
                        }
                        if (!Wwa.m59383wN(C6422wN.this.f65523tN.f65809Sg)) {
                            C6422wN.this.f65523tN.VOe.YFl("skip", true);
                        }
                        C6422wN.this.UZM();
                        return;
                    }
                    if (yFl4.f65809Sg.Xns()) {
                        C6422wN.this.f65523tN.Sco.m58498tN();
                        return;
                    }
                    C6422wN.this.YFl(false, 5);
                    if (Wwa.m59383wN(C6422wN.this.f65523tN.f65809Sg)) {
                        return;
                    }
                    C6422wN.this.f65523tN.VOe.YFl("skip", true);
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                public void YFl(long j4, long j5) {
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = C6422wN.this.f65523tN;
                    if (!yFl3.f65799Bh && yFl3.VOe.m58479Sg()) {
                        C6422wN.this.f65523tN.VOe.m58473EH();
                    }
                    if (C6422wN.this.f65523tN.f65829nc.get()) {
                        return;
                    }
                    ((YFl) C6422wN.this).YFl.removeMessages(300);
                    if (j4 != C6422wN.this.f65523tN.VOe.qsH()) {
                        C6422wN.this.m58197GA();
                    }
                    C6422wN.this.f65523tN.VOe.YFl(j4, j5);
                    C6422wN c6422wN = C6422wN.this;
                    long j6 = j4 / 1000;
                    double d3 = j6;
                    c6422wN.DSW = (int) (c6422wN.f65523tN.VOe.dXO() - d3);
                    C6422wN c6422wN2 = C6422wN.this;
                    int i3 = c6422wN2.DSW;
                    if (i3 >= 0) {
                        c6422wN2.f65523tN.Sco.YFl(String.valueOf(i3), null);
                    }
                    C6422wN c6422wN3 = C6422wN.this;
                    c6422wN3.DSW = (int) (c6422wN3.f65523tN.VOe.dXO() - d3);
                    int i4 = (int) j6;
                    int iMo59668nc = C6707lG.AlY().mo59668nc(String.valueOf(C6422wN.this.f65523tN.f65834vc));
                    boolean z3 = iMo59668nc >= 0;
                    if ((C6422wN.this.f65523tN.aIu.get() || C6422wN.this.f65523tN.f65818eT.get()) && C6422wN.this.f65523tN.VOe.m58479Sg()) {
                        C6422wN.this.f65523tN.VOe.m58473EH();
                    }
                    C6422wN.this.f65523tN.f65826lu.AlY(i4);
                    C6422wN.this.YFl(j4, j5);
                    C6422wN.this.YFl((j4 * 1.0f) / j5);
                    C6422wN c6422wN4 = C6422wN.this;
                    if (c6422wN4.DSW > 0) {
                        c6422wN4.f65523tN.Sco.AlY(true);
                        if (!z3 || i4 < iMo59668nc) {
                            C6422wN c6422wN5 = C6422wN.this;
                            c6422wN5.f65523tN.Sco.YFl(String.valueOf(c6422wN5.DSW), null);
                        } else {
                            C6422wN.this.f65523tN.YFl(true);
                            C6422wN c6422wN6 = C6422wN.this;
                            c6422wN6.f65523tN.Sco.YFl(String.valueOf(c6422wN6.DSW), TTAdDislikeToast.getSkipText());
                            C6422wN.this.f65523tN.Sco.m58502wN(true);
                        }
                    }
                }
            };
            this.f65523tN.VOe.YFl(yFl2);
            rkt rktVar = this.f65523tN.f65826lu.f65960EH;
            if (rktVar != null) {
                rktVar.YFl(yFl2);
            }
            boolean zYFl = this.f65523tN.VOe.YFl(j3, z2, null, this.f65522Sg);
            if (zYFl && !z2) {
                this.f65549vc = (int) (System.currentTimeMillis() / 1000);
            }
            return zYFl;
        }
        qsH qsh = this.f65523tN.f65813YI;
        DSW dsw2 = (qsh == null || qsh.YFl() == null) ? new DSW() : this.f65523tN.f65813YI.YFl().getAdShowTime();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.f65523tN;
        yFl3.VOe.YFl(yFl3.f65813YI.m58592Sg(), dsw2);
        HashMap map = new HashMap();
        qsH qsh2 = this.f65523tN.f65813YI;
        if (qsh2 != null) {
            map.put("dynamic_show_type", Integer.valueOf(qsh2.NjR()));
            JSONObject jSONObjectYFl = this.f65523tN.f65813YI.YFl((JSONObject) null);
            if (jSONObjectYFl != null) {
                Iterator<String> itKeys = jSONObjectYFl.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObjectYFl.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        this.f65523tN.VOe.YFl(new InterfaceC5494tN.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.wN.3
            boolean YFl;

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo55674Sg(long j4, int i3) {
                ((YFl) C6422wN.this).YFl.removeMessages(300);
                if (C6422wN.this.f65523tN.VOe.m58479Sg()) {
                    C6422wN.this.m58202wN();
                    return;
                }
                C6422wN.this.m58215Ne();
                C6422wN.this.f65523tN.VOe.m58474GA();
                C6422wN.this.f65523tN.f65813YI.YFl(true);
                C6328Sg c6328SgVOe = C6422wN.this.VOe();
                C6422wN c6422wN = C6422wN.this;
                c6328SgVOe.YFl(c6422wN, c6422wN.m58198Sg(3));
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl() {
                ((YFl) C6422wN.this).YFl.removeMessages(300);
                C6422wN.this.m58197GA();
                C6422wN.this.m58215Ne();
                C6328Sg c6328SgVOe = C6422wN.this.VOe();
                C6422wN c6422wN = C6422wN.this;
                c6328SgVOe.YFl(c6422wN, c6422wN.m58198Sg(6));
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, int i3) {
                if (this.YFl) {
                    return;
                }
                this.YFl = true;
                ((YFl) C6422wN.this).YFl.removeMessages(300);
                C6422wN.this.m58197GA();
                C6422wN.this.f65523tN.VOe.YFl(j4, j4);
                C6422wN.this.f65523tN.f65813YI.m58593Sg(true);
                if (C6422wN.this.f65523tN.f65809Sg.rkt() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = C6422wN.this.f65523tN;
                    if (yFl4.f65832tN) {
                        yFl4.f65816bZ.m58351tN().AlY();
                        com.bytedance.sdk.openadsdk.utils.YoT.m60144Sg();
                    }
                }
                if (C6422wN.this.f65523tN.f65809Sg.rkt() == 21 && !C6422wN.this.f65523tN.f65809Sg.AlY()) {
                    C6422wN.this.f65523tN.f65809Sg.mo59279Sg(true);
                    C6422wN.this.f65523tN.f65826lu.m58591lG();
                }
                C6422wN c6422wN = C6422wN.this;
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = c6422wN.f65523tN;
                if (yFl5.uGS) {
                    C6328Sg c6328SgVOe = c6422wN.VOe();
                    C6422wN c6422wN2 = C6422wN.this;
                    c6328SgVOe.YFl(c6422wN2, c6422wN2.m58198Sg(5));
                } else if (yFl5.f65832tN) {
                    if (!yFl5.f65809Sg.Xns()) {
                        C6422wN.this.YFl(false, 5);
                        if (!Wwa.m59383wN(C6422wN.this.f65523tN.f65809Sg)) {
                            C6422wN.this.f65523tN.VOe.YFl("skip", true);
                        }
                    } else if (C6422wN.this.f65523tN.f65813YI.NjR() == 1) {
                        C6422wN.this.f65523tN.Sco.m58498tN();
                    }
                } else if (!yFl5.f65809Sg.Xns()) {
                    if (!Wwa.m59383wN(C6422wN.this.f65523tN.f65809Sg)) {
                        C6422wN.this.f65523tN.VOe.YFl("skip", true);
                    }
                    C6422wN.this.UZM();
                } else if (C6422wN.this.f65523tN.f65813YI.NjR() == 1) {
                    C6422wN.this.f65523tN.Sco.m58498tN();
                }
                C6422wN.this.f65550wN = (int) (System.currentTimeMillis() / 1000);
                C6422wN c6422wN3 = C6422wN.this;
                if (c6422wN3.f65523tN.uGS) {
                    return;
                }
                c6422wN3.m58215Ne();
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, long j5) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = C6422wN.this.f65523tN;
                if (!yFl4.f65799Bh && yFl4.VOe.m58479Sg()) {
                    C6422wN.this.f65523tN.VOe.m58473EH();
                }
                if (C6422wN.this.f65523tN.f65829nc.get()) {
                    return;
                }
                ((YFl) C6422wN.this).YFl.removeMessages(300);
                if (j4 != C6422wN.this.f65523tN.VOe.qsH()) {
                    C6422wN.this.m58197GA();
                }
                if (C6422wN.this.f65523tN.VOe.m58479Sg()) {
                    C6422wN.this.f65523tN.VOe.YFl(j4, j5);
                    int iMo59668nc = C6707lG.AlY().mo59668nc(String.valueOf(C6422wN.this.f65523tN.f65834vc));
                    boolean z3 = C6422wN.this.f65523tN.f65813YI.qsH() && iMo59668nc != -1 && iMo59668nc >= 0;
                    C6422wN c6422wN = C6422wN.this;
                    long j6 = j4 / 1000;
                    c6422wN.DSW = (int) (c6422wN.f65523tN.VOe.dXO() - j6);
                    int i3 = (int) j6;
                    if ((C6422wN.this.f65523tN.aIu.get() || C6422wN.this.f65523tN.f65818eT.get()) && C6422wN.this.f65523tN.VOe.m58479Sg()) {
                        C6422wN.this.f65523tN.VOe.m58473EH();
                    }
                    C6422wN c6422wN2 = C6422wN.this;
                    int i4 = c6422wN2.DSW;
                    if (i4 >= 0) {
                        c6422wN2.f65523tN.Sco.YFl(String.valueOf(i4), null);
                    }
                    C6422wN.this.f65523tN.f65826lu.AlY(i3);
                    C6422wN.this.YFl(j4, j5);
                    qsH qsh3 = C6422wN.this.f65523tN.f65813YI;
                    if (qsh3 != null && qsh3.YFl() != null) {
                        C6422wN.this.f65523tN.f65813YI.YFl().setTime(String.valueOf(C6422wN.this.DSW), i3, 0, false);
                    }
                    C6422wN.this.YFl((j4 * 1.0f) / j5);
                    C6422wN c6422wN3 = C6422wN.this;
                    if (c6422wN3.DSW > 0) {
                        if (!z3 || i3 < iMo59668nc || c6422wN3.f65523tN.f65809Sg.rkt() == 5) {
                            C6422wN c6422wN4 = C6422wN.this;
                            c6422wN4.f65523tN.Sco.YFl(String.valueOf(c6422wN4.DSW), null);
                        } else {
                            C6422wN.this.f65523tN.YFl(true);
                            C6422wN c6422wN5 = C6422wN.this;
                            c6422wN5.f65523tN.Sco.YFl(String.valueOf(c6422wN5.DSW), TTAdDislikeToast.getSkipText());
                            C6422wN.this.f65523tN.Sco.m58502wN(true);
                        }
                    }
                }
            }
        });
        boolean zYFl2 = this.f65523tN.VOe.YFl(j3, z2, map, this.f65522Sg);
        if (zYFl2 && !z2) {
            this.f65549vc = (int) (System.currentTimeMillis() / 1000);
        }
        return zYFl2;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YoT() {
        m58215Ne();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: a_ */
    protected boolean mo58054a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: b_ */
    public String mo58055b_() {
        return "rewarded_video";
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: c_ */
    public void mo58056c_() {
        dXO();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003f  */
    @Override // com.bytedance.sdk.openadsdk.activity.YFl, com.bytedance.sdk.openadsdk.activity.AbstractC6421vc, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void pDU() {
        if (this.qsH.TMt()) {
            int i3 = C6707lG.AlY().mo59630Ga(String.valueOf(this.f65523tN.f65834vc)).f66990vc;
            boolean z2 = false;
            if (C6711Ne.m59218qO(this.f65523tN.f65809Sg)) {
                if ((1.0d - (((double) this.DSW) / this.f65523tN.VOe.dXO())) * 100.0d >= i3) {
                    z2 = true;
                }
            } else {
                boolean z3 = (1.0f - (this.f65523tN.UZM.m58509Sg() / ((float) this.f65523tN.f65809Sg.VJb()))) * 100.0f >= ((float) i3);
                int iYFl = C6707lG.AlY().YFl(String.valueOf(this.f65523tN.f65834vc));
                if (iYFl == 0) {
                    boolean zM59189wN = this.f65523tN.f65828mn.YoT().m59189wN();
                    if (this.f65523tN.UZM.m58519tN()) {
                        zM59189wN = true;
                    }
                    if (z3 && zM59189wN) {
                        z2 = true;
                    }
                } else if (iYFl == 1) {
                    z2 = z3;
                }
            }
            if (z2) {
                m58215Ne();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl
    /* JADX INFO: renamed from: tN */
    protected void mo58057tN() {
        final View viewMo58585nc = this.f65523tN.f65826lu.mo58585nc();
        if (viewMo58585nc != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.wN.1
                /* JADX WARN: Code duplicated, block: B:28:0x00d5  */
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    boolean zM58540wN;
                    if (C6422wN.this.f65523tN.f65828mn.m58436YI() && C6422wN.this.f65523tN.f65829nc.get()) {
                        boolean zM58364GA = C6422wN.this.f65523tN.f65836zB.m58364GA();
                        C6422wN.this.f65523tN.f65828mn.m58453wN(zM58364GA);
                        C6422wN.this.f65523tN.f65826lu.mo58590wN(8);
                        C6422wN.this.f65523tN.f65837zG.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        if (!Wwa.m59380tN(C6422wN.this.f65523tN.f65809Sg)) {
                            return;
                        }
                        if (Wwa.m59380tN(C6422wN.this.f65523tN.f65809Sg) && zM58364GA) {
                            return;
                        }
                    }
                    if (!C6422wN.this.f65523tN.f65809Sg.mo59340pE()) {
                        zM58540wN = false;
                    } else if (C6422wN.this.f65523tN.f65809Sg.mo59368yn()) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = C6422wN.this.f65523tN;
                        if (yFl.f65803GS != null) {
                            yFl.f65809Sg.mo59370zB(2);
                            zM58540wN = C6422wN.this.f65523tN.f65803GS.m58540wN();
                        } else {
                            zM58540wN = false;
                        }
                    } else if (C6422wN.this.f65523tN.f65809Sg.mo59257Ja() != 0 || C6422wN.this.f65523tN.f65828mn.m58441lG()) {
                        zM58540wN = false;
                    } else {
                        C6422wN.this.f65523tN.f65809Sg.mo59370zB(11);
                        if (C6422wN.this.f65523tN.f65828mn.AlY()) {
                            C6422wN.this.f65523tN.f65809Sg.mo59370zB(12);
                        }
                        try {
                            C6422wN.this.f65523tN.f65826lu.m58591lG();
                            zM58540wN = true;
                        } catch (Exception unused) {
                            zM58540wN = false;
                        }
                    }
                    if (zM58540wN) {
                        return;
                    }
                    C6422wN.this.f65523tN.f65828mn.m58429Ga();
                    C6422wN.this.f65523tN.f65836zB.m58366eT();
                    C6422wN.this.f65523tN.dXO.m58467vc();
                    if (C6711Ne.AlY(C6422wN.this.f65523tN.f65809Sg)) {
                        C6422wN.this.YFl(true, true);
                    } else {
                        C6422wN.this.UZM();
                    }
                }
            };
            viewMo58585nc.setOnClickListener(onClickListener);
            viewMo58585nc.setTag(viewMo58585nc.getId(), onClickListener);
        }
        this.f65523tN.Sco.YFl(new InterfaceC6558Sg() { // from class: com.bytedance.sdk.openadsdk.activity.wN.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            public void AlY(View view) {
                View view2 = viewMo58585nc;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            /* JADX INFO: renamed from: Sg */
            public void mo58059Sg(View view) {
                AbstractC6491Sg abstractC6491Sg = C6422wN.this.f65522Sg;
                if (abstractC6491Sg != null && abstractC6491Sg.AlY() != null) {
                    C6422wN.this.f65522Sg.AlY().YFl(C6422wN.this.f65523tN.f65820iY);
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = C6422wN.this.f65523tN;
                yFl.f65820iY = !yFl.f65820iY;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(C6422wN.this.f65523tN.f65820iY);
                sb.append(" mLastVolume=");
                sb.append(C6422wN.this.f65523tN.f65830pq.YFl());
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = C6422wN.this.f65523tN;
                yFl2.VOe.m58478Sg(yFl2.f65820iY);
                if (!C6711Ne.m59218qO(C6422wN.this.f65523tN.f65809Sg) || C6422wN.this.f65523tN.f65829nc.get()) {
                    if (C6711Ne.DSW(C6422wN.this.f65523tN.f65809Sg)) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = C6422wN.this.f65523tN;
                        yFl3.f65830pq.YFl(yFl3.f65820iY, true);
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = C6422wN.this.f65523tN;
                    yFl4.f65828mn.AlY(yFl4.f65820iY);
                    Wwa wwa = C6422wN.this.f65523tN.f65809Sg;
                    if (wwa == null || wwa.mo59235Af() == null || C6422wN.this.f65523tN.f65809Sg.mo59235Af().YFl() == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = C6422wN.this.f65523tN;
                    if (yFl5.VOe != null) {
                        if (yFl5.f65820iY) {
                            yFl5.f65809Sg.mo59235Af().YFl().qsH(C6422wN.this.f65523tN.VOe.DSW());
                        } else {
                            yFl5.f65809Sg.mo59235Af().YFl().NjR(C6422wN.this.f65523tN.VOe.DSW());
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            public void YFl(View view) {
                if (C6422wN.this.f65523tN.f65809Sg.fcp()) {
                    if (C6422wN.this.f65523tN.f65826lu.mo58584eT() != null) {
                        C6422wN.this.f65523tN.f65809Sg.mo59370zB(2);
                        C6422wN.this.f65523tN.f65826lu.m58591lG();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = C6422wN.this.f65523tN;
                if (!yFl.f65832tN && yFl.f65809Sg.mo59340pE() && !C6422wN.this.f65523tN.f65809Sg.mo59368yn()) {
                    C6422wN.this.f65523tN.f65809Sg.mo59370zB(13);
                    try {
                        C6422wN.this.f65523tN.f65826lu.m58591lG();
                        return;
                    } catch (Exception unused) {
                    }
                }
                C6422wN c6422wN = C6422wN.this;
                c6422wN.YFl(C6711Ne.m59219tN(c6422wN.f65523tN.f65809Sg), false);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            /* JADX INFO: renamed from: tN */
            public void mo58060tN(View view) {
                C6422wN c6422wN = C6422wN.this;
                c6422wN.f65523tN.f65819hQ.YFl(c6422wN.f65522Sg);
            }
        });
    }
}
