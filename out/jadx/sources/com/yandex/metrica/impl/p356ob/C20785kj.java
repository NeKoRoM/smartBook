package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kj */
/* JADX INFO: loaded from: classes.dex */
public class C20785kj {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20911pa f148103a;

    C20785kj() {
        this(new C20911pa());
    }

    @VisibleForTesting
    C20785kj(@NonNull C20911pa c20911pa) {
        this.f148103a = c20911pa;
    }

    /* JADX INFO: renamed from: a */
    void m132522a(@NonNull C21082vj c21082vj, @NonNull C21166ym.a aVar) {
        if (c21082vj.m133262e().f148671f) {
            C20782kg.j jVar = new C20782kg.j();
            JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("identity_light_collecting");
            if (jSONObjectOptJSONObject != null) {
                jVar.f147981b = jSONObjectOptJSONObject.optLong("min_interval_seconds", jVar.f147981b);
            }
            c21082vj.m133244a(this.f148103a.mo130023a(jVar));
        }
    }
}
