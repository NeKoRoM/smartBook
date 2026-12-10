package com.mbridge.msdk.newreward.function.p306h;

import android.text.TextUtils;
import android.util.Base64;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16511i;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.h.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C16786b {
    /* JADX INFO: renamed from: a */
    public static CampaignEx m114213a(String str, CampaignEx campaignEx) {
        JSONObject jSONObjectCampaignToJsonObject;
        String strValueOf;
        String strValueOf2;
        if (TextUtils.isEmpty(str)) {
            return campaignEx;
        }
        CampaignEx campaignWithBackData = null;
        if (campaignEx != null) {
            try {
                jSONObjectCampaignToJsonObject = CampaignEx.campaignToJsonObject(campaignEx);
            } catch (Throwable th) {
                C16489af.m112967b("HybridCommunicatorUtil", th.getMessage());
                return campaignEx;
            }
        } else {
            jSONObjectCampaignToJsonObject = null;
        }
        if (jSONObjectCampaignToJsonObject != null) {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_NOTICE_URL);
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = campaignEx.getNoticeUrl();
            }
            String strOptString2 = jSONObject.optString(CampaignEx.JSON_KEY_CLICK_URL);
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = campaignEx.getClickURL();
            }
            if (str.contains("notice")) {
                if (!jSONObject.has(CampaignEx.JSON_KEY_DEEP_LINK_URL)) {
                    jSONObjectCampaignToJsonObject.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, "");
                }
                if (jSONObject.opt("akdlui") == null) {
                    jSONObjectCampaignToJsonObject.put("akdlui", "");
                }
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C16393a.f123086j);
                if (jSONObjectOptJSONObject != null) {
                    strValueOf = String.valueOf(C16494ak.m113019a(C16315c.m112030m().m111984c(), Integer.parseInt(jSONObjectOptJSONObject.getString(C16393a.f123084h))));
                    strValueOf2 = String.valueOf(C16494ak.m113019a(C16315c.m112030m().m111984c(), Integer.parseInt(jSONObjectOptJSONObject.getString(C16393a.f123085i))));
                } else {
                    strValueOf = "-999";
                    strValueOf2 = "-999";
                }
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    StringBuilder sb = new StringBuilder();
                    while (itKeys.hasNext()) {
                        sb.append(C14170v8.i.f104244c);
                        String next = itKeys.next();
                        String strOptString3 = jSONObjectOptJSONObject.optString(next);
                        if (C16393a.f123084h.equals(next) || C16393a.f123085i.equals(next)) {
                            strOptString3 = String.valueOf(C16494ak.m113019a(C16315c.m112030m().m111984c(), Integer.parseInt(strOptString3)));
                        }
                        sb.append(next);
                        sb.append(C14170v8.i.f104242b);
                        sb.append(strOptString3);
                    }
                    strOptString = strOptString + ((Object) sb);
                }
                strOptString2 = C16191c.m111601a(campaignEx.getClickURL(), strValueOf, strValueOf2);
            }
            Iterator<String> itKeys2 = jSONObject.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                jSONObjectCampaignToJsonObject.put(next2, jSONObject.getString(next2));
            }
            if (!TextUtils.isEmpty(campaignEx.getCampaignUnitId())) {
                jSONObjectCampaignToJsonObject.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, campaignEx.getCampaignUnitId());
            }
            jSONObjectCampaignToJsonObject.put(CampaignEx.JSON_KEY_CLICK_URL, strOptString2);
            jSONObjectCampaignToJsonObject.put(CampaignEx.JSON_KEY_NOTICE_URL, strOptString);
            campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectCampaignToJsonObject);
        }
        return campaignWithBackData == null ? campaignEx : campaignWithBackData;
    }

    /* JADX INFO: renamed from: a */
    public static String m114214a(float f3, float f4, int i3) {
        int i4;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C16393a.f123084h, C16494ak.m113043b(C16315c.m112030m().m111984c(), f3));
            jSONObject2.put(C16393a.f123085i, C16494ak.m113043b(C16315c.m112030m().m111984c(), f4));
            jSONObject2.put(C16393a.f123089m, i3);
            try {
                i4 = C16315c.m112030m().m111984c().getResources().getConfiguration().orientation;
            } catch (Throwable th) {
                C16489af.m112967b("HybridCommunicatorUtil", th.getMessage());
                i4 = 1;
            }
            jSONObject2.put(C16393a.f123087k, i4);
            jSONObject2.put(C16393a.f123088l, C16494ak.m113059d(C16315c.m112030m().m111984c()));
            jSONObject.put(C16393a.f123086j, jSONObject2);
        } catch (Throwable th2) {
            C16489af.m112967b("HybridCommunicatorUtil", th2.getMessage());
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m114215a(int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i3);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : string;
        } catch (Throwable th) {
            C16489af.m112967b("HybridCommunicatorUtil", th.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m114216a(String str, List<CampaignEx> list, boolean z2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put("sdk_info", "MAL_16.8.61,3.0.1");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("isRootTemplateWebView", false);
            jSONObject2.put("playVideoMute", i3);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(C14170v8.h.f104137G, new C16511i(C16315c.m112030m().m111984c()).mo113126a());
            JSONArray jSONArray = new JSONArray();
            if (list != null && !list.isEmpty()) {
                for (CampaignEx campaignEx : list) {
                    jSONArray.put(CampaignEx.campaignToJsonObject(campaignEx, campaignEx.isReady(), m114217a(campaignEx)));
                }
            }
            jSONObject.put("campaignList", jSONArray);
            String strM111500g = C16181h.m111482a().m111500g(C16315c.m112030m().m111997k());
            if (!TextUtils.isEmpty(strM111500g)) {
                JSONObject jSONObject3 = new JSONObject(strM111500g);
                String strM111493c = C16181h.m111482a().m111493c(str);
                if (!TextUtils.isEmpty(strM111493c)) {
                    jSONObject3.put("ivreward", new JSONObject(strM111493c));
                }
                jSONObject.put("appSetting", jSONObject3);
            }
            jSONObject.put("rewardSetting", C17518b.m115780a().m115791b().m115779k());
            jSONObject.put("unitSetting", C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), str).m115815E());
            jSONObject.put("rw_plus", z2 ? "1" : "0");
        } catch (Throwable th) {
            C16489af.m112967b("HybridCommunicatorUtil", th.getMessage());
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m114217a(CampaignEx campaignEx) {
        C16180g c16180gM111490b;
        try {
            String strM111997k = C16315c.m112030m().m111997k();
            long jM111307ad = (TextUtils.isEmpty(strM111997k) || (c16180gM111490b = C16181h.m111482a().m111490b(strM111997k)) == null) ? 0L : c16180gM111490b.m111307ad() * 1000;
            C17517a c17517aM115791b = C17518b.m115780a().m115791b();
            long jM115774f = c17517aM115791b != null ? c17517aM115791b.m115774f() : 0L;
            if (campaignEx != null) {
                return campaignEx.isSpareOffer(jM115774f, jM111307ad);
            }
            return false;
        } catch (Exception e3) {
            C16489af.m112967b("HybridCommunicatorUtil", e3.getMessage());
            return false;
        }
    }
}
