package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.db */
/* JADX INFO: loaded from: classes3.dex */
public class C20588db implements InterfaceC20453Ya<C19883Be> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20453Ya
    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject mo131350a(@Nullable C19883Be c19883Be) {
        C19883Be c19883Be2 = c19883Be;
        JSONObject jSONObject = new JSONObject();
        if (c19883Be2 != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<C19883Be.a> it = c19883Be2.f144889b.iterator();
                while (it.hasNext()) {
                    C19883Be.a next = it.next();
                    jSONArray.put(next == null ? null : new JSONObject().putOpt("tracking_id", next.f144890a).put("additional_parameters", next.f144891b).put("source", next.f144892c.m130201a()));
                }
                JSONObject jSONObjectPut = jSONObject.put("candidates", jSONArray);
                C20133Le c20133Le = c19883Be2.f144888a;
                jSONObjectPut.put("chosen", new JSONObject().putOpt("tracking_id", c20133Le.f145596a).put("additional_parameters", c20133Le.f145597b).put("source", c20133Le.f145600e.m130201a()).put("auto_tracking_enabled", c20133Le.f145599d));
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }
}
