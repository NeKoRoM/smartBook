package com.mbridge.msdk.newreward.function.p293a;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.C16386j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p248b.C16306c;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p302d.C16768c;
import com.mbridge.msdk.newreward.p288a.C16673e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.a.a */
/* JADX INFO: loaded from: classes8.dex */
public class C16680a {

    /* JADX INFO: renamed from: a */
    public static int f124448a = 4;

    /* JADX INFO: renamed from: b */
    public static int f124449b = 5;

    /* JADX INFO: renamed from: c */
    private static String f124450c = "BaseCandidateCache";

    /* JADX INFO: renamed from: d */
    private JSONArray f124451d;

    /* JADX INFO: renamed from: e */
    private JSONObject f124452e;

    /* JADX INFO: renamed from: f */
    private String f124453f;

    /* JADX INFO: renamed from: g */
    private int f124454g;

    /* JADX INFO: renamed from: h */
    private String f124455h;

    /* JADX INFO: renamed from: i */
    private C16673e f124456i;

    /* JADX INFO: renamed from: j */
    private C16727c f124457j;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.a.a$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private C16686b f124458a;

        /* JADX INFO: renamed from: b */
        private double f124459b;

        public a(double d3, C16686b c16686b) {
            this.f124459b = d3;
            this.f124458a = c16686b;
        }

