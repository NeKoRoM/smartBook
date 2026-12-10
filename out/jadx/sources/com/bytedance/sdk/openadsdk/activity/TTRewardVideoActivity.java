package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6535lG;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg;
import com.bytedance.sdk.openadsdk.component.reward.view.C6568Sg;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import com.bytedance.sdk.openadsdk.core.VOe;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.p189vc.C6988Sg;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.utils.aIu;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {

    /* JADX INFO: renamed from: EH */
    private static String f65446EH;
    private static String Wwa;

    /* JADX INFO: renamed from: lG */
    private static String f65447lG;
    private static String pDU;
    private static String rkt;
    private static com.bytedance.sdk.openadsdk.YFl.p155wN.YFl wXo;

    /* JADX INFO: renamed from: GA */
    protected com.bytedance.sdk.openadsdk.YFl.p155wN.YFl f65448GA;

    /* JADX INFO: renamed from: Ne */
    private final AtomicBoolean f65449Ne = new AtomicBoolean(false);
    private int VOe = -1;
    protected int YoT;
    private String aIu;

    /* JADX INFO: renamed from: bZ */
    private boolean f65450bZ;

    /* JADX INFO: renamed from: eT */
    protected int f65451eT;

    /* JADX INFO: renamed from: qO */
    private String f65452qO;

    /* JADX INFO: renamed from: Ne */
    private JSONObject m58162Ne() {
        JSONObject jSONObject = new JSONObject();
        int iAIu = (int) this.f65375Sg.VOe.aIu();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, this.f65375Sg.f65809Sg.aIu());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, this.f65375Sg.f65809Sg.wXo());
            jSONObject.put("network", C6122EH.m57470tN(getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int iMo59248GS = this.f65375Sg.f65809Sg.mo59248GS();
            String strM60122tN = "unKnow";
            if (iMo59248GS == 2) {
                strM60122tN = Sco.m60106Sg();
            } else if (iMo59248GS == 1) {
                strM60122tN = Sco.m60122tN();
            }
            jSONObject.put("user_agent", strM60122tN);
            jSONObject.put("extra", this.f65375Sg.f65809Sg.mo59254JB());
            jSONObject.put("media_extra", this.f65452qO);
            jSONObject.put("video_duration", this.f65375Sg.f65809Sg.BPI().m55713H());
            jSONObject.put("play_start_ts", this.f65451eT);
            jSONObject.put("play_end_ts", this.YoT);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, iAIu);
            jSONObject.put("user_id", this.aIu);
            jSONObject.put("trans_id", C6958Ne.YFl().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            YoT.YFl("TTAD.RVA", "", th);
            return null;
        }
    }

    private void VOe() {
        if (this.qsH) {
            return;
        }
        this.qsH = true;
        aIu.YFl("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        if (C6863Sg.m59812tN()) {
            YFl("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFl = this.f65448GA;
        if (yFl != null) {
            yFl.mo58040Sg();
        }
    }

    private void YFl(final String str, final boolean z2, final int i3, final String str2, final int i4, final String str3) {
        C6979mn.m60182tN(new qsH("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.m58115Sg(0).executeRewardVideoCallback(TTRewardVideoActivity.this.f65375Sg.fIu, str, z2, i3, str2, i4, str3);
                } catch (Throwable th) {
                    YoT.YFl("TTAD.RVA", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final boolean z2, final int i3, final String str, final int i4, final String str2) {
        aIu.YFl("BVA", "invoke callback onRewardVerify: " + z2 + ", " + i3 + ", " + str + ", " + i4 + ", " + str2 + "; " + this);
        if (C6863Sg.m59812tN()) {
            YFl("onRewardVerify", z2, i3, str, i4, str2);
        } else {
            this.AlY.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFl = TTRewardVideoActivity.this.f65448GA;
                    if (yFl != null) {
                        yFl.YFl(z2, i3, str, i4, str2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(final boolean z2, boolean z3) {
        if (!z3 && this.f65450bZ && this.f65375Sg.f65829nc.get()) {
            if (C6711Ne.qsH(this.f65375Sg.f65809Sg)) {
                this.f65375Sg.f65828mn.qsH();
                return;
            } else if (C6711Ne.m59217nc(this.f65375Sg.f65809Sg)) {
                this.f65375Sg.UZM.m58514lG();
                return;
            }
        }
        if (!C6707lG.AlY().qsH(String.valueOf(this.f65375Sg.f65834vc))) {
            if (!z3 && this.f65375Sg.f65829nc.get()) {
                if (C6711Ne.qsH(this.f65375Sg.f65809Sg)) {
                    this.f65375Sg.f65828mn.qsH();
                    return;
                } else if (C6711Ne.m59217nc(this.f65375Sg.f65809Sg)) {
                    this.f65375Sg.UZM.m58514lG();
                    return;
                }
            }
            if (z2) {
                finish();
                return;
            } else {
                aIu();
                return;
            }
        }
        if (this.f65449Ne.get()) {
            if (this.f65375Sg.f65829nc.get()) {
                if (C6711Ne.qsH(this.f65375Sg.f65809Sg)) {
                    this.f65375Sg.f65828mn.qsH();
                    return;
                } else if (C6711Ne.m59217nc(this.f65375Sg.f65809Sg)) {
                    this.f65375Sg.UZM.m58514lG();
                    return;
                }
            }
            if (z2) {
                finish();
                return;
            } else {
                aIu();
                return;
            }
        }
        if (C6711Ne.qsH(this.f65375Sg.f65809Sg) && this.f65375Sg.f65828mn.m58439eT().getVisibility() == 0) {
            this.f65375Sg.f65828mn.qsH();
            return;
        }
        if (C6711Ne.m59217nc(this.f65375Sg.f65809Sg) && this.f65375Sg.f65828mn.m58445nc().getVisibility() == 0) {
            this.f65375Sg.UZM.m58514lG();
            return;
        }
        this.f65375Sg.aIu.set(true);
        this.f65375Sg.VOe.m58473EH();
        if (z2) {
            this.f65375Sg.UZM.pDU();
        }
        final DialogC6829Sg dialogC6829Sg = new DialogC6829Sg(this);
        this.f65378tN.f65710GA = dialogC6829Sg;
        if (z2) {
            dialogC6829Sg.YFl(f65446EH).m59749Sg(Wwa).m59750tN(rkt);
        } else {
            dialogC6829Sg.YFl(pDU).m59749Sg(f65447lG).m59750tN(rkt);
        }
        this.f65378tN.f65710GA.YFl(new DialogC6829Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo58165Sg() {
                dialogC6829Sg.dismiss();
                TTRewardVideoActivity.this.f65450bZ = true;
                TTRewardVideoActivity.this.f65375Sg.aIu.set(false);
                TTRewardVideoActivity.this.f65375Sg.UZM.m58521vc(Integer.MAX_VALUE);
                if (z2) {
                    if (C6711Ne.Wwa(TTRewardVideoActivity.this.f65375Sg.f65809Sg)) {
                        if (C6711Ne.qsH(TTRewardVideoActivity.this.f65375Sg.f65809Sg)) {
                            if (TTRewardVideoActivity.this.f65375Sg.UZM.YFl()) {
                                TTRewardVideoActivity.this.f65375Sg.UZM.YFl(5);
                                return;
                            } else {
                                TTRewardVideoActivity.this.f65375Sg.f65828mn.qsH();
                                return;
                            }
                        }
                        TTRewardVideoActivity.this.f65375Sg.dXO.m58467vc();
                        if (TTRewardVideoActivity.this.f65375Sg.UZM.YFl()) {
                            TTRewardVideoActivity.this.f65375Sg.UZM.YFl(4);
                        }
                        TTRewardVideoActivity.this.finish();
                        return;
                    }
                    if (C6711Ne.m59220vc(TTRewardVideoActivity.this.f65375Sg.f65809Sg)) {
                        if (C6711Ne.m59217nc(TTRewardVideoActivity.this.f65375Sg.f65809Sg)) {
                            TTRewardVideoActivity.this.f65375Sg.UZM.m58514lG();
                            return;
                        } else {
                            TTRewardVideoActivity.this.f65375Sg.dXO.m58467vc();
                            TTRewardVideoActivity.this.finish();
                            return;
                        }
                    }
                }
                TTRewardVideoActivity.this.aIu();
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.DialogC6829Sg.YFl
            public void YFl() {
                TTRewardVideoActivity.this.f65375Sg.VOe.pDU();
                if (z2) {
                    TTRewardVideoActivity.this.f65375Sg.UZM.m58524wN(1000);
                }
                dialogC6829Sg.dismiss();
                TTRewardVideoActivity.this.f65375Sg.aIu.set(false);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0078  */
    public void aIu() {
        C6250EH.YFl yFl = new C6250EH.YFl();
        yFl.YFl(this.f65375Sg.VOe.DSW());
        yFl.m57933tN(this.f65375Sg.VOe.m58488qO());
        yFl.m57928Sg(this.f65375Sg.VOe.m58482eT());
        yFl.m57932tN(3);
        yFl.AlY(this.f65375Sg.VOe.Wwa());
        com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(this.f65375Sg.VOe.m58489tN(), yFl, this.f65375Sg.VOe.YFl());
        VOe.m58968tN(this.f65375Sg.f65834vc);
        this.f65375Sg.VOe.YFl("skip", false);
        if (this.f65375Sg.f65832tN) {
            YFl(true, 4);
            if (rkt.YFl(this.f65375Sg.f65809Sg) && !this.f65375Sg.rkt.get()) {
                finish();
            }
        } else {
            finish();
        }
        com.bytedance.sdk.openadsdk.core.YoT.YFl yFlMo59235Af = this.f65375Sg.f65809Sg.mo59235Af();
        if (yFlMo59235Af != null) {
            com.bytedance.sdk.openadsdk.core.YoT.AlY alYYFl = yFlMo59235Af.YFl();
            long jDSW = this.f65375Sg.VOe.DSW();
            alYYFl.m58991vc(jDSW);
            alYYFl.m58993wN(jDSW);
        }
        C6287wN.YFl(this.f65375Sg.f65809Sg, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wXo() {
        aIu.YFl("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (C6863Sg.m59812tN()) {
            YFl("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFl = this.f65448GA;
        if (yFl != null) {
            yFl.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void AlY() {
        wXo();
        this.f65375Sg.f65809Sg.OPr();
        this.f65375Sg.f65809Sg.YFl(true);
        if (Wwa.m59383wN(this.f65375Sg.f65809Sg)) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
            Wwa wwa = yFl.f65809Sg;
            C6247tN.m57908Sg(wwa, yFl.f65835wN, wwa.iyg());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void YFl() {
        this.f65375Sg.Sco.YFl(null, TTAdDislikeToast.getSkipText());
        this.f65375Sg.Sco.m58502wN(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(int i3) {
        if (i3 == 10000) {
            m58164qO();
        }
    }

    public void YFl(long j3, long j4) {
        long j5 = j3 + (((long) this.f65375Sg.dGX) * 1000);
        if (this.VOe == -1) {
            this.VOe = C6707lG.AlY().mo59630Ga(String.valueOf(this.f65375Sg.f65834vc)).f66990vc;
        }
        if (j4 <= 0) {
            return;
        }
        if (j4 >= 30000 && j5 >= 27000) {
            m58164qO();
        } else if ((j5 * 100) / j4 >= this.VOe) {
            m58164qO();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void YFl(@NonNull Intent intent) {
        super.YFl(intent);
        this.f65452qO = intent.getStringExtra("media_extra");
        this.aIu = intent.getStringExtra("user_id");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(Bundle bundle) {
        if (!C6863Sg.m59812tN()) {
            this.f65448GA = C6679bZ.YFl().m59085tN();
        }
        if (this.f65448GA != null || bundle == null) {
            return;
        }
        this.f65448GA = wXo;
        wXo = null;
    }

    protected void YFl(String str) {
        YFl(str, false, 0, "", 0, "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(boolean z2) {
        if (z2) {
            m58164qO();
            return;
        }
        if ((1.0d - (((double) this.f65379vc) / this.f65375Sg.VOe.dXO())) * 100.0d >= C6707lG.AlY().mo59630Ga(String.valueOf(this.f65375Sg.f65834vc)).f66990vc) {
            m58164qO();
        }
    }

    public boolean YFl(long j3, boolean z2) {
        DSW dsw = new DSW();
        dsw.YFl(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        yFl.VOe.YFl(yFl.f65826lu.mo58588vc(), dsw);
        InterfaceC5494tN.YFl yFl2 = new InterfaceC5494tN.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            boolean YFl;

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo55674Sg(long j4, int i3) {
                TTRewardVideoActivity.this.AlY.removeMessages(300);
                if (TTRewardVideoActivity.this.f65375Sg.VOe.m58479Sg()) {
                    TTRewardVideoActivity.this.m58114GA();
                    return;
                }
                TTRewardVideoActivity.this.f65375Sg.VOe.m58474GA();
                TTRewardVideoActivity.this.m58164qO();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity.f65375Sg.f65832tN) {
                    tTRewardVideoActivity.YFl(false, true, 3);
                } else {
                    tTRewardVideoActivity.finish();
                }
                C6535lG c6535lG = TTRewardVideoActivity.this.f65375Sg.VOe;
                c6535lG.YFl(!c6535lG.m58475Ga() ? 1 : 0, 2);
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl() {
                TTRewardVideoActivity.this.AlY.removeMessages(300);
                TTRewardVideoActivity.this.m58113EH();
                TTRewardVideoActivity.this.m58164qO();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity.f65375Sg.f65832tN) {
                    tTRewardVideoActivity.YFl(false, true, 6);
                } else {
                    tTRewardVideoActivity.finish();
                }
                C6535lG c6535lG = TTRewardVideoActivity.this.f65375Sg.VOe;
                c6535lG.YFl(!c6535lG.m58475Ga() ? 1 : 0, 1 ^ (TTRewardVideoActivity.this.f65375Sg.VOe.m58475Ga() ? 1 : 0));
                TTRewardVideoActivity.this.f65375Sg.VOe.m58474GA();
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, int i3) {
                InterfaceC6975eT interfaceC6975eT;
                if (this.YFl) {
                    return;
                }
                this.YFl = true;
                TTRewardVideoActivity.this.AlY.removeMessages(300);
                TTRewardVideoActivity.this.m58113EH();
                TTRewardVideoActivity.this.m58164qO();
                TTRewardVideoActivity.this.f65375Sg.VOe.YFl(j4, j4);
                TTRewardVideoActivity.this.f65375Sg.f65831qO.set(true);
                if (TTRewardVideoActivity.this.f65375Sg.f65809Sg.rkt() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = TTRewardVideoActivity.this.f65375Sg;
                    if (yFl3.f65832tN) {
                        yFl3.f65816bZ.m58351tN().AlY();
                        com.bytedance.sdk.openadsdk.utils.YoT.m60144Sg();
                    }
                }
                if (TTRewardVideoActivity.this.f65375Sg.f65809Sg.QGo()) {
                    TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59370zB(1);
                    TTRewardVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                }
                if (TTRewardVideoActivity.this.f65375Sg.f65809Sg.rkt() == 21 && !TTRewardVideoActivity.this.f65375Sg.f65809Sg.AlY()) {
                    TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59279Sg(true);
                    TTRewardVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                }
                TTRewardVideoActivity.this.YoT = (int) (System.currentTimeMillis() / 1000);
                if (rkt.m59493tN(TTRewardVideoActivity.this.f65375Sg.f65809Sg) || rkt.m59483Sg(TTRewardVideoActivity.this.f65375Sg.f65809Sg) || rkt.AlY(TTRewardVideoActivity.this.f65375Sg.f65809Sg)) {
                    TTRewardVideoActivity.this.YFl(false, 5);
                    if (!rkt.m59483Sg(TTRewardVideoActivity.this.f65375Sg.f65809Sg) || (interfaceC6975eT = TTRewardVideoActivity.this.f65375Sg.f65800Bn) == null) {
                        return;
                    }
                    interfaceC6975eT.YFl(0L);
                    return;
                }
                if (rkt.YFl(TTRewardVideoActivity.this.f65375Sg.f65809Sg) && !TTRewardVideoActivity.this.f65375Sg.rkt.get()) {
                    TTRewardVideoActivity.this.f65375Sg.YFl(true);
                    TTRewardVideoActivity.this.f65375Sg.Sco.m58502wN(true);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = TTRewardVideoActivity.this.f65375Sg;
                if (!yFl4.f65832tN) {
                    if (yFl4.f65809Sg.Xns()) {
                        TTRewardVideoActivity.this.f65375Sg.Sco.m58498tN();
                        return;
                    }
                    if (!Wwa.m59383wN(TTRewardVideoActivity.this.f65375Sg.f65809Sg)) {
                        TTRewardVideoActivity.this.f65375Sg.VOe.YFl("skip", true);
                    }
                    TTRewardVideoActivity.this.finish();
                    return;
                }
                if (yFl4.f65809Sg.Xns()) {
                    TTRewardVideoActivity.this.f65375Sg.Sco.m58498tN();
                    return;
                }
                TTRewardVideoActivity.this.YFl(false, 5);
                if (Wwa.m59383wN(TTRewardVideoActivity.this.f65375Sg.f65809Sg)) {
                    return;
                }
                TTRewardVideoActivity.this.f65375Sg.VOe.YFl("skip", true);
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, long j5) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = TTRewardVideoActivity.this.f65375Sg;
                if (!yFl3.f65799Bh && yFl3.VOe.m58479Sg()) {
                    TTRewardVideoActivity.this.f65375Sg.VOe.m58473EH();
                }
                if (TTRewardVideoActivity.this.f65375Sg.f65829nc.get()) {
                    return;
                }
                TTRewardVideoActivity.this.AlY.removeMessages(300);
                if (j4 != TTRewardVideoActivity.this.f65375Sg.VOe.qsH()) {
                    TTRewardVideoActivity.this.m58113EH();
                }
                TTRewardVideoActivity.this.f65375Sg.VOe.YFl(j4, j5);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                long j6 = j4 / 1000;
                double d3 = j6;
                tTRewardVideoActivity.f65379vc = (int) (tTRewardVideoActivity.f65375Sg.VOe.dXO() - d3);
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                int i3 = tTRewardVideoActivity2.f65379vc;
                if (i3 >= 0) {
                    tTRewardVideoActivity2.f65375Sg.Sco.YFl(String.valueOf(i3), null);
                }
                TTRewardVideoActivity tTRewardVideoActivity3 = TTRewardVideoActivity.this;
                tTRewardVideoActivity3.f65379vc = (int) (tTRewardVideoActivity3.f65375Sg.VOe.dXO() - d3);
                int i4 = (int) j6;
                int iMo59668nc = C6707lG.AlY().mo59668nc(String.valueOf(TTRewardVideoActivity.this.f65375Sg.f65834vc));
                boolean z3 = iMo59668nc >= 0;
                if ((TTRewardVideoActivity.this.f65375Sg.aIu.get() || TTRewardVideoActivity.this.f65375Sg.f65818eT.get()) && TTRewardVideoActivity.this.f65375Sg.VOe.m58479Sg()) {
                    TTRewardVideoActivity.this.f65375Sg.VOe.m58473EH();
                }
                TTRewardVideoActivity.this.f65375Sg.f65826lu.AlY(i4);
                TTRewardVideoActivity.this.YFl(j4, j5);
                TTRewardVideoActivity tTRewardVideoActivity4 = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity4.f65379vc > 0) {
                    tTRewardVideoActivity4.f65375Sg.Sco.AlY(true);
                    if (!z3 || i4 < iMo59668nc) {
                        TTRewardVideoActivity tTRewardVideoActivity5 = TTRewardVideoActivity.this;
                        tTRewardVideoActivity5.f65375Sg.Sco.YFl(String.valueOf(tTRewardVideoActivity5.f65379vc), null);
                    } else {
                        TTRewardVideoActivity.this.f65375Sg.YFl(true);
                        TTRewardVideoActivity tTRewardVideoActivity6 = TTRewardVideoActivity.this;
                        tTRewardVideoActivity6.f65375Sg.Sco.YFl(String.valueOf(tTRewardVideoActivity6.f65379vc), TTAdDislikeToast.getSkipText());
                        TTRewardVideoActivity.this.f65375Sg.Sco.m58502wN(true);
                    }
                }
            }
        };
        this.f65375Sg.VOe.YFl(yFl2);
        rkt rktVar = this.f65375Sg.f65826lu.f65960EH;
        if (rktVar != null) {
            rktVar.YFl(yFl2);
        }
        boolean zYFl = this.f65375Sg.VOe.YFl(j3, z2, null, this.f65378tN);
        if (zYFl && !z2) {
            this.f65451eT = (int) (System.currentTimeMillis() / 1000);
        }
        return zYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YoT() {
        m58164qO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: c_ */
    public void mo58056c_() {
        wXo();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        wXo = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.f65375Sg != null) {
            C6988Sg.YFl().YFl("videoForceBreak", this.f65375Sg.f65809Sg);
        }
        VOe();
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* JADX INFO: renamed from: lG */
    public boolean mo58117lG() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl;
        super.onCreate(bundle);
        try {
            if (pDU == null) {
                pDU = C6133qO.YFl(this, "tt_reward_msg");
                f65446EH = C6133qO.YFl(this, "tt_msgPlayable");
                rkt = C6133qO.YFl(this, "tt_negtiveBtnBtnText");
                f65447lG = C6133qO.YFl(this, "tt_postiveBtnText");
                Wwa = C6133qO.YFl(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            YoT.YFl("TTAD.RVA", th.getMessage());
        }
        if (bundle == null || (yFl = this.f65375Sg) == null || !yFl.f65809Sg.mo59244Ef()) {
            return;
        }
        this.f65449Ne.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        VOe();
        if (C6863Sg.m59812tN()) {
            YFl("recycleRes");
        }
        this.f65448GA = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        C6568Sg c6568SgYFl;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        if (yFl == null || (c6568SgYFl = yFl.f65813YI.YFl()) == null) {
            return;
        }
        c6568SgYFl.setJsbLandingPageOpenListener(new InterfaceC6844vc() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc
            public void YFl() {
                TTRewardVideoActivity.this.wXo();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl;
        if (bundle == null) {
            bundle = new Bundle();
        }
        wXo = this.f65448GA;
        if (this.f65449Ne.get() && (yFl = this.f65375Sg) != null) {
            yFl.f65809Sg.mo59339on();
        }
        super.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0037  */
    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void pDU() {
        int i3 = C6707lG.AlY().mo59630Ga(String.valueOf(this.f65375Sg.f65834vc)).f66990vc;
        boolean z2 = true;
        boolean z3 = false;
        if (C6711Ne.m59218qO(this.f65375Sg.f65809Sg)) {
            if ((1.0d - (((double) this.f65379vc) / this.f65375Sg.VOe.dXO())) * 100.0d < i3) {
                z2 = false;
            }
            z3 = z2;
        } else {
            boolean z4 = (1.0f - (this.f65375Sg.UZM.m58509Sg() / ((float) this.f65375Sg.f65809Sg.VJb()))) * 100.0f >= ((float) i3);
            int iYFl = C6707lG.AlY().YFl(String.valueOf(this.f65375Sg.f65834vc));
            if (iYFl == 0) {
                boolean zM59189wN = this.f65375Sg.f65828mn.YoT().m59189wN();
                if (this.f65375Sg.UZM.m58519tN()) {
                    zM59189wN = true;
                }
                if (!z4 || !zM59189wN) {
                    z2 = false;
                }
                z3 = z2;
            } else if (iYFl == 1) {
                z3 = z4;
            }
        }
        if (z3) {
            m58164qO();
        }
    }

    /* JADX INFO: renamed from: qO */
    protected void m58164qO() {
        if (this.f65449Ne.get()) {
            return;
        }
        this.f65449Ne.set(true);
        if (C6707lG.AlY().rkt(String.valueOf(this.f65375Sg.f65834vc))) {
            YFl(true, this.f65375Sg.f65809Sg.wXo(), this.f65375Sg.f65809Sg.aIu(), 0, "");
        } else {
            C6707lG.m59192tN().YFl(m58162Ne(), new InterfaceC6741qO.Sg() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.8
                @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.Sg
                public void YFl(int i3, String str) {
                    TTRewardVideoActivity.this.YFl(false, 0, "", i3, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.Sg
                public void YFl(com.bytedance.sdk.openadsdk.core.aIu.C6673Sg c6673Sg) {
                    boolean z2 = c6673Sg.f66442Sg;
                    TTRewardVideoActivity.this.YFl(c6673Sg.f66442Sg, c6673Sg.f66443tN.YFl(), c6673Sg.f66443tN.m59412Sg(), 0, "");
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void rkt() {
        final View viewMo58585nc = this.f65375Sg.f65826lu.mo58585nc();
        if (viewMo58585nc != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
                /* JADX WARN: Code duplicated, block: B:31:0x00ec  */
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    boolean zM58540wN;
                    if (TTRewardVideoActivity.this.f65375Sg.f65828mn.m58436YI() && TTRewardVideoActivity.this.f65375Sg.f65829nc.get()) {
                        boolean zM58364GA = TTRewardVideoActivity.this.f65375Sg.f65836zB.m58364GA();
                        TTRewardVideoActivity.this.f65375Sg.f65828mn.m58453wN(zM58364GA);
                        TTRewardVideoActivity.this.f65375Sg.f65826lu.mo58590wN(8);
                        View view2 = viewMo58585nc;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.p176wN.AlY) {
                            ((com.bytedance.sdk.openadsdk.core.p176wN.AlY) view2).setImageResource(C6133qO.AlY(TTRewardVideoActivity.this.f65375Sg.BPI, "tt_close_btn"));
                        }
                        TTRewardVideoActivity.this.f65375Sg.f65837zG.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        if (!Wwa.m59380tN(TTRewardVideoActivity.this.f65375Sg.f65809Sg)) {
                            return;
                        }
                        if (Wwa.m59380tN(TTRewardVideoActivity.this.f65375Sg.f65809Sg) && zM58364GA) {
                            return;
                        }
                    }
                    if (!TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59340pE()) {
                        zM58540wN = false;
                    } else if (TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59368yn()) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = TTRewardVideoActivity.this.f65375Sg;
                        if (yFl.f65803GS != null) {
                            yFl.f65809Sg.mo59370zB(2);
                            zM58540wN = TTRewardVideoActivity.this.f65375Sg.f65803GS.m58540wN();
                        } else {
                            zM58540wN = false;
                        }
                    } else if (TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59257Ja() != 0 || TTRewardVideoActivity.this.f65375Sg.f65828mn.m58441lG()) {
                        zM58540wN = false;
                    } else {
                        TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59370zB(11);
                        if (TTRewardVideoActivity.this.f65375Sg.f65828mn.AlY()) {
                            TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59370zB(12);
                        }
                        try {
                            TTRewardVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                            zM58540wN = true;
                        } catch (Exception unused) {
                            zM58540wN = false;
                        }
                    }
                    if (zM58540wN) {
                        return;
                    }
                    TTRewardVideoActivity.this.f65375Sg.f65828mn.m58429Ga();
                    TTRewardVideoActivity.this.f65375Sg.f65836zB.m58366eT();
                    TTRewardVideoActivity.this.f65375Sg.dXO.m58467vc();
                    if (C6711Ne.AlY(TTRewardVideoActivity.this.f65375Sg.f65809Sg)) {
                        TTRewardVideoActivity.this.YFl(true, true);
                    } else {
                        TTRewardVideoActivity.this.finish();
                    }
                }
            };
            viewMo58585nc.setOnClickListener(onClickListener);
            viewMo58585nc.setTag(viewMo58585nc.getId(), onClickListener);
        }
        this.f65375Sg.Sco.YFl(new InterfaceC6558Sg() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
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
                AbstractC6491Sg abstractC6491Sg = TTRewardVideoActivity.this.f65378tN;
                if (abstractC6491Sg != null && abstractC6491Sg.AlY() != null) {
                    TTRewardVideoActivity.this.f65378tN.AlY().YFl(TTRewardVideoActivity.this.f65375Sg.f65820iY);
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = TTRewardVideoActivity.this.f65375Sg;
                yFl.f65820iY = !yFl.f65820iY;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(TTRewardVideoActivity.this.f65375Sg.f65820iY);
                sb.append(" mLastVolume=");
                sb.append(TTRewardVideoActivity.this.f65375Sg.f65830pq.YFl());
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = TTRewardVideoActivity.this.f65375Sg;
                yFl2.VOe.m58478Sg(yFl2.f65820iY);
                if (!C6711Ne.m59218qO(TTRewardVideoActivity.this.f65375Sg.f65809Sg) || TTRewardVideoActivity.this.f65375Sg.f65829nc.get()) {
                    if (C6711Ne.DSW(TTRewardVideoActivity.this.f65375Sg.f65809Sg)) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = TTRewardVideoActivity.this.f65375Sg;
                        yFl3.f65830pq.YFl(yFl3.f65820iY, true);
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = TTRewardVideoActivity.this.f65375Sg;
                    yFl4.f65828mn.AlY(yFl4.f65820iY);
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = TTRewardVideoActivity.this.f65375Sg;
                    yFl5.UZM.m58522vc(yFl5.f65820iY);
                    Wwa wwa = TTRewardVideoActivity.this.f65375Sg.f65809Sg;
                    if (wwa == null || wwa.mo59235Af() == null || TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59235Af().YFl() == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl6 = TTRewardVideoActivity.this.f65375Sg;
                    if (yFl6.VOe != null) {
                        if (yFl6.f65820iY) {
                            yFl6.f65809Sg.mo59235Af().YFl().qsH(TTRewardVideoActivity.this.f65375Sg.VOe.DSW());
                        } else {
                            yFl6.f65809Sg.mo59235Af().YFl().NjR(TTRewardVideoActivity.this.f65375Sg.VOe.DSW());
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            public void YFl(View view) {
                if (TTRewardVideoActivity.this.f65375Sg.f65809Sg.fcp()) {
                    if (TTRewardVideoActivity.this.f65375Sg.f65826lu.mo58584eT() != null) {
                        TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59370zB(2);
                        TTRewardVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = TTRewardVideoActivity.this.f65375Sg;
                if (!yFl.f65832tN && yFl.f65809Sg.mo59340pE() && !TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59368yn()) {
                    TTRewardVideoActivity.this.f65375Sg.f65809Sg.mo59370zB(13);
                    try {
                        TTRewardVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                        return;
                    } catch (Exception unused) {
                    }
                }
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.YFl(C6711Ne.m59219tN(tTRewardVideoActivity.f65375Sg.f65809Sg), false);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            /* JADX INFO: renamed from: tN */
            public void mo58060tN(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.f65375Sg.f65819hQ.YFl(tTRewardVideoActivity.f65378tN);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* JADX INFO: renamed from: wN */
    protected void mo58121wN() {
        if (C6863Sg.m59812tN()) {
            YFl("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFl = this.f65448GA;
            if (yFl != null) {
                yFl.YFl();
            }
        }
        if (Wwa()) {
            this.f65375Sg.f65813YI.m58595nc();
        }
    }
}
