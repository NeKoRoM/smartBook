package com.mbridge.msdk.mbbanner.common.util;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16383g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.same.p257d.C16411a;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class BannerUtils {
    private static final String TAG = "BannerUtils";

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f123962a = 0;

    private static synchronized List<C16411a> fillIdInList(List<C16411a> list, List<CampaignEx> list2) {
        if (list2 != null) {
            try {
                if (list2.size() > 0) {
                    if (list == null) {
                        list = new ArrayList<>();
                    }
                    for (CampaignEx campaignEx : list2) {
                        if (campaignEx != null) {
                            C16411a c16411a = new C16411a(campaignEx.getId(), campaignEx.getCreativeId());
                            if (list.size() >= 20) {
                                list.remove(0);
                            }
                            list.add(c16411a);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return list;
    }

    public static String getCloseIds(String str) {
        List<C16411a> list;
        try {
            Map<String, List<C16411a>> map = C16395b.f123106a;
            if (map == null || !C16499ap.m113096b(str) || !map.containsKey(str) || (list = map.get(str)) == null || list.size() <= 0) {
                return "";
            }
            JSONArray jSONArray = new JSONArray();
            for (int i3 = 0; i3 < list.size(); i3++) {
                JSONObject jSONObject = new JSONObject();
                C16411a c16411a = list.get(i3);
                jSONObject.put(BidResponsedEx.KEY_CID, c16411a.m112542a());
                jSONObject.put("crid", c16411a.m112543b());
                jSONArray.put(jSONObject);
            }
            return jSONArray.toString();
        } catch (Exception e3) {
            e3.printStackTrace();
            return "";
        }
    }

    public static void inserCloseId(String str, List<CampaignEx> list) {
        Map<String, List<C16411a>> map = C16395b.f123106a;
        if (map == null || list == null || list.size() <= 0) {
            return;
        }
        if (C16499ap.m113096b(str)) {
            if (map.containsKey(str)) {
                map.put(str, fillIdInList(map.get(str), list));
            } else {
                map.put(str, fillIdInList(new ArrayList(), list));
            }
        }
        C16395b.f123106a = map;
    }

    public static CampaignEx managerCampaignEX(String str, CampaignEx campaignEx) {
        String strValueOf;
        String strValueOf2;
        if (TextUtils.isEmpty(str)) {
            return campaignEx;
        }
        if (TextUtils.isEmpty(str) && campaignEx == null) {
            return null;
        }
        if (str.contains("notice")) {
            try {
                JSONObject jSONObjectCampaignToJsonObject = CampaignEx.campaignToJsonObject(campaignEx);
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                try {
                    if (!jSONObject.has(CampaignEx.JSON_KEY_DEEP_LINK_URL)) {
                        jSONObjectCampaignToJsonObject.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, "");
                    }
                } catch (Exception unused) {
                }
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectCampaignToJsonObject.put(next, jSONObject.getString(next));
                }
                CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectCampaignToJsonObject);
                String strOptString = jSONObjectCampaignToJsonObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
                if (!TextUtils.isEmpty(strOptString)) {
                    campaignWithBackData.setCampaignUnitId(strOptString);
                }
                return campaignWithBackData;
            } catch (JSONException e3) {
                e3.printStackTrace();
                return campaignEx;
            }
        }
        try {
            JSONObject jSONObjectCampaignToJsonObject2 = CampaignEx.campaignToJsonObject(campaignEx);
            CampaignEx campaignWithBackData2 = CampaignEx.parseCampaignWithBackData(jSONObjectCampaignToJsonObject2);
            if (campaignWithBackData2 == null) {
                campaignWithBackData2 = campaignEx;
            }
            if (!TextUtils.isEmpty(str)) {
                String strOptString2 = jSONObjectCampaignToJsonObject2.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
                if (!TextUtils.isEmpty(strOptString2)) {
                    campaignWithBackData2.setCampaignUnitId(strOptString2);
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(C16393a.f123086j);
                if (jSONObjectOptJSONObject != null) {
                    strValueOf = String.valueOf(C16494ak.m113019a(C16315c.m112030m().m111984c(), Integer.valueOf(jSONObjectOptJSONObject.getString(C16393a.f123084h)).intValue()));
                    strValueOf2 = String.valueOf(C16494ak.m113019a(C16315c.m112030m().m111984c(), Integer.valueOf(jSONObjectOptJSONObject.getString(C16393a.f123085i)).intValue()));
                } else {
                    strValueOf = "-999";
                    strValueOf2 = "-999";
                }
                campaignWithBackData2.setClickURL(C16191c.m111601a(campaignWithBackData2.getClickURL(), strValueOf, strValueOf2));
                String noticeUrl = campaignWithBackData2.getNoticeUrl();
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                    StringBuilder sb = new StringBuilder();
                    while (itKeys2.hasNext()) {
                        sb.append(C14170v8.i.f104244c);
                        String next2 = itKeys2.next();
                        String strOptString3 = jSONObjectOptJSONObject.optString(next2);
                        if (C16393a.f123084h.equals(next2) || C16393a.f123085i.equals(next2)) {
                            strOptString3 = String.valueOf(C16494ak.m113019a(C16315c.m112030m().m111984c(), Integer.valueOf(strOptString3).intValue()));
                        }
                        sb.append(next2);
                        sb.append(C14170v8.i.f104242b);
                        sb.append(strOptString3);
                    }
                    campaignWithBackData2.setNoticeUrl(noticeUrl + ((Object) sb));
                }
            }
            return campaignWithBackData2;
        } catch (Throwable unused2) {
            return campaignEx;
        }
    }

    public static void uisList(Context context, List<CampaignEx> list) {
        if (context == null || list == null || list.size() == 0) {
            return;
        }
        C16332j c16332jM112201a = C16332j.m112201a(C16329g.m112189a(context));
        for (int i3 = 0; i3 < list.size(); i3++) {
            CampaignEx campaignEx = list.get(i3);
            if (c16332jM112201a != null && !c16332jM112201a.m112206b(campaignEx.getId())) {
                C16383g c16383g = new C16383g();
                c16383g.m112316a(campaignEx.getId());
                c16383g.m112318b(campaignEx.getFca());
                c16383g.m112320c(campaignEx.getFcb());
                c16383g.m112314a(0);
                c16383g.m112322d(0);
                c16383g.m112315a(System.currentTimeMillis());
                c16332jM112201a.m112204a(c16383g);
            }
        }
    }
}
