package com.yandex.metrica.impl.p356ob;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.yandex.metrica.CounterConfiguration;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.H7 */
/* JADX INFO: loaded from: classes12.dex */
public class C20026H7 {

    /* JADX INFO: renamed from: a */
    private final byte[] f145298a;

    /* JADX INFO: renamed from: b */
    private final String f145299b;

    /* JADX INFO: renamed from: c */
    private final int f145300c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final HashMap<C20292S.a, Integer> f145301d;

    /* JADX INFO: renamed from: e */
    private final String f145302e;

    /* JADX INFO: renamed from: f */
    private final Integer f145303f;

    /* JADX INFO: renamed from: g */
    private final String f145304g;

    /* JADX INFO: renamed from: h */
    private final String f145305h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final CounterConfiguration.EnumC19767b f145306i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final String f145307j;

    public C20026H7(@NonNull C20766k0 c20766k0, @NonNull C20321T3 c20321t3, @Nullable HashMap<C20292S.a, Integer> map) {
        this.f145298a = c20766k0.m132434q();
        this.f145299b = c20766k0.m132424g();
        this.f145300c = c20766k0.m132421d();
        if (map != null) {
            this.f145301d = map;
        } else {
            this.f145301d = new HashMap<>();
        }
        C20346U3 c20346u3M131341a = c20321t3.m131341a();
        this.f145302e = c20346u3M131341a.m131438f();
        this.f145303f = c20346u3M131341a.m131439g();
        this.f145304g = c20346u3M131341a.m131440h();
        CounterConfiguration counterConfigurationM131342b = c20321t3.m131342b();
        this.f145305h = counterConfigurationM131342b.m129857c();
        this.f145306i = counterConfigurationM131342b.m129850S();
        this.f145307j = c20766k0.m132425h();
    }

    public C20026H7(@NonNull String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = jSONObject.getJSONObject(NotificationCompat.CATEGORY_EVENT);
        this.f145298a = Base64.decode(jSONObject2.getString("jvm_crash"), 0);
        this.f145299b = jSONObject2.getString("name");
        this.f145300c = jSONObject2.getInt("bytes_truncated");
        this.f145307j = C21166ym.m133499e(jSONObject2, "environment");
        String strOptString = jSONObject2.optString("trimmed_fields");
        this.f145301d = new HashMap<>();
        if (strOptString != null) {
            try {
                HashMap<String, String> mapM133497d = C21166ym.m133497d(strOptString);
                if (mapM133497d != null) {
                    for (Map.Entry<String, String> entry : mapM133497d.entrySet()) {
                        this.f145301d.put(C20292S.a.valueOf(entry.getKey()), Integer.valueOf(Integer.parseInt(entry.getValue())));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("process_configuration");
        this.f145302e = jSONObject3.getString("package_name");
        this.f145303f = Integer.valueOf(jSONObject3.getInt("pid"));
        this.f145304g = jSONObject3.getString("psid");
        JSONObject jSONObject4 = jSONObject.getJSONObject("reporter_configuration");
        this.f145305h = jSONObject4.getString("api_key");
        this.f145306i = m130395a(jSONObject4);
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: a */
    private CounterConfiguration.EnumC19767b m130395a(@NonNull JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("reporter_type")) {
            return CounterConfiguration.EnumC19767b.m129865a(jSONObject.getString("reporter_type"));
        }
        return jSONObject.getBoolean("is_commutation") ? CounterConfiguration.EnumC19767b.COMMUTATION : CounterConfiguration.EnumC19767b.MAIN;
    }

    /* JADX INFO: renamed from: a */
    public String m130396a() {
        return this.f145305h;
    }

    /* JADX INFO: renamed from: b */
    public int m130397b() {
        return this.f145300c;
    }

    /* JADX INFO: renamed from: c */
    public byte[] m130398c() {
        return this.f145298a;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public String m130399d() {
        return this.f145307j;
    }

    /* JADX INFO: renamed from: e */
    public String m130400e() {
        return this.f145299b;
    }

    /* JADX INFO: renamed from: f */
    public String m130401f() {
        return this.f145302e;
    }

    /* JADX INFO: renamed from: g */
    public Integer m130402g() {
        return this.f145303f;
    }

    /* JADX INFO: renamed from: h */
    public String m130403h() {
        return this.f145304g;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public CounterConfiguration.EnumC19767b m130404i() {
        return this.f145306i;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public HashMap<C20292S.a, Integer> m130405j() {
        return this.f145301d;
    }

    /* JADX INFO: renamed from: k */
    public String m130406k() throws JSONException {
        HashMap map = new HashMap();
        for (Map.Entry<C20292S.a, Integer> entry : this.f145301d.entrySet()) {
            map.put(entry.getKey().name(), entry.getValue());
        }
        return new JSONObject().put("process_configuration", new JSONObject().put("pid", this.f145303f).put("psid", this.f145304g).put("package_name", this.f145302e)).put("reporter_configuration", new JSONObject().put("api_key", this.f145305h).put("reporter_type", this.f145306i.m129866b())).put(NotificationCompat.CATEGORY_EVENT, new JSONObject().put("jvm_crash", Base64.encodeToString(this.f145298a, 0)).put("name", this.f145299b).put("bytes_truncated", this.f145300c).put("trimmed_fields", C21166ym.m133504g(map)).putOpt("environment", this.f145307j)).toString();
    }
}
