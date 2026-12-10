package com.mbridge.msdk.video.p315bt.module.p318b;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16337o;
import com.mbridge.msdk.foundation.same.report.C16471n;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.b.f */
/* JADX INFO: loaded from: classes7.dex */
public class C17244f {

    /* JADX INFO: renamed from: a */
    private static final String f126029a = "com.mbridge.msdk.video.bt.module.b.f";

    /* JADX INFO: renamed from: a */
    public static void m115097a(Context context, CampaignEx campaignEx, String str, int i3) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000054");
            jSONObject.put("network_type", C16485ab.m112914m(context));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
            jSONObject.put("reason", "");
            jSONObject.put("templateshowtype", i3 + " offer show success");
            jSONObject.put("result", 2);
            jSONObject.put("ad_type", campaignEx.getAdType() == 287 ? 3 : 1);
            String str2 = campaignEx.getendcard_url();
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("creative", URLEncoder.encode(str2, C16907C.UTF8_NAME));
            }
            jSONObject.put("devid", C16508f.m113135c());
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT());
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Throwable th) {
            C16489af.m112967b(f126029a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115098a(Context context, CampaignEx campaignEx, String str, String str2, int i3) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if ((!TextUtils.isEmpty(str)) && (!TextUtils.isEmpty(str2))) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, "2000054");
                jSONObject.put("network_type", C16485ab.m112914m(context));
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                jSONObject.put("reason", str2);
                jSONObject.put("templateshowtype", i3);
                jSONObject.put("result", 1);
                String str3 = campaignEx.getendcard_url();
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject.put("creative", URLEncoder.encode(str3, C16907C.UTF8_NAME));
                }
                jSONObject.put("devid", C16508f.m113135c());
                jSONObject.put("ad_type", campaignEx.getAdType() == 287 ? 3 : 1);
                jSONObject.put("rid", campaignEx.getRequestId());
                jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT());
                C16457d.m112733a().m112748a(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112967b(f126029a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115099a(Context context, String str) {
        if (context != null) {
            try {
                C16337o c16337oM112232a = C16337o.m112232a(C16329g.m112189a(context));
                if (TextUtils.isEmpty(str) || c16337oM112232a == null || c16337oM112232a.m112233a() <= 0) {
                    return;
                }
                List<C16390n> listM112235a = c16337oM112232a.m112235a("m_download_end");
                List<C16390n> listM112235a2 = c16337oM112232a.m112235a("2000021");
                List<C16390n> listM112235a3 = c16337oM112232a.m112235a("2000039");
                List<C16390n> listM112235a4 = c16337oM112232a.m112235a("m_download_end");
                List<C16390n> listM112235a5 = c16337oM112232a.m112235a("m_download_end");
                List<C16390n> listM112235a6 = c16337oM112232a.m112235a("2000044");
                C16471n.m112853e(listM112235a2);
                C16471n.m112848a(listM112235a);
                C16471n.m112851c(listM112235a3);
                C16471n.m112850b(listM112235a4);
                C16471n.m112854f(listM112235a5);
                C16471n.m112852d(listM112235a6);
            } catch (Exception e3) {
                C16489af.m112967b(f126029a, e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115100a(Context context, List<CampaignEx> list, String str) {
        if (context == null || list == null) {
            return;
        }
        try {
            if (list.isEmpty() || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000054");
            jSONObject.put("network_type", C16485ab.m112914m(context));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < list.size(); i3++) {
                arrayList.add(list.get(i3).getId());
            }
            jSONObject.put(BidResponsedEx.KEY_CID, arrayList);
            jSONObject.put("result", 2);
            if (list.get(0) != null) {
                CampaignEx campaignEx = list.get(0);
                jSONObject.put("reason", "");
                jSONObject.put("templateshowtype", "two offer ec show success");
                jSONObject.put("ad_type", campaignEx.getAdType());
                jSONObject.put("devid", C16508f.m113135c());
                jSONObject.put("rid", campaignEx.getRequestId());
                jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT());
            }
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Throwable th) {
            C16489af.m112967b(f126029a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115101a(Context context, List<CampaignEx> list, String str, String str2) {
        if (context == null || list == null) {
            return;
        }
        try {
            if ((!TextUtils.isEmpty(str)) && (!TextUtils.isEmpty(str2))) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, "2000054");
                jSONObject.put("network_type", C16485ab.m112914m(context));
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < list.size(); i3++) {
                    arrayList.add(list.get(i3).getId());
                }
                jSONObject.put(BidResponsedEx.KEY_CID, arrayList);
                jSONObject.put("reason", str2);
                jSONObject.put("result", 1);
                jSONObject.put("devid", C16508f.m113135c());
                if (list.get(0) != null) {
                    CampaignEx campaignEx = list.get(0);
                    jSONObject.put("ad_type", campaignEx.getAdType());
                    jSONObject.put("rid", campaignEx.getRequestId());
                    jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                    jSONObject.put("templateshowtype", campaignEx.getMof_tplid());
                    jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT());
                }
                C16457d.m112733a().m112748a(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112967b(f126029a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115102a(CampaignEx campaignEx, String str, int i3) {
        try {
            Context contextM111984c = C16315c.m112030m().m111984c();
            if (contextM111984c == null || campaignEx == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000115");
            jSONObject.put("network_type", C16485ab.m112914m(contextM111984c));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
            jSONObject.put("play_cur_time", i3);
            jSONObject.put("reason", "close ad in advance " + campaignEx.getMof_tplid());
            jSONObject.put("result", 1);
            jSONObject.put("devid", C16508f.m113135c());
            jSONObject.put("ad_type", campaignEx.getAdType());
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT());
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Throwable th) {
            C16489af.m112967b(f126029a, th.getMessage());
        }
    }
}
