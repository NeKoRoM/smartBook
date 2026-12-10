package com.mbridge.msdk.foundation.same.report.p270d;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16402c;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.report.C16450c;
import com.mbridge.msdk.foundation.same.report.C16452d;
import com.mbridge.msdk.foundation.same.report.C16469l;
import com.mbridge.msdk.foundation.same.report.C16470m;
import com.mbridge.msdk.foundation.same.report.p270d.p271a.InterfaceC16454a;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.tracker.C17130e;
import com.mbridge.msdk.tracker.C17138m;
import com.mbridge.msdk.tracker.C17185o;
import com.mbridge.msdk.tracker.C17193w;
import com.mbridge.msdk.tracker.network.toolbox.C17172h;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.d.d */
/* JADX INFO: loaded from: classes2.dex */
public class C16457d {

    /* JADX INFO: renamed from: a */
    private static C16457d f123402a;

    /* JADX INFO: renamed from: b */
    private volatile C17138m f123403b;

    /* JADX INFO: renamed from: c */
    private Map<String, C16458e> f123404c = new HashMap();

    /* JADX INFO: renamed from: d */
    private LinkedHashMap<String, C16456c> f123405d = new LinkedHashMap<>();

    /* JADX INFO: renamed from: e */
    private Map<String, C16458e> f123406e = new HashMap();

