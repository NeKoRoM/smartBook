package com.apm.insight.runtime;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3976k;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3981p;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.io.File;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.runtime.n */
/* JADX INFO: loaded from: classes6.dex */
public class C4024n {

    /* JADX INFO: renamed from: a */
    protected static JSONObject f52405a = new JSONObject();

    /* JADX INFO: renamed from: a */
    public static void m45360a(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            String strM45205a = C3999a.m45205a(jSONObject);
            File file = new File(C3979n.m45031j(C3944i.m44756g()), "apminsight/configCrash/configNative");
            if (strM45205a != null) {
                JSONObject jSONObject2 = new JSONObject(strM45205a);
                f52405a = jSONObject2;
                C3973h.m44944a(file, m45366b(jSONObject2), false);
            } else {
                f52405a = new JSONObject();
            }
        } catch (JSONException unused) {
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45361a(String str, C4016f c4016f) {
        if (f52405a == null) {
            return false;
        }
        if (c4016f == null) {
            c4016f = new C4016f();
        }
        JSONObject jSONObjectOptJSONObject = f52405a.optJSONObject(str);
        if (jSONObjectOptJSONObject == null || m45362a(jSONObjectOptJSONObject.optJSONArray("disable"), c4016f)) {
            return false;
        }
        return m45362a(jSONObjectOptJSONObject.optJSONArray(C13781a.f101799j), c4016f);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m45362a(JSONArray jSONArray, C4016f c4016f) {
        if (C3976k.m44975a(jSONArray)) {
            return false;
        }
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject == null) {
                C3915c.m44529a().m44537a("NPTH_CATCH", new IllegalArgumentException("err config: " + jSONArray));
            } else if (m45363a(jSONObjectOptJSONObject, c4016f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m45363a(JSONObject jSONObject, C4016f c4016f) {
        StringBuilder sb;
        Iterator<String> itKeys = jSONObject.keys();
        boolean z2 = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                if (next.startsWith("header_")) {
                    if (!m45364a(jSONObject.optJSONObject(next), c4016f.mo45337b(next.substring(7)))) {
                        sb = new StringBuilder();
                        sb.append("not match ");
                        sb.append(next);
                        C3981p.m45041a((Object) sb.toString());
                        return false;
                    }
                    z2 = true;
                } else {
                    if (!next.startsWith("java_")) {
                        C3981p.m45041a((Object) ("no rules match " + next));
                    } else if (!m45364a(jSONObject.optJSONObject(next), c4016f.mo45202a(next.substring(5)))) {
                        sb = new StringBuilder();
                        sb.append("not match ");
                        sb.append(next);
                        C3981p.m45041a((Object) sb.toString());
                        return false;
                    }
                    z2 = true;
                }
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m45364a(JSONObject jSONObject, Object obj) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
        if (jSONArrayOptJSONArray.length() == 0) {
            return false;
        }
        String strOptString = jSONObject.optString("op");
        String strValueOf = String.valueOf(obj);
        if (strOptString.equals(C14170v8.i.f104242b)) {
            return strValueOf.equals(String.valueOf(jSONArrayOptJSONArray.opt(0)));
        }
        if (strOptString.equals(ScarConstants.IN_SIGNAL_KEY)) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                if (String.valueOf(jSONArrayOptJSONArray.opt(i3)).equals(strValueOf)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static JSONArray m45365b(JSONArray jSONArray, C4016f c4016f) {
        JSONArray jSONArray2 = new JSONArray();
        if (C3976k.m44975a(jSONArray)) {
            return jSONArray2;
        }
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject == null) {
                C3915c.m44529a().m44537a("NPTH_CATCH", new IllegalArgumentException("err config: " + jSONArray));
            } else if (m45363a(jSONObjectOptJSONObject, c4016f)) {
                jSONArray2.put(jSONObjectOptJSONObject);
            }
        }
        return jSONArray2;
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m45366b(JSONObject jSONObject) {
        StringBuilder sb;
        String str;
        Iterator<String> itKeys = jSONObject.keys();
        C4016f c4016f = new C4016f();
        JSONObject jSONObject2 = new JSONObject();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!"configType".equals(next)) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject == null) {
                    C3915c.m44529a().m44537a("NPTH_CATCH", new IllegalArgumentException("err config with key: " + next));
                } else {
                    if (m45362a(jSONObjectOptJSONObject.optJSONArray("disable"), c4016f)) {
                        sb = new StringBuilder();
                        str = "match diable ";
                    } else {
                        JSONArray jSONArrayM45365b = m45365b(jSONObjectOptJSONObject.optJSONArray(C13781a.f101799j), c4016f);
                        if (C3976k.m44975a(jSONArrayM45365b)) {
                            sb = new StringBuilder();
                            str = "not match ";
                        } else {
                            try {
                                jSONObject2.put(next, new JSONObject().put(C13781a.f101799j, jSONArrayM45365b));
                            } catch (JSONException unused) {
                            }
                        }
                    }
                    sb.append(str);
                    sb.append(next);
                    C3981p.m45041a((Object) sb.toString());
                }
            }
        }
        return jSONObject2;
    }
}
