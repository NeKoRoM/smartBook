package com.mbridge.msdk.newreward.function.p295b;

import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p248b.C16306c;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p293a.C16680a;
import com.mbridge.msdk.newreward.function.p293a.C16682b;
import com.mbridge.msdk.newreward.function.p293a.C16683c;
import com.mbridge.msdk.newreward.function.p293a.p294a.C16681a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.b.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C16684a {

    /* JADX INFO: renamed from: a */
    private static String f124475a = "RewardCandidateController";

    /* JADX INFO: renamed from: b */
    private final C16727c f124476b;

    /* JADX INFO: renamed from: c */
    private C16683c f124477c;

    public C16684a(String str, boolean z2, C16727c c16727c) {
        this.f124476b = c16727c;
        try {
            C16683c c16683cM113813a = C16681a.m113812a().m113813a(str, C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), str, z2).m115817G());
            this.f124477c = c16683cM113813a;
            c16683cM113813a.m113802a(c16727c);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX INFO: renamed from: a */
    private C16682b m113828a(double d3, String str, C16456c c16456c, String str2, C16673e c16673e, int i3, int i4, String str3) {
        JSONObject jSONObject;
        C16682b c16682b;
        ArrayList arrayList;
        int i5;
        JSONObject jSONObject2;
        List<C16685a> listM113914u;
        C16682b c16682b2 = this;
        C16682b c16682bM113797a = c16682b2.f124477c.m113797a();
        try {
            if (c16682bM113797a.m113827h() > 0) {
                return c16682bM113797a;
            }
            JSONObject jSONObjectM113799a = c16682b2.f124477c.m113799a(str);
            try {
                if (jSONObjectM113799a != null) {
                    int iOptInt = jSONObjectM113799a.optInt("max_usage_limit", 10);
                    if (jSONObjectM113799a.optInt("max_cache_num", 20) > 0) {
                        List<C16686b> listM113798a = c16682b2.f124477c.m113798a(iOptInt, i4, str3);
                        if (listM113798a != null && listM113798a.size() > 0) {
                            C16682b c16682b3 = new C16682b();
                            if (listM113798a.size() == 0) {
                                c16682b3.m113823d("candidate is null");
                                c16682b3.m113815a(C16306c.f122681c);
                            } else {
                                for (int i6 = 0; i6 < listM113798a.size(); i6++) {
                                    C16686b c16686b = listM113798a.get(i6);
                                    if (c16686b != null) {
                                        c16682b3.m113817a(c16686b.m113889f());
                                    }
                                }
                                if (listM113798a.size() > 0) {
                                    if (listM113798a.size() != 0) {
                                        ArrayList arrayList2 = new ArrayList();
                                        for (int i7 = 0; i7 < listM113798a.size(); i7++) {
                                            C16686b c16686b2 = listM113798a.get(i7);
                                            if (c16686b2 != null && (listM113914u = c16686b2.m113914u()) != null && listM113914u.size() != 0) {
                                                int i8 = 0;
                                                boolean z2 = false;
                                                while (i8 < listM113914u.size()) {
                                                    C16685a c16685a = listM113914u.get(i8);
                                                    boolean zM113056c = C16494ak.m113056c(C16315c.m112030m().m111984c(), c16685a.m113847h().getPackageName());
                                                    if (zM113056c) {
                                                        c16682b3.m113821c(c16686b2.m113889f());
                                                        C16683c c16683c = c16682b2.f124477c;
                                                        if (c16683c != null) {
                                                            c16683c.m113803a(c16686b2.m113892g(), c16686b2.m113889f(), 2, c16685a.m113848i().m113912s());
                                                        }
                                                        z2 = zM113056c;
                                                        break;
                                                    }
                                                    i8++;
                                                    z2 = zM113056c;
                                                }
                                                if (!z2) {
                                                    arrayList2.add(c16686b2);
                                                }
                                            }
                                        }
                                        listM113798a = arrayList2;
                                    }
                                    if (listM113798a.size() == 0) {
                                        c16682b3.m113823d("existed");
                                        c16682b3.m113815a(C16306c.f122681c);
                                    }
                                }
                                if (listM113798a.size() > 0 && ((listM113798a = c16682b2.m113829a(listM113798a, c16682b3)) == null || listM113798a.size() == 0)) {
                                    c16682b3.m113823d("not ready");
                                    c16682b3.m113815a(C16306c.f122681c);
                                }
                                if (listM113798a.size() > 0 && ((listM113798a = c16682b2.m113830b(listM113798a, c16682b3)) == null || listM113798a.size() == 0)) {
                                    c16682b3.m113823d("had in cache");
                                    c16682b3.m113815a(C16306c.f122681c);
                                }
                                if (listM113798a == null || listM113798a.size() <= 0) {
                                    jSONObject = jSONObjectM113799a;
                                    c16682b = c16682bM113797a;
                                    arrayList = null;
                                } else {
                                    ArrayList arrayList3 = new ArrayList();
                                    double dOptDouble = jSONObjectM113799a.optDouble("t_disc", 0.8d);
                                    double dOptDouble2 = jSONObjectM113799a.optDouble("u_disc", 0.95d);
                                    double dOptDouble3 = jSONObjectM113799a.optDouble("max_ecppv_diff", 0.0d);
                                    int iOptInt2 = jSONObjectM113799a.optInt("time_interval", 1800);
                                    int size = listM113798a.size();
                                    double d4 = 0.0d;
                                    C16686b c16686b3 = null;
                                    int i9 = 0;
                                    while (i9 < size) {
                                        C16686b c16686b4 = listM113798a.get(i9);
                                        if (c16686b4 != null) {
                                            c16682b = c16682bM113797a;
                                            i5 = size;
                                            jSONObject2 = jSONObjectM113799a;
                                            try {
                                                double dPow = Math.pow(dOptDouble2, c16686b4.m113913t()) * c16686b4.m113912s() * Math.pow(dOptDouble, (System.currentTimeMillis() - c16686b4.m113860I()) / (((double) iOptInt2) * 1000.0d));
                                                arrayList3.add(new C16680a.a(dPow, c16686b4));
                                                if (dPow >= d3 - dOptDouble3 && dPow > d4) {
                                                    d4 = dPow;
                                                    c16686b3 = c16686b4;
                                                }
                                            } catch (Exception unused) {
                                                c16682b2 = c16682b;
                                                c16682b2.m113823d("getHighestCampaigns exception");
                                                c16682b2.m113815a(C16306c.f122681c);
                                                return c16682b2;
                                            }
                                        } else {
                                            i5 = size;
                                            jSONObject2 = jSONObjectM113799a;
                                            c16682b = c16682bM113797a;
                                        }
                                        i9++;
                                        jSONObjectM113799a = jSONObject2;
                                        size = i5;
                                        c16682bM113797a = c16682b;
                                    }
                                    jSONObject = jSONObjectM113799a;
                                    c16682b = c16682bM113797a;
                                    if (c16686b3 != null) {
                                        c16682b3.m113816a(c16686b3);
                                        c16682b3.m113815a(C16306c.f122682d);
                                    } else {
                                        c16682b3.m113823d("no match campaign");
                                        c16682b3.m113815a(C16306c.f122681c);
                                    }
                                    arrayList = arrayList3;
                                }
                                m113832a(c16456c, str2, c16682b3, arrayList, jSONObject, c16673e, i3);
                            }
                            return c16682b3;
                        }
                        C16682b c16682b4 = c16682bM113797a;
                        c16682b4.m113823d("no cache");
                        c16682b4.m113815a(C16306c.f122681c);
                        m113832a(c16456c, str2, c16682b4, null, jSONObjectM113799a, c16673e, 2);
                        c16682b2 = c16682b4;
                    } else {
                        C16682b c16682b5 = c16682bM113797a;
                        c16682b5.m113823d("max cache num error");
                        c16682b5.m113815a(C16306c.f122681c);
                        c16682b2 = c16682b5;
                    }
                } else {
                    C16682b c16682b6 = c16682bM113797a;
                    c16682b6.m113823d("setting config not mapping");
                    c16682b6.m113815a(C16306c.f122681c);
                    c16682b2 = c16682b6;
                }
            } catch (Exception unused2) {
            }
            return c16682b2;
        } catch (Exception unused3) {
            c16682b2 = c16682bM113797a;
        }
    }

    /* JADX INFO: renamed from: a */
    private List<C16686b> m113829a(List<C16686b> list, C16682b c16682b) {
        List<C16685a> listM113914u;
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            C16686b c16686b = list.get(i3);
            if (c16686b != null && (listM113914u = c16686b.m113914u()) != null && listM113914u.size() != 0) {
                int i4 = 0;
                boolean z2 = false;
                while (i4 < listM113914u.size()) {
                    C16685a c16685a = listM113914u.get(i4);
                    boolean zM113919z = c16685a.m113848i().m113919z();
                    if (!zM113919z) {
                        c16682b.m113819b(c16686b.m113889f());
                        C16683c c16683c = this.f124477c;
                        if (c16683c != null) {
                            c16683c.m113803a(c16686b.m113892g(), c16686b.m113889f(), 2, c16685a.m113848i().m113912s());
                        }
                        z2 = zM113919z;
                        break;
                    }
                    i4++;
                    z2 = zM113919z;
                }
                if (z2) {
                    arrayList.add(c16686b);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private List<C16686b> m113830b(List<C16686b> list, C16682b c16682b) {
        List<C16685a> listM113914u;
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            C16686b c16686b = list.get(i3);
            if (c16686b != null && (listM113914u = c16686b.m113914u()) != null && listM113914u.size() != 0) {
                arrayList.add(c16686b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final C16682b m113831a(C16456c c16456c, C16309b c16309b, C16673e c16673e, int i3) {
        CampaignEx campaignEx;
        String str;
        int i4;
        String str2;
        String requestId;
        String strM111952b;
        int iM111959e;
        C16682b c16682bM113828a;
        C16682b c16682b = new C16682b();
        if (c16673e != null) {
            try {
                String strM113665J = c16673e.m113665J();
                campaignEx = (c16673e.m113659D() == null || c16673e.m113659D().m114137b() == null || c16673e.m113659D().m114137b().m113856E() == null || c16673e.m113659D().m114137b().m113856E().size() <= 0) ? null : c16673e.m113659D().m114137b().m113856E().get(0);
                if (this.f124477c != null) {
                    int iM113738h = c16673e.m113738h();
                    String strM113658C = c16673e.m113658C();
                    this.f124477c.m113800a(iM113738h);
                    this.f124477c.m113810f(strM113658C);
                    this.f124477c.m113801a(c16673e);
                    i4 = iM113738h;
                    str = strM113658C;
                } else {
                    str = "";
                    i4 = 94;
                }
                str2 = strM113665J;
            } catch (Exception unused) {
                c16682b.m113823d("getCandidateCampaignList result exception");
                c16682b.m113815a(C16306c.f122681c);
                return c16682b;
            }
        } else {
            str = "";
            campaignEx = null;
            str2 = null;
            i4 = 94;
        }
        if (campaignEx == null) {
            requestId = "";
        } else {
            try {
                requestId = campaignEx.getRequestId();
            } catch (Exception unused2) {
                c16682b.m113823d("getRewardCandidateCampaignList result exception");
                c16682b.m113815a(C16306c.f122681c);
                return c16682b;
            }
        }
        if (c16309b != null) {
            iM111959e = c16309b.m111959e();
            strM111952b = c16309b.m111952b();
        } else {
            strM111952b = null;
            iM111959e = 0;
        }
        C16683c c16683c = this.f124477c;
        if (c16683c == null) {
            c16682bM113828a = new C16682b();
            c16682bM113828a.m113823d("can not get manager");
            c16682bM113828a.m113815a(C16306c.f122681c);
        } else {
            C16682b c16682bM113807c = c16683c.m113807c(str2);
            if (c16682bM113807c.m113827h() > C16306c.f122680b) {
                return c16682bM113807c;
            }
            String[] strArrSplit = C16528z.m113184a(str2.split("_")[3]).split("\\|");
            double d3 = Double.parseDouble(strArrSplit[0]);
            c16682bM113828a = m113828a(d3, strArrSplit.length > 1 ? strArrSplit[1] : "", c16456c, str2, c16673e, i3, i4, str);
            if (c16682bM113828a != null && c16682bM113828a.m113814a() != null) {
                this.f124477c.m113804a(c16682bM113828a.m113814a().m113914u(), c16456c, requestId, iM111959e, strM111952b, i3, d3);
            }
        }
        return c16682bM113828a;
    }

    /* JADX INFO: renamed from: a */
    public final void m113832a(C16456c c16456c, String str, C16682b c16682b, List<C16680a.a> list, JSONObject jSONObject, C16673e c16673e, int i3) {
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
            C16683c c16683c = this.f124477c;
            if (c16683c != null) {
                double dM113808d = c16683c.m113808d(str);
                if (dM113808d >= 0.0d) {
                    c16458e.m112758a("bp", C16528z.m113185b(dM113808d + ""));
                }
                c16458e.m112758a("cb_state", m113833a(str) ? "open" : CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                try {
                    C16683c c16683c2 = this.f124477c;
                    JSONObject jSONObjectM113799a = c16683c2.m113799a(c16683c2.m113806b(str));
                    if (jSONObjectM113799a != null) {
                        c16458e.m112758a("config", jSONObjectM113799a.toString());
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            if (c16682b != null) {
                if (c16682b.m113827h() == C16306c.f122682d) {
                    c16458e.m112758a("result", 1);
                } else {
                    c16458e.m112758a("result", 2);
                    c16458e.m112758a("reason", c16682b.m113818b());
                }
                c16458e.m112758a("acr", c16682b.m113820c());
                c16458e.m112758a("her", c16682b.m113824e());
                c16458e.m112758a("nrr", c16682b.m113822d());
                c16458e.m112758a("cer", c16682b.m113825f());
            } else {
                c16458e.m112758a("result", 2);
                c16458e.m112758a("reason", "candidate result is null");
            }
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i4 = 0; i4 < list.size(); i4++) {
                    C16686b c16686bM113811a = list.get(i4).m113811a();
                    if (c16686bM113811a != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("ecppv", C16528z.m113185b(c16686bM113811a.m113912s() + ""));
                        jSONObject2.put("showCount", c16686bM113811a.m113913t());
                        jSONObject2.put("intervalTime", System.currentTimeMillis() - c16686bM113811a.m113860I());
                        jSONArray.put(jSONObject2);
                    }
                }
                c16458e.m112758a("data", jSONArray.toString());
            }
            if (c16456c != null) {
                c16456c.m112685a("m_candidate_data");
                c16456c.m112720k("m_candidate_data");
                c16456c.m112686a("m_candidate_data", c16458e);
                if (c16682b != null && c16682b.m113814a() != null && c16673e != null) {
                    c16456c.m112694b(c16673e.m113659D().m114133a());
                }
            }
            C16727c c16727c = this.f124476b;
            c16727c.m114000a(c16673e, EnumC16730f.METRICS_KEY_M_CANDIDATE_DATE, c16727c.m113995a("metrics_data", c16458e));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m113833a(String str) {
        JSONObject jSONObjectM113799a;
        try {
            C16683c c16683c = this.f124477c;
            return (c16683c == null || (jSONObjectM113799a = c16683c.m113799a(c16683c.m113806b(str))) == null || jSONObjectM113799a.optInt("c_cb", 0) != 1) ? false : true;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return false;
    }
}