    private C16457d() {
        if (this.f123403b == null) {
            this.f123403b = C17138m.m114634a("metrics_sdk", C16315c.m112030m().m111984c(), m112735d());
        }
        JSONObject jSONObjectM112668a = C16450c.m112668a();
        if (this.f123403b != null) {
            this.f123403b.m114641a(jSONObjectM112668a);
            this.f123403b.m114639a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C16457d m112733a() {
        if (f123402a == null) {
            synchronized (C16457d.class) {
                try {
                    if (f123402a == null) {
                        f123402a = new C16457d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f123402a;
    }

    /* JADX INFO: renamed from: b */
    private void m112734b(String str, C16456c c16456c, InterfaceC16454a interfaceC16454a) {
        try {
            if (Arrays.asList(C16455b.f123363c).contains(str)) {
                c16456c.m112724m(str);
            }
            Map<String, C16458e> map = this.f123406e;
            if (map != null && map.containsKey(str)) {
                c16456c.m112686a(str, this.f123406e.get(str));
            }
            new C16459f().m112770a(str, m112754c(), c16456c, interfaceC16454a);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private C17193w m112735d() {
        try {
            int iM112987a = C16491ah.m112977a().m112987a("metrics", "t_m_e_t", C16491ah.m112977a().m112986a("t_m_e_t", 604800000));
            int iM112987a2 = C16491ah.m112977a().m112987a("metrics", "t_m_e_s", C16491ah.m112977a().m112986a("t_m_e_s", 50));
            int iM112987a3 = C16491ah.m112977a().m112987a("metrics", "t_m_r_c", C16491ah.m112977a().m112986a("t_m_r_c", 50));
            int iM112987a4 = C16491ah.m112977a().m112987a("metrics", "t_m_t", C16491ah.m112977a().m112986a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS));
            int iM112987a5 = C16491ah.m112977a().m112987a("metrics", "t_m_r_t_s", C16491ah.m112977a().m112986a("t_m_r_t_s", 2));
            int iM112987a6 = C16491ah.m112977a().m112987a("metrics", "t_r_t", C16491ah.m112977a().m112986a("t_r_t", 1));
            if (iM112987a6 != 0 && iM112987a6 != 1) {
                iM112987a6 = 0;
            }
            return new C17193w.a().m114866e(iM112987a).m114857a(iM112987a2).m114865d(iM112987a3).m114863b(iM112987a4).m114864c(iM112987a5).m114859a(new C16452d()).m114860a(C16450c.m112671b()).m114861a(new C16470m()).m114858a(iM112987a6, iM112987a6 == 1 ? new C17185o(new C16469l((byte) 2), C16431d.m112589f().f123276i, C16431d.m112589f().f123280m) : new C17185o(new C17172h(), C16431d.m112589f().f123270c, 0)).m114862a();
        } catch (Exception e3) {
            C16489af.m112967b("EventLibraryReport", "configTrackManager error: " + e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16456c m112736a(String str, String str2) {
        LinkedHashMap<String, C16456c> linkedHashMap;
        try {
            String str3 = str + str2;
            if (!TextUtils.isEmpty(str3) && (linkedHashMap = this.f123405d) != null && linkedHashMap.containsKey(str3)) {
                return this.f123405d.get(str3);
            }
            return null;
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16458e m112737a(int i3, int i4, String str, boolean z2, int i5) {
        C16458e c16458e = new C16458e();
        try {
            c16458e.m112758a(CampaignEx.JSON_KEY_HB, Integer.valueOf(i3));
            c16458e.m112758a("adtp", Integer.valueOf(i4));
            c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            if (z2) {
                c16458e.m112758a("auto_load", Integer.valueOf(i5));
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return c16458e;
    }

    /* JADX INFO: renamed from: a */
    public final C16458e m112738a(String str) {
        Map<String, C16458e> map;
        C16458e c16458e = new C16458e();
        try {
            return (TextUtils.isEmpty(str) || (map = this.f123404c) == null || !map.containsKey(str)) ? c16458e : this.f123404c.get(str);
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return c16458e;
            }
            e3.printStackTrace();
            return c16458e;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112739a(C16390n c16390n, CampaignEx campaignEx) {
        C16458e c16458e = new C16458e();
        c16458e.m112758a("result", Integer.valueOf(c16390n.m112447m()));
        c16458e.m112758a("scenes", c16390n.m112421b("scenes", ""));
        c16458e.m112758a("resource_type", Integer.valueOf(c16390n.m112415F()));
        c16458e.m112758a("url", c16390n.m112421b("url", ""));
        c16458e.m112758a("reason", c16390n.m112437h());
        c16458e.m112758a("mraid_type", Integer.valueOf(c16390n.m112411B()));
        m112733a().m112742a(c16390n.m112416a(), campaignEx, c16458e);
    }

    /* JADX INFO: renamed from: a */
    public final void m112740a(C16456c c16456c) {
        if (c16456c != null) {
            try {
                if (this.f123404c != null) {
                    C16458e c16458e = new C16458e();
                    c16458e.m112758a("rs_rid", c16456c.m112719k());
                    c16458e.m112758a("r_stid", c16456c.m112723m());
                    c16458e.m112758a("rus_rid", c16456c.m112722l());
                    c16458e.m112758a("u_stid", c16456c.m112732t());
                    this.f123404c.put(c16456c.m112715i(), c16458e);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112741a(String str, CampaignEx campaignEx) {
        String currentLocalRid = "";
        if (campaignEx != null) {
            try {
                currentLocalRid = campaignEx.getCurrentLocalRid();
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                    return;
                }
                return;
            }
        }
        C16456c c16456c = this.f123405d.get(currentLocalRid);
        if (c16456c == null) {
            c16456c = new C16456c();
        }
        if (c16456c.m112713h() != null && !c16456c.m112713h().isEmpty() && campaignEx != null) {
            for (int i3 = 0; i3 < c16456c.m112713h().size(); i3++) {
                if (c16456c.m112713h().get(i3).getId().equals(campaignEx.getId())) {
                    c16456c.m112713h().set(i3, campaignEx);
                    break;
                }
            }
        }
        c16456c.m112684a(campaignEx);
        c16456c.m112698c(currentLocalRid);
        m112734b(str, c16456c, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m112742a(String str, CampaignEx campaignEx, C16458e c16458e) {
        C16456c c16456c;
        String localRequestId = "";
        if (campaignEx != null) {
            try {
                localRequestId = campaignEx.getLocalRequestId();
                c16456c = this.f123405d.get(localRequestId);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                    return;
                }
                return;
            }
        } else {
            c16456c = null;
        }
        if (c16456c == null) {
            c16456c = new C16456c();
        } else if (Arrays.asList(C16455b.f123368h).contains(str)) {
            c16456c = m112749b(c16456c);
        }
        c16456c.m112684a(campaignEx);
        c16456c.m112698c(localRequestId);
        c16456c.m112686a(str, c16458e);
        m112734b(str, c16456c, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m112743a(String str, C16456c c16456c) {
        try {
            Map<String, C16458e> map = this.f123406e;
            if (map != null && map.containsKey(str) && c16456c != null) {
                c16456c.m112686a(str, this.f123406e.get(str));
            }
            new C16459f().m112770a(str, m112754c(), c16456c, null);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112744a(String str, C16456c c16456c, CampaignEx campaignEx, Context context, InterfaceC16454a interfaceC16454a) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (c16456c == null) {
                c16456c = new C16456c();
            }
            C16458e c16458e = new C16458e();
            c16458e.m112758a("st", Long.valueOf(System.currentTimeMillis()));
            if (campaignEx != null) {
                c16458e.m112758a(BidResponsedEx.KEY_CID, campaignEx.getId());
                c16458e.m112758a("lrid", campaignEx.getLocalRequestId());
                c16458e.m112758a("rid", campaignEx.getRequestId());
                c16458e.m112758a("rid_n", campaignEx.getRequestIdNotice());
                c16458e.m112758a("adtp", Integer.valueOf(campaignEx.getAdType()));
                if (!c16458e.m112760a(MBridgeConstans.PROPERTIES_UNIT_ID)) {
                    c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, campaignEx.getCampaignUnitId());
                }
                c16458e.m112758a(CampaignEx.JSON_KEY_HB, Integer.valueOf(campaignEx.isBidCampaign() ? 1 : 0));
                c16458e.m112758a("bid_tk", campaignEx.getBidToken());
            }
            if (context != null) {
                c16458e.m112758a("network_type", Integer.valueOf(C16485ab.m112914m(context)));
            }
            c16456c.m112686a(str, c16458e);
            m112734b(str, c16456c, interfaceC16454a);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112745a(String str, C16456c c16456c, InterfaceC16454a interfaceC16454a) {
        m112734b(str, c16456c, interfaceC16454a);
    }

    /* JADX INFO: renamed from: a */
    public final void m112746a(String str, C16458e c16458e) {
        Map<String, C16458e> map = this.f123406e;
        if (map != null) {
            map.put(str, c16458e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112747a(String str, List<CampaignEx> list, C16458e c16458e) {
        CampaignEx campaignEx;
        String currentLocalRid = "";
        if (list != null) {
            try {
                if (list.size() > 0 && (campaignEx = list.get(0)) != null) {
                    currentLocalRid = campaignEx.getCurrentLocalRid();
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                    return;
                }
                return;
            }
        }
        C16456c c16456c = this.f123405d.get(currentLocalRid);
        if (c16456c == null) {
            c16456c = new C16456c();
        }
        c16456c.m112694b(list);
        if (list != null && list.size() > 0) {
            c16456c.m112698c(list.get(0).getCurrentLocalRid());
        }
        c16456c.m112686a(str, c16458e);
        m112734b(str, c16456c, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m112748a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.length() == 0) {
                    return;
                }
                String strOptString = jSONObject.optString(C14170v8.h.f104159W);
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                C17130e c17130e = new C17130e(strOptString);
                c17130e.m114575b(0);
                c17130e.m114568a(0);
                c17130e.m114570a(C16450c.m112672c());
                c17130e.m114572a(jSONObject);
                C17138m c17138mM112754c = m112733a().m112754c();
                if (c17138mM112754c == null || !c17138mM112754c.m114645e()) {
                    return;
                }
                c17138mM112754c.m114640a(c17130e);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("EventLibraryReport", "reportByTrackManager error: " + e3.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C16456c m112749b(C16456c c16456c) {
        if (c16456c == null) {
            return null;
        }
        try {
            return (C16456c) c16456c.clone();
        } catch (CloneNotSupportedException e3) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap<String, C16456c> m112750b() {
        return this.f123405d;
    }

    /* JADX INFO: renamed from: b */
    public final void m112751b(String str) {
        m112753b(str, "");
    }

    /* JADX INFO: renamed from: b */
    public final void m112752b(String str, C16458e c16458e) {
        try {
            C16456c c16456c = new C16456c();
            if (c16458e.m112761b(MBridgeConstans.PROPERTIES_UNIT_ID) != null) {
                c16456c.m112702d(String.valueOf(c16458e.m112761b(MBridgeConstans.PROPERTIES_UNIT_ID)));
            }
            if (c16458e.m112761b("lrid") != null && (c16458e.m112761b("lrid") instanceof String)) {
                c16456c.m112698c(String.valueOf(c16458e.m112761b("lrid")));
            }
            c16456c.m112686a(str, c16458e);
            new C16459f().m112771b(str, m112754c(), c16456c, null);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112753b(String str, String str2) {
        LinkedHashMap<String, C16456c> linkedHashMap;
        try {
            String str3 = str + str2;
            if (!TextUtils.isEmpty(str3) && (linkedHashMap = this.f123405d) != null && linkedHashMap.containsKey(str3)) {
                this.f123405d.remove(str3);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C17138m m112754c() {
        try {
            JSONObject jSONObjectM112668a = C16450c.m112668a();
            if (this.f123403b == null) {
                this.f123403b = C17138m.m114634a("metrics_sdk", C16315c.m112030m().m111984c(), m112735d());
                if (this.f123403b != null) {
                    this.f123403b.m114641a(jSONObjectM112668a);
                    this.f123403b.m114639a();
                }
            } else {
                this.f123403b.m114641a(jSONObjectM112668a);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return this.f123403b;
    }

    /* JADX INFO: renamed from: c */
    public final void m112755c(String str) {
        try {
            JSONObject jSONObjectM112510a = C16402c.m112510a(str);
            if (jSONObjectM112510a != null && jSONObjectM112510a.length() != 0) {
                String strOptString = jSONObjectM112510a.optString(C14170v8.h.f104159W);
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                C17130e c17130e = new C17130e(strOptString);
                c17130e.m114575b(0);
                c17130e.m114568a(0);
                c17130e.m114570a(C16450c.m112672c());
                c17130e.m114572a(jSONObjectM112510a);
                C17138m c17138mM112754c = m112733a().m112754c();
                if (c17138mM112754c == null || !c17138mM112754c.m114645e()) {
                    return;
                }
                c17138mM112754c.m114640a(c17130e);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("EventLibraryReport", "reportByTrackManager error: " + e3.getMessage());
            }
        }
    }
}
