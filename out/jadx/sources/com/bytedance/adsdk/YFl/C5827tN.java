package com.bytedance.adsdk.YFl;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.tN */
/* JADX INFO: loaded from: classes7.dex */
public class C5827tN implements InterfaceC5829wN {
    @Override // com.bytedance.adsdk.YFl.InterfaceC5829wN
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public String YFl(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length != 3) {
            return null;
        }
        String strValueOf = String.valueOf(objArr[0]);
        if (TextUtils.isEmpty(strValueOf)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strValueOf);
            String strValueOf2 = String.valueOf(objArr[1]);
            if (TextUtils.isEmpty(strValueOf2)) {
                return null;
            }
            return jSONObject2.optString(strValueOf2, String.valueOf(objArr[2]));
        } catch (JSONException unused) {
            return null;
        }
    }
}