        /* JADX INFO: renamed from: a */
        public final C16686b m113811a() {
            return this.f124458a;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m113791a(String str, int i3, String str2, String str3) {
        if (TextUtils.isEmpty(str) || str.contains("ca_sce") || str.contains("real_rid") || str.contains("real_bp")) {
            return str;
        }
        if (C16500aq.m113100c(str) > 0) {
            return str + "&ca_sce=" + i3 + "&real_rid=" + str2 + "&real_bp=" + str3;
        }
        return str + "?ca_sce=" + i3 + "&real_rid=" + str2 + "&real_bp=" + str3;
    }

    /* JADX INFO: renamed from: a */
    private String m113792a(Map<Integer, String> map, int i3, String str, String str2) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                String value = entry.getValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(CampaignEx.JSON_AD_IMP_KEY, entry.getKey());
                jSONObject.put("url", m113791a(value, i3, str, str2));
                jSONArray.put(jSONObject);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: a */
    private List<Map<Integer, String>> m113793a(List<Map<Integer, String>> list, int i3, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            Map<Integer, String> map = list.get(i4);
            if (map != null && map.size() > 0) {
                for (Map.Entry<Integer, String> entry : map.entrySet()) {
                    map.put(entry.getKey(), m113791a(entry.getValue(), i3, str, str2));
                }
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m113794a(int i3, int i4, List<CampaignEx> list, boolean z2, String str, String str2, int i5, String str3) {
        String currentLocalRid;
        C16458e c16458e = new C16458e();
        try {
            c16458e.m112758a("type", i4 + "");
            c16458e.m112758a("result", z2 ? "1" : "2");
            c16458e.m112758a("max_usage_limit", i5 + "");
            c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, str3 + "");
            c16458e.m112758a("scene", "db");
            JSONObject jSONObject = this.f124452e;
            if (jSONObject != null) {
                c16458e.m112758a("config", jSONObject.toString());
            }
            if (i4 == 1 && TextUtils.isEmpty(str2)) {
                try {
                    List<C16686b> listM114113a = C16768c.m114128a().m114130b().m114113a(this.f124454g, this.f124455h, str3, true, 0, "");
                    JSONArray jSONArray = new JSONArray();
                    if (listM114113a != null && listM114113a.size() > 0) {
                        for (int i6 = 0; i6 < listM114113a.size(); i6++) {
                            C16686b c16686b = listM114113a.get(i6);
                            if (c16686b != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("rid", c16686b.m113889f());
                                jSONObject2.put("ts", c16686b.m113860I());
                                jSONObject2.put("lrid", c16686b.m113892g());
                                jSONObject2.put("ecppv", C16528z.m113185b(c16686b.m113912s() + ""));
                                jSONObject2.put("state", c16686b.m113901j());
                                jSONObject2.put("showCount", c16686b.m113913t());
                                jSONObject2.put("interval_ts", c16686b.m113910q());
                                jSONArray.put(jSONObject2);
                            }
                        }
                    }
                    c16458e.m112758a("cache", jSONArray.toString());
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
            C16456c c16456cM112736a = null;
            if (list == null || list.size() <= 0) {
                currentLocalRid = str2;
            } else {
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    CampaignEx campaignEx = list.get(0);
                    if (campaignEx != null) {
                        currentLocalRid = campaignEx.getCurrentLocalRid();
                        try {
                            c16456cM112736a = C16457d.m112733a().m112736a(currentLocalRid, "");
                        } catch (JSONException e4) {
                            e = e4;
                            e.printStackTrace();
                        }
                    } else {
                        currentLocalRid = str2;
                    }
                    for (int i7 = 0; i7 < list.size(); i7++) {
                        CampaignEx campaignEx2 = list.get(i7);
                        if (campaignEx2 != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("rid", campaignEx2.getRequestId());
                            jSONObject3.put("rid_n", campaignEx2.getRequestIdNotice());
                            jSONArray2.put(jSONObject3);
                        }
                    }
                    c16458e.m112758a("c_info", jSONArray2.toString());
                } catch (JSONException e5) {
                    e = e5;
                    currentLocalRid = str2;
                }
            }
            c16458e.m112758a("rid", str);
            c16458e.m112758a("lrid", currentLocalRid);
            if (c16456cM112736a == null) {
                new C16456c();
            }
            C16727c c16727c = this.f124457j;
            c16727c.m114000a(this.f124456i, EnumC16730f.METRICS_KEY_M_CANDIDATE_DB, c16727c.m113995a("metrics_data", c16458e));
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private String[] m113795a(String[] strArr, int i3, String str, String str2) {
        if (strArr == null || strArr.length == 0) {
            return strArr;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i4 = 0; i4 < strArr.length; i4++) {
            strArr2[i4] = m113791a(strArr[i4], i3, str, str2);
        }
        return strArr2;
    }

    /* JADX INFO: renamed from: b */
    private List<String> m113796b(List<String> list, int i3, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            arrayList.add(m113791a(list.get(i4), i3, str, str2));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final C16682b m113797a() {
        C16682b c16682b = new C16682b();
        try {
            JSONArray jSONArray = this.f124451d;
            if (jSONArray == null || jSONArray.length() == 0) {
                c16682b.m113823d("setting config is null");
                c16682b.m113815a(C16306c.f122679a);
                return c16682b;
            }
        } catch (Exception unused) {
            c16682b.m113823d("checkConfigAndDB exception");
            c16682b.m113815a(C16306c.f122681c);
        }
        return c16682b;
    }

    /* JADX INFO: renamed from: a */
    public final List<C16686b> m113798a(int i3, int i4, String str) {
        return C16768c.m114128a().m114130b().m114113a(i4, str, this.f124453f, true, 0, "");
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m113799a(String str) {
        JSONArray jSONArray = this.f124451d;
        if (jSONArray == null) {
            return null;
        }
        if (jSONArray.length() <= 1) {
            return this.f124451d.optJSONObject(0);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (int i3 = 0; i3 < this.f124451d.length(); i3++) {
            try {
                JSONObject jSONObjectOptJSONObject = this.f124451d.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null && str.equals(jSONObjectOptJSONObject.getString("g"))) {
                    this.f124452e = jSONObjectOptJSONObject;
                    return jSONObjectOptJSONObject;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m113800a(int i3) {
        this.f124454g = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113801a(C16673e c16673e) {
        this.f124456i = c16673e;
    }

    /* JADX INFO: renamed from: a */
    public final void m113802a(C16727c c16727c) {
        this.f124457j = c16727c;
    }

    /* JADX INFO: renamed from: a */
    public final void m113803a(String str, String str2, int i3, double d3) {
        if (d3 == 0.0d) {
            return;
        }
        try {
            if (i3 == 1) {
                m113794a(f124448a, 3, null, true, str2, str, -1, this.f124453f);
            } else if (i3 == 2) {
                m113794a(f124448a, 1, null, true, str2, str, -1, this.f124453f);
            } else if (i3 != 3) {
            } else {
                m113794a(f124448a, 4, null, true, str2, str, -1, this.f124453f);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113804a(List<C16685a> list, C16456c c16456c, String str, int i3, String str2, int i4, double d3) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        CampaignEx campaignExM113847h = list.get(i5).m113847h();
                        campaignExM113847h.setReadyState(0);
                        if (c16456c != null) {
                            campaignExM113847h.setNLRid(c16456c.m112707f());
                        }
                        campaignExM113847h.setNRid(str);
                        campaignExM113847h.setReasond(str2);
                        campaignExM113847h.setTyped(i3);
                        String strM113185b = C16528z.m113185b(d3 + "");
                        campaignExM113847h.setNoticeUrl(m113791a(campaignExM113847h.getNoticeUrl(), i4, str, strM113185b));
                        campaignExM113847h.setClickURL(m113791a(campaignExM113847h.getClickURL(), i4, str, strM113185b));
                        campaignExM113847h.setImpressionURL(m113791a(campaignExM113847h.getImpressionURL(), i4, str, strM113185b));
                        campaignExM113847h.setOnlyImpressionURL(m113791a(campaignExM113847h.getOnlyImpressionURL(), i4, str, strM113185b));
                        campaignExM113847h.setAdvImp(m113792a(campaignExM113847h.getAdvImpList(), i4, str, strM113185b));
                        C16386j nativeVideoTracking = campaignExM113847h.getNativeVideoTracking();
                        if (nativeVideoTracking != null) {
                            nativeVideoTracking.m112364k(m113795a(nativeVideoTracking.m112367l(), i4, str, strM113185b));
                            nativeVideoTracking.m112348c(m113795a(nativeVideoTracking.m112349c(), i4, str, strM113185b));
                            nativeVideoTracking.m112372o(m113795a(nativeVideoTracking.m112375p(), i4, str, strM113185b));
                            nativeVideoTracking.m112380s(m113795a(nativeVideoTracking.m112383t(), i4, str, strM113185b));
                            nativeVideoTracking.m112344a(m113795a(nativeVideoTracking.m112345a(), i4, str, strM113185b));
                            nativeVideoTracking.m112346b(m113795a(nativeVideoTracking.m112347b(), i4, str, strM113185b));
                            nativeVideoTracking.m112378r(m113795a(nativeVideoTracking.m112381s(), i4, str, strM113185b));
                            nativeVideoTracking.m112384u(m113795a(nativeVideoTracking.m112387v(), i4, str, strM113185b));
                            nativeVideoTracking.m112382t(m113795a(nativeVideoTracking.m112387v(), i4, str, strM113185b));
                            nativeVideoTracking.m112386v(m113795a(nativeVideoTracking.m112388w(), i4, str, strM113185b));
                            nativeVideoTracking.m112358h(m113795a(nativeVideoTracking.m112359h(), i4, str, strM113185b));
                            nativeVideoTracking.m112374p(m113795a(nativeVideoTracking.m112377q(), i4, str, strM113185b));
                            nativeVideoTracking.m112376q(m113795a(nativeVideoTracking.m112379r(), i4, str, strM113185b));
                            nativeVideoTracking.m112370n(m113795a(nativeVideoTracking.m112373o(), i4, str, strM113185b));
                            nativeVideoTracking.m112352e(m113795a(nativeVideoTracking.m112353e(), i4, str, strM113185b));
                            nativeVideoTracking.m112354f(m113795a(nativeVideoTracking.m112355f(), i4, str, strM113185b));
                            nativeVideoTracking.m112356g(m113795a(nativeVideoTracking.m112357g(), i4, str, strM113185b));
                            nativeVideoTracking.m112361i(m113795a(nativeVideoTracking.m112363j(), i4, str, strM113185b));
                            nativeVideoTracking.m112362j(m113795a(nativeVideoTracking.m112365k(), i4, str, strM113185b));
                            nativeVideoTracking.m112366l(m113795a(nativeVideoTracking.m112369m(), i4, str, strM113185b));
                            nativeVideoTracking.m112343a(m113793a(nativeVideoTracking.m112360i(), i4, str, strM113185b));
                            nativeVideoTracking.m112350d(m113795a(nativeVideoTracking.m112351d(), i4, str, strM113185b));
                            nativeVideoTracking.m112368m(m113795a(nativeVideoTracking.m112371n(), i4, str, strM113185b));
                            campaignExM113847h.setNativeVideoTracking(nativeVideoTracking);
                            campaignExM113847h.setNativeVideoTrackingString(CampaignEx.object2TrackingStr(nativeVideoTracking));
                        }
                        campaignExM113847h.setPv_urls(m113796b(campaignExM113847h.getPv_urls(), i4, str, strM113185b));
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113805a(JSONArray jSONArray) {
        this.f124451d = jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public final String m113806b(String str) {
        C16682b c16682bM113807c = m113807c(str);
        if (c16682bM113807c != null && c16682bM113807c.m113827h() != C16306c.f122681c && c16682bM113807c.m113827h() != C16306c.f122679a) {
            String[] strArrSplit = C16528z.m113184a(str.split("_")[3]).split("\\|");
            if (strArrSplit.length > 1) {
                return strArrSplit[1];
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    public final C16682b m113807c(String str) {
        C16682b c16682b = new C16682b();
        if (TextUtils.isEmpty(str) || str.split("_").length <= 3 || TextUtils.isEmpty(str.split("_")[3])) {
            c16682b.m113823d("bid token exception");
            c16682b.m113815a(C16306c.f122679a);
            return c16682b;
        }
        JSONArray jSONArray = this.f124451d;
        if (jSONArray == null || jSONArray.length() == 0) {
            c16682b.m113823d("config is empty");
            c16682b.m113815a(C16306c.f122679a);
            return c16682b;
        }
        String strM113184a = C16528z.m113184a(str.split("_")[3]);
        if (TextUtils.isEmpty(strM113184a)) {
            c16682b.m113823d("bid token exception:decode error");
            c16682b.m113815a(C16306c.f122679a);
            return c16682b;
        }
        String[] strArrSplit = strM113184a.split("\\|");
        if (strArrSplit.length == 0) {
            c16682b.m113823d("bid token can not get bid price");
            c16682b.m113815a(C16306c.f122679a);
            return c16682b;
        }
        if (strArrSplit.length > 0) {
            try {
                Double.parseDouble(strArrSplit[0]);
            } catch (Exception unused) {
                c16682b.m113823d("bid token can not cast bid price");
                c16682b.m113815a(C16306c.f122679a);
                return c16682b;
            }
        }
        if (TextUtils.isEmpty(this.f124453f)) {
            c16682b.m113823d("unitId is empty");
            c16682b.m113815a(C16306c.f122681c);
        }
        return c16682b;
    }

    /* JADX INFO: renamed from: d */
    public final double m113808d(String str) {
        C16682b c16682bM113807c = m113807c(str);
        if (c16682bM113807c != null && c16682bM113807c.m113827h() != C16306c.f122681c && c16682bM113807c.m113827h() != C16306c.f122679a) {
            try {
                String[] strArrSplit = C16528z.m113184a(str.split("_")[3]).split("\\|");
                if (strArrSplit.length > 0) {
                    return Double.parseDouble(strArrSplit[0]);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: e */
    public final void m113809e(String str) {
        this.f124453f = str;
    }

    /* JADX INFO: renamed from: f */
    public final void m113810f(String str) {
        this.f124455h = str;
    }
}
