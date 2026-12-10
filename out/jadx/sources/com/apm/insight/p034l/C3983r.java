package com.apm.insight.p034l;

import android.text.TextUtils;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C3926a;
import com.apm.insight.entity.Header;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.l.r */
/* JADX INFO: loaded from: classes12.dex */
public final class C3983r {
    /* JADX INFO: renamed from: a */
    public static void m45055a(C3926a c3926a, Header header, CrashType crashType) {
        if (c3926a != null) {
            m45056a(c3926a.m44613h(), header, crashType);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45056a(JSONObject jSONObject, Header header, CrashType crashType) {
        if (jSONObject == null || crashType == null) {
            return;
        }
        long jOptLong = jSONObject.optLong("crash_time");
        String strM45455a = C3944i.m44749c().m45455a();
        if (jOptLong <= 0 || TextUtils.isEmpty(crashType.getName())) {
            return;
        }
        try {
            String str = "android__" + strM45455a + "_" + jOptLong + "_" + crashType;
            if (header == null || (jSONObject = header.m44578f()) != null) {
                jSONObject.put("unique_key", str);
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }
}
