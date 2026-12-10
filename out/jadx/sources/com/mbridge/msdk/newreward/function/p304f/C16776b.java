package com.mbridge.msdk.newreward.function.p304f;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.net.p266f.C16437f;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p229c.C16181h;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.f.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C16776b extends AbstractC16775a {

    /* JADX INFO: renamed from: a */
    private final String f124925a = "CN";

    /* JADX INFO: renamed from: b */
    private final String f124926b = "117361";

    /* JADX INFO: renamed from: c */
    private final String f124927c = "92762";

    /* JADX INFO: renamed from: d */
    private final String f124928d = "936dcbdd57fe235fd7cf61c2e93da3c4";

    /* JADX INFO: renamed from: e */
    private CampaignEx f124929e;

    /* JADX INFO: renamed from: a */
    public final void m114173a(CampaignEx campaignEx) {
        this.f124929e = campaignEx;
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, String> m114174b() {
        String strM111375r;
        if (this.f124929e == null) {
            return null;
        }
        C16436e c16436e = new C16436e(m114172a());
        try {
            String strM111997k = C16315c.m112030m().m111997k();
            String campaignUnitId = this.f124929e.getCampaignUnitId();
            String id = this.f124929e.getId();
            String requestIdNotice = this.f124929e.getRequestIdNotice();
            this.f124929e.getRequestId();
            String strM113098a = C16500aq.m113098a(this.f124929e.getendcard_url(), "mof_testuid");
            if (TextUtils.isEmpty(strM113098a)) {
                strM113098a = C16500aq.m113098a(this.f124929e.getendcard_url(), "mof_uid");
            }
            try {
                strM111375r = (TextUtils.isEmpty(strM111997k) || C16181h.m111482a().m111490b(strM111997k) == null) ? "CN" : C16181h.m111482a().m111490b(strM111997k).m111375r();
            } catch (Exception unused) {
                strM111375r = "CN";
            }
            String strM113098a2 = C16500aq.m113098a(this.f124929e.getendcard_url(), "mcc");
            String strM113098a3 = C16500aq.m113098a(this.f124929e.getendcard_url(), "mnc");
            String strM113098a4 = C16500aq.m113098a(this.f124929e.getendcard_url(), "rv_tid");
            String strM113098a5 = this.f124929e.getendcard_url().contains("ecid") ? C16500aq.m113098a(this.f124929e.getendcard_url(), "ecid") : String.valueOf(this.f124929e.getEcTemplateId());
            String strM113098a6 = C16500aq.m113098a(this.f124929e.getendcard_url(), "tplgp");
            String strM113098a7 = C16500aq.m113098a(this.f124929e.getendcard_url(), "v_fmd5");
            String strM113098a8 = C16500aq.m113098a(this.f124929e.getendcard_url(), "i_fmd5");
            c16436e.m112603a("appid", strM111997k);
            c16436e.m112603a("sign", SameMD5.getMD5(strM111997k + C16315c.m112030m().m111980b()));
            String str = "";
            c16436e.m112603a("r_id", TextUtils.isEmpty(requestIdNotice) ? "" : requestIdNotice);
            c16436e.m112603a("e", Arrays.toString(new String[]{id}));
            c16436e.m112603a("mof_type", "1");
            c16436e.m112603a("h5_type", "1");
            c16436e.m112603a("mof", "1");
            if (TextUtils.isEmpty(strM111375r)) {
                strM111375r = "CN";
            }
            c16436e.m112603a("country_code", strM111375r);
            c16436e.m112603a("mof_ver", "1");
            c16436e.m112603a("parent_exchange", "");
            int adType = this.f124929e.getAdType();
            if (adType == 94) {
                str = "rewarded_video";
            } else if (adType == 287) {
                str = "interstitial_video";
            }
            c16436e.m112603a("parent_ad_type", str);
            c16436e.m112603a("oneId", this.f124929e.getReq_ext_data());
            if (TextUtils.isEmpty(strM113098a5)) {
                c16436e.m112603a("parent_template_id", "404");
            } else {
                c16436e.m112603a("parent_template_id", strM113098a5);
            }
            if (TextUtils.isEmpty(strM113098a)) {
                c16436e.m112603a("uc_parent_unit", campaignUnitId);
            } else {
                c16436e.m112603a("parent_unit", campaignUnitId);
            }
            c16436e.m112603a("mcn", strM113098a3);
            c16436e.m112603a("mcc", strM113098a2);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("crt_cid", id);
                jSONObject.put("crt_rid", requestIdNotice);
                jSONObject.put("rv_tid", strM113098a4);
                jSONObject.put("ecid", strM113098a5);
                jSONObject.put("tplgp", strM113098a6);
                jSONObject.put("v_fmd5", strM113098a7);
                jSONObject.put("i_fmd5", strM113098a8);
                jSONObject.put("h5_t", 1);
                jSONObject.put("mof_t", 1);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            c16436e.m112603a("mof_data", jSONObject.toString());
            c16436e.m112603a("offer_id", id);
            c16436e.m112603a("offset", "0");
            c16436e.m112603a("category", "0");
            c16436e.m112603a("only_impression", "1");
            c16436e.m112603a("ping_mode", "1");
            c16436e.m112603a("http_req", "2");
            c16436e.m112603a("ad_num", "20");
            c16436e.m112603a("tnum", "20");
            if (TextUtils.isEmpty(strM113098a)) {
                strM113098a = "117361";
                c16436e.m112603a("app_id", "92762");
                c16436e.m112603a("sign", SameMD5.getMD5("92762936dcbdd57fe235fd7cf61c2e93da3c4"));
            }
            c16436e.m112603a(MBridgeConstans.PROPERTIES_UNIT_ID, strM113098a);
            C16437f.m112607a(c16436e, C16315c.m112030m().m111984c());
            C16437f.m112606a(c16436e);
            C16437f.m112610c(c16436e);
            C16437f.m112612e(c16436e);
            C16437f.m112613f(c16436e);
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                e4.printStackTrace();
            }
        }
        return c16436e.m112601a();
    }
}
