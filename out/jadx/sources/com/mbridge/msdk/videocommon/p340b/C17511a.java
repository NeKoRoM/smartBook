package com.mbridge.msdk.videocommon.p340b;

import com.json.C14170v8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.b.a */
/* JADX INFO: loaded from: classes10.dex */
public final class C17511a {

    /* JADX INFO: renamed from: a */
    private String f127061a;

    /* JADX INFO: renamed from: b */
    private String f127062b;

    private C17511a(String str, String str2) {
        this.f127061a = str;
        this.f127062b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C17511a m115743a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new C17511a(jSONObject.optString("appId"), jSONObject.optString(C14170v8.f103971j));
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }
}
