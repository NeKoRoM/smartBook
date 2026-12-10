package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yj */
/* JADX INFO: loaded from: classes3.dex */
public class C21163yj {

    /* JADX INFO: renamed from: a */
    @NonNull
    private C20079Ja f149294a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C19863Aj f149295b;

    public C21163yj() {
        this(new C20079Ja(), new C19863Aj());
    }

    @VisibleForTesting
    C21163yj(@NonNull C20079Ja c20079Ja, @NonNull C19863Aj c19863Aj) {
        this.f149294a = c20079Ja;
        this.f149295b = c19863Aj;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20115Kl m133462a(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull C20782kg.u uVar) {
        C20079Ja c20079Ja = this.f149294a;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            uVar.f148050b = jSONObjectOptJSONObject.optBoolean("text_size_collecting", uVar.f148050b);
            uVar.f148051c = jSONObjectOptJSONObject.optBoolean("relative_text_size_collecting", uVar.f148051c);
            uVar.f148052d = jSONObjectOptJSONObject.optBoolean("text_visibility_collecting", uVar.f148052d);
            uVar.f148053e = jSONObjectOptJSONObject.optBoolean("text_style_collecting", uVar.f148053e);
            uVar.f148058j = jSONObjectOptJSONObject.optBoolean("info_collecting", uVar.f148058j);
            uVar.f148059k = jSONObjectOptJSONObject.optBoolean("non_content_view_collecting", uVar.f148059k);
            uVar.f148060l = jSONObjectOptJSONObject.optBoolean("text_length_collecting", uVar.f148060l);
            uVar.f148061m = jSONObjectOptJSONObject.optBoolean("view_hierarchical", uVar.f148061m);
            uVar.f148063o = jSONObjectOptJSONObject.optBoolean("ignore_filtered", uVar.f148063o);
            uVar.f148064p = jSONObjectOptJSONObject.optBoolean("web_view_urls_collecting", uVar.f148064p);
            uVar.f148054f = jSONObjectOptJSONObject.optInt("too_long_text_bound", uVar.f148054f);
            uVar.f148055g = jSONObjectOptJSONObject.optInt("truncated_text_bound", uVar.f148055g);
            uVar.f148056h = jSONObjectOptJSONObject.optInt("max_entities_count", uVar.f148056h);
            uVar.f148057i = jSONObjectOptJSONObject.optInt("max_full_content_length", uVar.f148057i);
            uVar.f148065q = jSONObjectOptJSONObject.optInt("web_view_url_limit", uVar.f148065q);
            uVar.f148062n = this.f149295b.m130044a(jSONObjectOptJSONObject.optJSONArray("filters"));
        }
        return c20079Ja.mo130023a(uVar);
    }
}
