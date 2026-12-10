package com.mbridge.msdk.reward.p308a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16314b;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p248b.C16304a;
import com.mbridge.msdk.foundation.p248b.C16305b;
import com.mbridge.msdk.foundation.p248b.C16306c;
import com.mbridge.msdk.foundation.p248b.C16307d;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.same.report.p270d.p271a.InterfaceC16454a;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.reward.adapter.C17047c;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.reward.a.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C17042a {

    /* JADX INFO: renamed from: a */
    private static String f124998a = "RewardCandidateController";

    /* JADX INFO: renamed from: b */
    private C16307d f124999b;

    public C17042a(String str, boolean z2) {
        try {
            this.f124999b = C16314b.m112028a().m112029a(str, C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), str, z2).m115817G());
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private C16306c m114235a(double d3, String str, C17047c c17047c, C16456c c16456c, String str2, int i3) {
        C16306c c16306cM111892a = this.f124999b.m111892a();
        try {
            if (c16306cM111892a.m111937g() > 0) {
                return c16306cM111892a;
            }
            JSONObject jSONObjectM111894a = this.f124999b.m111894a(str);
            if (jSONObjectM111894a != null) {
                int iOptInt = jSONObjectM111894a.optInt("max_usage_limit", 10);
                int iOptInt2 = jSONObjectM111894a.optInt("max_cache_num", 20);
                if (iOptInt2 > 0) {
                    long j3 = 8640000;
                    long jOptLong = jSONObjectM111894a.optLong("show_interval_time", 8640000L);
                    if (jOptLong != 0) {
                        j3 = jOptLong;
                    }
                    List<C16305b> listM111893a = this.f124999b.m111893a(iOptInt, System.currentTimeMillis() - (j3 * 1000));
                    if (listM111893a != null && listM111893a.size() > 0) {
                        return m114236a(listM111893a, jSONObjectM111894a, iOptInt2, d3, c17047c, c16456c, str2, true, i3);
                    }
                    c16306cM111892a.m111934d("no cache");
                    c16306cM111892a.m111926a(C16306c.f122681c);
                    m114240a(c16456c, str2, c16306cM111892a, (List<C16304a.a>) null, jSONObjectM111894a, 2);
                } else {
                    c16306cM111892a.m111934d("max cache num error");
                    c16306cM111892a.m111926a(C16306c.f122681c);
                }
            } else {
                c16306cM111892a.m111934d("setting config not mapping");
                c16306cM111892a.m111926a(C16306c.f122681c);
            }
            return c16306cM111892a;
        } catch (Exception unused) {
            c16306cM111892a.m111934d("getHighestCampaigns exception");
            c16306cM111892a.m111926a(C16306c.f122681c);
        }
    }

    /* JADX INFO: renamed from: a */
    private C16306c m114236a(List<C16305b> list, JSONObject jSONObject, int i3, double d3, C17047c c17047c, C16456c c16456c, String str, boolean z2, int i4) {
        ArrayList arrayList;
        int i5;
        C16306c c16306c;
        C17042a c17042a = this;
        List<C16305b> listM114238a = list;
        C16306c c16306c2 = new C16306c();
        if (jSONObject == null) {
            c16306c2.m111934d("config is null");
            c16306c2.m111926a(C16306c.f122681c);
            return c16306c2;
        }
        if (listM114238a == null || list.size() == 0) {
            c16306c2.m111934d("candidate is null");
            c16306c2.m111926a(C16306c.f122681c);
            return c16306c2;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            C16305b c16305b = listM114238a.get(i7);
            if (c16305b != null) {
                c16306c2.m111927a(c16305b.m111921e());
            }
        }
        if (list.size() > 0 && ((listM114238a = c17042a.m114237a(listM114238a, c16306c2)) == null || listM114238a.size() == 0)) {
            c16306c2.m111934d("existed");
            c16306c2.m111926a(C16306c.f122681c);
        }
        if (listM114238a.size() > 0 && ((listM114238a = c17042a.m114238a(listM114238a, c17047c, c16306c2)) == null || listM114238a.size() == 0)) {
            c16306c2.m111934d("not ready");
            c16306c2.m111926a(C16306c.f122681c);
        }
        C16305b c16305b2 = null;
        if (listM114238a == null || listM114238a.size() <= 0) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            double dOptDouble = jSONObject.optDouble("t_disc", 0.8d);
            double dOptDouble2 = jSONObject.optDouble("u_disc", 0.95d);
            double d4 = 0.0d;
            double dOptDouble3 = jSONObject.optDouble("max_ecppv_diff", 0.0d);
            int iOptInt = jSONObject.optInt("time_interval", 1800);
            int size = listM114238a.size();
            while (i6 < size) {
                List<C16305b> list2 = listM114238a;
                C16305b c16305b3 = listM114238a.get(i6);
                if (c16305b3 != null) {
                    i5 = size;
                    c16306c = c16306c2;
                    double dPow = Math.pow(dOptDouble2, c16305b3.m111922f()) * c16305b3.m111916c() * Math.pow(dOptDouble, (System.currentTimeMillis() - c16305b3.m111924h()) / (((double) iOptInt) * 1000.0d));
                    arrayList2.add(new C16304a.a(dPow, c16305b3));
                    if (dPow >= d3 - dOptDouble3 && dPow > d4) {
                        c16305b2 = c16305b3;
                        d4 = dPow;
                    }
                } else {
                    i5 = size;
                    c16306c = c16306c2;
                }
                i6++;
                c17042a = this;
                listM114238a = list2;
                size = i5;
                c16306c2 = c16306c;
            }
            C16306c c16306c3 = c16306c2;
            C16307d c16307d = c17042a.f124999b;
            if (c16307d != null) {
                c16307d.m111897a(arrayList2, i3);
            }
            if (c16305b2 != null) {
                c16306c2 = c16306c3;
                c16306c2.m111928a(c16305b2.m111912b());
                c16306c2.m111926a(C16306c.f122682d);
            } else {
                c16306c2 = c16306c3;
                c16306c2.m111934d("no match campaign");
                c16306c2.m111926a(C16306c.f122681c);
            }
            arrayList = arrayList2;
        }
        if (z2) {
            m114240a(c16456c, str, c16306c2, arrayList, jSONObject, 2);
        }
        return c16306c2;
    }

    /* JADX INFO: renamed from: a */
    private List<C16305b> m114237a(List<C16305b> list, C16306c c16306c) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM111912b;
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            C16305b c16305b = list.get(i3);
            if (c16305b != null && (copyOnWriteArrayListM111912b = c16305b.m111912b()) != null && copyOnWriteArrayListM111912b.size() != 0) {
                int i4 = 0;
                boolean z2 = false;
                while (i4 < copyOnWriteArrayListM111912b.size()) {
                    CampaignEx campaignEx = copyOnWriteArrayListM111912b.get(i4);
                    boolean zM113056c = C16494ak.m113056c(C16315c.m112030m().m111984c(), campaignEx.getPackageName());
                    if (zM113056c) {
                        c16306c.m111932c(c16305b.m111921e());
                        C16307d c16307d = this.f124999b;
                        if (c16307d != null) {
                            c16307d.m111896a(c16305b.m111919d(), c16305b.m111921e(), 2, campaignEx.getEcppv());
                        }
                        z2 = zM113056c;
                        break;
                    }
                    i4++;
                    z2 = zM113056c;
                }
                if (!z2) {
                    arrayList.add(c16305b);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private List<C16305b> m114238a(List<C16305b> list, C17047c c17047c, C16306c c16306c) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListM111912b;
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            C16305b c16305b = list.get(i3);
            if (c16305b != null && (copyOnWriteArrayListM111912b = c16305b.m111912b()) != null && copyOnWriteArrayListM111912b.size() != 0) {
                boolean zM114362a = false;
                for (int i4 = 0; i4 < copyOnWriteArrayListM111912b.size(); i4++) {
                    CampaignEx campaignEx = copyOnWriteArrayListM111912b.get(i4);
                    if (c17047c != null && !(zM114362a = c17047c.m114362a(copyOnWriteArrayListM111912b, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())))) {
                        c16306c.m111930b(c16305b.m111921e());
                        C16307d c16307d = this.f124999b;
                        if (c16307d == null) {
                            break;
                        }
                        c16307d.m111896a(c16305b.m111919d(), c16305b.m111921e(), 2, campaignEx.getEcppv());
                        break;
                    }
                }
                if (zM114362a) {
                    arrayList.add(c16305b);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final C16306c m114239a(String str, C16456c c16456c, CampaignEx campaignEx, C16309b c16309b, int i3, C17047c c17047c) {
        String requestId;
        String strM111952b;
        int iM111959e;
        C16306c c16306cM114235a;
        C16306c c16306c = new C16306c();
        if (campaignEx == null) {
            requestId = "";
        } else {
            try {
                try {
                    requestId = campaignEx.getRequestId();
                } catch (Exception unused) {
                    c16306c.m111934d("getRewardCandidateCampaignList result exception");
                    c16306c.m111926a(C16306c.f122681c);
                    return c16306c;
                }
            } catch (Exception unused2) {
                c16306c.m111934d("getCandidateCampaignList result exception");
                c16306c.m111926a(C16306c.f122681c);
                return c16306c;
            }
        }
        if (c16309b != null) {
            iM111959e = c16309b.m111959e();
            strM111952b = c16309b.m111952b();
        } else {
            strM111952b = null;
            iM111959e = 0;
        }
        C16307d c16307d = this.f124999b;
        if (c16307d == null) {
            c16306cM114235a = new C16306c();
            c16306cM114235a.m111934d("can not get manager");
            c16306cM114235a.m111926a(C16306c.f122681c);
        } else {
            C16306c c16306cM111901c = c16307d.m111901c(str);
            if (c16306cM111901c.m111937g() > C16306c.f122680b) {
                return c16306cM111901c;
            }
            String[] strArrSplit = C16528z.m113184a(str.split("_")[3]).split("\\|");
            double d3 = Double.parseDouble(strArrSplit[0]);
            c16306cM114235a = m114235a(d3, strArrSplit.length > 1 ? strArrSplit[1] : "", c17047c, c16456c, str, i3);
            this.f124999b.m111898a(c16306cM114235a.m111925a(), c16456c, requestId, iM111959e, strM111952b, i3, d3);
        }
        return c16306cM114235a;
    }

    /* JADX INFO: renamed from: a */
    public final void m114240a(C16456c c16456c, String str, C16306c c16306c, List<C16304a.a> list, JSONObject jSONObject, int i3) {
        String str2;
        try {
            C16458e c16458e = new C16458e();
            if (i3 == 1) {
                str2 = "cb";
            } else if (i3 != 2) {
                str2 = i3 != 3 ? "unknown" : "track";
            } else {
                str2 = "candidate";
            }
            c16458e.m112758a("scene", str2);
            C16307d c16307d = this.f124999b;
            if (c16307d != null) {
                double dM111902d = c16307d.m111902d(str);
                if (dM111902d >= 0.0d) {
                    c16458e.m112758a("bp", C16528z.m113185b(dM111902d + ""));
                }
                c16458e.m112758a("cb_state", m114243a(str) ? "open" : CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                try {
                    C16307d c16307d2 = this.f124999b;
                    JSONObject jSONObjectM111894a = c16307d2.m111894a(c16307d2.m111900b(str));
                    if (jSONObjectM111894a != null) {
                        c16458e.m112758a("config", jSONObjectM111894a.toString());
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            if (c16306c != null) {
                if (c16306c.m111937g() == C16306c.f122682d) {
                    c16458e.m112758a("result", 1);
                } else {
                    c16458e.m112758a("result", 2);
                    c16458e.m112758a("reason", c16306c.m111929b());
                }
                c16458e.m112758a("acr", c16306c.m111931c());
                c16458e.m112758a("her", c16306c.m111935e());
                c16458e.m112758a("nrr", c16306c.m111933d());
                c16458e.m112758a("cer", c16306c.m111936f());
            } else {
                c16458e.m112758a("result", 2);
                c16458e.m112758a("reason", "candidate result is null");
            }
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i4 = 0; i4 < list.size(); i4++) {
                    C16305b c16305bM111906a = list.get(i4).m111906a();
                    if (c16305bM111906a != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("ecppv", C16528z.m113185b(c16305bM111906a.m111916c() + ""));
                        jSONObject2.put("showCount", c16305bM111906a.m111922f());
                        jSONObject2.put("intervalTime", System.currentTimeMillis() - c16305bM111906a.m111924h());
                        jSONArray.put(jSONObject2);
                    }
                }
                c16458e.m112758a("data", jSONArray.toString());
            }
            if (c16456c != null) {
                c16456c.m112685a("m_candidate_data");
                c16456c.m112720k("m_candidate_data");
                c16456c.m112686a("m_candidate_data", c16458e);
                if (c16306c != null && c16306c.m111925a() != null) {
                    c16456c.m112694b(c16306c.m111925a());
                }
            }
            C16457d.m112733a().m112745a("m_candidate_data", c16456c, (InterfaceC16454a) null);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114241a(String str, String str2, int i3, String str3) {
        C16307d c16307d = this.f124999b;
        if (c16307d != null) {
            c16307d.m111896a(str, str2, i3, str3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114242a(List<CampaignEx> list, String str, C17047c c17047c, String str2) {
        try {
            if (this.f124999b == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f124999b.m111895a(C16304a.f122660b, 2, list, this.f124999b.m111891a(list, str) > 0, "", "", -1, str2);
            C16307d c16307d = this.f124999b;
            JSONObject jSONObjectM111894a = c16307d.m111894a(c16307d.m111900b(str));
            if (jSONObjectM111894a == null || this.f124999b.m111902d(str) <= 0.0d) {
                return;
            }
            m114236a(this.f124999b.m111893a(jSONObjectM111894a.optInt("max_usage_limit", 10), 0L), jSONObjectM111894a, jSONObjectM111894a.optInt("max_cache_num", 20), -1.0d, c17047c, new C16456c(), str, false, 0);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m114243a(String str) {
        JSONObject jSONObjectM111894a;
        try {
            C16307d c16307d = this.f124999b;
            return (c16307d == null || (jSONObjectM111894a = c16307d.m111894a(c16307d.m111900b(str))) == null || jSONObjectM111894a.optInt("c_cb", 0) != 1) ? false : true;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return false;
    }
}
