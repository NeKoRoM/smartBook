package com.apm.insight.p024d;

import androidx.annotation.Nullable;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.InterfaceC3934g;
import com.apm.insight.entity.C3926a;
import com.apm.insight.p033k.C3956d;
import com.apm.insight.runtime.C4026p;
import com.apm.insight.runtime.p035a.C4005f;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.d.a */
/* JADX INFO: loaded from: classes.dex */
public class C3919a {
    /* JADX INFO: renamed from: a */
    public static void m44540a(String str) {
        m44541a(str, null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m44541a(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable InterfaceC3934g interfaceC3934g) {
        m44542a(str, map, map2, null, interfaceC3934g);
    }

    /* JADX INFO: renamed from: a */
    public static void m44542a(final String str, @Nullable final Map<? extends String, ? extends String> map, @Nullable final Map<String, String> map2, @Nullable final Map<String, String> map3, @Nullable final InterfaceC3934g interfaceC3934g) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.d.a.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean zM44827a;
                    try {
                        C3926a c3926aM45299a = C4005f.m45298a().m45299a(CrashType.DART, C3926a.m44579a(jCurrentTimeMillis, C3944i.m44756g(), str));
                        if (map != null) {
                            JSONObject jSONObjectOptJSONObject = c3926aM45299a.m44613h().optJSONObject("custom");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                            }
                            C3926a.m44583a(jSONObjectOptJSONObject, (Map<? extends String, ? extends String>) map);
                            c3926aM45299a.m44599a("custom", jSONObjectOptJSONObject);
                        }
                        if (map2 != null) {
                            JSONObject jSONObjectOptJSONObject2 = c3926aM45299a.m44613h().optJSONObject("custom_long");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            C3926a.m44583a(jSONObjectOptJSONObject2, (Map<? extends String, ? extends String>) map2);
                            c3926aM45299a.m44599a("custom_long", jSONObjectOptJSONObject2);
                        }
                        if (map3 != null) {
                            JSONObject jSONObjectOptJSONObject3 = c3926aM45299a.m44613h().optJSONObject("filters");
                            if (jSONObjectOptJSONObject3 == null) {
                                jSONObjectOptJSONObject3 = new JSONObject();
                                c3926aM45299a.m44599a("filters", jSONObjectOptJSONObject3);
                            }
                            C3926a.m44583a(jSONObjectOptJSONObject3, (Map<? extends String, ? extends String>) map3);
                        }
                        zM44827a = C3956d.m44824a().m44827a(jCurrentTimeMillis, c3926aM45299a.m44613h());
                    } catch (Throwable unused) {
                        zM44827a = false;
                    }
                    InterfaceC3934g interfaceC3934g2 = interfaceC3934g;
                    if (interfaceC3934g2 != null) {
                        try {
                            interfaceC3934g2.m44665a(zM44827a);
                        } catch (Throwable unused2) {
                        }
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
