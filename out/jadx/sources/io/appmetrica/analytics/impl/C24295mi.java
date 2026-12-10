package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.mi */
/* JADX INFO: loaded from: classes10.dex */
public final class C24295mi extends AbstractC24188ig {

    /* JADX INFO: renamed from: b */
    public final C23588Ke f165357b;

    public C24295mi(@NonNull C24123g5 c24123g5) {
        this(c24123g5, C24235ka.m145367h().m145385q());
    }

    public C24295mi(C24123g5 c24123g5, C23588Ke c23588Ke) {
        super(c24123g5);
        this.f165357b = c23588Ke;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        JSONObject jSONObjectOptJSONObject;
        try {
            jSONObjectOptJSONObject = new JSONObject(c23794t5.getValue()).optJSONObject("preloadInfo");
        } catch (Throwable unused) {
            jSONObjectOptJSONObject = null;
        }
        this.f165357b.m144381b(C23516He.m144220a(jSONObjectOptJSONObject));
        return false;
    }
}
