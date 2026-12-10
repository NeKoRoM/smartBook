package com.apm.insight.runtime;

import androidx.annotation.Nullable;
import com.apm.insight.C3944i;
import com.apm.insight.entity.C3927b;
import com.apm.insight.p033k.C3953a;
import com.apm.insight.p033k.C3963k;
import com.apm.insight.p034l.C3976k;
import com.apm.insight.p034l.C3981p;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.runtime.a */
/* JADX INFO: loaded from: classes14.dex */
public class C3999a {

    /* JADX INFO: renamed from: a */
    private static ConcurrentLinkedQueue<Object> f52318a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: a */
    public static int m45203a(int i3, String... strArr) {
        return C3976k.m44970a(m45206a(), i3, strArr);
    }

    /* JADX INFO: renamed from: a */
    public static int m45204a(String... strArr) {
        return C3976k.m44970a(m45206a(), -1, strArr);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m45205a(@Nullable JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("exception_modules")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("npth");
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static JSONObject m45206a() {
        return C4015e.m45326c(C3944i.m44736a().m45321e());
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static JSONObject m45207a(JSONArray jSONArray, String str) {
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3).optJSONObject(str);
                if (jSONObjectOptJSONObject != null) {
                    return jSONObjectOptJSONObject;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m45208a(JSONArray jSONArray, boolean z2) {
        if (jSONArray == null) {
            return;
        }
        C3981p.m45043a("apmconfig", "fromnet " + z2 + " : " + jSONArray);
        if (z2) {
            C3963k.m44886f();
        }
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                String next = jSONObjectOptJSONObject.keys().next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                C3981p.m45041a((Object) ("update config " + next + " : " + jSONObjectOptJSONObject2));
                C4015e.m45323a(next, jSONObjectOptJSONObject2);
                if (z2) {
                    C3963k.m44878a(next);
                }
            } catch (Throwable unused) {
            }
        }
        C4024n.m45360a(m45207a(jSONArray, String.valueOf(C3944i.m44736a().m45321e())));
        if (z2) {
            C3963k.m44879a(false, jSONArray);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45209a(Object obj) {
        String strM44625b = C3927b.m44625b(obj);
        if (strM44625b != null) {
            return C4015e.m45325b(strM44625b);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45210a(Object obj, String str) {
        C4015e c4015eM45327d;
        String strM44625b = C3927b.m44625b(obj);
        if (strM44625b == null || (c4015eM45327d = C4015e.m45327d(strM44625b)) == null) {
            return false;
        }
        return c4015eM45327d.m45333a(str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45211a(String str) {
        if (!C4015e.m45325b(str)) {
            C3953a.m44786b();
        }
        return C4015e.m45329f(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m45212b() {
        return C4025o.m45397e();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m45213b(String str) {
        if (!C4015e.m45325b(str)) {
            C3953a.m44786b();
        }
        return C4015e.m45331h(str);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static JSONArray m45214c() {
        return C3976k.m44972a(m45206a(), "custom_event_settings", "npth_simple_setting", "max_utm_thread_ignore");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m45215c(String str) {
        if (!C4015e.m45325b(str)) {
            C3953a.m44786b();
        }
        return C4015e.m45330g(str);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m45216d() {
        return m45204a("custom_event_settings", "npth_simple_setting", "disable_looper_monitor") == 1;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m45217e() {
        return m45204a("custom_event_settings", "npth_simple_setting", "enable_all_thread_stack_native") == 1;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m45218f() {
        return m45204a("custom_event_settings", "npth_simple_setting", "anr_with_traces_txt") == 1;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m45219g() {
        return m45204a("custom_event_settings", "npth_simple_setting", "upload_crash_crash") == 1;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m45220h() {
        return m45204a("custom_event_settings", "npth_simple_setting", "force_apm_crash") == 1;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m45221i() {
        return m45204a("custom_event_settings", "npth_simple_setting", "enable_killed_anr") == 1;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m45222j() {
        return m45204a("custom_event_settings", "npth_simple_setting", "enable_anr_all_process_trace") == 1;
    }
}
