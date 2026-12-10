package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.tj */
/* JADX INFO: loaded from: classes6.dex */
public class C5134tj {

    /* JADX INFO: renamed from: a */
    protected final C5018j f59258a;

    /* JADX INFO: renamed from: b */
    protected final Context f59259b;

    /* JADX INFO: renamed from: c */
    protected final SharedPreferences f59260c;

    /* JADX INFO: renamed from: d */
    private final Map f59261d = new HashMap();

    /* JADX INFO: renamed from: e */
    private final Object f59262e = new Object();

    public C5134tj(C5018j c5018j) {
        this.f59258a = c5018j;
        Context contextM51984m = C5018j.m51984m();
        this.f59259b = contextM51984m;
        this.f59260c = contextM51984m.getSharedPreferences("com.applovin.sdk.1", 0);
        try {
            Class.forName(C5097sj.class.getName());
            Class.forName(AbstractC5166ue.class.getName());
        } catch (Throwable unused) {
        }
        m52663d();
    }

    /* JADX INFO: renamed from: a */
    private static Object m52653a(String str, JSONObject jSONObject, Object obj) {
        if (obj instanceof Boolean) {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        }
        if (obj instanceof Float) {
            return Float.valueOf((float) jSONObject.getDouble(str));
        }
        if (obj instanceof Double) {
            return Double.valueOf(jSONObject.getDouble(str));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(jSONObject.getInt(str));
        }
        if (obj instanceof Long) {
            return Long.valueOf(jSONObject.getLong(str));
        }
        if (obj instanceof String) {
            return jSONObject.getString(str);
        }
        throw new RuntimeException("SDK Error: unknown value type: " + obj.getClass());
    }

    /* JADX INFO: renamed from: b */
    private String m52654b() {
        return "com.applovin.sdk." + AbstractC5325yp.m54271e(this.f59258a.m52043a0()) + ".";
    }

    /* JADX INFO: renamed from: a */
    public C5097sj m52655a(String str, C5097sj c5097sj) {
        synchronized (this.f59262e) {
            try {
                for (C5097sj c5097sj2 : C5097sj.m52516c()) {
                    if (c5097sj2.m52519b().equals(str)) {
                        return c5097sj2;
                    }
                }
                return c5097sj;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Object m52656a(C5097sj c5097sj) {
        if (c5097sj == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        synchronized (this.f59262e) {
            try {
                Object obj = this.f59261d.get(c5097sj.m52519b());
                if (obj == null) {
                    return c5097sj.m52517a();
                }
                return c5097sj.m52518a(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52657a() {
        synchronized (this.f59262e) {
            this.f59261d.clear();
        }
        this.f59258a.m52032a(this.f59260c);
    }

    /* JADX INFO: renamed from: a */
    public void m52658a(C5097sj c5097sj, Object obj) {
        if (c5097sj == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        if (obj == null) {
            throw new IllegalArgumentException("No new value specified");
        }
        synchronized (this.f59262e) {
            this.f59261d.put(c5097sj.m52519b(), obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52659a(JSONObject jSONObject) {
        synchronized (this.f59262e) {
            try {
                boolean zBooleanValue = JsonUtils.getBoolean(jSONObject, C5097sj.f59086x.m52519b(), Boolean.FALSE).booleanValue();
                HashMap map = zBooleanValue ? new HashMap() : null;
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && next.length() > 0) {
                        try {
                            C5097sj c5097sjM52655a = m52655a(next, (C5097sj) null);
                            if (c5097sjM52655a != null) {
                                Object objM52656a = zBooleanValue ? m52656a(c5097sjM52655a) : null;
                                Object objM52653a = m52653a(next, jSONObject, c5097sjM52655a.m52517a());
                                this.f59261d.put(c5097sjM52655a.m52519b(), objM52653a);
                                if (c5097sjM52655a == C5097sj.f59076v5) {
                                    this.f59261d.put(C5097sj.f59084w5.m52519b(), Long.valueOf(System.currentTimeMillis()));
                                }
                                if (zBooleanValue && !objM52653a.equals(objM52656a)) {
                                    map.put(c5097sjM52655a, objM52656a);
                                }
                            }
                        } catch (JSONException e3) {
                            C5030n.m52220c("SettingsManager", "Unable to parse JSON settingsValues array", e3);
                            this.f59258a.m51997D().m49517a("SettingsManager", "loadSettingsException", e3);
                        } catch (Throwable th) {
                            C5030n.m52220c("SettingsManager", "Unable to convert setting object ", th);
                            this.f59258a.m51997D().m49517a("SettingsManager", "loadSettingsThrowable", th);
                        }
                    }
                }
                if (zBooleanValue && map.size() > 0) {
                    C4828pc c4828pc = new C4828pc();
                    c4828pc.m50666a("========== UPDATED SETTINGS ==========");
                    for (C5097sj c5097sj : map.keySet()) {
                        c4828pc.m50667a(c5097sj.m52519b(), m52656a(c5097sj) + " (" + map.get(c5097sj) + ")");
                    }
                    c4828pc.m50666a("========== END ==========");
                    this.f59258a.m52003I();
                    if (C5030n.m52216a()) {
                        this.f59258a.m52003I().m52227a("SettingsManager", c4828pc.toString());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public List m52660b(C5097sj c5097sj) {
        ArrayList arrayList = new ArrayList(6);
        Iterator it = m52661c(c5097sj).iterator();
        while (it.hasNext()) {
            arrayList.add(MaxAdFormat.formatFromString((String) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public List m52661c(C5097sj c5097sj) {
        return CollectionUtils.explode((String) m52656a(c5097sj));
    }

    /* JADX INFO: renamed from: c */
    public boolean m52662c() {
        return this.f59258a.m52058f0().isVerboseLoggingEnabled() || ((Boolean) m52656a(C5097sj.f58990l)).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public void m52663d() {
        String strM52654b = m52654b();
        synchronized (this.f59262e) {
            try {
                for (C5097sj c5097sj : C5097sj.m52516c()) {
                    try {
                        Object objM52030a = this.f59258a.m52030a(strM52654b + c5097sj.m52519b(), null, c5097sj.m52517a().getClass(), this.f59260c);
                        if (objM52030a != null) {
                            this.f59261d.put(c5097sj.m52519b(), objM52030a);
                        }
                    } catch (Throwable th) {
                        C5030n.m52220c("SettingsManager", "Unable to load \"" + c5097sj.m52519b() + "\"", th);
                        this.f59258a.m51997D().m49517a("SettingsManager", "initSettings", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m52664e() {
        String strM52654b = m52654b();
        synchronized (this.f59262e) {
            try {
                SharedPreferences.Editor editorEdit = this.f59260c.edit();
                for (C5097sj c5097sj : C5097sj.m52516c()) {
                    Object obj = this.f59261d.get(c5097sj.m52519b());
                    if (obj != null) {
                        this.f59258a.m52038a(strM52654b + c5097sj.m52519b(), obj, editorEdit);
                    }
                }
                editorEdit.apply();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
