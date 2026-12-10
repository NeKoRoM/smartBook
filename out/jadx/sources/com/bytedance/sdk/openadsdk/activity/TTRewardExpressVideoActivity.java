package com.bytedance.sdk.openadsdk.activity;

import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6535lG;
import com.bytedance.sdk.openadsdk.component.reward.view.qsH;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.YoT;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean Wwa() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public boolean YFl(long j3, boolean z2) {
        qsH qsh = this.f65375Sg.f65813YI;
        DSW dsw = (qsh == null || qsh.YFl() == null) ? new DSW() : this.f65375Sg.f65813YI.YFl().getAdShowTime();
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
        yFl.VOe.YFl(yFl.f65813YI.m58592Sg(), dsw);
        HashMap map = new HashMap();
        qsH qsh2 = this.f65375Sg.f65813YI;
        if (qsh2 != null) {
            map.put("dynamic_show_type", Integer.valueOf(qsh2.NjR()));
            JSONObject jSONObjectYFl = this.f65375Sg.f65813YI.YFl((JSONObject) null);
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
        this.f65375Sg.VOe.YFl(new InterfaceC5494tN.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.1
            boolean YFl;

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo55674Sg(long j4, int i3) {
                TTRewardExpressVideoActivity.this.AlY.removeMessages(300);
                if (TTRewardExpressVideoActivity.this.f65375Sg.VOe.m58479Sg()) {
                    TTRewardExpressVideoActivity.this.m58114GA();
                    return;
                }
                TTRewardExpressVideoActivity.this.m58164qO();
                TTRewardExpressVideoActivity.this.f65375Sg.VOe.m58474GA();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity.f65375Sg.f65832tN) {
                    tTRewardExpressVideoActivity.YFl(false, 3);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                TTRewardExpressVideoActivity.this.f65375Sg.f65813YI.YFl(true);
                C6535lG c6535lG = TTRewardExpressVideoActivity.this.f65375Sg.VOe;
                c6535lG.YFl(1 ^ (c6535lG.m58475Ga() ? 1 : 0), 2);
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl() {
                TTRewardExpressVideoActivity.this.AlY.removeMessages(300);
                TTRewardExpressVideoActivity.this.m58113EH();
                TTRewardExpressVideoActivity.this.m58164qO();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity.f65375Sg.f65832tN) {
                    tTRewardExpressVideoActivity.YFl(false, 6);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                C6535lG c6535lG = TTRewardExpressVideoActivity.this.f65375Sg.VOe;
                c6535lG.YFl(!c6535lG.m58475Ga() ? 1 : 0, !TTRewardExpressVideoActivity.this.f65375Sg.VOe.m58475Ga() ? 1 : 0);
                TTRewardExpressVideoActivity.this.f65375Sg.VOe.m58474GA();
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, int i3) {
                if (this.YFl) {
                    return;
                }
                this.YFl = true;
                TTRewardExpressVideoActivity.this.AlY.removeMessages(300);
                TTRewardExpressVideoActivity.this.m58113EH();
                TTRewardExpressVideoActivity.this.f65375Sg.VOe.YFl(j4, j4);
                TTRewardExpressVideoActivity.this.f65375Sg.f65813YI.m58593Sg(true);
                if (TTRewardExpressVideoActivity.this.f65375Sg.f65809Sg.rkt() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = TTRewardExpressVideoActivity.this.f65375Sg;
                    if (yFl2.f65832tN) {
                        yFl2.f65816bZ.m58351tN().AlY();
                        YoT.m60144Sg();
                    }
                }
                if (TTRewardExpressVideoActivity.this.f65375Sg.f65809Sg.rkt() == 21 && !TTRewardExpressVideoActivity.this.f65375Sg.f65809Sg.AlY()) {
                    TTRewardExpressVideoActivity.this.f65375Sg.f65809Sg.mo59279Sg(true);
                    TTRewardExpressVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = TTRewardExpressVideoActivity.this.f65375Sg;
                if (yFl3.f65832tN) {
                    if (!yFl3.f65809Sg.Xns()) {
                        TTRewardExpressVideoActivity.this.YFl(false, 5);
                        if (!Wwa.m59383wN(TTRewardExpressVideoActivity.this.f65375Sg.f65809Sg)) {
                            TTRewardExpressVideoActivity.this.f65375Sg.VOe.YFl("skip", true);
                        }
                    } else if (TTRewardExpressVideoActivity.this.f65375Sg.f65813YI.NjR() == 1) {
                        TTRewardExpressVideoActivity.this.f65375Sg.Sco.m58498tN();
                    }
                } else if (!yFl3.f65809Sg.Xns()) {
                    if (!Wwa.m59383wN(TTRewardExpressVideoActivity.this.f65375Sg.f65809Sg)) {
                        TTRewardExpressVideoActivity.this.f65375Sg.VOe.YFl("skip", true);
                    }
                    TTRewardExpressVideoActivity.this.finish();
                } else if (TTRewardExpressVideoActivity.this.f65375Sg.f65813YI.NjR() == 1) {
                    TTRewardExpressVideoActivity.this.f65375Sg.Sco.m58498tN();
                }
                ((TTRewardVideoActivity) TTRewardExpressVideoActivity.this).YoT = (int) (System.currentTimeMillis() / 1000);
                TTRewardExpressVideoActivity.this.m58164qO();
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, long j5) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = TTRewardExpressVideoActivity.this.f65375Sg;
                if (!yFl2.f65799Bh && yFl2.VOe.m58479Sg()) {
                    TTRewardExpressVideoActivity.this.f65375Sg.VOe.m58473EH();
                }
                if (TTRewardExpressVideoActivity.this.f65375Sg.f65829nc.get()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.AlY.removeMessages(300);
                if (j4 != TTRewardExpressVideoActivity.this.f65375Sg.VOe.qsH()) {
                    TTRewardExpressVideoActivity.this.m58113EH();
                }
                if (TTRewardExpressVideoActivity.this.f65375Sg.VOe.m58479Sg()) {
                    TTRewardExpressVideoActivity.this.f65375Sg.VOe.YFl(j4, j5);
                    int iMo59668nc = C6707lG.AlY().mo59668nc(String.valueOf(TTRewardExpressVideoActivity.this.f65375Sg.f65834vc));
                    boolean z3 = TTRewardExpressVideoActivity.this.f65375Sg.f65813YI.qsH() && iMo59668nc >= 0;
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                    long j6 = j4 / 1000;
                    tTRewardExpressVideoActivity.f65379vc = (int) (tTRewardExpressVideoActivity.f65375Sg.VOe.dXO() - j6);
                    int i3 = (int) j6;
                    if ((TTRewardExpressVideoActivity.this.f65375Sg.aIu.get() || TTRewardExpressVideoActivity.this.f65375Sg.f65818eT.get()) && TTRewardExpressVideoActivity.this.f65375Sg.VOe.m58479Sg()) {
                        TTRewardExpressVideoActivity.this.f65375Sg.VOe.m58473EH();
                    }
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity2 = TTRewardExpressVideoActivity.this;
                    int i4 = tTRewardExpressVideoActivity2.f65379vc;
                    if (i4 >= 0) {
                        tTRewardExpressVideoActivity2.f65375Sg.Sco.YFl(String.valueOf(i4), null);
                    }
                    TTRewardExpressVideoActivity.this.f65375Sg.f65826lu.AlY(i3);
                    TTRewardExpressVideoActivity.this.YFl(j4, j5);
                    qsH qsh3 = TTRewardExpressVideoActivity.this.f65375Sg.f65813YI;
                    if (qsh3 != null && qsh3.YFl() != null) {
                        TTRewardExpressVideoActivity.this.f65375Sg.f65813YI.YFl().setTime(String.valueOf(TTRewardExpressVideoActivity.this.f65379vc), i3, 0, false);
                    }
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity3 = TTRewardExpressVideoActivity.this;
                    if (tTRewardExpressVideoActivity3.f65379vc > 0) {
                        if (!z3 || i3 < iMo59668nc || tTRewardExpressVideoActivity3.f65375Sg.f65809Sg.rkt() == 5 || TTRewardExpressVideoActivity.this.f65375Sg.f65809Sg.rkt() == 33) {
                            TTRewardExpressVideoActivity tTRewardExpressVideoActivity4 = TTRewardExpressVideoActivity.this;
                            tTRewardExpressVideoActivity4.f65375Sg.Sco.YFl(String.valueOf(tTRewardExpressVideoActivity4.f65379vc), null);
                        } else {
                            TTRewardExpressVideoActivity.this.f65375Sg.YFl(true);
                            TTRewardExpressVideoActivity tTRewardExpressVideoActivity5 = TTRewardExpressVideoActivity.this;
                            tTRewardExpressVideoActivity5.f65375Sg.Sco.YFl(String.valueOf(tTRewardExpressVideoActivity5.f65379vc), TTAdDislikeToast.getSkipText());
                            TTRewardExpressVideoActivity.this.f65375Sg.Sco.m58502wN(true);
                        }
                    }
                }
            }
        });
        boolean zYFl = this.f65375Sg.VOe.YFl(j3, z2, map, this.f65378tN);
        if (zYFl && !z2) {
            ((TTRewardVideoActivity) this).f65451eT = (int) (System.currentTimeMillis() / 1000);
        }
        return zYFl;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* JADX INFO: renamed from: tN */
    protected void mo58119tN() {
    }
}
