package com.mbridge.msdk.videocommon.p342d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.d.a */
/* JADX INFO: loaded from: classes13.dex */
public class C17517a {

    /* JADX INFO: renamed from: a */
    private Map<String, Integer> f127076a;

    /* JADX INFO: renamed from: b */
    private Map<String, C17513c> f127077b;

    /* JADX INFO: renamed from: c */
    private long f127078c;

    /* JADX INFO: renamed from: d */
    private long f127079d;

    /* JADX INFO: renamed from: e */
    private long f127080e;

    /* JADX INFO: renamed from: f */
    private long f127081f;

    /* JADX INFO: renamed from: g */
    private long f127082g;

    /* JADX INFO: renamed from: h */
    private long f127083h;

    /* JADX INFO: renamed from: j */
    private String f127085j;

    /* JADX INFO: renamed from: i */
    private int f127084i = 0;

    /* JADX INFO: renamed from: k */
    private String f127086k = "";

    /* JADX INFO: renamed from: l */
    private String f127087l = "";

    /* JADX INFO: renamed from: a */
    public static C17517a m115760a(String str) {
        C17517a c17517a = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                C17517a c17517a2 = new C17517a();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("caplist");
                    c17517a2.f127085j = jSONObject.optString("ab_id", "");
                    c17517a2.f127087l = jSONObject.optString("rid", "");
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                        HashMap map = new HashMap();
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys != null && itKeys.hasNext()) {
                            String next = itKeys.next();
                            int iOptInt = jSONObjectOptJSONObject.optInt(next, 1000);
                            if (!TextUtils.isEmpty(next)) {
                                if (TextUtils.isEmpty(next) || iOptInt != 0) {
                                    map.put(next, Integer.valueOf(iOptInt));
                                } else {
                                    map.put(next, 1000);
                                }
                            }
                        }
                        c17517a2.f127076a = map;
                    }
                    c17517a2.f127077b = C17513c.m115748a(jSONObject.optJSONArray("reward"));
                    c17517a2.f127078c = jSONObject.optLong("getpf", 43200L);
                    c17517a2.f127079d = jSONObject.optLong("ruct", 5400L);
                    c17517a2.f127080e = jSONObject.optLong(CampaignEx.JSON_KEY_PLCT, 3600L);
                    c17517a2.f127081f = jSONObject.optLong("dlct", 3600L);
                    c17517a2.f127082g = jSONObject.optLong("vcct", 5L);
                    c17517a2.f127083h = jSONObject.optLong("current_time");
                    c17517a2.f127086k = jSONObject.optString("vtag", "");
                    return c17517a2;
                } catch (Exception e3) {
                    e = e3;
                    c17517a = c17517a2;
                    e.printStackTrace();
                    return c17517a;
                }
            } catch (Exception e4) {
                e = e4;
            }
        }
        return c17517a;
    }

    /* JADX INFO: renamed from: a */
    public final String m115761a() {
        return this.f127086k;
    }

    /* JADX INFO: renamed from: a */
    public final void m115762a(int i3) {
        this.f127084i = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m115763a(long j3) {
        this.f127078c = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m115764a(Map<String, Integer> map) {
        this.f127076a = map;
    }

    /* JADX INFO: renamed from: b */
    public final String m115765b() {
        return this.f127085j;
    }

    /* JADX INFO: renamed from: b */
    public final void m115766b(long j3) {
        this.f127079d = j3;
    }

    /* JADX INFO: renamed from: b */
    public final void m115767b(Map<String, C17513c> map) {
        this.f127077b = map;
    }

    /* JADX INFO: renamed from: c */
    public final String m115768c() {
        return this.f127087l;
    }

    /* JADX INFO: renamed from: c */
    public final void m115769c(long j3) {
        this.f127080e = j3;
    }

    /* JADX INFO: renamed from: d */
    public final long m115770d() {
        return this.f127078c * 1000;
    }

    /* JADX INFO: renamed from: d */
    public final void m115771d(long j3) {
        this.f127081f = j3;
    }

    /* JADX INFO: renamed from: e */
    public final long m115772e() {
        return this.f127079d * 1000;
    }

    /* JADX INFO: renamed from: e */
    public final void m115773e(long j3) {
        this.f127082g = j3;
    }

    /* JADX INFO: renamed from: f */
    public final long m115774f() {
        return this.f127080e * 1000;
    }

    /* JADX INFO: renamed from: g */
    public final long m115775g() {
        return this.f127081f;
    }

    /* JADX INFO: renamed from: h */
    public final long m115776h() {
        return this.f127082g;
    }

    /* JADX INFO: renamed from: i */
    public final long m115777i() {
        return this.f127083h;
    }

    /* JADX INFO: renamed from: j */
    public final Map<String, C17513c> m115778j() {
        return this.f127077b;
    }

    /* JADX INFO: renamed from: k */
    public final JSONObject m115779k() {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, Integer> map = this.f127076a;
            if (map != null && map.size() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, Integer> entry : this.f127076a.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue().intValue());
                    }
                    jSONObject.put("caplist", jSONObject2);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            Map<String, C17513c> map2 = this.f127077b;
            if (map2 != null && map2.size() > 0) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, C17513c> entry2 : this.f127077b.entrySet()) {
                        JSONObject jSONObject3 = new JSONObject();
                        String key = entry2.getKey();
                        C17513c value = entry2.getValue();
                        if (value != null) {
                            jSONObject3.put("name", value.m115751a());
                            jSONObject3.put("amount", value.m115754b());
                            jSONObject3.put("id", key);
                        }
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject.put("reward", jSONArray);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            jSONObject.put("getpf", this.f127078c);
            jSONObject.put("ruct", this.f127079d);
            jSONObject.put(CampaignEx.JSON_KEY_PLCT, this.f127080e);
            jSONObject.put("dlct", this.f127081f);
            jSONObject.put("vcct", this.f127082g);
            jSONObject.put("current_time", this.f127083h);
            jSONObject.put("vtag", this.f127086k);
            jSONObject.put("isDefault", this.f127084i);
            return jSONObject;
        } catch (Exception e5) {
            e5.printStackTrace();
            return jSONObject;
        }
    }
}
