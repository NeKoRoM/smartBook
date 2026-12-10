package com.mbridge.msdk.foundation.p252db.p253a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16383g;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16497an;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.a.a */
/* JADX INFO: loaded from: classes7.dex */
public class C16322a {

    /* JADX INFO: renamed from: a */
    private static String f122825a = "FrequencyDaoMiddle";

    /* JADX INFO: renamed from: b */
    private static C16322a f122826b = null;

    /* JADX INFO: renamed from: c */
    private static String f122827c = "FrequencyDaoMiddle";

    /* JADX INFO: renamed from: d */
    private static JSONArray f122828d = new JSONArray();

    private C16322a() {
        try {
            String str = (String) C16497an.m113093a(C16315c.m112030m().m111984c(), f122827c, f122828d.toString());
            if (TextUtils.isEmpty(str)) {
                return;
            }
            f122828d = new JSONArray(str);
        } catch (Exception e3) {
            C16489af.m112967b(f122825a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static C16322a m112105a() {
        if (f122826b == null) {
            synchronized (C16322a.class) {
                try {
                    if (f122826b == null) {
                        f122826b = new C16322a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122826b;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m112106a(String str, int i3, int i4, long j3, int i5, int i6) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("id", str);
                jSONObject2.put("fc_a", i3);
                jSONObject2.put("fc_b", i4);
                jSONObject2.put("ts", j3);
                jSONObject2.put("impression_count", i5);
                jSONObject2.put("click_count", i6);
                return jSONObject2;
            } catch (Exception e3) {
                e = e3;
                jSONObject = jSONObject2;
                C16489af.m112967b(f122825a, e.getMessage());
                return jSONObject;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m112107c() {
        try {
            if (f122828d != null) {
                C16497an.m113094b(C16315c.m112030m().m111984c(), f122827c, f122828d.toString());
            }
        } catch (Exception e3) {
            C16489af.m112967b(f122825a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112108a(long j3) {
        if (f122828d != null) {
            JSONArray jSONArray = new JSONArray();
            for (int i3 = 0; i3 < f122828d.length(); i3++) {
                try {
                    JSONObject jSONObject = f122828d.getJSONObject(i3);
                    if (jSONObject != null && jSONObject.optInt("ts") >= j3) {
                        jSONArray.put(jSONObject);
                    }
                } catch (JSONException e3) {
                    C16489af.m112967b(f122825a, e3.getMessage());
                }
            }
            if (jSONArray.length() > 0) {
                f122828d = jSONArray;
            }
        }
        m112107c();
    }

    /* JADX INFO: renamed from: a */
    public final void m112109a(C16383g c16383g) {
        JSONObject jSONObjectM112106a;
        if (c16383g == null || (jSONObjectM112106a = m112106a(c16383g.m112313a(), c16383g.m112319c(), c16383g.m112321d(), c16383g.m112324f(), c16383g.m112323e(), c16383g.m112317b())) == null) {
            return;
        }
        if (f122828d == null) {
            f122828d = new JSONArray();
        }
        f122828d.put(jSONObjectM112106a);
        m112107c();
    }

    /* JADX INFO: renamed from: a */
    public final void m112110a(String str) {
        if (f122828d != null) {
            JSONArray jSONArray = new JSONArray();
            for (int i3 = 0; i3 < f122828d.length(); i3++) {
                try {
                    JSONObject jSONObject = f122828d.getJSONObject(i3);
                    if (jSONObject != null) {
                        if (jSONObject.optString("id", "").equals(str)) {
                            jSONObject.put("impression_count", jSONObject.optInt("impression_count", 0) + 1);
                            jSONArray.put(jSONObject);
                        } else {
                            jSONArray.put(jSONObject);
                        }
                    }
                } catch (JSONException e3) {
                    C16489af.m112967b(f122825a, e3.getMessage());
                }
            }
            if (jSONArray.length() > 0) {
                f122828d = jSONArray;
            }
            m112107c();
        }
    }

    /* JADX INFO: renamed from: b */
    public final String[] m112111b() {
        ArrayList arrayList = new ArrayList();
        if (f122828d != null) {
            for (int i3 = 0; i3 < f122828d.length(); i3++) {
                try {
                    JSONObject jSONObject = f122828d.getJSONObject(i3);
                    if (jSONObject != null && jSONObject.optInt("fc_a") < jSONObject.optInt("impression_count")) {
                        arrayList.add(jSONObject.optString("id"));
                    }
                } catch (JSONException e3) {
                    C16489af.m112967b(f122825a, e3.getMessage());
                }
            }
        }
        String[] strArr = new String[arrayList.size()];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            strArr[i4] = (String) arrayList.get(i4);
        }
        return strArr;
    }
}
