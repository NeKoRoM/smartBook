package com.bytedance.adsdk.YFl;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AlY implements InterfaceC5829wN {
    @Override // com.bytedance.adsdk.YFl.InterfaceC5829wN
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public Boolean YFl(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return Boolean.FALSE;
        }
        try {
            Double.parseDouble(String.valueOf(objArr[0]));
            return Boolean.TRUE;
        } catch (NumberFormatException unused) {
            return Boolean.FALSE;
        }
    }
}
