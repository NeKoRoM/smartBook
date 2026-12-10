package io.appmetrica.analytics.impl;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.eb */
/* JADX INFO: loaded from: classes6.dex */
public final class C24075eb {

    /* JADX INFO: renamed from: a */
    public final byte[] f164689a;

    /* JADX INFO: renamed from: b */
    public final String f164690b;

    /* JADX INFO: renamed from: c */
    public final int f164691c;

    /* JADX INFO: renamed from: d */
    public final HashMap f164692d;

    /* JADX INFO: renamed from: e */
    public final String f164693e;

    /* JADX INFO: renamed from: f */
    public final Integer f164694f;

    /* JADX INFO: renamed from: g */
    public final String f164695g;

    /* JADX INFO: renamed from: h */
    public final String f164696h;

    /* JADX INFO: renamed from: i */
    public final CounterConfigurationReporterType f164697i;

    /* JADX INFO: renamed from: j */
    public final String f164698j;

    public C24075eb(@NonNull C23794T5 c23794t5, @NonNull C23912Y3 c23912y3, @Nullable HashMap<EnumC23961a4, Integer> map) {
        this.f164689a = c23794t5.getValueBytes();
        this.f164690b = c23794t5.getName();
        this.f164691c = c23794t5.getBytesTruncated();
        if (map != null) {
            this.f164692d = map;
        } else {
            this.f164692d = new HashMap();
        }
        C23755Re c23755ReM144770a = c23912y3.m144770a();
        this.f164693e = c23755ReM144770a.m144521f();
        this.f164694f = c23755ReM144770a.m144522g();
        this.f164695g = c23755ReM144770a.m144523h();
        CounterConfiguration counterConfigurationM144771b = c23912y3.m144771b();
        this.f164696h = counterConfigurationM144771b.getApiKey();
        this.f164697i = counterConfigurationM144771b.getReporterType();
        this.f164698j = c23794t5.m144612f();
    }

    public C24075eb(@NonNull String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = jSONObject.getJSONObject(NotificationCompat.CATEGORY_EVENT);
        this.f164689a = Base64.decode(jSONObject2.getString("jvm_crash"), 0);
        this.f164690b = jSONObject2.getString("name");
        this.f164691c = jSONObject2.getInt("bytes_truncated");
        this.f164698j = JsonUtils.optStringOrNull(jSONObject2, "environment");
        String strOptString = jSONObject2.optString("trimmed_fields");
        this.f164692d = new HashMap();
        if (strOptString != null) {
            try {
                HashMap mapM144928c = AbstractC23995bb.m144928c(strOptString);
                if (mapM144928c != null) {
                    for (Map.Entry entry : mapM144928c.entrySet()) {
                        this.f164692d.put(EnumC23961a4.valueOf((String) entry.getKey()), Integer.valueOf(Integer.parseInt((String) entry.getValue())));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("process_configuration");
        this.f164693e = jSONObject3.getString("package_name");
        this.f164694f = Integer.valueOf(jSONObject3.getInt("pid"));
        this.f164695g = jSONObject3.getString("psid");
        JSONObject jSONObject4 = jSONObject.getJSONObject("reporter_configuration");
        this.f164696h = jSONObject4.getString("api_key");
        this.f164697i = m145086a(jSONObject4);
    }

    /* JADX INFO: renamed from: a */
    public static CounterConfigurationReporterType m145086a(JSONObject jSONObject) {
        return jSONObject.has("reporter_type") ? CounterConfigurationReporterType.fromStringValue(jSONObject.getString("reporter_type")) : CounterConfigurationReporterType.MAIN;
    }

    /* JADX INFO: renamed from: a */
    public final String m145087a() {
        return this.f164696h;
    }

    /* JADX INFO: renamed from: b */
    public final int m145088b() {
        return this.f164691c;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m145089c() {
        return this.f164689a;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m145090d() {
        return this.f164698j;
    }

    /* JADX INFO: renamed from: e */
    public final String m145091e() {
        return this.f164690b;
    }

    /* JADX INFO: renamed from: f */
    public final String m145092f() {
        return this.f164693e;
    }

    /* JADX INFO: renamed from: g */
    public final Integer m145093g() {
        return this.f164694f;
    }

    /* JADX INFO: renamed from: h */
    public final String m145094h() {
        return this.f164695g;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public final CounterConfigurationReporterType m145095i() {
        return this.f164697i;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public final HashMap<EnumC23961a4, Integer> m145096j() {
        return this.f164692d;
    }

    /* JADX INFO: renamed from: k */
    public final String m145097k() throws JSONException {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f164692d.entrySet()) {
            map.put(((EnumC23961a4) entry.getKey()).name(), (Integer) entry.getValue());
        }
        return new JSONObject().put("process_configuration", new JSONObject().put("pid", this.f164694f).put("psid", this.f164695g).put("package_name", this.f164693e)).put("reporter_configuration", new JSONObject().put("api_key", this.f164696h).put("reporter_type", this.f164697i.getStringValue())).put(NotificationCompat.CATEGORY_EVENT, new JSONObject().put("jvm_crash", Base64.encodeToString(this.f164689a, 0)).put("name", this.f164690b).put("bytes_truncated", this.f164691c).put("trimmed_fields", AbstractC23995bb.m144926b(map)).putOpt("environment", this.f164698j)).toString();
    }
}
