package com.bytedance.sdk.openadsdk.activity;

import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6535lG;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.view.qsH;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean Wwa() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public boolean YFl(long j3, boolean z2) {
        qsH qsh = this.f65375Sg.f65813YI;
        DSW dsw = (qsh == null || qsh.YFl() == null) ? new DSW() : this.f65375Sg.f65813YI.YFl().getAdShowTime();
        AbstractC6491Sg abstractC6491Sg = this.f65378tN;
        if (abstractC6491Sg == null || !(abstractC6491Sg instanceof com.bytedance.sdk.openadsdk.component.reward.p157Sg.qsH)) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65375Sg;
            yFl.VOe.YFl(yFl.f65813YI.m58592Sg(), dsw);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65375Sg;
            if (yFl2.f65806Ld) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.f65375Sg;
                yFl3.VOe.YFl(yFl3.f65813YI.m58592Sg(), dsw);
            } else {
                yFl2.VOe.YFl(((com.bytedance.sdk.openadsdk.component.reward.p157Sg.qsH) abstractC6491Sg).Cfr(), dsw);
            }
        }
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
        this.f65375Sg.VOe.YFl(new InterfaceC5494tN.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.1
            boolean YFl;

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo55674Sg(long j4, int i3) {
                TTFullScreenExpressVideoActivity.this.AlY.removeMessages(300);
                if (TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.m58479Sg()) {
                    TTFullScreenExpressVideoActivity.this.m58114GA();
                    return;
                }
                TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.m58474GA();
                YoT.YFl("TTAD.FSEVA", "fullscreen_interstitial_ad", "onError、、、、、、、、");
                TTFullScreenExpressVideoActivity.this.f65375Sg.f65813YI.YFl(true);
                TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                if (!tTFullScreenExpressVideoActivity.f65375Sg.f65832tN) {
                    tTFullScreenExpressVideoActivity.finish();
                    return;
                }
                tTFullScreenExpressVideoActivity.YFl(false, 3);
                C6535lG c6535lG = TTFullScreenExpressVideoActivity.this.f65375Sg.VOe;
                c6535lG.YFl(1 ^ (c6535lG.m58475Ga() ? 1 : 0), 2);
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl() {
                TTFullScreenExpressVideoActivity.this.AlY.removeMessages(300);
                TTFullScreenExpressVideoActivity.this.m58113EH();
                TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                if (tTFullScreenExpressVideoActivity.f65375Sg.f65832tN) {
                    tTFullScreenExpressVideoActivity.YFl(false, 6);
                } else {
                    tTFullScreenExpressVideoActivity.finish();
                }
                C6535lG c6535lG = TTFullScreenExpressVideoActivity.this.f65375Sg.VOe;
                c6535lG.YFl(!c6535lG.m58475Ga() ? 1 : 0, !TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.m58475Ga() ? 1 : 0);
                TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.m58474GA();
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, int i3) {
                if (this.YFl) {
                    return;
                }
                this.YFl = true;
                TTFullScreenExpressVideoActivity.this.AlY.removeMessages(300);
                TTFullScreenExpressVideoActivity.this.m58113EH();
                TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.YFl(j4, j4);
                TTFullScreenExpressVideoActivity.this.f65375Sg.f65813YI.m58593Sg(true);
                if (TTFullScreenExpressVideoActivity.this.f65375Sg.f65809Sg.rkt() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = TTFullScreenExpressVideoActivity.this.f65375Sg;
                    if (yFl4.f65832tN) {
                        yFl4.f65816bZ.m58351tN().AlY();
                        com.bytedance.sdk.openadsdk.utils.YoT.m60144Sg();
                    }
                }
                if (TTFullScreenExpressVideoActivity.this.f65375Sg.f65809Sg.rkt() == 21 && !TTFullScreenExpressVideoActivity.this.f65375Sg.f65809Sg.AlY()) {
                    TTFullScreenExpressVideoActivity.this.f65375Sg.f65809Sg.mo59279Sg(true);
                    TTFullScreenExpressVideoActivity.this.f65375Sg.f65826lu.m58591lG();
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = TTFullScreenExpressVideoActivity.this.f65375Sg;
                if (yFl5.f65832tN) {
                    if (yFl5.f65809Sg.Xns()) {
                        if (TTFullScreenExpressVideoActivity.this.f65375Sg.f65813YI.NjR() == 1) {
                            TTFullScreenExpressVideoActivity.this.f65375Sg.Sco.m58498tN();
                            return;
                        }
                        return;
                    } else {
                        TTFullScreenExpressVideoActivity.this.YFl(false, 5);
                        if (Wwa.m59383wN(TTFullScreenExpressVideoActivity.this.f65375Sg.f65809Sg)) {
                            return;
                        }
                        TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.YFl("skip", true);
                        return;
                    }
                }
                if (Wwa.m59383wN(yFl5.f65809Sg)) {
                    TTFullScreenExpressVideoActivity.this.finish();
                    return;
                }
                qsH qsh3 = TTFullScreenExpressVideoActivity.this.f65375Sg.f65813YI;
                if (qsh3 == null || qsh3.YFl() == null) {
                    return;
                }
                TTFullScreenExpressVideoActivity.this.f65375Sg.f65813YI.YFl().setTime("0", 0, 0, false);
                if (TTFullScreenExpressVideoActivity.this.f65375Sg.f65813YI.qsH()) {
                    TTFullScreenExpressVideoActivity.this.f65375Sg.Sco.YFl("0", "X");
                    TTFullScreenExpressVideoActivity.this.f65375Sg.Sco.m58502wN(true);
                    TTFullScreenExpressVideoActivity.this.f65375Sg.Sco.m58498tN();
                }
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, long j5) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = TTFullScreenExpressVideoActivity.this.f65375Sg;
                if (!yFl4.f65799Bh && yFl4.VOe.m58479Sg()) {
                    TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.m58473EH();
                }
                if (TTFullScreenExpressVideoActivity.this.f65375Sg.f65829nc.get()) {
                    return;
                }
                TTFullScreenExpressVideoActivity.this.AlY.removeMessages(300);
                if (j4 != TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.qsH()) {
                    TTFullScreenExpressVideoActivity.this.m58113EH();
                }
                if (TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.m58479Sg()) {
                    TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.YFl(j4, j5);
                    TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity = TTFullScreenExpressVideoActivity.this;
                    long j6 = j4 / 1000;
                    tTFullScreenExpressVideoActivity.f65379vc = (int) (tTFullScreenExpressVideoActivity.f65375Sg.VOe.dXO() - j6);
                    int i3 = (int) j6;
                    if ((TTFullScreenExpressVideoActivity.this.f65375Sg.aIu.get() || TTFullScreenExpressVideoActivity.this.f65375Sg.f65818eT.get()) && TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.m58479Sg()) {
                        TTFullScreenExpressVideoActivity.this.f65375Sg.VOe.m58473EH();
                    }
                    qsH qsh3 = TTFullScreenExpressVideoActivity.this.f65375Sg.f65813YI;
                    if (qsh3 != null && qsh3.YFl() != null) {
                        TTFullScreenExpressVideoActivity.this.f65375Sg.f65813YI.YFl().setTime(String.valueOf(TTFullScreenExpressVideoActivity.this.f65379vc), i3, 0, false);
                    }
                    if (TTFullScreenExpressVideoActivity.this.f65375Sg.f65813YI.qsH() || TTFullScreenExpressVideoActivity.this.f65375Sg.f65809Sg.mo59270Pj()) {
                        TTFullScreenExpressVideoActivity.this.m58126tN(i3);
                        TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity2 = TTFullScreenExpressVideoActivity.this;
                        if (tTFullScreenExpressVideoActivity2.f65379vc >= 0) {
                            tTFullScreenExpressVideoActivity2.f65375Sg.Sco.AlY(true);
                            TTFullScreenExpressVideoActivity tTFullScreenExpressVideoActivity3 = TTFullScreenExpressVideoActivity.this;
                            tTFullScreenExpressVideoActivity3.f65375Sg.Sco.YFl(String.valueOf(tTFullScreenExpressVideoActivity3.f65379vc), null);
                        }
                    }
                }
            }
        });
        return this.f65375Sg.VOe.YFl(j3, z2, map, this.f65378tN);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /* JADX INFO: renamed from: tN */
    protected void mo58119tN() {
    }
}
