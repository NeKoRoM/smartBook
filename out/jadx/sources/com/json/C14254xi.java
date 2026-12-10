package com.json;

import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.xi */
/* JADX INFO: loaded from: classes5.dex */
public class C14254xi {

    /* JADX INFO: renamed from: a */
    static String f104603a = "ManRewInst_";

    /* JADX INFO: renamed from: a */
    public static String m98944a() {
        return String.valueOf(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public static String m98945a(C13802mi c13802mi) {
        C13947qf.e eVar;
        if (c13802mi.m96970i()) {
            eVar = C13947qf.e.Banner;
        } else {
            eVar = c13802mi.m96975n() ? C13947qf.e.RewardedVideo : C13947qf.e.Interstitial;
        }
        return eVar.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m98946a(JSONObject jSONObject) {
        if (!jSONObject.optBoolean("rewarded")) {
            return jSONObject.optString("name");
        }
        return f104603a + jSONObject.optString("name");
    }

    /* JADX INFO: renamed from: b */
    public static String m98947b() {
        return UUID.randomUUID().toString();
    }
}
