package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tn */
/* JADX INFO: loaded from: classes13.dex */
public final class C24482tn {

    /* JADX INFO: renamed from: a */
    public final C24508un f165794a;

    public C24482tn(C24317ne c24317ne, InterfaceC24586xn interfaceC24586xn, String str) {
        this.f165794a = new C24508un(c24317ne, interfaceC24586xn, new InterfaceC24534vn() { // from class: io.appmetrica.analytics.impl.gp
            @Override // io.appmetrica.analytics.impl.InterfaceC24534vn
            /* JADX INFO: renamed from: a */
            public final JSONObject mo145149a(JSONObject jSONObject, JSONObject jSONObject2) {
                return C24482tn.m145849a(jSONObject, jSONObject2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static final JSONObject m145849a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        Boolean bool = Boolean.FALSE;
        jSONObject3.put("first_event_done", JsonUtils.optBooleanOrNullable(jSONObject2, "first_event_done", JsonUtils.optBooleanOrNullable(jSONObject, "first_event_done", bool)));
        jSONObject3.put("init_event_done", JsonUtils.optBooleanOrNullable(jSONObject2, "init_event_done", JsonUtils.optBooleanOrNullable(jSONObject, "init_event_done", bool)));
        jSONObject3.put("report_request_id", AbstractC23995bb.m144920a(jSONObject2, "report_request_id", AbstractC23995bb.m144920a(jSONObject, "report_request_id", -1)));
        jSONObject3.put("global_number", JsonUtils.optLongOrDefault(jSONObject2, "global_number", JsonUtils.optLongOrDefault(jSONObject, "global_number", 0L)));
        jSONObject3.put("session_id", JsonUtils.optLongOrDefault(jSONObject2, "session_id", JsonUtils.optLongOrDefault(jSONObject, "session_id", -1L)));
        jSONObject3.put("referrer_handled", JsonUtils.optBooleanOrNullable(jSONObject2, "referrer_handled", JsonUtils.optBooleanOrNullable(jSONObject, "referrer_handled", bool)));
        jSONObject3.put("numbers_of_type", JsonUtils.optJsonObjectOrNullable(jSONObject2, "numbers_of_type", JsonUtils.optJsonObjectOrNull(jSONObject, "numbers_of_type")));
        jSONObject3.put("open_id", AbstractC23995bb.m144920a(jSONObject2, "open_id", AbstractC23995bb.m144920a(jSONObject, "open_id", 1)));
        jSONObject3.put("attribution_id", AbstractC23995bb.m144920a(jSONObject2, "attribution_id", AbstractC23995bb.m144920a(jSONObject, "attribution_id", 1)));
        jSONObject3.put("last_migration_api_level", AbstractC23995bb.m144920a(jSONObject2, "last_migration_api_level", AbstractC23995bb.m144920a(jSONObject, "last_migration_api_level", 0)));
        jSONObject3.put("external_attribution_window_start", JsonUtils.optLongOrDefault(jSONObject2, "external_attribution_window_start", JsonUtils.optLongOrDefault(jSONObject, "external_attribution_window_start", -1L)));
        return jSONObject3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m145850a() {
        return this.f165794a.m145906a().optInt("attribution_id", 1);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145851a(int i3) {
        C24508un c24508un = this.f165794a;
        c24508un.m145907a(c24508un.m145906a().put("attribution_id", i3));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145852a(long j3) {
        C24508un c24508un = this.f165794a;
        c24508un.m145907a(c24508un.m145906a().put("external_attribution_window_start", j3));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145853a(JSONObject jSONObject) {
        C24508un c24508un = this.f165794a;
        c24508un.m145907a(c24508un.m145906a().put("numbers_of_type", jSONObject));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m145854b() {
        return this.f165794a.m145906a().optInt("open_id", 1);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m145855b(int i3) {
        C24508un c24508un = this.f165794a;
        c24508un.m145907a(c24508un.m145906a().put("last_migration_api_level", i3));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m145856b(long j3) {
        C24508un c24508un = this.f165794a;
        c24508un.m145907a(c24508un.m145906a().put("global_number", j3));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m145857c(int i3) {
        C24508un c24508un = this.f165794a;
        c24508un.m145907a(c24508un.m145906a().put("open_id", i3));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m145858c(long j3) {
        C24508un c24508un = this.f165794a;
        c24508un.m145907a(c24508un.m145906a().put("session_id", j3));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m145859c() {
        return this.f165794a.m145906a().optBoolean("first_event_done", false);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m145860d() {
        return this.f165794a.m145906a().optBoolean("init_event_done", false);
    }
}
