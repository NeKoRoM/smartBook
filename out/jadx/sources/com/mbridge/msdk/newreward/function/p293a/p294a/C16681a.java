package com.mbridge.msdk.newreward.function.p293a.p294a;

import android.util.Log;
import com.mbridge.msdk.newreward.function.p293a.C16683c;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.a.a.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C16681a {

    /* JADX INFO: renamed from: a */
    private HashMap<String, C16683c> f124460a;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.a.a.a$a */
    static class a {

        /* JADX INFO: renamed from: a */
        static C16681a f124461a = new C16681a();
    }

    private C16681a() {
        this.f124460a = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public static C16681a m113812a() {
        return a.f124461a;
    }

    /* JADX INFO: renamed from: a */
    public final C16683c m113813a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        Exception e3;
        if (this.f124460a == null) {
            this.f124460a = new HashMap<>();
        }
        if (this.f124460a.containsKey(str)) {
            return this.f124460a.get(str);
        }
        if (jSONArray == null) {
            try {
                jSONArray2 = new JSONArray();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("c_cb", 0);
                    jSONObject.put("t_disc", 0.95d);
                    jSONObject.put("u_disc", 0.95d);
                    jSONObject.put("max_ecppv_diff", 0);
                    jSONObject.put("max_cache_num", 20);
                    jSONObject.put("max_usage_limit", 10);
                    jSONObject.put("time_interval", 7200);
                    jSONArray2.put(jSONObject);
                } catch (Exception e4) {
                    e3 = e4;
                    Log.e("CandidateController", e3.getMessage());
                }
            } catch (Exception e5) {
                jSONArray2 = jSONArray;
                e3 = e5;
            }
            jSONArray = jSONArray2;
        }
        if (this.f124460a == null) {
            this.f124460a = new HashMap<>();
        }
        if (this.f124460a.containsKey(str)) {
            return this.f124460a.get(str);
        }
        C16683c c16683c = new C16683c(str, jSONArray);
        this.f124460a.put(str, c16683c);
        return c16683c;
    }
}
