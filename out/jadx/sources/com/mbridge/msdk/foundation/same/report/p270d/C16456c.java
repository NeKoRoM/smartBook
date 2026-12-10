package com.mbridge.msdk.foundation.same.report.p270d;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.p229c.C16178e;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.d.c */
/* JADX INFO: loaded from: classes14.dex */
public final class C16456c implements Serializable, Cloneable {

    /* JADX INFO: renamed from: A */
    private int f123373A;

    /* JADX INFO: renamed from: B */
    private CampaignEx f123374B;

    /* JADX INFO: renamed from: C */
    private CopyOnWriteArrayList<CampaignEx> f123375C;

    /* JADX INFO: renamed from: a */
    private boolean f123376a;

    /* JADX INFO: renamed from: b */
    private Map<String, Map<String, String>> f123377b;

    /* JADX INFO: renamed from: c */
    private Map<String, Map<String, String>> f123378c;

    /* JADX INFO: renamed from: d */
    private Map<String, Long> f123379d;

    /* JADX INFO: renamed from: e */
    private C16309b f123380e;

    /* JADX INFO: renamed from: f */
    private String f123381f;

    /* JADX INFO: renamed from: g */
    private CopyOnWriteArrayList<CampaignEx> f123382g;

    /* JADX INFO: renamed from: h */
    private String f123383h;

    /* JADX INFO: renamed from: i */
    private int f123384i;

    /* JADX INFO: renamed from: j */
    private String f123385j;

    /* JADX INFO: renamed from: k */
    private String f123386k;

    /* JADX INFO: renamed from: l */
    private String f123387l;

    /* JADX INFO: renamed from: m */
    private String f123388m;

    /* JADX INFO: renamed from: n */
    private String f123389n;

    /* JADX INFO: renamed from: o */
    private String f123390o;

    /* JADX INFO: renamed from: p */
    private String f123391p;

    /* JADX INFO: renamed from: q */
    private String f123392q;

    /* JADX INFO: renamed from: r */
    private int f123393r;

    /* JADX INFO: renamed from: s */
    private int f123394s;

    /* JADX INFO: renamed from: t */
    private boolean f123395t;

    /* JADX INFO: renamed from: u */
    private boolean f123396u;

    /* JADX INFO: renamed from: v */
    private boolean f123397v;

    /* JADX INFO: renamed from: w */
    private boolean f123398w;

    /* JADX INFO: renamed from: x */
    private int f123399x;

    /* JADX INFO: renamed from: y */
    private int f123400y;

    /* JADX INFO: renamed from: z */
    private int f123401z;

    public C16456c() {
        this.f123376a = false;
        this.f123377b = new HashMap();
        this.f123378c = new HashMap();
        this.f123379d = new HashMap();
        this.f123381f = "";
        this.f123382g = new CopyOnWriteArrayList<>();
        this.f123393r = -1;
        this.f123395t = false;
        this.f123397v = false;
        this.f123375C = new CopyOnWriteArrayList<>();
    }

    public C16456c(boolean z2) {
        this.f123376a = false;
        this.f123377b = new HashMap();
        this.f123378c = new HashMap();
        this.f123379d = new HashMap();
        this.f123381f = "";
        this.f123382g = new CopyOnWriteArrayList<>();
        this.f123393r = -1;
        this.f123395t = false;
        this.f123397v = false;
        this.f123375C = new CopyOnWriteArrayList<>();
        this.f123376a = z2;
    }

