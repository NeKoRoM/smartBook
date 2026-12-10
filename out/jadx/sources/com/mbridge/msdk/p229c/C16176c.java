package com.mbridge.msdk.p229c;

import com.mbridge.msdk.foundation.controller.AbstractC16310a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.c.c */
/* JADX INFO: loaded from: classes11.dex */
public class C16176c {

    /* JADX INFO: renamed from: A */
    private String f121831A;

    /* JADX INFO: renamed from: D */
    private int f121834D;

    /* JADX INFO: renamed from: E */
    private int f121835E;

    /* JADX INFO: renamed from: I */
    private int f121839I;

    /* JADX INFO: renamed from: K */
    private String f121841K;

    /* JADX INFO: renamed from: N */
    private int f121844N;

    /* JADX INFO: renamed from: b */
    private List<Integer> f121846b;

    /* JADX INFO: renamed from: c */
    private List<Integer> f121847c;

    /* JADX INFO: renamed from: d */
    private int f121848d;

    /* JADX INFO: renamed from: e */
    private int f121849e;

    /* JADX INFO: renamed from: f */
    private int f121850f;

    /* JADX INFO: renamed from: g */
    private int f121851g;

    /* JADX INFO: renamed from: h */
    private int f121852h;

    /* JADX INFO: renamed from: i */
    private int f121853i;

    /* JADX INFO: renamed from: k */
    private long f121855k;

    /* JADX INFO: renamed from: l */
    private long f121856l;

    /* JADX INFO: renamed from: m */
    private int f121857m;

    /* JADX INFO: renamed from: n */
    private int f121858n;

    /* JADX INFO: renamed from: o */
    private int f121859o;

    /* JADX INFO: renamed from: p */
    private long f121860p;

    /* JADX INFO: renamed from: q */
    private long f121861q;

    /* JADX INFO: renamed from: r */
    private int f121862r;

    /* JADX INFO: renamed from: s */
    private String f121863s;

    /* JADX INFO: renamed from: t */
    private int f121864t;

    /* JADX INFO: renamed from: u */
    private int f121865u;

    /* JADX INFO: renamed from: z */
    private String f121870z;

    /* JADX INFO: renamed from: a */
    private String f121845a = "";

    /* JADX INFO: renamed from: j */
    private int f121854j = 0;

    /* JADX INFO: renamed from: v */
    private int f121866v = 30;

    /* JADX INFO: renamed from: w */
    private int f121867w = 1;

    /* JADX INFO: renamed from: x */
    private int f121868x = 10;

    /* JADX INFO: renamed from: y */
    private int f121869y = 60;

    /* JADX INFO: renamed from: B */
    private int f121832B = 1;

    /* JADX INFO: renamed from: C */
    private String f121833C = "";

    /* JADX INFO: renamed from: F */
    private int f121836F = 100;

    /* JADX INFO: renamed from: G */
    private int f121837G = 60;

    /* JADX INFO: renamed from: H */
    private int f121838H = 5000;

    /* JADX INFO: renamed from: J */
    private int f121840J = 1;

    /* JADX INFO: renamed from: L */
    private String f121842L = "";

    /* JADX INFO: renamed from: M */
    private String f121843M = "";

