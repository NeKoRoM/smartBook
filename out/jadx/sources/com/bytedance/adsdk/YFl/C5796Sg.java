package com.bytedance.adsdk.YFl;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg */
/* JADX INFO: loaded from: classes13.dex */
public class C5796Sg implements InterfaceC5829wN {
    @Override // com.bytedance.adsdk.YFl.InterfaceC5829wN
    public Object YFl(JSONObject jSONObject, Object[] objArr) {
        if (objArr != null && objArr.length > 0) {
            for (Object obj : objArr) {
                String strValueOf = String.valueOf(obj);
                if (!TextUtils.isEmpty(strValueOf) && !TextUtils.equals(strValueOf, "null")) {
                    return strValueOf;
                }
            }
        }
        return null;
    }
}