    /* JADX INFO: renamed from: a */
    public final void m112682a(int i3) {
        this.f123393r = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m112683a(C16309b c16309b) {
        this.f123380e = c16309b;
    }

    /* JADX INFO: renamed from: a */
    public final void m112684a(CampaignEx campaignEx) {
        this.f123374B = campaignEx;
        if (campaignEx == null) {
            return;
        }
        try {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f123375C;
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                for (int i3 = 0; i3 < this.f123375C.size(); i3++) {
                    if (this.f123375C.get(i3) != null && this.f123375C.get(i3).getId().equals(campaignEx.getId())) {
                        this.f123375C.set(i3, campaignEx);
                        break;
                    }
                }
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.f123382g;
            if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty()) {
                return;
            }
            for (int i4 = 0; i4 < this.f123382g.size(); i4++) {
                if (this.f123382g.get(i4) != null && this.f123382g.get(i4).getId().equals(campaignEx.getId())) {
                    this.f123382g.set(i4, campaignEx);
                    return;
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112685a(String str) {
        this.f123392q = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m112686a(String str, C16458e c16458e) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || c16458e == null) {
            return;
        }
        try {
            String str2 = this.f123381f + str;
            Map<String, Map<String, String>> map2 = this.f123377b;
            if (map2 != null) {
                if (!map2.containsKey(str2) || (map = this.f123377b.get(str2)) == null) {
                    this.f123377b.put(str2, c16458e.m112756a());
                } else {
                    map.putAll(c16458e.m112756a());
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112687a(String str, C16458e c16458e, int i3) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || c16458e == null) {
            return;
        }
        try {
            String str2 = this.f123381f + "_" + i3 + "_" + str;
            Map<String, Map<String, String>> map2 = this.f123378c;
            if (map2 != null) {
                if (!map2.containsKey(str2) || (map = this.f123378c.get(str2)) == null) {
                    this.f123378c.put(str2, c16458e.m112756a());
                } else {
                    map.putAll(c16458e.m112756a());
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112688a(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                if (!this.f123382g.isEmpty()) {
                    this.f123382g.clear();
                }
                this.f123382g.addAll(list);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112689a(boolean z2) {
        this.f123395t = z2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m112690a() {
        return this.f123376a;
    }

    /* JADX INFO: renamed from: b */
    public final int m112691b() {
        return this.f123393r;
    }

    /* JADX INFO: renamed from: b */
    public final void m112692b(int i3) {
        this.f123384i = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m112693b(String str) {
        this.f123391p = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m112694b(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    if (!this.f123375C.isEmpty()) {
                        this.f123375C.clear();
                    }
                    this.f123375C.addAll(list);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112695b(boolean z2) {
        this.f123396u = z2;
    }

    /* JADX INFO: renamed from: c */
    public final String m112696c() {
        return this.f123392q;
    }

    /* JADX INFO: renamed from: c */
    public final void m112697c(int i3) {
        this.f123394s = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m112698c(String str) {
        this.f123381f = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m112699c(boolean z2) {
        this.f123397v = z2;
    }

    @NonNull
    public final Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    /* JADX INFO: renamed from: d */
    public final String m112700d() {
        return this.f123391p;
    }

    /* JADX INFO: renamed from: d */
    public final void m112701d(int i3) {
        this.f123399x = i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m112702d(String str) {
        this.f123383h = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m112703d(boolean z2) {
        this.f123398w = z2;
    }

    /* JADX INFO: renamed from: e */
    public final List<CampaignEx> m112704e() {
        return this.f123382g;
    }

    /* JADX INFO: renamed from: e */
    public final void m112705e(int i3) {
        this.f123400y = i3;
    }

    /* JADX INFO: renamed from: e */
    public final void m112706e(String str) {
        this.f123385j = str;
    }

    /* JADX INFO: renamed from: f */
    public final String m112707f() {
        return this.f123381f;
    }

    /* JADX INFO: renamed from: f */
    public final void m112708f(int i3) {
        this.f123401z = i3;
    }

    /* JADX INFO: renamed from: f */
    public final void m112709f(String str) {
        this.f123386k = str;
    }

    /* JADX INFO: renamed from: g */
    public final CampaignEx m112710g() {
        return this.f123374B;
    }

    /* JADX INFO: renamed from: g */
    public final void m112711g(int i3) {
        this.f123373A = i3;
    }

    /* JADX INFO: renamed from: g */
    public final void m112712g(String str) {
        this.f123387l = str;
    }

    /* JADX INFO: renamed from: h */
    public final List<CampaignEx> m112713h() {
        return this.f123375C;
    }

    /* JADX INFO: renamed from: h */
    public final void m112714h(String str) {
        this.f123389n = str;
    }

    /* JADX INFO: renamed from: i */
    public final String m112715i() {
        Map<String, String> map;
        if (!TextUtils.isEmpty(this.f123383h)) {
            return this.f123383h;
        }
        try {
            if (TextUtils.isEmpty(this.f123383h)) {
                String str = this.f123381f + this.f123392q;
                Map<String, Map<String, String>> map2 = this.f123377b;
                if (map2 != null && map2.containsKey(str) && (map = this.f123377b.get(str)) != null && map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
                    this.f123383h = map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return this.f123383h;
    }

    /* JADX INFO: renamed from: i */
    public final void m112716i(String str) {
        this.f123390o = str;
    }

    /* JADX INFO: renamed from: j */
    public final int m112717j() {
        return this.f123384i;
    }

    /* JADX INFO: renamed from: j */
    public final Map<String, String> m112718j(String str) {
        C16309b c16309b;
        C16309b c16309b2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C16458e c16458e = new C16458e();
        try {
            this.f123392q = str;
            c16458e.m112758a("ts", Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.isEmpty(m112715i())) {
                c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, m112715i());
            }
            int i3 = this.f123384i;
            if (i3 != 0) {
                c16458e.m112758a("adtp", Integer.valueOf(i3));
            }
            if (!TextUtils.isEmpty(this.f123390o)) {
                c16458e.m112758a(CampaignEx.JSON_KEY_HB, this.f123390o);
            }
            if (!TextUtils.isEmpty(this.f123385j)) {
                c16458e.m112758a("bid_tk", this.f123385j);
            }
            if (!TextUtils.isEmpty(str)) {
                c16458e.m112758a(C14170v8.h.f104159W, str);
            }
            if (Arrays.asList(C16455b.f123361a).contains(str)) {
                c16458e.m112758a("from_cache", this.f123395t ? "1" : "2");
            }
            if ("2000047".contains(str) && (c16309b2 = this.f123380e) != null) {
                c16458e.m112758a("type", Integer.valueOf(c16309b2.m111959e()));
                c16458e.m112758a("reason", c16309b2.m111952b());
                if (!TextUtils.isEmpty(c16309b2.m111964h())) {
                    c16458e.m112758a("reason_d", c16309b2.m111964h());
                    c16458e.m112758a("type_d", Integer.valueOf(c16309b2.m111963g()));
                }
            }
            if ("2000048".contains(str) && (c16309b = this.f123380e) != null && !TextUtils.isEmpty(c16309b.m111964h())) {
                c16458e.m112758a("type", Integer.valueOf(c16309b.m111963g()));
                c16458e.m112758a("reason", c16309b.m111964h());
            }
            if (this.f123384i == 296) {
                c16458e.m112758a("auto_load", this.f123391p);
                c16458e.m112758a("auto_refresh", Integer.valueOf(this.f123399x));
                c16458e.m112758a("auto_refresh_interval", Integer.valueOf(this.f123400y));
                c16458e.m112758a("content_type", Integer.valueOf(this.f123401z));
                c16458e.m112758a("temp_display_type", Integer.valueOf(this.f123373A));
            }
            if ("2000126".equals(this.f123392q)) {
                String str2 = this.f123385j;
                C16180g c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
                String strM112591a = C16431d.m112589f().m112591a(str2, TextUtils.isEmpty(str2) ? c16180gM111485a.m111322as() : c16180gM111485a.m111269I());
                String strM113097a = TextUtils.isEmpty(strM112591a) ? "" : C16500aq.m113097a(strM112591a);
                c16458e.m112758a("dns_ty", Integer.valueOf(C16178e.m111471a().m111472a(strM113097a)));
                c16458e.m112758a("dns_hs", strM113097a);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return c16458e.m112756a();
    }

    /* JADX INFO: renamed from: k */
    public final String m112719k() {
        return this.f123386k;
    }

    /* JADX INFO: renamed from: k */
    public final void m112720k(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String str2 = this.f123381f + str;
            Map<String, Map<String, String>> map = this.f123377b;
            if (map == null || !map.containsKey(str2)) {
                return;
            }
            this.f123377b.remove(str2);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final long m112721l(String str) {
        Map<String, Long> map;
        try {
            if (TextUtils.isEmpty(str) || (map = this.f123379d) == null || !map.containsKey(str)) {
                return 0L;
            }
            Long l2 = this.f123379d.get(str);
            return System.currentTimeMillis() - (l2 != null ? l2.longValue() : 0L);
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return 0L;
            }
            e3.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: renamed from: l */
    public final String m112722l() {
        return this.f123387l;
    }

    /* JADX INFO: renamed from: m */
    public final String m112723m() {
        return this.f123389n;
    }

    /* JADX INFO: renamed from: m */
    public final void m112724m(String str) {
        if (this.f123379d == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f123379d.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: n */
    public final int m112725n() {
        return this.f123394s;
    }

    /* JADX INFO: renamed from: n */
    public final void m112726n(String str) {
        this.f123388m = str;
    }

    /* JADX INFO: renamed from: o */
    public final C16309b m112727o() {
        return this.f123380e;
    }

    /* JADX INFO: renamed from: p */
    public final Map<String, Map<String, String>> m112728p() {
        return this.f123377b;
    }

    /* JADX INFO: renamed from: q */
    public final Map<String, Map<String, String>> m112729q() {
        return this.f123378c;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m112730r() {
        return this.f123396u;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m112731s() {
        return this.f123397v;
    }

    /* JADX INFO: renamed from: t */
    public final String m112732t() {
        return this.f123388m;
    }
}
