package com.bytedance.sdk.openadsdk.core.settings;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C6778Sg {
    public int AlY;
    public String BPI;
    public boolean Cfr;
    public int DSW;

    /* JADX INFO: renamed from: EH */
    public int f66968EH;

    /* JADX INFO: renamed from: GA */
    public int f66969GA;

    /* JADX INFO: renamed from: GS */
    public int f66970GS;

    /* JADX INFO: renamed from: Ga */
    public int f66971Ga;

    /* JADX INFO: renamed from: Ne */
    public int f66972Ne;
    public int NjR;
    public boolean Sco;

    /* JADX INFO: renamed from: Sg */
    public int f66973Sg;

    /* JADX INFO: renamed from: UI */
    public int f66974UI;
    public int UZM;
    public List<String> VOe;
    public int Wwa;
    public String YFl;

    /* JADX INFO: renamed from: YI */
    public int f66975YI;
    public int YoT;

    /* JADX INFO: renamed from: ZU */
    public long f66976ZU;
    public int aIu;

    /* JADX INFO: renamed from: bZ */
    public int f66977bZ;
    public int dXO;

    /* JADX INFO: renamed from: eT */
    public int f66978eT;
    public List<qsH> fIu;

    /* JADX INFO: renamed from: hQ */
    public boolean f66979hQ;

    /* JADX INFO: renamed from: iY */
    public JSONObject f66980iY;

    /* JADX INFO: renamed from: ko */
    public List<qsH> f66981ko;

    /* JADX INFO: renamed from: lG */
    public int f66982lG;

    /* JADX INFO: renamed from: lu */
    public int f66983lu;

    /* JADX INFO: renamed from: mB */
    public int f66984mB;

    /* JADX INFO: renamed from: mn */
    public int f66985mn;

    /* JADX INFO: renamed from: nc */
    public int f66986nc;
    public int pDU;

    /* JADX INFO: renamed from: pq */
    public boolean f66987pq;

    /* JADX INFO: renamed from: qO */
    public int f66988qO;
    public int qsH;
    public int rkt;

    /* JADX INFO: renamed from: tN */
    public int f66989tN;

    /* JADX INFO: renamed from: vc */
    public int f66990vc;

    /* JADX INFO: renamed from: wN */
    public int f66991wN;
    public boolean wXo;

    /* JADX INFO: renamed from: zB */
    public int f66992zB;

    /* JADX INFO: renamed from: zG */
    public String f66993zG;

    public C6778Sg(String str, int i3) {
        this.f66973Sg = 1;
        this.f66989tN = 1;
        this.AlY = 2;
        this.f66991wN = 1;
        this.f66990vc = 100;
        this.DSW = 0;
        this.qsH = 2;
        this.NjR = 1;
        this.f66986nc = 3;
        this.f66978eT = 30;
        this.YoT = 30;
        this.f66969GA = 1;
        this.pDU = 1;
        this.f66968EH = 2;
        this.rkt = 1500;
        this.f66982lG = 2;
        this.Wwa = IronSourceConstants.BN_AUCTION_REQUEST;
        this.f66988qO = 0;
        this.aIu = 5;
        this.wXo = false;
        this.f66972Ne = 0;
        this.f66977bZ = 2;
        this.UZM = -1;
        this.f66975YI = 0;
        this.f66971Ga = 0;
        this.dXO = 5;
        this.Cfr = true;
        this.f66979hQ = false;
        this.f66987pq = false;
        this.f66985mn = 0;
        this.f66992zB = -1;
        this.Sco = false;
        this.f66970GS = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        this.f66983lu = 2;
        this.f66984mB = 1000;
        this.f66974UI = 1;
        this.f66981ko = new ArrayList();
        this.fIu = new ArrayList();
        this.f66980iY = new JSONObject();
        this.YFl = str;
        this.f66989tN = i3;
    }

    public C6778Sg(JSONObject jSONObject) {
        this.f66973Sg = 1;
        this.f66989tN = 1;
        this.AlY = 2;
        this.f66991wN = 1;
        this.f66990vc = 100;
        this.DSW = 0;
        this.qsH = 2;
        this.NjR = 1;
        this.f66986nc = 3;
        this.f66978eT = 30;
        this.YoT = 30;
        this.f66969GA = 1;
        this.pDU = 1;
        this.f66968EH = 2;
        this.rkt = 1500;
        this.f66982lG = 2;
        this.Wwa = IronSourceConstants.BN_AUCTION_REQUEST;
        this.f66988qO = 0;
        this.aIu = 5;
        this.wXo = false;
        this.f66972Ne = 0;
        this.f66977bZ = 2;
        this.UZM = -1;
        this.f66975YI = 0;
        this.f66971Ga = 0;
        this.dXO = 5;
        this.Cfr = true;
        this.f66979hQ = false;
        this.f66987pq = false;
        this.f66985mn = 0;
        this.f66992zB = -1;
        this.Sco = false;
        this.f66970GS = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        this.f66983lu = 2;
        this.f66984mB = 1000;
        this.f66974UI = 1;
        this.f66981ko = new ArrayList();
        this.fIu = new ArrayList();
        new JSONObject();
        this.f66980iY = jSONObject;
        if (jSONObject == null) {
            return;
        }
        this.YFl = jSONObject.optString("code_id");
        this.f66973Sg = jSONObject.optInt("auto_play", 1);
        this.f66992zB = jSONObject.optInt("endcard_close_time", -1);
        this.f66989tN = jSONObject.optInt("voice_control", 1);
        this.AlY = jSONObject.optInt("rv_preload", 2);
        this.f66991wN = jSONObject.optInt("nv_preload", 1);
        this.f66990vc = Math.min(100, Math.max(0, jSONObject.optInt("proportion_watching", 100)));
        this.DSW = jSONObject.optInt("skip_time_displayed", 0);
        this.qsH = jSONObject.optInt("video_skip_result", 2);
        this.NjR = jSONObject.optInt("reg_creative_control", 1);
        this.f66986nc = jSONObject.optInt("play_bar_show_time", 3);
        int iOptInt = jSONObject.optInt("rv_skip_time", 30);
        this.f66978eT = iOptInt;
        if (iOptInt < 0) {
            this.f66978eT = 30;
        }
        this.f66969GA = jSONObject.optInt("voice_control", 2);
        this.pDU = jSONObject.optInt("if_show_win", 1);
        this.f66968EH = jSONObject.optInt("sp_preload", 2);
        this.rkt = jSONObject.optInt("stop_time", 1500);
        this.f66982lG = jSONObject.optInt("native_playable_delay", 2);
        this.Wwa = jSONObject.optInt("time_out_control", -1);
        this.UZM = jSONObject.optInt("playable_close_time", -1);
        this.f66988qO = jSONObject.optInt("playable_reward_type", 0);
        this.f66972Ne = jSONObject.optInt("reward_is_callback", 0);
        int iOptInt2 = jSONObject.optInt("iv_skip_time", 5);
        this.aIu = iOptInt2;
        if (iOptInt2 < 0) {
            this.aIu = 5;
        }
        YFl(jSONObject.optJSONArray("parent_tpl_ids"));
        this.f66977bZ = jSONObject.optInt("slot_type", 2);
        this.wXo = jSONObject.optBoolean("close_on_click", false);
        this.f66975YI = jSONObject.optInt("allow_system_back", 0);
        this.f66971Ga = jSONObject.optInt("splash_skip_time", 0);
        this.dXO = jSONObject.optInt("splash_image_count_down_time", 5);
        this.f66979hQ = jSONObject.optBoolean("splash_count_down_time_off", false);
        this.f66987pq = jSONObject.optBoolean("splash_close_on_click", false);
        int iOptInt3 = jSONObject.optInt("splash_load_strategy", 0);
        this.f66985mn = iOptInt3;
        if (iOptInt3 < 0 || iOptInt3 > 1) {
            this.f66985mn = 0;
        }
        this.Cfr = jSONObject.optBoolean("allow_mediaview_click", true);
        int iOptInt4 = jSONObject.optInt("total_time_out", MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
        this.f66970GS = iOptInt4;
        if (iOptInt4 <= 0 || iOptInt4 > 1800000) {
            this.f66970GS = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
        }
        int iOptInt5 = jSONObject.optInt("req_parallel_num", 2);
        this.f66983lu = iOptInt5;
        if (iOptInt5 <= 0 || iOptInt5 > 4) {
            this.f66983lu = 2;
        }
        this.f66984mB = jSONObject.optInt("bidding_token_tmax", 1000);
        int iOptInt6 = jSONObject.optInt("ad_load_type", 1);
        this.f66974UI = iOptInt6;
        if (iOptInt6 <= 0 || iOptInt6 > 2) {
            this.f66974UI = 1;
        }
        boolean zOptBoolean = jSONObject.optBoolean("is_mediation", false);
        this.Sco = zOptBoolean;
        if (zOptBoolean) {
            rkt.JwO().mo59664lL();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mediation_config");
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                String strOptString = jSONObjectOptJSONObject.optString("adn_name");
                String strOptString2 = jSONObjectOptJSONObject.optString("adn_slot_id");
                int iOptInt7 = jSONObjectOptJSONObject.optInt("ad_expired_time", 3600000);
                int iOptInt8 = jSONObjectOptJSONObject.optInt("req_bidding_type", 2);
                String strOptString3 = jSONObjectOptJSONObject.optString("rit_cpm");
                int iOptInt9 = jSONObjectOptJSONObject.optInt("show_sort");
                int iOptInt10 = jSONObjectOptJSONObject.optInt("layer_time_out", 2000);
                int i4 = (iOptInt10 <= 0 || iOptInt10 > 60000) ? 2000 : iOptInt10;
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("server_params");
                if (iOptInt8 == 2) {
                    arrayList.add(new qsH(strOptString, strOptString2, iOptInt7, iOptInt8, strOptString3, iOptInt9, i4, jSONObjectOptJSONObject2 == null ? "" : jSONObjectOptJSONObject2.toString()));
                } else if (iOptInt8 == 0) {
                    arrayList2.add(new qsH(strOptString, strOptString2, iOptInt7, iOptInt8, strOptString3, iOptInt9, i4, jSONObjectOptJSONObject2 == null ? "" : jSONObjectOptJSONObject2.toString()));
                }
            }
            this.f66981ko = arrayList;
            this.fIu = arrayList2;
            Collections.sort(arrayList);
            Collections.sort(this.fIu);
        }
        if (!YFl(this.f66989tN)) {
            this.f66989tN = 1;
        }
        if (!YFl(this.f66969GA)) {
            this.f66969GA = 1;
        }
        this.f66976ZU = jSONObject.optLong("waterfall_id");
        String strOptString4 = jSONObject.optString("waterfall_version");
        this.BPI = strOptString4;
        this.f66993zG = strOptString4;
        this.YoT = jSONObject.optInt("multi_rv_skip_time", 30);
    }

    private static boolean YFl(int i3) {
        return i3 == 1 || i3 == 2;
    }

    public void YFl(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        this.VOe = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                this.VOe.add(jSONArray.get(i3).toString());
            } catch (Exception unused) {
                return;
            }
        }
    }
}
