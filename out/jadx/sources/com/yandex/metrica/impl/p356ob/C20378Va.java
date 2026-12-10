package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Va */
/* JADX INFO: loaded from: classes11.dex */
public class C20378Va implements InterfaceC20453Ya<C20222P3> {
    @Nullable
    /* JADX INFO: renamed from: a */
    private JSONObject m131476a(@Nullable C20222P3.a aVar) throws JSONException {
        if (aVar == null) {
            return null;
        }
        return new JSONObject().putOpt("clids", C21166ym.m133501e(aVar.m130935b())).putOpt("source", aVar.mo130228a().m130201a());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20453Ya
    @NonNull
    /* JADX INFO: renamed from: a */
    public JSONObject mo131350a(@Nullable C20222P3 c20222p3) {
        C20222P3 c20222p4 = c20222p3;
        JSONObject jSONObject = new JSONObject();
        if (c20222p4 != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<C20222P3.a> it = c20222p4.mo130108a().iterator();
                while (it.hasNext()) {
                    jSONArray.put(m131476a(it.next()));
                }
                jSONObject.putOpt("chosen", m131476a(c20222p4.m130934c())).putOpt("candidates", jSONArray);
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }
}
