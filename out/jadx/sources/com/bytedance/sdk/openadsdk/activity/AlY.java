package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.DSW;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.AbstractC6491Sg;
import com.bytedance.sdk.openadsdk.component.reward.p157Sg.qsH;
import com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.VOe;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.rkt;
import com.bytedance.sdk.openadsdk.utils.InterfaceC6975eT;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class AlY extends YFl {

    /* JADX INFO: renamed from: vc */
    private boolean f65320vc;

    /* JADX INFO: renamed from: wN */
    int f65321wN;

    public AlY(C6328Sg c6328Sg, Wwa wwa, int i3) {
        super(c6328Sg, wwa, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AlY(int i3) {
        int iMo59674qO = C6707lG.AlY().mo59674qO(String.valueOf(this.f65523tN.f65834vc));
        if (!C6707lG.AlY().mo59681vc(String.valueOf(this.f65523tN.f65834vc)) || (!Wwa.m59383wN(this.f65523tN.f65809Sg) && !this.f65523tN.f65832tN)) {
            if (i3 >= iMo59674qO) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
                if (!yFl.f65821ib) {
                    yFl.YFl(true);
                }
                mo58053Sg();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = this.f65523tN;
        if (!yFl2.f65821ib) {
            yFl2.YFl(true);
        }
        if (i3 > iMo59674qO) {
            mo58053Sg();
        } else {
            m58052wN(iMo59674qO - i3);
            this.f65523tN.Sco.m58502wN(false);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private boolean m58051Sg(Wwa wwa) {
        if (wwa == null) {
            return false;
        }
        return C6707lG.AlY().aIu(String.valueOf(this.f65523tN.f65834vc));
    }

    private boolean YFl(Wwa wwa) {
        return wwa == null || wwa.qjy() == 100.0f;
    }

    /* JADX INFO: renamed from: wN */
    private void m58052wN(int i3) {
        this.f65523tN.Sco.YFl(null, new SpannableStringBuilder(String.format(C6133qO.YFl(C6707lG.YFl(), "tt_skip_ad_time_text"), Integer.valueOf(i3))));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl
    protected void DSW() {
        m58210Ga();
        if (this.qsH.YFl()) {
            this.f65523tN.f65813YI.m58595nc();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo58053Sg() {
        if (Wwa.m59383wN(this.f65523tN.f65809Sg)) {
            this.f65523tN.Sco.YFl(null, TTAdDislikeToast.getSkipText());
        } else {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
            if (yFl.f65832tN) {
                this.f65523tN.Sco.YFl(null, TTAdDislikeToast.getSkipText());
            } else {
                yFl.Sco.YFl(null, "X");
            }
        }
        this.f65523tN.Sco.m58502wN(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl, com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public void YFl(Bundle bundle) {
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    public boolean YFl(long j3, boolean z2) {
        if (!this.qsH.YFl()) {
            DSW dsw = new DSW();
            dsw.YFl(System.currentTimeMillis(), 1.0f);
            AbstractC6491Sg abstractC6491Sg = this.f65522Sg;
            if (abstractC6491Sg == null || !(abstractC6491Sg instanceof qsH)) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
                yFl.VOe.YFl(yFl.f65826lu.mo58588vc(), dsw);
            } else {
                this.f65523tN.VOe.YFl(((qsH) abstractC6491Sg).Cfr(), dsw);
            }
            InterfaceC5494tN.YFl yFl2 = new InterfaceC5494tN.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.AlY.4
                boolean YFl;

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                /* JADX INFO: renamed from: Sg */
                public void mo55674Sg(long j4, int i3) {
                    ((YFl) AlY.this).YFl.removeMessages(300);
                    if (AlY.this.f65523tN.VOe.m58479Sg()) {
                        AlY.this.m58202wN();
                        return;
                    }
                    AlY.this.f65523tN.VOe.m58474GA();
                    C6328Sg c6328SgVOe = AlY.this.VOe();
                    AlY alY = AlY.this;
                    c6328SgVOe.YFl(alY, alY.m58198Sg(3));
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                public void YFl() {
                    ((YFl) AlY.this).YFl.removeMessages(300);
                    AlY.this.m58197GA();
                    C6328Sg c6328SgVOe = AlY.this.VOe();
                    AlY alY = AlY.this;
                    c6328SgVOe.YFl(alY, alY.m58198Sg(6));
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                public void YFl(long j4, int i3) {
                    InterfaceC6975eT interfaceC6975eT;
                    if (this.YFl) {
                        return;
                    }
                    this.YFl = true;
                    ((YFl) AlY.this).YFl.removeMessages(300);
                    AlY.this.m58197GA();
                    AlY.this.f65523tN.VOe.YFl(j4, j4);
                    AlY.this.f65523tN.f65831qO.set(true);
                    if (AlY.this.f65523tN.f65809Sg.QGo()) {
                        AlY.this.f65523tN.f65809Sg.mo59370zB(1);
                        AlY.this.f65523tN.f65826lu.m58591lG();
                    }
                    if (AlY.this.f65523tN.f65809Sg.rkt() == 21 && !AlY.this.f65523tN.f65809Sg.AlY()) {
                        AlY.this.f65523tN.f65809Sg.mo59279Sg(true);
                        AlY.this.f65523tN.f65826lu.m58591lG();
                    }
                    AlY alY = AlY.this;
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = alY.f65523tN;
                    if (yFl3.uGS) {
                        C6328Sg.wN wNVarM58198Sg = alY.m58198Sg(5);
                        wNVarM58198Sg.AlY = true;
                        AlY.this.VOe().YFl(AlY.this, wNVarM58198Sg);
                        return;
                    }
                    if (!yFl3.f65832tN) {
                        if (yFl3.f65809Sg.Xns()) {
                            AlY.this.f65523tN.Sco.m58498tN();
                            return;
                        }
                        if (!Wwa.m59383wN(AlY.this.f65523tN.f65809Sg)) {
                            AlY.this.f65523tN.VOe.YFl("skip", true);
                        }
                        AlY.this.UZM();
                        return;
                    }
                    if (yFl3.f65809Sg.Xns()) {
                        AlY.this.f65523tN.Sco.m58498tN();
                        return;
                    }
                    AlY.this.YFl(false, 5);
                    if (rkt.m59483Sg(AlY.this.f65523tN.f65809Sg) && (interfaceC6975eT = AlY.this.f65523tN.f65800Bn) != null) {
                        interfaceC6975eT.YFl(0L);
                    }
                    if (Wwa.m59383wN(AlY.this.f65523tN.f65809Sg)) {
                        return;
                    }
                    AlY.this.f65523tN.VOe.YFl("skip", true);
                }

                @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
                public void YFl(long j4, long j5) {
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = AlY.this.f65523tN;
                    if (!yFl3.f65799Bh && yFl3.VOe.m58479Sg()) {
                        AlY.this.f65523tN.VOe.m58473EH();
                    }
                    if (AlY.this.f65523tN.f65829nc.get()) {
                        return;
                    }
                    ((YFl) AlY.this).YFl.removeMessages(300);
                    if (j4 != AlY.this.f65523tN.VOe.qsH()) {
                        AlY.this.m58197GA();
                    }
                    AlY.this.f65523tN.VOe.YFl(j4, j5);
                    AlY alY = AlY.this;
                    long j6 = j4 / 1000;
                    alY.f65321wN = (int) (alY.f65523tN.VOe.dXO() - j6);
                    int i3 = (int) j6;
                    if ((AlY.this.f65523tN.aIu.get() || AlY.this.f65523tN.f65818eT.get()) && AlY.this.f65523tN.VOe.m58479Sg()) {
                        AlY.this.f65523tN.VOe.m58473EH();
                    }
                    AlY.this.AlY(i3);
                    AlY.this.YFl((j4 * 1.0f) / j5);
                    AlY alY2 = AlY.this;
                    int i4 = alY2.f65321wN;
                    if (i4 >= 0) {
                        alY2.f65523tN.Sco.YFl(String.valueOf(i4), null);
                    }
                }
            };
            this.f65523tN.VOe.YFl(yFl2);
            rkt rktVar = this.f65523tN.f65826lu.f65960EH;
            if (rktVar != null) {
                rktVar.YFl(yFl2);
            }
            return this.f65523tN.VOe.YFl(j3, z2, null, this.f65522Sg);
        }
        com.bytedance.sdk.openadsdk.component.reward.view.qsH qsh = this.f65523tN.f65813YI;
        DSW dsw2 = (qsh == null || qsh.YFl() == null) ? new DSW() : this.f65523tN.f65813YI.YFl().getAdShowTime();
        AbstractC6491Sg abstractC6491Sg2 = this.f65522Sg;
        if (abstractC6491Sg2 == null || !(abstractC6491Sg2 instanceof qsH)) {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = this.f65523tN;
            yFl3.VOe.YFl(yFl3.f65813YI.m58592Sg(), dsw2);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = this.f65523tN;
            if (yFl4.f65806Ld) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = this.f65523tN;
                yFl5.VOe.YFl(yFl5.f65813YI.m58592Sg(), dsw2);
            } else {
                yFl4.VOe.YFl(((qsH) abstractC6491Sg2).Cfr(), dsw2);
            }
        }
        HashMap map = new HashMap();
        com.bytedance.sdk.openadsdk.component.reward.view.qsH qsh2 = this.f65523tN.f65813YI;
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
        this.f65523tN.VOe.YFl(new InterfaceC5494tN.YFl() { // from class: com.bytedance.sdk.openadsdk.activity.AlY.3
            boolean YFl;

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo55674Sg(long j4, int i3) {
                ((YFl) AlY.this).YFl.removeMessages(300);
                if (AlY.this.f65523tN.VOe.m58479Sg()) {
                    AlY.this.m58202wN();
                    return;
                }
                AlY.this.f65523tN.VOe.m58474GA();
                YoT.YFl("TTAD.AdScene", "fullscreen_interstitial_ad", "onError、、、、、、、、");
                AlY.this.f65523tN.f65813YI.YFl(true);
                C6328Sg c6328SgVOe = AlY.this.VOe();
                AlY alY = AlY.this;
                c6328SgVOe.YFl(alY, alY.m58198Sg(3));
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl() {
                ((YFl) AlY.this).YFl.removeMessages(300);
                AlY.this.m58197GA();
                C6328Sg c6328SgVOe = AlY.this.VOe();
                AlY alY = AlY.this;
                c6328SgVOe.YFl(alY, alY.m58198Sg(6));
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, int i3) {
                if (this.YFl) {
                    return;
                }
                this.YFl = true;
                ((YFl) AlY.this).YFl.removeMessages(300);
                AlY.this.m58197GA();
                AlY.this.f65523tN.VOe.YFl(j4, j4);
                AlY.this.f65523tN.f65813YI.m58593Sg(true);
                if (AlY.this.f65523tN.f65809Sg.rkt() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl6 = AlY.this.f65523tN;
                    if (yFl6.f65832tN) {
                        yFl6.f65816bZ.m58351tN().AlY();
                        com.bytedance.sdk.openadsdk.utils.YoT.m60144Sg();
                    }
                }
                if (AlY.this.f65523tN.f65809Sg.rkt() == 21 && !AlY.this.f65523tN.f65809Sg.AlY()) {
                    AlY.this.f65523tN.f65809Sg.mo59279Sg(true);
                    AlY.this.f65523tN.f65826lu.m58591lG();
                }
                AlY alY = AlY.this;
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl7 = alY.f65523tN;
                if (yFl7.uGS) {
                    C6328Sg.wN wNVarM58198Sg = alY.m58198Sg(5);
                    wNVarM58198Sg.AlY = true;
                    AlY.this.VOe().YFl(AlY.this, wNVarM58198Sg);
                    return;
                }
                if (yFl7.f65832tN) {
                    if (yFl7.f65809Sg.Xns()) {
                        if (AlY.this.f65523tN.f65813YI.NjR() == 1) {
                            AlY.this.f65523tN.Sco.m58498tN();
                            return;
                        }
                        return;
                    } else {
                        AlY.this.YFl(false, 5);
                        if (Wwa.m59383wN(AlY.this.f65523tN.f65809Sg)) {
                            return;
                        }
                        AlY.this.f65523tN.VOe.YFl("skip", true);
                        return;
                    }
                }
                if (Wwa.m59383wN(yFl7.f65809Sg)) {
                    AlY.this.UZM();
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.view.qsH qsh3 = AlY.this.f65523tN.f65813YI;
                if (qsh3 == null || qsh3.YFl() == null) {
                    return;
                }
                AlY.this.f65523tN.f65813YI.YFl().setTime("0", 0, 0, false);
                if (AlY.this.f65523tN.f65813YI.qsH()) {
                    AlY.this.f65523tN.Sco.YFl("0", "X");
                    AlY.this.f65523tN.Sco.m58502wN(true);
                    AlY.this.f65523tN.Sco.m58498tN();
                }
            }

            @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN.YFl
            public void YFl(long j4, long j5) {
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl6 = AlY.this.f65523tN;
                if (!yFl6.f65799Bh && yFl6.VOe.m58479Sg()) {
                    AlY.this.f65523tN.VOe.m58473EH();
                }
                if (AlY.this.f65523tN.f65829nc.get()) {
                    return;
                }
                ((YFl) AlY.this).YFl.removeMessages(300);
                if (j4 != AlY.this.f65523tN.VOe.qsH()) {
                    AlY.this.m58197GA();
                }
                if (AlY.this.f65523tN.VOe.m58479Sg()) {
                    AlY.this.f65523tN.VOe.YFl(j4, j5);
                    AlY alY = AlY.this;
                    long j6 = j4 / 1000;
                    alY.f65321wN = (int) (alY.f65523tN.VOe.dXO() - j6);
                    int i3 = (int) j6;
                    if ((AlY.this.f65523tN.aIu.get() || AlY.this.f65523tN.f65818eT.get()) && AlY.this.f65523tN.VOe.m58479Sg()) {
                        AlY.this.f65523tN.VOe.m58473EH();
                    }
                    com.bytedance.sdk.openadsdk.component.reward.view.qsH qsh3 = AlY.this.f65523tN.f65813YI;
                    if (qsh3 != null && qsh3.YFl() != null) {
                        AlY.this.f65523tN.f65813YI.YFl().setTime(String.valueOf(AlY.this.f65321wN), i3, 0, false);
                    }
                    AlY.this.YFl((j4 * 1.0f) / j5);
                    if (AlY.this.f65523tN.f65813YI.qsH() || AlY.this.f65523tN.f65809Sg.mo59270Pj()) {
                        AlY.this.AlY(i3);
                        AlY alY2 = AlY.this;
                        if (alY2.f65321wN >= 0) {
                            alY2.f65523tN.Sco.AlY(true);
                            AlY alY3 = AlY.this;
                            alY3.f65523tN.Sco.YFl(String.valueOf(alY3.f65321wN), null);
                        }
                    }
                }
            }
        });
        return this.f65523tN.VOe.YFl(j3, z2, map, this.f65522Sg);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: a_ */
    protected boolean mo58054a_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: b_ */
    public String mo58055b_() {
        return "fullscreen_interstitial_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg
    /* JADX INFO: renamed from: c_ */
    public void mo58056c_() {
        if (this.f65523tN.f65809Sg.qjy() != 100.0f) {
            this.f65320vc = true;
        }
        dXO();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl
    /* JADX INFO: renamed from: tN */
    protected void mo58057tN() {
        final View viewMo58585nc = this.f65523tN.f65826lu.mo58585nc();
        if (viewMo58585nc != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.AlY.1
                /* JADX WARN: Code duplicated, block: B:28:0x00d4  */
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    boolean zM58540wN;
                    if (AlY.this.f65523tN.f65828mn.m58436YI() && AlY.this.f65523tN.f65829nc.get()) {
                        boolean zM58364GA = AlY.this.f65523tN.f65836zB.m58364GA();
                        AlY.this.f65523tN.f65828mn.m58453wN(zM58364GA);
                        AlY.this.f65523tN.f65826lu.mo58590wN(8);
                        AlY.this.f65523tN.f65837zG.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        if (!Wwa.m59380tN(AlY.this.f65523tN.f65809Sg)) {
                            return;
                        }
                        if (Wwa.m59380tN(AlY.this.f65523tN.f65809Sg) && zM58364GA) {
                            return;
                        }
                    }
                    if (!AlY.this.f65523tN.f65809Sg.mo59340pE()) {
                        zM58540wN = false;
                    } else if (AlY.this.f65523tN.f65809Sg.mo59368yn()) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = AlY.this.f65523tN;
                        if (yFl.f65803GS != null) {
                            yFl.f65809Sg.mo59370zB(2);
                            zM58540wN = AlY.this.f65523tN.f65803GS.m58540wN();
                        } else {
                            zM58540wN = false;
                        }
                    } else if (AlY.this.f65523tN.f65809Sg.mo59257Ja() != 0 || AlY.this.f65523tN.f65828mn.m58441lG()) {
                        zM58540wN = false;
                    } else {
                        AlY.this.f65523tN.f65809Sg.mo59370zB(11);
                        if (AlY.this.f65523tN.f65828mn.AlY()) {
                            AlY.this.f65523tN.f65809Sg.mo59370zB(12);
                        }
                        try {
                            AlY.this.f65523tN.f65826lu.m58591lG();
                            zM58540wN = true;
                        } catch (Exception unused) {
                            zM58540wN = false;
                        }
                    }
                    if (zM58540wN) {
                        return;
                    }
                    AlY.this.f65523tN.f65828mn.m58429Ga();
                    AlY.this.f65523tN.f65836zB.m58366eT();
                    AlY.this.f65523tN.dXO.m58467vc();
                    AlY.this.UZM();
                }
            };
            viewMo58585nc.setOnClickListener(onClickListener);
            viewMo58585nc.setTag(viewMo58585nc.getId(), onClickListener);
        }
        this.f65523tN.Sco.YFl(new InterfaceC6558Sg() { // from class: com.bytedance.sdk.openadsdk.activity.AlY.2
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
                AlY alY = AlY.this;
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = alY.f65523tN;
                yFl.f65820iY = !yFl.f65820iY;
                AbstractC6491Sg abstractC6491Sg = alY.f65522Sg;
                if (abstractC6491Sg != null && abstractC6491Sg.AlY() != null) {
                    AlY.this.f65522Sg.AlY().YFl(AlY.this.f65523tN.f65820iY);
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl2 = AlY.this.f65523tN;
                yFl2.VOe.m58478Sg(yFl2.f65820iY);
                if (!C6711Ne.m59218qO(AlY.this.f65523tN.f65809Sg) || AlY.this.f65523tN.f65829nc.get()) {
                    if (C6711Ne.DSW(AlY.this.f65523tN.f65809Sg)) {
                        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = AlY.this.f65523tN;
                        yFl3.f65830pq.YFl(yFl3.f65820iY, true);
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl4 = AlY.this.f65523tN;
                    yFl4.f65828mn.AlY(yFl4.f65820iY);
                    Wwa wwa = AlY.this.f65523tN.f65809Sg;
                    if (wwa == null || wwa.mo59235Af() == null || AlY.this.f65523tN.f65809Sg.mo59235Af().YFl() == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl5 = AlY.this.f65523tN;
                    if (yFl5.VOe != null) {
                        if (yFl5.f65820iY) {
                            yFl5.f65809Sg.mo59235Af().YFl().qsH(AlY.this.f65523tN.VOe.DSW());
                        } else {
                            yFl5.f65809Sg.mo59235Af().YFl().NjR(AlY.this.f65523tN.VOe.DSW());
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            public void YFl(View view) {
                if (C6711Ne.qsH(AlY.this.f65523tN.f65809Sg) && (C6711Ne.Wwa(AlY.this.f65523tN.f65809Sg) || AlY.this.f65523tN.f65829nc.get())) {
                    if (AlY.this.f65523tN.UZM.YFl()) {
                        AlY.this.f65523tN.UZM.YFl(5);
                        return;
                    } else {
                        AlY.this.f65523tN.f65828mn.qsH();
                        return;
                    }
                }
                if (C6711Ne.Wwa(AlY.this.f65523tN.f65809Sg) || (rkt.YFl(AlY.this.f65523tN.f65809Sg) && !AlY.this.f65523tN.rkt.get())) {
                    if (!C6711Ne.qsH(AlY.this.f65523tN.f65809Sg) && AlY.this.f65523tN.UZM.YFl()) {
                        AlY.this.f65523tN.UZM.YFl(4);
                    }
                    AlY.this.UZM();
                    return;
                }
                if (AlY.this.f65523tN.f65809Sg.fcp()) {
                    if (AlY.this.f65523tN.f65826lu.mo58584eT() != null) {
                        AlY.this.f65523tN.f65809Sg.mo59370zB(2);
                        AlY.this.f65523tN.f65826lu.m58591lG();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = AlY.this.f65523tN;
                if (!yFl.f65832tN && yFl.f65809Sg.mo59340pE() && !AlY.this.f65523tN.f65809Sg.mo59368yn()) {
                    AlY.this.f65523tN.f65809Sg.mo59370zB(13);
                    try {
                        AlY.this.f65523tN.f65826lu.m58591lG();
                        return;
                    } catch (Exception unused) {
                    }
                }
                C6250EH.YFl yFl2 = new C6250EH.YFl();
                yFl2.YFl(AlY.this.f65523tN.VOe.DSW());
                yFl2.m57933tN(AlY.this.f65523tN.VOe.m58488qO());
                yFl2.m57928Sg(AlY.this.f65523tN.VOe.m58482eT());
                yFl2.m57932tN(3);
                yFl2.AlY(AlY.this.f65523tN.VOe.Wwa());
                com.bytedance.sdk.openadsdk.AlY.p146wN.YFl.YFl.YFl(AlY.this.f65523tN.VOe.m58489tN(), yFl2, AlY.this.f65523tN.VOe.YFl());
                VOe.m58968tN(AlY.this.f65523tN.f65834vc);
                AlY.this.f65523tN.VOe.YFl("skip", false);
                AlY.this.f65523tN.Sco.AlY(false);
                AlY alY = AlY.this;
                if (alY.f65523tN.f65832tN) {
                    alY.YFl(true, 4);
                } else {
                    alY.UZM();
                }
                Wwa wwa = AlY.this.f65523tN.f65809Sg;
                if (wwa != null && wwa.mo59235Af() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl3 = AlY.this.f65523tN;
                    if (yFl3.VOe != null) {
                        yFl3.f65809Sg.mo59235Af().YFl().m58991vc(AlY.this.f65523tN.VOe.DSW());
                        AlY.this.f65523tN.f65809Sg.mo59235Af().YFl().m58993wN(AlY.this.f65523tN.VOe.DSW());
                    }
                }
                C6287wN.YFl(AlY.this.f65523tN.f65809Sg, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg
            /* JADX INFO: renamed from: tN */
            public void mo58060tN(View view) {
                AlY alY = AlY.this;
                alY.f65523tN.f65819hQ.YFl(alY.f65522Sg);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.YFl, com.bytedance.sdk.openadsdk.activity.AbstractC6421vc
    /* JADX INFO: renamed from: tN */
    public void mo58058tN(Activity activity) {
        super.mo58058tN(activity);
        com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl = this.f65523tN;
        if (yFl == null || !m58051Sg(yFl.f65809Sg) || YFl(this.f65523tN.f65809Sg)) {
            return;
        }
        if (this.f65320vc) {
            this.f65320vc = false;
            UZM();
        } else if (this.f65523tN.f65828mn.m58454zB()) {
            UZM();
        }
    }
}
