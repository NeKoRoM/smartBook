package io.appmetrica.analytics.impl;

import android.util.Base64;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sn */
/* JADX INFO: loaded from: classes7.dex */
public final class C24456sn {

    /* JADX INFO: renamed from: a */
    public final C24508un f165723a;

    public C24456sn(C24395qe c24395qe, C23918Y9 c23918y9) {
        this.f165723a = new C24508un(c24395qe, c23918y9, new InterfaceC24534vn() { // from class: io.appmetrica.analytics.impl.fp
            @Override // io.appmetrica.analytics.impl.InterfaceC24534vn
            /* JADX INFO: renamed from: a */
            public final JSONObject mo145149a(JSONObject jSONObject, JSONObject jSONObject2) {
                return C24456sn.m145811a(jSONObject, jSONObject2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static final JSONObject m145811a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("device_id", JsonUtils.optStringOrNullable(jSONObject2, "device_id", JsonUtils.optStringOrNull(jSONObject, "device_id")));
        jSONObject3.put("device_id_hash", JsonUtils.optStringOrNullable(jSONObject2, "device_id_hash", JsonUtils.optStringOrNull(jSONObject, "device_id_hash")));
        jSONObject3.put("referrer", JsonUtils.optStringOrNullable(jSONObject2, "referrer", JsonUtils.optStringOrNull(jSONObject, "referrer")));
        jSONObject3.put("referrer_checked", JsonUtils.optBooleanOrNullable(jSONObject2, "referrer_checked", JsonUtils.optBooleanOrNullable(jSONObject, "referrer_checked", Boolean.FALSE)));
        jSONObject3.put("last_migration_api_level", AbstractC23995bb.m144920a(jSONObject2, "last_migration_api_level", AbstractC23995bb.m144920a(jSONObject, "last_migration_api_level", -1)));
        return jSONObject3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m145812a() {
        return JsonUtils.optStringOrNull(this.f165723a.m145906a(), "device_id_hash");
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145813a(C23445Ef c23445Ef) {
        try {
            C24508un c24508un = this.f165723a;
            c24508un.m145907a(c24508un.m145906a().put("referrer", c23445Ef != null ? new String(Base64.encode(c23445Ef.m144109a(), 0), Charsets.UTF_8) : null));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145814a(String str) {
        C24508un c24508un = this.f165723a;
        c24508un.m145907a(c24508un.m145906a().put("device_id", str));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    /* JADX INFO: renamed from: b */
    public final synchronized C23445Ef m145815b() {
        C23445Ef c23445Ef;
        String strOptStringOrNull = JsonUtils.optStringOrNull(this.f165723a.m145906a(), "referrer");
        if (strOptStringOrNull != null) {
            try {
                byte[] bArrDecode = Base64.decode(strOptStringOrNull.getBytes(Charsets.UTF_8), 0);
                if (bArrDecode == null || bArrDecode.length == 0) {
                    c23445Ef = null;
                } else {
                    c23445Ef = new C23445Ef(bArrDecode);
                }
            } catch (Throwable unused) {
            }
        } else {
            c23445Ef = null;
        }
        return c23445Ef;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m145816b(String str) {
        C24508un c24508un = this.f165723a;
        c24508un.m145907a(c24508un.m145906a().put("device_id_hash", str));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m145817c() {
        return this.f165723a.m145906a().optBoolean("referrer_checked", false);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m145818d() {
        C24508un c24508un = this.f165723a;
        c24508un.m145907a(c24508un.m145906a().put("referrer_checked", true));
    }
}
