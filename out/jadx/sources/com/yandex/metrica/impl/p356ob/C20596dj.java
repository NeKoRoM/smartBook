package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dj */
/* JADX INFO: loaded from: classes7.dex */
class C20596dj {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20477Z9 f147235a;

    public C20596dj() {
        this(new C20477Z9());
    }

    @VisibleForTesting
    C20596dj(@NonNull C20477Z9 c20477z9) {
        this.f147235a = c20477z9;
    }

    /* JADX INFO: renamed from: a */
    void m131982a(@NonNull C21082vj c21082vj, @NonNull JSONObject jSONObject) {
        C20477Z9 c20477z9 = this.f147235a;
        C20782kg.b bVar = new C20782kg.b();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("auto_inapp_collecting");
        if (jSONObjectOptJSONObject != null) {
            bVar.f147936b = jSONObjectOptJSONObject.optInt("send_frequency_seconds", bVar.f147936b);
            bVar.f147937c = jSONObjectOptJSONObject.optInt("first_collecting_inapp_max_age_seconds", bVar.f147937c);
        }
        c21082vj.m133239a(c20477z9.mo130023a(bVar));
    }
}
