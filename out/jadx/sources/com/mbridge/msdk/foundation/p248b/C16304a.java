package com.mbridge.msdk.foundation.p248b;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.C16386j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16325c;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.C16528z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.b.a */
/* JADX INFO: loaded from: classes8.dex */
public class C16304a {

    /* JADX INFO: renamed from: b */
    public static int f122660b = 4;

    /* JADX INFO: renamed from: c */
    private static String f122661c = "BaseCandidateCache";

    /* JADX INFO: renamed from: a */
    protected C16325c f122662a;

    /* JADX INFO: renamed from: d */
    private JSONArray f122663d;

    /* JADX INFO: renamed from: e */
    private JSONObject f122664e;

    /* JADX INFO: renamed from: f */
    private String f122665f;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.b.a$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private C16305b f122667a;

        /* JADX INFO: renamed from: b */
        private double f122668b;

        public a(double d3, C16305b c16305b) {
            this.f122668b = d3;
            this.f122667a = c16305b;
        }

        /* JADX INFO: renamed from: a */
        public final C16305b m111906a() {
            return this.f122667a;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m111886a(String str, int i3, String str2, String str3) {
        if (TextUtils.isEmpty(str) || str.contains("ca_sce") || str.contains("real_rid") || str.contains("real_bp")) {
            return str;
        }
        if (C16500aq.m113100c(str) > 0) {
            return str + "&ca_sce=" + i3 + "&real_rid=" + str2 + "&real_bp=" + str3;
        }
        return str + "?ca_sce=" + i3 + "&real_rid=" + str2 + "&real_bp=" + str3;
    }

    /* JADX INFO: renamed from: a */
    private String m111887a(Map<Integer, String> map, int i3, String str, String str2) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                String value = entry.getValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(CampaignEx.JSON_AD_IMP_KEY, entry.getKey());
                jSONObject.put("url", m111886a(value, i3, str, str2));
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
    private List<Map<Integer, String>> m111888a(List<Map<Integer, String>> list, int i3, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            Map<Integer, String> map = list.get(i4);
            if (map != null && map.size() > 0) {
                for (Map.Entry<Integer, String> entry : map.entrySet()) {
                    map.put(entry.getKey(), m111886a(entry.getValue(), i3, str, str2));
                }
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private String[] m111889a(String[] strArr, int i3, String str, String str2) {
        if (strArr == null || strArr.length == 0) {
            return strArr;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i4 = 0; i4 < strArr.length; i4++) {
            strArr2[i4] = m111886a(strArr[i4], i3, str, str2);
        }
        return strArr2;
    }

    /* JADX INFO: renamed from: b */
    private List<String> m111890b(List<String> list, int i3, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            arrayList.add(m111886a(list.get(i4), i3, str, str2));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final long m111891a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return 0L;
        }
        String ecppv = list.get(0).getEcppv();
        if (TextUtils.isEmpty(ecppv)) {
            return 0L;
        }
        String strM113184a = C16528z.m113184a(ecppv);
        if (TextUtils.isEmpty(strM113184a)) {
            return 0L;
        }
        try {
            if (Double.parseDouble(strM113184a) <= 0.0d) {
                return 0L;
            }
            JSONObject jSONObjectM111894a = m111894a(m111900b(str));
            int iOptInt = jSONObjectM111894a != null ? jSONObjectM111894a.optInt("max_cache_num", 20) : 20;
            C16325c c16325c = this.f122662a;
            if (c16325c == null || iOptInt <= 0) {
                return -1L;
            }
            return c16325c.m112129a(list, this.f122665f);
        } catch (Exception e3) {
            e3.printStackTrace();
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16306c m111892a() {
        C16306c c16306c = new C16306c();
        try {
            JSONArray jSONArray = this.f122663d;
            if (jSONArray != null && jSONArray.length() != 0) {
                if (this.f122662a == null) {
                    c16306c.m111934d("db error");
                    c16306c.m111926a(C16306c.f122681c);
                    return c16306c;
                }
                return c16306c;
            }
            c16306c.m111934d("setting config is null");
            c16306c.m111926a(C16306c.f122679a);
            return c16306c;
        } catch (Exception unused) {
            c16306c.m111934d("checkConfigAndDB exception");
            c16306c.m111926a(C16306c.f122681c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<C16305b> m111893a(int i3, long j3) {
        C16325c c16325c;
        if (i3 >= 0 && (c16325c = this.f122662a) != null) {
            c16325c.m112131a(this.f122665f, i3);
            m111895a(f122660b, 1, null, true, "", "", i3, this.f122665f);
        }
        C16325c c16325c2 = this.f122662a;
        if (c16325c2 != null) {
            return c16325c2.m112130a(this.f122665f, 0, j3);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m111894a(String str) {
        JSONArray jSONArray = this.f122663d;
        if (jSONArray == null) {
            return null;
        }
        if (jSONArray.length() <= 1) {
            return this.f122663d.optJSONObject(0);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (int i3 = 0; i3 < this.f122663d.length(); i3++) {
            try {
                JSONObject jSONObjectOptJSONObject = this.f122663d.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null && str.equals(jSONObjectOptJSONObject.getString("g"))) {
                    this.f122664e = jSONObjectOptJSONObject;
                    return jSONObjectOptJSONObject;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m111895a(int i3, int i4, List<CampaignEx> list, boolean z2, String str, String str2, int i5, String str3) {
        String currentLocalRid;
        C16325c c16325c;
        JSONArray jSONArray;
        C16458e c16458e = new C16458e();
        try {
            c16458e.m112758a("type", i4 + "");
            c16458e.m112758a("result", z2 ? "1" : "2");
            c16458e.m112758a("max_usage_limit", i5 + "");
            c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, str3 + "");
            c16458e.m112758a("scene", "db");
            JSONObject jSONObject = this.f122664e;
            if (jSONObject != null) {
                c16458e.m112758a("config", jSONObject.toString());
            }
            if (i4 == 1 && TextUtils.isEmpty(str2) && (c16325c = this.f122662a) != null) {
                try {
                    List<C16305b> listM112130a = c16325c.m112130a(str3, -1, -1L);
                    JSONArray jSONArray2 = new JSONArray();
                    if (listM112130a != null && listM112130a.size() > 0) {
                        int i6 = 0;
                        while (i6 < listM112130a.size()) {
                            C16305b c16305b = listM112130a.get(i6);
                            if (c16305b != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("rid", c16305b.m111921e());
                                jSONObject2.put("ts", c16305b.m111924h());
                                jSONObject2.put("lrid", c16305b.m111919d());
                                jSONObject2.put("ecppv", C16528z.m113185b(c16305b.m111916c() + ""));
                                jSONObject2.put("state", c16305b.m111923g());
                                jSONObject2.put("showCount", c16305b.m111922f());
                                jSONObject2.put("interval_ts", c16305b.m111907a());
                                jSONArray = jSONArray2;
                                jSONArray.put(jSONObject2);
                            } else {
                                jSONArray = jSONArray2;
                            }
                            i6++;
                            jSONArray2 = jSONArray;
                        }
                    }
                    c16458e.m112758a("cache", jSONArray2.toString());
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
            C16456c c16456c = null;
            if (list == null || list.size() <= 0) {
                currentLocalRid = str2;
            } else {
                try {
                    JSONArray jSONArray3 = new JSONArray();
                    CampaignEx campaignEx = list.get(0);
                    if (campaignEx != null) {
                        currentLocalRid = campaignEx.getCurrentLocalRid();
                        try {
                            c16456c = C16457d.m112733a().m112736a(currentLocalRid, "");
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
                            jSONArray3.put(jSONObject3);
                        }
                    }
                    c16458e.m112758a("c_info", jSONArray3.toString());
                } catch (JSONException e5) {
                    e = e5;
                    currentLocalRid = str2;
                }
            }
            c16458e.m112758a("rid", str);
            c16458e.m112758a("lrid", currentLocalRid);
            if (c16456c == null) {
                c16456c = new C16456c();
            }
            c16456c.m112702d(str3);
            c16456c.m112686a("m_candidate_db", c16458e);
            C16457d.m112733a().m112743a("m_candidate_db", c16456c);
        } catch (Exception e6) {
            e6.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111896a(String str, String str2, int i3, String str3) {
        try {
            if (this.f122662a == null || TextUtils.isEmpty(str3)) {
                return;
            }
            if (i3 == 1) {
                this.f122662a.m112128a(str2, str, this.f122665f, i3);
                m111895a(f122660b, 3, null, true, str2, str, -1, this.f122665f);
            } else if (i3 == 2) {
                this.f122662a.m112132a(this.f122665f, str2, str);
                m111895a(f122660b, 1, null, true, str2, str, -1, this.f122665f);
            } else if (i3 == 3) {
                this.f122662a.m112133b(str2, str, this.f122665f);
                m111895a(f122660b, 4, null, true, str2, str, -1, this.f122665f);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111897a(List<a> list, int i3) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Collections.sort(list, new Comparator<a>() { // from class: com.mbridge.msdk.foundation.b.a.1
                        @Override // java.util.Comparator
                        public final /* synthetic */ int compare(a aVar, a aVar2) {
                            return Double.compare(aVar.f122668b, aVar2.f122668b);
                        }
                    });
                    int size = list.size() - i3;
                    if (size > 0) {
                        List<a> listSubList = list.subList(0, size);
                        if (this.f122662a == null || listSubList.size() <= 0) {
                            return;
                        }
                        for (int i4 = 0; i4 < listSubList.size(); i4++) {
                            C16305b c16305b = listSubList.get(i4).f122667a;
                            this.f122662a.m112132a(this.f122665f, c16305b.m111921e(), c16305b.m111919d());
                            m111895a(f122660b, 1, null, true, c16305b.m111921e(), c16305b.m111919d(), -1, this.f122665f);
                        }
                    }
                }
            } catch (Exception e3) {
                C16489af.m112966a(f122661c, e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111898a(List<CampaignEx> list, C16456c c16456c, String str, int i3, String str2, int i4, double d3) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        CampaignEx campaignEx = list.get(i5);
                        campaignEx.setReadyState(0);
                        if (c16456c != null) {
                            campaignEx.setNLRid(c16456c.m112707f());
                        }
                        campaignEx.setNRid(str);
                        campaignEx.setReasond(str2);
                        campaignEx.setTyped(i3);
                        String strM113185b = C16528z.m113185b(d3 + "");
                        campaignEx.setNoticeUrl(m111886a(campaignEx.getNoticeUrl(), i4, str, strM113185b));
                        campaignEx.setClickURL(m111886a(campaignEx.getClickURL(), i4, str, strM113185b));
                        campaignEx.setImpressionURL(m111886a(campaignEx.getImpressionURL(), i4, str, strM113185b));
                        campaignEx.setOnlyImpressionURL(m111886a(campaignEx.getOnlyImpressionURL(), i4, str, strM113185b));
                        campaignEx.setAdvImp(m111887a(campaignEx.getAdvImpList(), i4, str, strM113185b));
                        C16386j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                        if (nativeVideoTracking != null) {
                            nativeVideoTracking.m112364k(m111889a(nativeVideoTracking.m112367l(), i4, str, strM113185b));
                            nativeVideoTracking.m112348c(m111889a(nativeVideoTracking.m112349c(), i4, str, strM113185b));
                            nativeVideoTracking.m112372o(m111889a(nativeVideoTracking.m112375p(), i4, str, strM113185b));
                            nativeVideoTracking.m112380s(m111889a(nativeVideoTracking.m112383t(), i4, str, strM113185b));
                            nativeVideoTracking.m112344a(m111889a(nativeVideoTracking.m112345a(), i4, str, strM113185b));
                            nativeVideoTracking.m112346b(m111889a(nativeVideoTracking.m112347b(), i4, str, strM113185b));
                            nativeVideoTracking.m112378r(m111889a(nativeVideoTracking.m112381s(), i4, str, strM113185b));
                            nativeVideoTracking.m112384u(m111889a(nativeVideoTracking.m112387v(), i4, str, strM113185b));
                            nativeVideoTracking.m112382t(m111889a(nativeVideoTracking.m112387v(), i4, str, strM113185b));
                            nativeVideoTracking.m112386v(m111889a(nativeVideoTracking.m112388w(), i4, str, strM113185b));
                            nativeVideoTracking.m112358h(m111889a(nativeVideoTracking.m112359h(), i4, str, strM113185b));
                            nativeVideoTracking.m112374p(m111889a(nativeVideoTracking.m112377q(), i4, str, strM113185b));
                            nativeVideoTracking.m112376q(m111889a(nativeVideoTracking.m112379r(), i4, str, strM113185b));
                            nativeVideoTracking.m112370n(m111889a(nativeVideoTracking.m112373o(), i4, str, strM113185b));
                            nativeVideoTracking.m112352e(m111889a(nativeVideoTracking.m112353e(), i4, str, strM113185b));
                            nativeVideoTracking.m112354f(m111889a(nativeVideoTracking.m112355f(), i4, str, strM113185b));
                            nativeVideoTracking.m112356g(m111889a(nativeVideoTracking.m112357g(), i4, str, strM113185b));
                            nativeVideoTracking.m112361i(m111889a(nativeVideoTracking.m112363j(), i4, str, strM113185b));
                            nativeVideoTracking.m112362j(m111889a(nativeVideoTracking.m112365k(), i4, str, strM113185b));
                            nativeVideoTracking.m112366l(m111889a(nativeVideoTracking.m112369m(), i4, str, strM113185b));
                            nativeVideoTracking.m112343a(m111888a(nativeVideoTracking.m112360i(), i4, str, strM113185b));
                            nativeVideoTracking.m112350d(m111889a(nativeVideoTracking.m112351d(), i4, str, strM113185b));
                            nativeVideoTracking.m112368m(m111889a(nativeVideoTracking.m112371n(), i4, str, strM113185b));
                            campaignEx.setNativeVideoTracking(nativeVideoTracking);
                            campaignEx.setNativeVideoTrackingString(CampaignEx.object2TrackingStr(nativeVideoTracking));
                        }
                        campaignEx.setPv_urls(m111890b(campaignEx.getPv_urls(), i4, str, strM113185b));
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111899a(JSONArray jSONArray) {
        this.f122663d = jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public final String m111900b(String str) {
        C16306c c16306cM111901c = m111901c(str);
        if (c16306cM111901c != null && c16306cM111901c.m111937g() != C16306c.f122681c && c16306cM111901c.m111937g() != C16306c.f122679a) {
            String[] strArrSplit = C16528z.m113184a(str.split("_")[3]).split("\\|");
            if (strArrSplit.length > 1) {
                return strArrSplit[1];
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    public final C16306c m111901c(String str) {
        C16306c c16306c = new C16306c();
        if (TextUtils.isEmpty(str) || str.split("_").length <= 3 || TextUtils.isEmpty(str.split("_")[3])) {
            c16306c.m111934d("bid token exception");
            c16306c.m111926a(C16306c.f122679a);
            return c16306c;
        }
        JSONArray jSONArray = this.f122663d;
        if (jSONArray == null || jSONArray.length() == 0) {
            c16306c.m111934d("config is empty");
            c16306c.m111926a(C16306c.f122679a);
            return c16306c;
        }
        String strM113184a = C16528z.m113184a(str.split("_")[3]);
        if (TextUtils.isEmpty(strM113184a)) {
            c16306c.m111934d("bid token exception:decode error");
            c16306c.m111926a(C16306c.f122679a);
            return c16306c;
        }
        String[] strArrSplit = strM113184a.split("\\|");
        if (strArrSplit.length == 0) {
            c16306c.m111934d("bid token can not get bid price");
            c16306c.m111926a(C16306c.f122679a);
            return c16306c;
        }
        if (strArrSplit.length > 0) {
            try {
                Double.parseDouble(strArrSplit[0]);
            } catch (Exception unused) {
                c16306c.m111934d("bid token can not cast bid price");
                c16306c.m111926a(C16306c.f122679a);
                return c16306c;
            }
        }
        if (TextUtils.isEmpty(this.f122665f)) {
            c16306c.m111934d("unitId is empty");
            c16306c.m111926a(C16306c.f122681c);
        }
        return c16306c;
    }

    /* JADX INFO: renamed from: d */
    public final double m111902d(String str) {
        C16306c c16306cM111901c = m111901c(str);
        if (c16306cM111901c != null && c16306cM111901c.m111937g() != C16306c.f122681c && c16306cM111901c.m111937g() != C16306c.f122679a) {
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
    public final void m111903e(String str) {
        this.f122665f = str;
    }
}
