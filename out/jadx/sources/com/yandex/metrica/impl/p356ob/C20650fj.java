package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fj */
/* JADX INFO: loaded from: classes7.dex */
public class C20650fj {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20668ga f147403a;

    public C20650fj() {
        this(new C20668ga());
    }

    @VisibleForTesting
    C20650fj(@NonNull C20668ga c20668ga) {
        this.f147403a = c20668ga;
    }

    /* JADX INFO: renamed from: a */
    void m132128a(@NonNull C21082vj c21082vj, @NonNull C21166ym.a aVar) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("diagnostics");
        if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("functionalities")) == null) {
            return;
        }
        C20403Wa c20403Wa = null;
        C20403Wa c20403Wa2 = null;
        C20403Wa c20403Wa3 = null;
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            try {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i3);
                String string = jSONObject.getString("tag");
                C20668ga c20668ga = this.f147403a;
                C20782kg.e eVar = new C20782kg.e();
                eVar.f147945b = jSONObject.getLong("expiration_timestamp");
                eVar.f147946c = jSONObject.optInt("interval", eVar.f147946c);
                C20403Wa c20403WaMo130023a = c20668ga.mo130023a(eVar);
                if ("activation".equals(string)) {
                    c20403Wa = c20403WaMo130023a;
                } else if ("clids_info".equals(string)) {
                    c20403Wa2 = c20403WaMo130023a;
                } else if ("preload_info".equals(string)) {
                    c20403Wa3 = c20403WaMo130023a;
                }
            } catch (Throwable unused) {
            }
        }
        c21082vj.m133236a(new C20428Xa(c20403Wa, c20403Wa2, c20403Wa3));
    }
}
