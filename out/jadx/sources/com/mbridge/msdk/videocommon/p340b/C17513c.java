package com.mbridge.msdk.videocommon.p340b;

import android.text.TextUtils;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.b.c */
/* JADX INFO: loaded from: classes13.dex */
public final class C17513c {

    /* JADX INFO: renamed from: a */
    private String f127066a;

    /* JADX INFO: renamed from: b */
    private int f127067b;

    public C17513c(String str, int i3) {
        this.f127066a = str;
        this.f127067b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static C17513c m115747a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String strOptString = jSONObject.optString("name");
            int iOptInt = jSONObject.optInt("amount");
            jSONObject.optString("id");
            return new C17513c(strOptString, iOptInt);
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, C17513c> m115748a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                map.put(jSONObjectOptJSONObject.optString("id"), new C17513c(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optInt("amount")));
            }
            return map;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C17513c m115749b(String str) {
        C17513c c17513cM115750c = null;
        try {
            C17517a c17517aM115791b = C17518b.m115780a().m115791b();
            if (TextUtils.isEmpty(str)) {
                c17513cM115750c = m115750c();
            } else if (c17517aM115791b != null && c17517aM115791b.m115778j() != null) {
                c17513cM115750c = c17517aM115791b.m115778j().get(str);
            }
            return c17513cM115750c == null ? m115750c() : c17513cM115750c;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static C17513c m115750c() {
        return new C17513c("Virtual Item", 1);
    }

    /* JADX INFO: renamed from: a */
    public final String m115751a() {
        return this.f127066a;
    }

    /* JADX INFO: renamed from: a */
    public final void m115752a(int i3) {
        this.f127067b = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m115753a(String str) {
        this.f127066a = str;
    }

    /* JADX INFO: renamed from: b */
    public final int m115754b() {
        return this.f127067b;
    }

    public final String toString() {
        return "Reward{name='" + this.f127066a + "', amount=" + this.f127067b + '}';
    }
}
