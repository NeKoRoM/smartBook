package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.json.C12918ad;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.AbstractC16310a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.DomainCampaignEx;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.net.p266f.C16437f;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.p244e.C16299b;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.File;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.i */
/* JADX INFO: loaded from: classes12.dex */
public class C16466i extends C16445b {

    /* JADX INFO: renamed from: a */
    public static final String f123440a = "i";

    /* JADX INFO: renamed from: a */
    public static C16436e m112812a(Context context) {
        String str = "1";
        C16436e c16436e = new C16436e();
        try {
            c16436e.m112603a(C12918ad.f95385A, "1");
            c16436e.m112603a("package_name", URLEncoder.encode(C16485ab.m112901f(context)));
            if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                c16436e.m112603a(CommonUrlParts.OS_VERSION, Build.VERSION.RELEASE);
                c16436e.m112603a("brand", URLEncoder.encode(C16485ab.m112936x()));
                c16436e.m112603a("model", URLEncoder.encode(C16485ab.m112905h()));
                if (C16299b.m111872a()) {
                    c16436e.m112603a(C12918ad.f95392D0, "");
                } else {
                    c16436e.m112603a(C12918ad.f95392D0, C16508f.m113135c());
                }
                c16436e.m112603a("mnc", C16485ab.m112913l(context));
                c16436e.m112603a("mcc", C16485ab.m112911k(context));
                int iM112914m = C16485ab.m112914m(context);
                c16436e.m112603a("network_type", iM112914m + "");
                c16436e.m112603a("network_str", C16485ab.m112890a(context, iM112914m));
                c16436e.m112603a("language", URLEncoder.encode(C16485ab.m112929t(context)));
                c16436e.m112603a("timezone", URLEncoder.encode(C16485ab.m112938y()));
                c16436e.m112603a(C12918ad.f95425U, URLEncoder.encode(C16485ab.m112902g()));
                c16436e.m112603a("adid_limit", C16508f.m113128a() + "");
                if (!AbstractC16312b.m112006b()) {
                    str = "0";
                }
                c16436e.m112603a("adid_limit_dev", str);
            }
            c16436e.m112603a("sdk_version", MBConfiguration.SDK_VERSION);
            c16436e.m112603a(CommonUrlParts.APP_VERSION, URLEncoder.encode(C16485ab.m112923q(context)));
            c16436e.m112603a("orientation", URLEncoder.encode(C16485ab.m112927s(context) + ""));
            c16436e.m112603a("screen_size", C16485ab.m112908j(context) + "x" + C16485ab.m112904h(context));
            if (C16299b.m111872a()) {
                C16437f.m112609b(c16436e);
            }
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null) {
                C16181h.m111482a();
                c16180gM111490b = C16182i.m111503a();
            }
            if (c16180gM111490b != null) {
                JSONObject jSONObjectM112835a = C16467j.m112835a(context, c16180gM111490b);
                if (!TextUtils.isEmpty(jSONObjectM112835a.toString())) {
                    String strM113185b = C16528z.m113185b(jSONObjectM112835a.toString());
                    if (!TextUtils.isEmpty(strM113185b)) {
                        c16436e.m112603a("dvi", strM113185b);
                    }
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return c16436e;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m112813a(Context context, C16180g c16180g) throws Exception {
        return C16467j.m112835a(context, c16180g);
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m112814a(Campaign campaign, int i3, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("category", "adtrack");
            jSONObject.put("action", str);
            jSONObject.put("label", i3);
            if (campaign != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", campaign.getId());
                jSONObject2.put("title", campaign.getAppName());
                jSONObject.put("value", jSONObject2);
            } else {
                jSONObject.put("value", "");
            }
        } catch (Exception e3) {
            C16489af.m112967b(f123440a, e3.getMessage());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m112815a(String str, Map<String, Object> map) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, str);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            return jSONObject;
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112816a(int i3, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000080");
            jSONObject.put("ad_type", i3);
            jSONObject.put("url", str);
            jSONObject.put("reason", str2);
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Exception e3) {
            C16489af.m112967b(f123440a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112817a(Context context, CampaignEx campaignEx, int i3, String str, String str2) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000114");
            jSONObject.put("network_type", C16485ab.m112914m(context));
            jSONObject.put(DomainCampaignEx.KEY_GH_ID, TextUtils.isEmpty(campaignEx.getGhId()) ? "" : campaignEx.getGhId());
            jSONObject.put(DomainCampaignEx.KEY_GH_PATH, TextUtils.isEmpty(campaignEx.getGhPath()) ? "" : campaignEx.getGhPath());
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put("result", i3);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject.put("reason", str);
            jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112818a(Context context, CampaignEx campaignEx, String str, String str2) {
        if (context != null) {
            try {
                if ((!TextUtils.isEmpty(str)) && (!TextUtils.isEmpty(str2))) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C14170v8.h.f104159W, "2000054");
                    jSONObject.put("network_type", C16485ab.m112914m(context));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                    jSONObject.put("reason", str2);
                    jSONObject.put("result", 1);
                    jSONObject.put("devid", C16508f.m113135c());
                    if (campaignEx != null) {
                        jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                        if (campaignEx.getAdType() == 287) {
                            jSONObject.put("creative", campaignEx.getendcard_url());
                            jSONObject.put("ad_type", 3);
                        } else if (campaignEx.getAdType() == 94) {
                            jSONObject.put("creative", campaignEx.getendcard_url());
                            jSONObject.put("ad_type", 1);
                        } else if (campaignEx.getAdType() == 296) {
                            jSONObject.put("ad_type", 5);
                            jSONObject.put("creative", campaignEx.getCreativeId());
                        } else if (campaignEx.getAdType() == 297) {
                            jSONObject.put("ad_type", 6);
                            jSONObject.put(CampaignEx.JSON_KEY_AD_HTML, campaignEx.getCreativeId());
                            jSONObject.put(CampaignEx.JSON_KEY_AD_ZIP, campaignEx.getAdZip());
                        } else if (campaignEx.getAdType() == 298) {
                            jSONObject.put("ad_type", 7);
                            jSONObject.put(CampaignEx.JSON_KEY_AD_HTML, campaignEx.getCreativeId());
                            jSONObject.put(CampaignEx.JSON_KEY_AD_ZIP, campaignEx.getAdZip());
                        } else {
                            jSONObject.put("creative", campaignEx.getendcard_url());
                            jSONObject.put("ad_type", 1);
                        }
                        jSONObject.put("devid", C16508f.m113135c());
                        if (campaignEx.isBidCampaign()) {
                            jSONObject.put(CampaignEx.JSON_KEY_HB, "1");
                        }
                        jSONObject.put("rid", campaignEx.getRequestId());
                        jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                        jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT());
                    }
                    C16457d.m112733a().m112748a(jSONObject);
                }
            } catch (Throwable th) {
                C16489af.m112967b(f123440a, th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112819a(Context context, CampaignEx campaignEx, String str, String str2, int i3, int i4) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000074");
            jSONObject.put("network_type", C16485ab.m112914m(context));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
            jSONObject.put("type", i3);
            jSONObject.put("adtp", campaignEx.getAdType());
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            if (i4 != -1) {
                jSONObject.put("d_t", i4);
            }
            jSONObject.put("url", str);
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112820a(Context context, CampaignEx campaignEx, String str, String str2, int i3, int i4, int i5) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000075");
            jSONObject.put("network_type", C16485ab.m112914m(context));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
            jSONObject.put("type", i3);
            jSONObject.put("adtp", campaignEx.getAdType());
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put("status", i4);
            if (i5 != -1) {
                jSONObject.put("d_t", i5);
            }
            jSONObject.put("url", str);
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112821a(Context context, CampaignEx campaignEx, String str, String str2, int i3, String str3, int i4) {
        if (context == null || campaignEx == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000073");
            jSONObject.put("network_type", C16485ab.m112914m(context));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
            jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
            jSONObject.put("reason", str3);
            jSONObject.put("result", i3);
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            if (i4 != -1) {
                jSONObject.put("d_t", i4);
            }
            jSONObject.put("url", str);
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112822a(Context context, String str, String str2, int i3, String str3) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, "2000076");
                jSONObject.put("network_type", C16485ab.m112914m(context));
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                jSONObject.put("reason", str3);
                jSONObject.put("result", i3);
                jSONObject.put("url", str);
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b(f123440a, th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112823a(Context context, String str, String str2, boolean z2, CampaignEx campaignEx) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, "2000047");
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = AbstractC16310a.f122711b.get(str2);
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject.put("u_stid", str3);
                }
                if (campaignEx != null) {
                    jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                    jSONObject.put("adtp", campaignEx.getAdType());
                    jSONObject.put("rid", campaignEx.getRequestId());
                    jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                }
                jSONObject.put("st", System.currentTimeMillis());
                jSONObject.put("network_type", C16485ab.m112914m(context));
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                jSONObject.put(CampaignEx.JSON_KEY_HB, z2 ? 1 : 0);
                jSONObject.put("reason", str);
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b(f123440a, th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112824a(Context context, String str, String str2, boolean z2, String str3, String str4, String str5, String str6) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, "2000104");
                if (!TextUtils.isEmpty(str2)) {
                    String str7 = AbstractC16310a.f122711b.get(str2);
                    if (str7 == null) {
                        str7 = "";
                    }
                    jSONObject.put("u_stid", str7);
                }
                jSONObject.put("network_type", C16485ab.m112914m(context));
                jSONObject.put("rid", str3);
                jSONObject.put("rid_n", str4);
                jSONObject.put(BidResponsedEx.KEY_CID, str5);
                jSONObject.put("template_id", str6);
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                jSONObject.put(CampaignEx.JSON_KEY_HB, z2 ? 1 : 0);
                jSONObject.put("reason", str);
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b(f123440a, th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112825a(Context context, List<CampaignEx> list, String str, boolean z2) {
        if (context == null || list == null) {
            return;
        }
        try {
            if (list.isEmpty() || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000048");
            jSONObject.put("st", System.currentTimeMillis());
            jSONObject.put("network_type", C16485ab.m112914m(context));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put(CampaignEx.JSON_KEY_HB, z2 ? 1 : 0);
            CampaignEx campaignEx = list.get(0);
            if (campaignEx != null) {
                jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                jSONObject.put("rid", campaignEx.getRequestId());
                jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            }
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < list.size(); i3++) {
                CampaignEx campaignEx2 = list.get(i3);
                if (i3 < list.size() - 1) {
                    sb.append(campaignEx2.getRtinsType());
                    sb.append(StringUtils.COMMA);
                } else {
                    sb.append(campaignEx2.getRtinsType());
                }
            }
            jSONObject.put(CampaignEx.JSON_KEY_RETARGET_TYPE, sb.toString());
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112826a(CampaignEx campaignEx, String str, int i3, int i4, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000121");
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject.put("type", i3);
            jSONObject.put("result", i4);
            jSONObject.put("reason", str2);
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Exception e3) {
            C16489af.m112967b(f123440a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112827a(CampaignEx campaignEx, String str, int i3, int i4, String str2, int i5, int i6, int i7, String str3) {
        C16456c c16456c;
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a(C14170v8.h.f104159W, URLEncoder.encode("2000094", C13832nb.f102272N));
            if (campaignEx != null) {
                c16458e.m112758a("rid", URLEncoder.encode(campaignEx.getRequestId(), C13832nb.f102272N));
                c16458e.m112758a("rid_n", URLEncoder.encode(campaignEx.getRequestIdNotice(), C13832nb.f102272N));
                c16458e.m112758a(BidResponsedEx.KEY_CID, URLEncoder.encode(campaignEx.getId(), C13832nb.f102272N));
                c16456c = C16457d.m112733a().m112736a(campaignEx.getCurrentLocalRid(), "");
            } else {
                c16456c = null;
            }
            c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, URLEncoder.encode(str, C13832nb.f102272N));
            if (i3 == 0) {
                if (TextUtils.isEmpty(str3)) {
                    str3 = "0";
                }
                c16458e.m112758a("video_prg", str3 + "");
            } else {
                c16458e.m112758a("video_prg", i3 + "");
            }
            c16458e.m112758a("phase", i4 + "");
            c16458e.m112758a("feedback_content", URLEncoder.encode(str2, C13832nb.f102272N));
            c16458e.m112758a("feedback_close", i5 + "");
            c16458e.m112758a("type", i7 + "");
            c16458e.m112758a("ad_type", i6 + "");
            c16458e.m112758a("network_type", URLEncoder.encode(String.valueOf(C16485ab.m112914m(C16315c.m112030m().m111984c())), C13832nb.f102272N));
            if (c16456c == null) {
                c16456c = new C16456c();
            }
            c16456c.m112702d(str);
            c16456c.m112692b(i6);
            c16456c.m112686a("2000094", c16458e);
            C16457d.m112733a().m112743a("2000094", c16456c);
        } catch (Exception e3) {
            C16489af.m112967b(f123440a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112828a(String str) {
        try {
            if (C16315c.m112030m().m111984c() == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000088");
            jSONObject.put("state", str);
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null || C16445b.m112633a(c16180gM111490b, jSONObject.toString())) {
                C16457d.m112733a().m112748a(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112829a(String str, int i3, int i4, String str2, int i5, String str3) {
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a(C14170v8.h.f104159W, URLEncoder.encode("m_water_mark_result", C13832nb.f102272N));
            c16458e.m112758a("water_mark_result", i4 + "");
            c16458e.m112758a("water_mark_error_msg", URLEncoder.encode(str2, C13832nb.f102272N));
            c16458e.m112758a("render_result", i5 + "");
            c16458e.m112758a("water_mark_str", URLEncoder.encode(str3, C13832nb.f102272N));
            C16456c c16456c = new C16456c();
            c16456c.m112692b(i3);
            c16456c.m112702d(str);
            c16456c.m112686a("m_water_mark_result", c16458e);
            C16457d.m112733a().m112743a("m_water_mark_result", c16456c);
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m112830a() {
        try {
            return System.currentTimeMillis() - 86400000 > ((Long) C16497an.m113093a(C16315c.m112030m().m111984c(), "privateAuthorityTimesTamp", 0L)).longValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m112831b() {
        try {
            C16497an.m113094b(C16315c.m112030m().m111984c(), "privateAuthorityTimesTamp", Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m112832b(Context context, CampaignEx campaignEx, String str, String str2) {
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
            jSONObject.put("result", 2);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("insertStr", str2);
            }
            if (campaignEx.getAdType() == 287) {
                jSONObject.put("creative", campaignEx.getendcard_url());
                jSONObject.put("ad_type", 3);
            } else if (campaignEx.getAdType() == 94) {
                jSONObject.put("creative", campaignEx.getendcard_url());
                jSONObject.put("ad_type", 1);
            } else if (campaignEx.getAdType() == 296) {
                jSONObject.put("ad_type", 5);
                jSONObject.put("creative", campaignEx.getCreativeId());
            } else if (campaignEx.getAdType() == 297) {
                jSONObject.put("ad_type", 6);
                jSONObject.put("creative", campaignEx.getCreativeId());
            } else if (campaignEx.getAdType() == 298) {
                jSONObject.put("ad_type", 7);
                jSONObject.put("creative", campaignEx.getCreativeId());
            } else {
                jSONObject.put("creative", campaignEx.getendcard_url());
                jSONObject.put("ad_type", 1);
            }
            jSONObject.put("devid", C16508f.m113135c());
            if (campaignEx.isBidCampaign()) {
                jSONObject.put(CampaignEx.JSON_KEY_HB, "1");
            }
            jSONObject.put("rid", campaignEx.getRequestId());
            jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
            jSONObject.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, campaignEx.getAdSpaceT());
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m112833b(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000090");
            jSONObject.put("reason", TextUtils.isEmpty(str) ? "" : str);
            jSONObject.put("result", str);
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Exception e3) {
            C16489af.m112967b(f123440a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m112834c() {
        try {
            C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.i.1
                @Override // java.lang.Runnable
                public final void run() {
                    String[] list;
                    try {
                        String strM112503a = C16401e.m112503a(EnumC16399c.MBRIDGE_CRASH_INFO);
                        if (TextUtils.isEmpty(strM112503a)) {
                            return;
                        }
                        File file = new File(strM112503a);
                        if (file.exists() && file.isDirectory() && (list = file.list()) != null) {
                            for (String str : list) {
                                File file2 = new File(strM112503a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str);
                                if (file2.exists()) {
                                    String strM112951b = C16487ad.m112951b(file2);
                                    if (TextUtils.isEmpty(strM112951b)) {
                                        continue;
                                    } else {
                                        String[] strArrSplit = strM112951b.split("====");
                                        if (strArrSplit.length > 0) {
                                            new C16465h(C16315c.m112030m().m111984c()).m112808a(strArrSplit[0], file2);
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        C16489af.m112967b(C16466i.f123440a, th.getMessage());
                    }
                }
            });
        } catch (Throwable th) {
            C16489af.m112967b(f123440a, th.getMessage());
        }
    }
}
