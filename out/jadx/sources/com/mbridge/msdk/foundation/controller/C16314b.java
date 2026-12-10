package com.mbridge.msdk.foundation.controller;

import android.util.Log;
import com.mbridge.msdk.foundation.p248b.C16307d;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.b */
/* JADX INFO: loaded from: classes9.dex */
public final class C16314b {

    /* JADX INFO: renamed from: a */
    private HashMap<String, C16307d> f122744a;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.b$a */
    /* JADX INFO: loaded from: classes2.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        static C16314b f122745a = new C16314b();
    }

    private C16314b() {
        this.f122744a = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public static C16314b m112028a() {
        return a.f122745a;
    }

    /* JADX INFO: renamed from: a */
    public final C16307d m112029a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        Exception e3;
        if (this.f122744a == null) {
            this.f122744a = new HashMap<>();
        }
        if (this.f122744a.containsKey(str)) {
            return this.f122744a.get(str);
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
        if (this.f122744a == null) {
            this.f122744a = new HashMap<>();
        }
        if (this.f122744a.containsKey(str)) {
            return this.f122744a.get(str);
        }
        C16307d c16307d = new C16307d(str, jSONArray);
        this.f122744a.put(str, c16307d);
        return c16307d;
    }
}
