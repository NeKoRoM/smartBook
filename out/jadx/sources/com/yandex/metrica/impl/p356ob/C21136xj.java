package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.json.C13977r8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xj */
/* JADX INFO: loaded from: classes8.dex */
public class C21136xj {

    /* JADX INFO: renamed from: a */
    private static final C20782kg.t f149214a = new C20782kg.t();

    /* JADX INFO: renamed from: a */
    public C20386Vi m133390a(@NonNull C21166ym.a aVar, @NonNull String str) {
        C20386Vi.a aVar2;
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject(str);
        C20386Vi.a aVar3 = null;
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cell");
        if (jSONObjectOptJSONObject2 != null) {
            C20782kg.t tVar = f149214a;
            aVar2 = new C20386Vi.a(jSONObjectOptJSONObject2.optInt("refresh_event_count", tVar.f148048b), jSONObjectOptJSONObject2.optLong("refresh_period_seconds", tVar.f148049c));
        } else {
            aVar2 = null;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(C13977r8.f102826b);
        if (jSONObjectOptJSONObject3 != null) {
            C20782kg.t tVar2 = f149214a;
            aVar3 = new C20386Vi.a(jSONObjectOptJSONObject3.optInt("refresh_event_count", tVar2.f148048b), jSONObjectOptJSONObject3.optLong("refresh_period_seconds", tVar2.f148049c));
        }
        return new C20386Vi(aVar2, aVar3);
    }
}
