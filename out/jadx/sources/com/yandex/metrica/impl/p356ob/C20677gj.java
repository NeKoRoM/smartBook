package com.yandex.metrica.impl.p356ob;

import androidx.annotation.VisibleForTesting;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gj */
/* JADX INFO: loaded from: classes10.dex */
public final class C20677gj {

    /* JADX INFO: renamed from: a */
    private final C20722ia f147487a;

    public C20677gj() {
        this(new C20722ia());
    }

    @VisibleForTesting
    public C20677gj(@NotNull C20722ia c20722ia) {
        this.f147487a = c20722ia;
    }

    /* JADX INFO: renamed from: a */
    public final void m132188a(@NotNull C21082vj c21082vj, @NotNull JSONObject jSONObject) {
        C20782kg.g gVar = new C20782kg.g();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_collecting");
        if (jSONObjectOptJSONObject != null) {
            gVar.f147950b = jSONObjectOptJSONObject.optLong("first_delay_seconds", gVar.f147950b);
        }
        c21082vj.m133231a(this.f147487a.mo130023a(gVar));
    }
}
