package com.yandex.metrica.impl.p356ob;

import androidx.annotation.VisibleForTesting;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hj */
/* JADX INFO: loaded from: classes10.dex */
public final class C20704hj {

    /* JADX INFO: renamed from: a */
    private final C20749ja f147567a;

    public C20704hj() {
        this(new C20749ja());
    }

    @VisibleForTesting
    public C20704hj(@NotNull C20749ja c20749ja) {
        this.f147567a = c20749ja;
    }

    /* JADX INFO: renamed from: a */
    public final void m132240a(@NotNull C21082vj c21082vj, @NotNull JSONObject jSONObject) {
        C20782kg.h hVar = new C20782kg.h();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("egress");
        if (jSONObjectOptJSONObject != null) {
            hVar.f147951b = jSONObjectOptJSONObject.optString("url", hVar.f147951b);
            hVar.f147952c = jSONObjectOptJSONObject.optInt("repeated_delay", hVar.f147952c);
            hVar.f147953d = jSONObjectOptJSONObject.optInt("random_delay_window", hVar.f147953d);
            hVar.f147954e = jSONObjectOptJSONObject.optBoolean("background_allowed", hVar.f147954e);
            hVar.f147955f = jSONObjectOptJSONObject.optBoolean("diagnostic_enabled", hVar.f147955f);
        }
        c21082vj.m133242a(this.f147567a.mo130023a(hVar));
    }
}
