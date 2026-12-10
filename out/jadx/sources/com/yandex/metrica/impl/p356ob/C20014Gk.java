package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gk */
/* JADX INFO: loaded from: classes12.dex */
public class C20014Gk implements InterfaceC20706hl {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20706hl
    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject mo130381a(@NonNull Object obj) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cxts", obj);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
