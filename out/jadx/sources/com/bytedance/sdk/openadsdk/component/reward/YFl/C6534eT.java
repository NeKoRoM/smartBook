package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.R;
import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.activity.AbstractC6421vc;
import com.bytedance.sdk.openadsdk.component.reward.view.C6572nc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.core.model.C6719qO;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.eT */
/* JADX INFO: loaded from: classes.dex */
public class C6534eT {

    /* JADX INFO: renamed from: Sg */
    private final C6639Sg f65844Sg;
    private final YFl YFl;

    /* JADX INFO: renamed from: tN */
    private final AbstractC6642wN f65845tN;

    @DungeonFlag
    public C6534eT(YFl yFl) {
        this.YFl = yFl;
        this.f65845tN = YFl(yFl, yFl.f65809Sg);
        this.f65844Sg = new C6639Sg(yFl.f65810UI, yFl.f65809Sg, yFl.f65835wN, yFl.AlY ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.eT.1
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.C6639Sg, com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN
            public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, boolean z2) {
                try {
                    C6534eT.this.YFl(view, f3, f4, f5, f6, sparseArray, this.Cfr, this.f66301Ga, this.dXO);
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFReportManager", "onClickReport error :" + e3.getMessage());
                }
                C6287wN.YFl(C6534eT.this.YFl.f65809Sg, 9);
                C6534eT.this.YFl.VOe.m58485mn();
            }
        };
    }

    private JSONObject NjR() {
        try {
            long jRkt = this.YFl.VOe.rkt();
            int iM58484lG = this.YFl.VOe.m58484lG();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, jRkt);
                jSONObject.put("percent", iM58484lG);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m58462Sg(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, int i3, int i4, int i5) {
        if (!qsH() || this.YFl.f65809Sg == null || view == null) {
            return;
        }
        int id = view.getId();
        if (id == C6956GA.f67508wN || id == C6956GA.AlY || id == C6956GA.f67505tN || id == C6956GA.f67458Sg || id == C6956GA.YoT || id == C6956GA.f67484jz || id == C6956GA.f67489lG || id == 520093705 || id == C6956GA.f67475eT || id == 520093707 || id == C6956GA.DSW) {
            int iDSW = C6957GS.DSW(C6707lG.YFl());
            C6717nc c6717ncYFl = new C6717nc.YFl().m59446vc(f3).m59448wN(f4).AlY(f5).m59443tN(f6).m59440Sg(System.currentTimeMillis()).YFl(0L).m59442Sg(C6957GS.YFl(this.YFl.f65826lu.mo58584eT())).YFl(C6957GS.YFl((View) null)).m59445tN(C6957GS.m60093tN(this.YFl.f65826lu.mo58584eT())).AlY(C6957GS.m60093tN((View) null)).AlY(i4).m59449wN(i5).m59447vc(i3).YFl(sparseArray).m59439Sg(com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().YFl() ? 1 : 2).m59444tN(iDSW).YFl(C6957GS.m60096wN(C6707lG.YFl())).m59438Sg(C6957GS.m60094vc(C6707lG.YFl())).YFl();
            HashMap map = new HashMap();
            map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.YFl.VOe.DSW()));
            YFl yFl = this.YFl;
            C6247tN.YFl("click_other", yFl.f65809Sg, c6717ncYFl, yFl.f65835wN, true, (Map<String, Object>) map, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, int i3, int i4, int i5) {
        if (view == null) {
            return;
        }
        if (view.getId() == C6956GA.f67508wN) {
            YFl("click_play_star_level", (JSONObject) null);
        } else if (view.getId() == C6956GA.AlY || view.getId() == C6956GA.DSW) {
            YFl("click_play_star_nums", (JSONObject) null);
        } else if (view.getId() == C6956GA.f67505tN) {
            YFl("click_play_source", (JSONObject) null);
        } else if (view.getId() == C6956GA.f67458Sg) {
            YFl("click_play_logo", (JSONObject) null);
        } else if (view.getId() == C6956GA.YoT || view.getId() == C6956GA.f67484jz || view.getId() == C6956GA.f67489lG) {
            YFl("click_start_play_bar", NjR());
        } else if (view.getId() == 520093705) {
            YFl("click_start_play", NjR());
        } else if (view.getId() == C6956GA.f67475eT) {
            YFl("click_video", NjR());
        } else if (view.getId() == 520093707 || view.getId() == C6956GA.qsH) {
            YFl("fallback_endcard_click", NjR());
        }
        m58462Sg(view, f3, f4, f5, f6, sparseArray, i3, i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(String str, JSONObject jSONObject) {
        YFl yFl = this.YFl;
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = yFl.f65809Sg;
        String str2 = yFl.f65835wN;
        if (!yFl.AlY) {
            jSONObject = null;
        }
        C6247tN.YFl(wwa, str2, str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(JSONObject jSONObject) {
        AbstractC6421vc abstractC6421vc;
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl.f65809Sg;
        if ((wwa instanceof C6719qO) && ((C6719qO) wwa).utE()) {
            try {
                jSONObject.put("choose_one_ad_real_show", true);
            } catch (JSONException e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFReportManager", "reportShow json error", e3);
            }
        }
        YFl yFl = this.YFl;
        if (!yFl.uGS || (abstractC6421vc = yFl.f65811UT) == null) {
            return;
        }
        try {
            jSONObject.put("ad_show_order", abstractC6421vc.NjR + 1);
        } catch (JSONException unused) {
        }
    }

    private boolean qsH() {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl.f65809Sg;
        return wwa != null && wwa.mo59291ZU() == 1;
    }

    public C6639Sg AlY() {
        return this.f65844Sg;
    }

    public void DSW() {
        JSONObject jSONObject = new JSONObject();
        YFl(jSONObject);
        YFl yFl = this.YFl;
        C6247tN.m57918wN(yFl.f65809Sg, yFl.f65835wN, jSONObject);
    }

    @DungeonFlag
    /* JADX INFO: renamed from: Sg */
    public void m58463Sg() {
        boolean z2;
        AbstractC6421vc abstractC6421vc;
        com.bytedance.sdk.openadsdk.component.reward.view.qsH qsh;
        if (this.YFl.f65802GA.get()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.YFl.f65809Sg.YFl() || (qsh = this.YFl.f65813YI) == null) {
                z2 = false;
            } else {
                jSONObject.put("dynamic_show_type", qsh.NjR());
                this.YFl.f65813YI.YFl(jSONObject);
                z2 = true;
            }
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl.f65809Sg;
            YFl(jSONObject);
            View viewFindViewById = this.YFl.f65810UI.findViewById(R.id.content);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("width", viewFindViewById.getWidth());
                jSONObject2.put("height", viewFindViewById.getHeight());
                jSONObject2.put("alpha", viewFindViewById.getAlpha());
            } catch (Throwable unused) {
            }
            jSONObject.put("root_view", jSONObject2.toString());
            if (this.YFl.f65802GA.compareAndSet(false, true)) {
                C6247tN.YFl(wwa, this.YFl.f65835wN, jSONObject);
                this.YFl.f65815ZU.mo58120vc();
                C6287wN.YFl yFl = new C6287wN.YFl(z2 ? this.YFl.f65813YI.NjR() : -1);
                YFl yFl2 = this.YFl;
                if (yFl2.uGS && (abstractC6421vc = yFl2.f65811UT) != null) {
                    yFl.f65265Sg = abstractC6421vc.NjR;
                }
                C6287wN.YFl(yFl2.f65810UI.findViewById(R.id.content), wwa, yFl);
            }
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", e3);
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: Sg */
    public void m58464Sg(boolean z2) {
        YFl yFl = this.YFl;
        if (yFl == null) {
            return;
        }
        if (z2 || !yFl.f65802GA.get() || this.YFl.f65817dd <= 0) {
            this.YFl.f65817dd = SystemClock.elapsedRealtime();
        } else {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.YFl.f65817dd);
            YFl yFl2 = this.YFl;
            C6247tN.YFl(strValueOf, yFl2.f65809Sg, yFl2.f65835wN, yFl2.VOe.YFl());
            this.YFl.f65817dd = 0L;
        }
        C6287wN.YFl(this.YFl.f65809Sg, z2 ? 4 : 8);
    }

    public AbstractC6642wN YFl(final YFl yFl, final com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        return new AbstractC6642wN(yFl.f65810UI, wwa, yFl.f65835wN, yFl.AlY ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.eT.4
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN
            public void YFl(View view, float f3, float f4, float f5, float f6, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray, int i3, int i4, int i5, boolean z2) {
                if (wwa.mo59368yn() && view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        YFl((String) tag);
                    }
                }
                HashMap map = new HashMap();
                map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(yFl.VOe.DSW()));
                if (yFl.f65829nc.get()) {
                    map.put("click_scence", 2);
                } else if (C6711Ne.Wwa(wwa)) {
                    map.put("click_scence", 3);
                } else {
                    map.put("click_scence", 1);
                }
                YFl(map);
                yFl.f65815ZU.mo58056c_();
                if (view.getId() == C6956GA.f67470cC && C6711Ne.Wwa(wwa)) {
                    JSONObject jSONObject = new JSONObject();
                    if (wwa.BPI() != null) {
                        try {
                            jSONObject.put("playable_url", wwa.BPI().m55739t());
                        } catch (JSONException e3) {
                            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFReportManager", "onRewardBarClick json error", e3);
                        }
                    }
                    C6247tN.m57909Sg(wwa, yFl.f65835wN, "click_playable_download_button_loading", jSONObject);
                }
                yFl.f65816bZ.YFl(view, f3, f4, f5, f6, sparseArray, i3, i4, i5, new AlY.YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.eT.4.1
                    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.AlY.YFl
                    public void YFl(View view2, float f7, float f8, float f9, float f10, SparseArray<AbstractViewOnClickListenerC6640tN.YFl> sparseArray2, int i6, int i7, int i8) {
                        C6534eT.this.YFl(view2, f7, f8, f9, f10, sparseArray2, i6, i7, i8);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.YFl.AlY.YFl
                    public void YFl(String str, JSONObject jSONObject2) {
                        C6534eT.this.YFl(str, jSONObject2);
                    }
                });
                C6287wN.YFl(wwa, 9);
                yFl.VOe.m58485mn();
            }
        };
    }

    @DungeonFlag
    public void YFl() {
        AbstractC6421vc abstractC6421vc;
        if (this.YFl.f65802GA.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl.f65809Sg;
        YFl(jSONObject);
        if (this.YFl.f65802GA.compareAndSet(false, true)) {
            C6247tN.YFl(wwa, this.YFl.f65835wN, jSONObject);
            this.YFl.f65815ZU.mo58120vc();
            C6287wN.YFl yFl = new C6287wN.YFl(-1);
            YFl yFl2 = this.YFl;
            if (yFl2.uGS && (abstractC6421vc = yFl2.f65811UT) != null) {
                yFl.f65265Sg = abstractC6421vc.NjR;
            }
            C6287wN.YFl(yFl2.f65810UI.findViewById(R.id.content), wwa, yFl);
        }
    }

    @DungeonFlag
    public void YFl(final Map<String, Object> map) {
        if (this.YFl.f65802GA.get()) {
            return;
        }
        this.YFl.f65802GA.set(true);
        final View viewFindViewById = this.YFl.f65810UI.findViewById(R.id.content);
        if (viewFindViewById == null) {
            viewFindViewById = this.YFl.f65810UI.getWindow().getDecorView();
        }
        viewFindViewById.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.eT.2
            @Override // java.lang.Runnable
            public void run() {
                Map map2;
                boolean z2 = false;
                if (C6534eT.this.YFl.pDU.compareAndSet(false, true)) {
                    com.bytedance.sdk.openadsdk.core.model.Wwa wwa = C6534eT.this.YFl.f65809Sg;
                    JSONObject jSONObject = null;
                    try {
                        jSONObject = map != null ? new JSONObject(map) : new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("width", viewFindViewById.getWidth());
                        jSONObject2.put("height", viewFindViewById.getHeight());
                        jSONObject2.put("alpha", viewFindViewById.getAlpha());
                        jSONObject.put("root_view", jSONObject2.toString());
                        C6534eT.this.YFl(jSONObject);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFReportManager", "run: ", th);
                    }
                    C6247tN.YFl(wwa, C6534eT.this.YFl.f65835wN, jSONObject);
                    C6534eT.this.YFl.f65815ZU.mo58120vc();
                    if (C6534eT.this.YFl.f65813YI != null && (map2 = map) != null && map2.containsKey("dynamic_show_type")) {
                        z2 = true;
                    }
                    C6287wN.YFl yFl = new C6287wN.YFl(z2 ? C6534eT.this.YFl.f65813YI.NjR() : -1);
                    if (C6534eT.this.YFl.uGS && C6534eT.this.YFl.f65811UT != null) {
                        yFl.f65265Sg = C6534eT.this.YFl.f65811UT.NjR;
                    }
                    C6287wN.YFl(C6534eT.this.YFl.f65810UI.findViewById(R.id.content), wwa, yFl);
                }
            }
        });
    }

    public void YFl(boolean z2) {
        com.bytedance.sdk.openadsdk.core.model.Wwa wwa = this.YFl.f65809Sg;
        if (wwa == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.pDU.YFl.AlY alYM59849wN = com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl(z2 ? 7 : 8).m59845tN(String.valueOf(wwa.mo59319kU())).m59849wN(this.YFl.f65809Sg.ivp());
        alYM59849wN.m59841Sg(this.YFl.f65828mn.VOe()).m59847vc(this.YFl.f65828mn.m58438bZ());
        alYM59849wN.DSW(this.YFl.f65809Sg.uGS()).AlY(this.YFl.f65809Sg.mo59374zz());
        C6897tN.YFl().m59901Sg(alYM59849wN);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: tN */
    public AbstractC6642wN m58465tN() {
        this.f65845tN.YFl(this.YFl.f65810UI.findViewById(R.id.content));
        this.f65845tN.m58958Sg(this.YFl.f65827mB.findViewById(520093713));
        if (this.YFl.f65816bZ.m58351tN() != null) {
            this.f65845tN.YFl(this.YFl.f65816bZ.m58351tN());
        }
        this.YFl.UZM.YFl(this.f65845tN);
        this.f65845tN.YFl(new com.bytedance.sdk.openadsdk.core.p165Sg.YFl.InterfaceC28300YFl() { // from class: com.bytedance.sdk.openadsdk.component.reward.YFl.eT.3
            @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl.InterfaceC28300YFl
            public long getVideoProgress() {
                return C6534eT.this.YFl.VOe.DSW();
            }
        });
        C6572nc c6572nc = this.YFl.f65826lu;
        AbstractC6642wN abstractC6642wN = this.f65845tN;
        c6572nc.YFl(abstractC6642wN, abstractC6642wN, this.f65844Sg);
        this.YFl.f65803GS.YFl(this.f65845tN);
        return this.f65845tN;
    }

    /* JADX INFO: renamed from: tN */
    public void m58466tN(boolean z2) {
        YFl yFl = this.YFl;
        if (yFl != null && z2 && yFl.f65809Sg.xSx() && !this.YFl.f65809Sg.VRF()) {
            this.YFl.f65809Sg.DSW(true);
            YFl yFl2 = this.YFl;
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = yFl2.f65809Sg;
            C6247tN.YFl(wwa, yFl2.f65835wN, wwa.mo59243EQ());
        }
    }

    /* JADX INFO: renamed from: vc */
    public void m58467vc() {
        JSONObject jSONObject = new JSONObject();
        if (C6711Ne.Wwa(this.YFl.f65809Sg)) {
            this.YFl.UZM.YFl(jSONObject);
        }
        int i3 = 1;
        try {
            if (this.YFl.f65829nc.get()) {
                if (!this.YFl.f65828mn.m58449tN()) {
                    if (this.YFl.f65836zB.AlY()) {
                        i3 = 3;
                    } else {
                        i3 = this.YFl.f65828mn.AlY() ? 2 : 0;
                    }
                }
                jSONObject.put("endcard_content", i3);
            } else {
                jSONObject.put("endCardNotShow", 1);
            }
        } catch (JSONException unused) {
        }
        YFl yFl = this.YFl;
        C6247tN.m57909Sg(yFl.f65809Sg, yFl.f65835wN, "click_close", jSONObject);
    }

    /* JADX INFO: renamed from: wN */
    public AbstractC6642wN m58468wN() {
        return this.f65845tN;
    }
}
