package com.yandex.metrica.impl.p356ob;

import androidx.annotation.VisibleForTesting;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wj */
/* JADX INFO: loaded from: classes3.dex */
public final class C21109wj {

    /* JADX INFO: renamed from: a */
    private final C19979Fa f149163a;

    public C21109wj() {
        this(new C19979Fa());
    }

    @VisibleForTesting
    public C21109wj(@NotNull C19979Fa c19979Fa) {
        this.f149163a = c19979Fa;
    }

    /* JADX INFO: renamed from: a */
    public final void m133345a(@NotNull C21082vj c21082vj, @NotNull JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("startup_update");
        C20782kg.q qVar = new C20782kg.q();
        Integer it = C21166ym.m133492c(jSONObjectOptJSONObject, "interval_seconds");
        if (it != null) {
            Intrinsics.m151743i(it, "it");
            qVar.f148044b = it.intValue();
        }
        c21082vj.m133233a(this.f149163a.mo130023a(qVar));
    }
}
