package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pl */
/* JADX INFO: loaded from: classes11.dex */
public class C20240Pl implements InterfaceC20787kl {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20787kl
    /* JADX INFO: renamed from: a */
    public void mo130804a(@NonNull JSONObject jSONObject, @NonNull Object obj, @NonNull String str) {
        try {
            jSONObject.getJSONArray("ssh").getJSONObject(0).put(str, obj);
        } catch (Throwable unused) {
        }
    }
}
