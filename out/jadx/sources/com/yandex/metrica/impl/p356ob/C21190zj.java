package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zj */
/* JADX INFO: loaded from: classes10.dex */
public class C21190zj {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20104Ka f149397a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19863Aj f149398b;

    public C21190zj() {
        this(new C20104Ka(), new C19863Aj());
    }

    @VisibleForTesting
    C21190zj(@NonNull C20104Ka c20104Ka, @NonNull C19863Aj c19863Aj) {
        this.f149397a = c20104Ka;
        this.f149398b = c19863Aj;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public void m133539a(@NonNull C21082vj c21082vj, @NonNull JSONObject jSONObject) {
        C20104Ka c20104Ka = this.f149397a;
        C20782kg.v vVar = new C20782kg.v();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ui_parsing");
        if (jSONObjectOptJSONObject != null) {
            vVar.f148066b = jSONObjectOptJSONObject.optInt("too_long_text_bound", vVar.f148066b);
            vVar.f148067c = jSONObjectOptJSONObject.optInt("truncated_text_bound", vVar.f148067c);
            vVar.f148068d = jSONObjectOptJSONObject.optInt("max_visited_children_in_level", vVar.f148068d);
            vVar.f148069e = C21166ym.m133463a(C21166ym.m133496d(jSONObjectOptJSONObject, "after_create_timeout"), TimeUnit.SECONDS, vVar.f148069e);
            vVar.f148070f = jSONObjectOptJSONObject.optBoolean("relative_text_size_calculation", vVar.f148070f);
            vVar.f148071g = jSONObjectOptJSONObject.optBoolean("error_reporting", vVar.f148071g);
            vVar.f148072h = jSONObjectOptJSONObject.optBoolean("parsing_allowed_by_default", vVar.f148072h);
            vVar.f148073i = this.f149398b.m130044a(jSONObjectOptJSONObject.optJSONArray("filters"));
        }
        c21082vj.m133237a(c20104Ka.mo130023a(vVar));
    }
}
