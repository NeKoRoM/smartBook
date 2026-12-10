package com.mbridge.msdk.videocommon.p342d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.AbstractC16310a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.videocommon.p340b.C17512b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.d.c */
/* JADX INFO: loaded from: classes11.dex */
public final class C17519c {

    /* JADX INFO: renamed from: H */
    private static C16329g f127096H;

    /* JADX INFO: renamed from: a */
    public static String f127097a;

    /* JADX INFO: renamed from: F */
    private int f127103F;

    /* JADX INFO: renamed from: I */
    private int f127105I;

    /* JADX INFO: renamed from: W */
    private JSONArray f127119W;

    /* JADX INFO: renamed from: X */
    private JSONObject f127120X;

    /* JADX INFO: renamed from: b */
    private String f127121b;

    /* JADX INFO: renamed from: c */
    private String f127122c;

    /* JADX INFO: renamed from: d */
    private List<C17512b> f127123d;

    /* JADX INFO: renamed from: e */
    private long f127124e;

    /* JADX INFO: renamed from: u */
    private ArrayList<Integer> f127140u;

    /* JADX INFO: renamed from: f */
    private int f127125f = -1;

    /* JADX INFO: renamed from: g */
    private int f127126g = 0;

    /* JADX INFO: renamed from: h */
    private int f127127h = 0;

    /* JADX INFO: renamed from: i */
    private int f127128i = 1;

    /* JADX INFO: renamed from: j */
    private int f127129j = 1;

    /* JADX INFO: renamed from: k */
    private int f127130k = 1;

    /* JADX INFO: renamed from: l */
    private int f127131l = 1;

    /* JADX INFO: renamed from: m */
    private int f127132m = 5;

    /* JADX INFO: renamed from: n */
    private int f127133n = 1;

    /* JADX INFO: renamed from: o */
    private int f127134o = 3;

    /* JADX INFO: renamed from: p */
    private int f127135p = 80;

    /* JADX INFO: renamed from: q */
    private int f127136q = 100;

    /* JADX INFO: renamed from: r */
    private int f127137r = 0;

    /* JADX INFO: renamed from: s */
    private double f127138s = 1.0d;

    /* JADX INFO: renamed from: t */
    private int f127139t = -1;

    /* JADX INFO: renamed from: v */
    private int f127141v = 3;

    /* JADX INFO: renamed from: w */
    private int f127142w = 1;

    /* JADX INFO: renamed from: x */
    private int f127143x = 100;

    /* JADX INFO: renamed from: y */
    private int f127144y = 60;

    /* JADX INFO: renamed from: z */
    private int f127145z = 0;

    /* JADX INFO: renamed from: A */
    private int f127098A = 70;

    /* JADX INFO: renamed from: B */
    private int f127099B = 0;

    /* JADX INFO: renamed from: C */
    private int f127100C = -1;

    /* JADX INFO: renamed from: D */
    private int f127101D = -1;

    /* JADX INFO: renamed from: E */
    private int f127102E = -1;

    /* JADX INFO: renamed from: G */
    private int f127104G = 20;

    /* JADX INFO: renamed from: J */
    private int f127106J = 0;

    /* JADX INFO: renamed from: K */
    private int f127107K = 1;

    /* JADX INFO: renamed from: L */
    private String f127108L = "";

    /* JADX INFO: renamed from: M */
    private int f127109M = 1;

    /* JADX INFO: renamed from: N */
    private String f127110N = "";

    /* JADX INFO: renamed from: O */
    private int f127111O = 1;

    /* JADX INFO: renamed from: P */
    private String f127112P = "Virtual Item";

    /* JADX INFO: renamed from: Q */
    private String f127113Q = "";

    /* JADX INFO: renamed from: R */
    private String f127114R = "";

    /* JADX INFO: renamed from: S */
    private int f127115S = 0;

    /* JADX INFO: renamed from: T */
    private int f127116T = 1;

    /* JADX INFO: renamed from: U */
    private int f127117U = 60;

    /* JADX INFO: renamed from: V */
    private String f127118V = "";