    /* JADX INFO: renamed from: a */
    public static C16184k m111419a(JSONObject jSONObject) {
        C16184k c16184k = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            C16184k c16184k2 = new C16184k();
            try {
                ((C16176c) c16184k2).f121841K = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
                String strOptString = jSONObject.optString("ab_id");
                ((C16176c) c16184k2).f121845a = strOptString;
                AbstractC16310a.f122711b.put(((C16176c) c16184k2).f121841K, strOptString);
                ((C16176c) c16184k2).f121842L = jSONObject.optString("rid");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adSourceList");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i3)));
                    }
                    ((C16176c) c16184k2).f121846b = arrayList;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ad_source_timeout");
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                        arrayList2.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i4)));
                    }
                    ((C16176c) c16184k2).f121847c = arrayList2;
                }
                ((C16176c) c16184k2).f121839I = jSONObject.optInt("tpqn");
                ((C16176c) c16184k2).f121850f = jSONObject.optInt("aqn");
                ((C16176c) c16184k2).f121849e = jSONObject.optInt("acn");
                ((C16176c) c16184k2).f121844N = jSONObject.optInt("wt");
                int i5 = 1;
                ((C16176c) c16184k2).f121867w = jSONObject.optInt("iscasf", 1);
                ((C16176c) c16184k2).f121838H = jSONObject.optInt("spmxrt", 5000);
                ((C16176c) c16184k2).f121860p = jSONObject.optLong("current_time");
                ((C16176c) c16184k2).f121832B = jSONObject.optInt("offset");
                ((C16176c) c16184k2).f121861q = jSONObject.optLong("dlct", 3600L);
                ((C16176c) c16184k2).f121851g = jSONObject.optInt("autoplay", 0);
                ((C16176c) c16184k2).f121862r = jSONObject.optInt("dlnet", 2);
                ((C16176c) c16184k2).f121831A = jSONObject.optString("no_offer");
                ((C16176c) c16184k2).f121853i = jSONObject.optInt("cb_type");
                ((C16176c) c16184k2).f121856l = jSONObject.optLong("clct", 86400L);
                ((C16176c) c16184k2).f121855k = jSONObject.optLong("clcq", 300L);
                ((C16176c) c16184k2).f121836F = jSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100);
                ((C16176c) c16184k2).f121854j = jSONObject.optInt("cd_rate", 0);
                ((C16176c) c16184k2).f121858n = jSONObject.optInt("content", 1);
                ((C16176c) c16184k2).f121865u = jSONObject.optInt("impt", 0);
                ((C16176c) c16184k2).f121864t = jSONObject.optInt("icon_type", 1);
                ((C16176c) c16184k2).f121870z = jSONObject.optString("no_ads_url", "");
                ((C16176c) c16184k2).f121835E = jSONObject.optInt("playclosebtn_tm", -1);
                ((C16176c) c16184k2).f121834D = jSONObject.optInt("play_ctdown", 0);
                ((C16176c) c16184k2).f121857m = jSONObject.optInt("close_alert", 0);
                ((C16176c) c16184k2).f121866v = jSONObject.optInt("intershowlimit", 30);
                ((C16176c) c16184k2).f121837G = jSONObject.optInt("refreshFq", 60);
                ((C16176c) c16184k2).f121852h = jSONObject.optInt("closeBtn", 0);
                int iOptInt = jSONObject.optInt("tmorl", 1);
                if (iOptInt <= 2 && iOptInt > 0) {
                    i5 = iOptInt;
                }
                ((C16176c) c16184k2).f121840J = i5;
                ((C16176c) c16184k2).f121833C = jSONObject.optString("placementid", "");
                ((C16176c) c16184k2).f121868x = jSONObject.optInt("ltafemty", 10);
                ((C16176c) c16184k2).f121869y = jSONObject.optInt("ltorwc", 60);
                ((C16176c) c16184k2).f121843M = jSONObject.optString("vtag", "");
                return c16184k2;
            } catch (Exception e3) {
                e = e3;
                c16184k = c16184k2;
                e.printStackTrace();
                return c16184k;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m111420a() {
        return this.f121845a;
    }

    /* JADX INFO: renamed from: a */
    public final void m111421a(int i3) {
        this.f121851g = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m111422a(long j3) {
        this.f121861q = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m111423a(String str) {
        this.f121833C = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m111424a(List<Integer> list) {
        this.f121846b = list;
    }

    /* JADX INFO: renamed from: b */
    public final List<Integer> m111425b() {
        return this.f121846b;
    }

    /* JADX INFO: renamed from: b */
    public final void m111426b(int i3) {
        this.f121848d = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m111427b(String str) {
        this.f121841K = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m111428b(List<Integer> list) {
        this.f121847c = list;
    }

    /* JADX INFO: renamed from: c */
    public final List<Integer> m111429c() {
        return this.f121847c;
    }

    /* JADX INFO: renamed from: c */
    public final void m111430c(int i3) {
        this.f121849e = i3;
    }

    /* JADX INFO: renamed from: d */
    public final int m111431d() {
        return this.f121849e;
    }

    /* JADX INFO: renamed from: d */
    public final void m111432d(int i3) {
        this.f121850f = i3;
    }

    /* JADX INFO: renamed from: e */
    public final int m111433e() {
        return this.f121850f;
    }

    /* JADX INFO: renamed from: e */
    public final void m111434e(int i3) {
        this.f121854j = i3;
    }

    /* JADX INFO: renamed from: f */
    public final int m111435f() {
        return this.f121852h;
    }

    /* JADX INFO: renamed from: f */
    public final void m111436f(int i3) {
        this.f121858n = i3;
    }

    /* JADX INFO: renamed from: g */
    public final int m111437g() {
        return this.f121854j;
    }

    /* JADX INFO: renamed from: g */
    public final void m111438g(int i3) {
        this.f121859o = i3;
    }

    /* JADX INFO: renamed from: h */
    public final int m111439h() {
        return this.f121858n;
    }

    /* JADX INFO: renamed from: h */
    public final void m111440h(int i3) {
        this.f121862r = i3;
    }

    /* JADX INFO: renamed from: i */
    public final long m111441i() {
        return this.f121860p;
    }

    /* JADX INFO: renamed from: i */
    public final void m111442i(int i3) {
        this.f121865u = i3;
    }

    /* JADX INFO: renamed from: j */
    public final long m111443j() {
        return this.f121861q;
    }

    /* JADX INFO: renamed from: j */
    public final void m111444j(int i3) {
        this.f121868x = i3;
    }

    /* JADX INFO: renamed from: k */
    public final int m111445k() {
        return this.f121862r;
    }

    /* JADX INFO: renamed from: k */
    public final void m111446k(int i3) {
        this.f121869y = i3;
    }

    /* JADX INFO: renamed from: l */
    public final int m111447l() {
        return this.f121865u;
    }

    /* JADX INFO: renamed from: l */
    public final void m111448l(int i3) {
        this.f121836F = i3;
    }

    /* JADX INFO: renamed from: m */
    public final int m111449m() {
        return this.f121867w;
    }

    /* JADX INFO: renamed from: m */
    public final void m111450m(int i3) {
        this.f121837G = i3;
    }

    /* JADX INFO: renamed from: n */
    public final int m111451n() {
        return this.f121868x;
    }

    /* JADX INFO: renamed from: n */
    public final void m111452n(int i3) {
        this.f121839I = i3;
    }

    /* JADX INFO: renamed from: o */
    public final int m111453o() {
        return this.f121869y;
    }

    /* JADX INFO: renamed from: o */
    public final void m111454o(int i3) {
        this.f121844N = i3;
    }

    /* JADX INFO: renamed from: p */
    public final int m111455p() {
        return this.f121836F;
    }

    /* JADX INFO: renamed from: p */
    public final void m111456p(int i3) {
        this.f121832B = i3;
    }

    /* JADX INFO: renamed from: q */
    public final int m111457q() {
        return this.f121837G;
    }

    /* JADX INFO: renamed from: r */
    public final int m111458r() {
        return this.f121838H;
    }

    /* JADX INFO: renamed from: s */
    public final String m111459s() {
        return this.f121842L;
    }

    /* JADX INFO: renamed from: t */
    public final String m111460t() {
        return this.f121843M;
    }

    public String toString() {
        List<Integer> list = this.f121846b;
        String str = "";
        if (list != null && list.size() > 0) {
            Iterator<Integer> it = this.f121846b.iterator();
            while (it.hasNext()) {
                str = str + it.next() + StringUtils.COMMA;
            }
        }
        return "offset = " + this.f121832B + " unitId = " + this.f121841K + " fbPlacementId = " + this.f121863s + str;
    }

    /* JADX INFO: renamed from: u */
    public final int m111461u() {
        return this.f121844N;
    }

    /* JADX INFO: renamed from: v */
    public final int m111462v() {
        return this.f121851g;
    }

    /* JADX INFO: renamed from: w */
    public final int m111463w() {
        return this.f121832B;
    }

    /* JADX INFO: renamed from: x */
    public final JSONObject m111464x() {
        JSONObject jSONObject = new JSONObject();
        try {
            List<Integer> list = this.f121846b;
            if (list != null && list.size() > 0) {
                int size = list.size();
                JSONArray jSONArray = new JSONArray();
                for (int i3 = 0; i3 < size; i3++) {
                    jSONArray.put(list.get(i3));
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            List<Integer> list2 = this.f121847c;
            if (list2 != null && list2.size() > 0) {
                int size2 = list2.size();
                JSONArray jSONArray2 = new JSONArray();
                for (int i4 = 0; i4 < size2; i4++) {
                    jSONArray2.put(list2.get(i4));
                }
                jSONObject.put("ad_source_timeout", jSONArray2);
            }
            jSONObject.put("tpqn", this.f121839I);
            jSONObject.put("aqn", this.f121850f);
            jSONObject.put("acn", this.f121849e);
            jSONObject.put("wt", this.f121844N);
            jSONObject.put("current_time", this.f121860p);
            jSONObject.put("offset", this.f121832B);
            jSONObject.put("dlct", this.f121861q);
            jSONObject.put("autoplay", this.f121851g);
            jSONObject.put("dlnet", this.f121862r);
            jSONObject.put("no_offer", this.f121831A);
            jSONObject.put("cb_type", this.f121853i);
            jSONObject.put("clct", this.f121856l);
            jSONObject.put("clcq", this.f121855k);
            jSONObject.put(CampaignEx.JSON_KEY_READY_RATE, this.f121836F);
            jSONObject.put("content", this.f121858n);
            jSONObject.put("impt", this.f121865u);
            jSONObject.put("icon_type", this.f121864t);
            jSONObject.put("no_ads_url", this.f121870z);
            jSONObject.put("playclosebtn_tm", this.f121835E);
            jSONObject.put("play_ctdown", this.f121834D);
            jSONObject.put("close_alert", this.f121857m);
            jSONObject.put("closeBtn", this.f121852h);
            jSONObject.put("refreshFq", this.f121837G);
            jSONObject.put("countdown", this.f121859o);
            jSONObject.put("allowSkip", this.f121848d);
            jSONObject.put("tmorl", this.f121840J);
            jSONObject.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, this.f121841K);
            jSONObject.put("placementid", this.f121833C);
            jSONObject.put("ltafemty", this.f121868x);
            jSONObject.put("ltorwc", this.f121869y);
            jSONObject.put("vtag", this.f121843M);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }
}