    /* JADX INFO: renamed from: a */
    public static C17519c m115806a(JSONObject jSONObject) {
        C17519c c17519c = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            C17519c c17519c2 = new C17519c();
            try {
                c17519c2.f127123d = C17512b.m115744a(jSONObject.optJSONArray("adSourceList"));
                c17519c2.f127128i = jSONObject.optInt("callbackType");
                int iOptInt = jSONObject.optInt("aqn", 1);
                if (iOptInt <= 0) {
                    iOptInt = 1;
                }
                c17519c2.f127129j = iOptInt;
                int iOptInt2 = jSONObject.optInt("acn", 1);
                if (iOptInt2 < 0) {
                    iOptInt2 = 1;
                }
                c17519c2.f127130k = iOptInt2;
                c17519c2.f127131l = jSONObject.optInt("vcn", 5);
                c17519c2.f127132m = jSONObject.optInt("offset", 5);
                c17519c2.f127133n = jSONObject.optInt("dlnet", 1);
                c17519c2.f127105I = jSONObject.optInt("endscreen_type", 2);
                c17519c2.f127134o = jSONObject.optInt("tv_start", 3);
                c17519c2.f127135p = jSONObject.optInt("tv_end", 80);
                c17519c2.f127136q = jSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100);
                c17519c2.f127124e = jSONObject.optLong("current_time");
                c17519c2.f127145z = jSONObject.optInt("orientation", 0);
                c17519c2.f127099B = jSONObject.optInt("daily_play_cap", 0);
                c17519c2.f127100C = jSONObject.optInt("video_skip_time", -1);
                c17519c2.f127101D = jSONObject.optInt("video_skip_result", 2);
                c17519c2.f127102E = jSONObject.optInt("video_interactive_type", -1);
                c17519c2.f127103F = jSONObject.optInt("close_button_delay", 1);
                c17519c2.f127125f = jSONObject.optInt("playclosebtn_tm", -1);
                c17519c2.f127126g = jSONObject.optInt("play_ctdown", 0);
                c17519c2.f127127h = jSONObject.optInt("close_alert", 0);
                c17519c2.f127104G = jSONObject.optInt("rdrct", 20);
                c17519c2.f127139t = jSONObject.optInt("rfpv", -1);
                c17519c2.f127138s = jSONObject.optDouble("vdcmp", 1.0d);
                c17519c2.f127098A = jSONObject.optInt("load_global_timeout", 70);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("atl_type");
                ArrayList<Integer> arrayList = new ArrayList<>();
                try {
                    if (jSONArrayOptJSONArray != null) {
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                            arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i3)));
                        }
                    } else {
                        arrayList.add(4);
                        arrayList.add(6);
                    }
                    c17519c2.f127140u = arrayList;
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                c17519c2.f127141v = jSONObject.optInt("atl_dyt", 3);
                int iOptInt3 = jSONObject.optInt("tmorl", 1);
                if (iOptInt3 > 2 || iOptInt3 <= 0) {
                    iOptInt3 = 1;
                }
                c17519c2.f127142w = iOptInt3;
                c17519c2.f127122c = jSONObject.optString("placementid");
                c17519c2.f127143x = jSONObject.optInt("ltafemty", 10);
                c17519c2.f127144y = jSONObject.optInt("ltorwc", 60);
                c17519c2.m115808d(jSONObject.optString("ab_id"));
                c17519c2.f127114R = jSONObject.optString("rid", "");
                c17519c2.f127106J = jSONObject.optInt(RewardPlus.AMOUNT_MAX, 0);
                c17519c2.f127107K = jSONObject.optInt(RewardPlus.CALLBACK_RULE, 1);
                c17519c2.f127108L = jSONObject.optString(RewardPlus.VIRTUAL_CURRENCY, "");
                c17519c2.m115810y(jSONObject.optInt("amount", 1));
                c17519c2.f127110N = jSONObject.optString("icon", "");
                c17519c2.f127111O = jSONObject.optInt(RewardPlus.CURRENCY_ID, 1);
                c17519c2.m115809e(jSONObject.optString("name", "Virtual Item"));
                c17519c2.f127116T = jSONObject.optInt("video_error_rule", 1);
                c17519c2.f127117U = jSONObject.optInt("loadtmo", 60);
                c17519c2.f127118V = jSONObject.optString("vtag", "");
                c17519c2.f127119W = jSONObject.optJSONArray("local_cache_info");
                try {
                    String strOptString = jSONObject.optString(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY);
                    if (!TextUtils.isEmpty(strOptString)) {
                        String strM113184a = C16528z.m113184a(strOptString);
                        if (!TextUtils.isEmpty(strM113184a)) {
                            c17519c2.f127120X = new JSONObject(strM113184a);
                        }
                    }
                } catch (Exception unused) {
                }
                return c17519c2;
            } catch (Exception e4) {
                e = e4;
                c17519c = c17519c2;
                e.printStackTrace();
                return c17519c;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C17519c m115807c(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (f127096H == null) {
            f127096H = C16329g.m112189a(C16315c.m112030m().m111984c());
        }
        C17519c c17519c = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("vtag", "");
                String strOptString2 = jSONObject.optString("rid", "");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unitSetting");
                if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                    return null;
                }
                String strOptString3 = jSONObjectOptJSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
                if (TextUtils.isEmpty(strOptString3)) {
                    return null;
                }
                C17519c c17519c2 = new C17519c();
                try {
                    c17519c2.f127118V = strOptString;
                    c17519c2.f127114R = strOptString2;
                    List<C17512b> listM115744a = C17512b.m115744a(jSONObjectOptJSONObject.optJSONArray("adSourceList"));
                    c17519c2.f127121b = strOptString3;
                    c17519c2.f127123d = listM115744a;
                    c17519c2.f127128i = jSONObjectOptJSONObject.optInt("callbackType");
                    int iOptInt = jSONObjectOptJSONObject.optInt("aqn", 1);
                    if (iOptInt <= 0) {
                        iOptInt = 1;
                    }
                    c17519c2.f127129j = iOptInt;
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("acn", 1);
                    if (iOptInt2 < 0) {
                        iOptInt2 = 1;
                    }
                    c17519c2.f127130k = iOptInt2;
                    c17519c2.f127131l = jSONObjectOptJSONObject.optInt("vcn", 5);
                    c17519c2.f127132m = jSONObjectOptJSONObject.optInt("offset", 5);
                    c17519c2.f127133n = jSONObjectOptJSONObject.optInt("dlnet", 1);
                    c17519c2.f127105I = jSONObjectOptJSONObject.optInt("endscreen_type", 2);
                    c17519c2.f127134o = jSONObjectOptJSONObject.optInt("tv_start", 3);
                    c17519c2.f127135p = jSONObjectOptJSONObject.optInt("tv_end", 80);
                    c17519c2.f127136q = jSONObjectOptJSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100);
                    c17519c2.f127137r = jSONObjectOptJSONObject.optInt("cd_rate", 0);
                    c17519c2.f127124e = jSONObject.optLong("current_time");
                    c17519c2.f127145z = jSONObjectOptJSONObject.optInt("orientation", 0);
                    c17519c2.f127099B = jSONObjectOptJSONObject.optInt("daily_play_cap", 0);
                    c17519c2.f127100C = jSONObjectOptJSONObject.optInt("video_skip_time", -1);
                    c17519c2.f127101D = jSONObjectOptJSONObject.optInt("video_skip_result", 2);
                    c17519c2.f127102E = jSONObjectOptJSONObject.optInt("video_interactive_type", -1);
                    c17519c2.f127103F = jSONObjectOptJSONObject.optInt("close_button_delay", 1);
                    c17519c2.f127125f = jSONObjectOptJSONObject.optInt("playclosebtn_tm", -1);
                    c17519c2.f127126g = jSONObjectOptJSONObject.optInt("play_ctdown", 0);
                    c17519c2.f127127h = jSONObjectOptJSONObject.optInt("close_alert", 0);
                    c17519c2.f127104G = jSONObjectOptJSONObject.optInt("rdrct", 20);
                    c17519c2.f127098A = jSONObjectOptJSONObject.optInt("load_global_timeout", 70);
                    c17519c2.f127139t = jSONObjectOptJSONObject.optInt("rfpv", -1);
                    c17519c2.f127138s = jSONObjectOptJSONObject.optDouble("vdcmp", 1.0d);
                    f127097a = jSONObjectOptJSONObject.optString("atzu");
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("atl_type");
                    ArrayList<Integer> arrayList = new ArrayList<>();
                    try {
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i3)));
                            }
                        } else {
                            arrayList.add(4);
                            arrayList.add(6);
                        }
                        c17519c2.f127140u = arrayList;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("atl_dyt", 0);
                    c17519c2.f127141v = iOptInt3 > 0 ? iOptInt3 : 3;
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("tmorl", 1);
                    if (iOptInt4 > 2 || iOptInt4 <= 0) {
                        iOptInt4 = 1;
                    }
                    c17519c2.f127142w = iOptInt4;
                    c17519c2.f127122c = jSONObjectOptJSONObject.optString("placementid");
                    c17519c2.f127143x = jSONObjectOptJSONObject.optInt("ltafemty", 10);
                    c17519c2.f127144y = jSONObjectOptJSONObject.optInt("ltorwc", 60);
                    c17519c2.m115808d(jSONObjectOptJSONObject.optString("ab_id"));
                    c17519c2.f127106J = jSONObjectOptJSONObject.optInt(RewardPlus.AMOUNT_MAX, 0);
                    c17519c2.f127107K = jSONObjectOptJSONObject.optInt(RewardPlus.CALLBACK_RULE, 1);
                    c17519c2.f127108L = jSONObjectOptJSONObject.optString(RewardPlus.VIRTUAL_CURRENCY, "");
                    c17519c2.m115810y(jSONObjectOptJSONObject.optInt("amount", 1));
                    c17519c2.f127110N = jSONObjectOptJSONObject.optString("icon", "");
                    c17519c2.f127111O = jSONObjectOptJSONObject.optInt(RewardPlus.CURRENCY_ID, 1);
                    c17519c2.m115809e(jSONObjectOptJSONObject.optString("name", "Virtual Item"));
                    c17519c2.f127116T = jSONObjectOptJSONObject.optInt("video_error_rule", 1);
                    c17519c2.f127117U = jSONObjectOptJSONObject.optInt("loadtmo", 60);
                    c17519c2.f127119W = jSONObjectOptJSONObject.optJSONArray("local_cache_info");
                    try {
                        String strOptString4 = jSONObjectOptJSONObject.optString(MBridgeCommon.SettingConfig.KEY_SETTING_CONFIG_RETRY_STRATEGY);
                        if (!TextUtils.isEmpty(strOptString4)) {
                            String strM113184a = C16528z.m113184a(strOptString4);
                            if (!TextUtils.isEmpty(strM113184a)) {
                                c17519c2.f127120X = new JSONObject(strM113184a);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    return c17519c2;
                } catch (Exception e4) {
                    e = e4;
                    c17519c = c17519c2;
                }
            } catch (Exception e5) {
                e = e5;
            }
            e.printStackTrace();
        }
        return c17519c;
    }

    /* JADX INFO: renamed from: d */
    private void m115808d(String str) {
        this.f127113Q = str;
        AbstractC16310a.f122711b.put(this.f127121b, str);
    }

    /* JADX INFO: renamed from: e */
    private void m115809e(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f127112P = this.f127108L;
        } else {
            this.f127112P = str;
        }
    }

    /* JADX INFO: renamed from: y */
    private void m115810y(int i3) {
        if (i3 <= 0) {
            this.f127109M = 1;
        } else {
            this.f127109M = i3;
        }
    }

    /* JADX INFO: renamed from: A */
    public final int m115811A() {
        return this.f127141v;
    }

    /* JADX INFO: renamed from: B */
    public final Queue<Integer> m115812B() {
        LinkedList linkedList;
        Exception e3;
        try {
            List<C17512b> list = this.f127123d;
            if (list == null || list.size() <= 0) {
                return null;
            }
            linkedList = new LinkedList();
            for (int i3 = 0; i3 < this.f127123d.size(); i3++) {
                try {
                    linkedList.add(Integer.valueOf(this.f127123d.get(i3).m115746b()));
                } catch (Exception e4) {
                    e3 = e4;
                    e3.printStackTrace();
                }
            }
            return linkedList;
        } catch (Exception e5) {
            linkedList = null;
            e3 = e5;
        }
        e3.printStackTrace();
        return linkedList;
    }

    /* JADX INFO: renamed from: C */
    public final int m115813C() {
        return this.f127116T;
    }

    /* JADX INFO: renamed from: D */
    public final int m115814D() {
        return this.f127117U;
    }

    /* JADX INFO: renamed from: E */
    public final JSONObject m115815E() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, this.f127121b);
            jSONObject.put("callbackType", this.f127128i);
            List<C17512b> list = this.f127123d;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (C17512b c17512b : this.f127123d) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", c17512b.m115745a());
                    jSONObject2.put("timeout", c17512b.m115746b());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            jSONObject.put("aqn", this.f127129j);
            jSONObject.put("acn", this.f127130k);
            jSONObject.put("vcn", this.f127131l);
            jSONObject.put("offset", this.f127132m);
            jSONObject.put("dlnet", this.f127133n);
            jSONObject.put("tv_start", this.f127134o);
            jSONObject.put("tv_end", this.f127135p);
            jSONObject.put(CampaignEx.JSON_KEY_READY_RATE, this.f127136q);
            jSONObject.put("endscreen_type", this.f127105I);
            jSONObject.put("daily_play_cap", this.f127099B);
            jSONObject.put("video_skip_time", this.f127100C);
            jSONObject.put("video_skip_result", this.f127101D);
            jSONObject.put("video_interactive_type", this.f127102E);
            jSONObject.put("orientation", this.f127145z);
            jSONObject.put("close_button_delay", this.f127103F);
            jSONObject.put("playclosebtn_tm", this.f127125f);
            jSONObject.put("play_ctdown", this.f127126g);
            jSONObject.put("close_alert", this.f127127h);
            jSONObject.put("rfpv", this.f127139t);
            jSONObject.put("vdcmp", this.f127138s);
            JSONArray jSONArray2 = new JSONArray();
            ArrayList<Integer> arrayList = this.f127140u;
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    Iterator<Integer> it = this.f127140u.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put(it.next());
                    }
                }
                jSONObject.put("atl_type", jSONArray2);
            }
            jSONObject.put("atl_dyt", this.f127141v);
            jSONObject.put("tmorl", this.f127142w);
            jSONObject.put("placementid", this.f127122c);
            jSONObject.put("ltafemty", this.f127143x);
            jSONObject.put("ltorwc", this.f127144y);
            jSONObject.put(RewardPlus.AMOUNT_MAX, this.f127106J);
            jSONObject.put(RewardPlus.CALLBACK_RULE, this.f127107K);
            jSONObject.put(RewardPlus.VIRTUAL_CURRENCY, this.f127108L);
            jSONObject.put("amount", this.f127109M);
            jSONObject.put("icon", this.f127110N);
            jSONObject.put(RewardPlus.CURRENCY_ID, this.f127111O);
            jSONObject.put("name", this.f127112P);
            jSONObject.put("isDefault", this.f127115S);
            jSONObject.put("video_error_rule", this.f127116T);
            jSONObject.put("loadtmo", this.f127117U);
            jSONObject.put("vtag", this.f127118V);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: F */
    public final int m115816F() {
        return this.f127098A;
    }

    /* JADX INFO: renamed from: G */
    public final JSONArray m115817G() {
        return this.f127119W;
    }

    /* JADX INFO: renamed from: a */
    public final int m115818a() {
        return this.f127143x;
    }

    /* JADX INFO: renamed from: a */
    public final void m115819a(int i3) {
        this.f127145z = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m115820a(String str) {
        this.f127121b = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m115821a(ArrayList<Integer> arrayList) {
        this.f127140u = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m115822a(List<C17512b> list) {
        this.f127123d = list;
    }

    /* JADX INFO: renamed from: b */
    public final int m115823b() {
        return this.f127144y;
    }

    /* JADX INFO: renamed from: b */
    public final void m115824b(int i3) {
        this.f127099B = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m115825b(String str) {
        this.f127122c = str;
    }

    /* JADX INFO: renamed from: c */
    public final int m115826c() {
        return this.f127145z;
    }

    /* JADX INFO: renamed from: c */
    public final void m115827c(int i3) {
        this.f127100C = i3;
    }

    /* JADX INFO: renamed from: d */
    public final int m115828d() {
        return this.f127099B;
    }

    /* JADX INFO: renamed from: d */
    public final void m115829d(int i3) {
        this.f127101D = i3;
    }

    /* JADX INFO: renamed from: e */
    public final int m115830e() {
        return this.f127100C;
    }

    /* JADX INFO: renamed from: e */
    public final void m115831e(int i3) {
        this.f127102E = i3;
    }

    /* JADX INFO: renamed from: f */
    public final int m115832f() {
        return this.f127101D;
    }

    /* JADX INFO: renamed from: f */
    public final void m115833f(int i3) {
        this.f127103F = i3;
    }

    /* JADX INFO: renamed from: g */
    public final int m115834g() {
        return this.f127102E;
    }

    /* JADX INFO: renamed from: g */
    public final void m115835g(int i3) {
        this.f127105I = i3;
    }

    /* JADX INFO: renamed from: h */
    public final int m115836h() {
        return this.f127125f;
    }

    /* JADX INFO: renamed from: h */
    public final void m115837h(int i3) {
        this.f127134o = i3;
    }

    /* JADX INFO: renamed from: i */
    public final int m115838i() {
        return this.f127127h;
    }

    /* JADX INFO: renamed from: i */
    public final void m115839i(int i3) {
        this.f127135p = i3;
    }

    /* JADX INFO: renamed from: j */
    public final String m115840j() {
        return this.f127118V;
    }

    /* JADX INFO: renamed from: j */
    public final void m115841j(int i3) {
        this.f127136q = i3;
    }

    /* JADX INFO: renamed from: k */
    public final String m115842k() {
        return this.f127113Q;
    }

    /* JADX INFO: renamed from: k */
    public final void m115843k(int i3) {
        this.f127137r = i3;
    }

    /* JADX INFO: renamed from: l */
    public final String m115844l() {
        return this.f127114R;
    }

    /* JADX INFO: renamed from: l */
    public final void m115845l(int i3) {
        this.f127129j = i3;
    }

    /* JADX INFO: renamed from: m */
    public final int m115846m() {
        return this.f127109M;
    }

    /* JADX INFO: renamed from: m */
    public final void m115847m(int i3) {
        this.f127130k = i3;
    }

    /* JADX INFO: renamed from: n */
    public final String m115848n() {
        return this.f127112P;
    }

    /* JADX INFO: renamed from: n */
    public final void m115849n(int i3) {
        this.f127131l = i3;
    }

    /* JADX INFO: renamed from: o */
    public final int m115850o() {
        return this.f127104G;
    }

    /* JADX INFO: renamed from: o */
    public final void m115851o(int i3) {
        this.f127132m = i3;
    }

    /* JADX INFO: renamed from: p */
    public final int m115852p() {
        return this.f127103F;
    }

    /* JADX INFO: renamed from: p */
    public final void m115853p(int i3) {
        this.f127133n = i3;
    }

    /* JADX INFO: renamed from: q */
    public final int m115854q() {
        return this.f127105I;
    }

    /* JADX INFO: renamed from: q */
    public final void m115855q(int i3) {
        this.f127128i = i3;
    }

    /* JADX INFO: renamed from: r */
    public final int m115856r() {
        return this.f127136q;
    }

    /* JADX INFO: renamed from: r */
    public final void m115857r(int i3) {
        this.f127142w = i3;
    }

    /* JADX INFO: renamed from: s */
    public final int m115858s() {
        return this.f127137r;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m115859s(int i3) {
        ArrayList<Integer> arrayList = this.f127140u;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return this.f127140u.contains(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: t */
    public final int m115860t() {
        return this.f127129j;
    }

    /* JADX INFO: renamed from: t */
    public final void m115861t(int i3) {
        this.f127141v = i3;
    }

    /* JADX INFO: renamed from: u */
    public final int m115862u() {
        return this.f127130k;
    }

    /* JADX INFO: renamed from: u */
    public final void m115863u(int i3) {
        this.f127115S = i3;
    }

    /* JADX INFO: renamed from: v */
    public final int m115864v() {
        return this.f127132m;
    }

    /* JADX INFO: renamed from: v */
    public final void m115865v(int i3) {
        this.f127116T = i3;
    }

    /* JADX INFO: renamed from: w */
    public final int m115866w() {
        return this.f127133n;
    }

    /* JADX INFO: renamed from: w */
    public final void m115867w(int i3) {
        this.f127117U = i3;
    }

    /* JADX INFO: renamed from: x */
    public final long m115868x() {
        return this.f127124e;
    }

    /* JADX INFO: renamed from: x */
    public final void m115869x(int i3) {
        this.f127098A = i3;
    }

    /* JADX INFO: renamed from: y */
    public final int m115870y() {
        return this.f127142w;
    }

    /* JADX INFO: renamed from: z */
    public final String m115871z() {
        return this.f127122c;
    }
}
