package com.apm.insight.entity;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.C3944i;
import com.apm.insight.nativecrash.C3993c;
import com.apm.insight.nativecrash.C3994d;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3976k;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.p034l.C3986u;
import com.apm.insight.runtime.p035a.C4001b;
import com.json.C14170v8;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.entity.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3926a {

    /* JADX INFO: renamed from: a */
    protected JSONObject f52037a;

    /* JADX INFO: renamed from: b */
    protected Header f52038b;

    public C3926a() {
        this.f52037a = new JSONObject();
    }

    public C3926a(JSONObject jSONObject) {
        this.f52037a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static C3926a m44579a(long j3, Context context, String str) {
        C3926a c3926a = new C3926a();
        c3926a.m44599a("is_dart", (Object) 1);
        c3926a.m44599a("crash_time", Long.valueOf(j3));
        c3926a.m44599a("process_name", (Object) C3966a.m44902c(context));
        c3926a.m44599a("data", (Object) str);
        C3966a.m44895a(context, c3926a.m44613h());
        return c3926a;
    }

    /* JADX INFO: renamed from: a */
    public static C3926a m44580a(long j3, Context context, @Nullable Thread thread, @NonNull Throwable th) {
        if (j3 == 0) {
            j3 = System.currentTimeMillis();
        }
        C3926a c3926a = new C3926a();
        c3926a.m44599a("isJava", (Object) 1);
        c3926a.m44599a("data", (Object) C3986u.m45074a(th));
        c3926a.m44599a("crash_time", Long.valueOf(j3));
        c3926a.m44599a("process_name", (Object) C3966a.m44902c(context));
        if (!C3966a.m44901b(context)) {
            c3926a.m44599a("remote_process", (Object) 1);
        }
        String name = thread == null ? null : thread.getName();
        if (name != null) {
            c3926a.m44599a("crash_thread_name", (Object) name);
        }
        return c3926a;
    }

    /* JADX INFO: renamed from: a */
    public static void m44581a(JSONObject jSONObject, String str, String str2, String str3) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            try {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObject.put(str, jSONObjectOptJSONObject);
            } catch (Throwable unused) {
                return;
            }
        }
        jSONObjectOptJSONObject.put(str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public static void m44582a(JSONObject jSONObject, Throwable th) {
        String str = "npth_err_info";
        if (jSONObject.opt("npth_err_info") != null) {
            for (int i3 = 0; i3 < 5; i3++) {
                if (jSONObject.opt("npth_err_info" + i3) == null) {
                    try {
                        str = "npth_err_info" + i3;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
            return;
        }
        jSONObject.put(str, C3986u.m45074a(th));
    }

    /* JADX INFO: renamed from: a */
    public static void m44583a(JSONObject jSONObject, Map<? extends String, ? extends String> map) {
        if (map != null) {
            try {
                for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44584a(JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        String str2;
        try {
            jSONObject.put(C14170v8.a.f103995j, jSONObject2);
        } catch (Throwable unused) {
        }
        long jOptLong = jSONObject2.optLong("inner_free");
        long jOptLong2 = jSONObject2.optLong("sdcard_free");
        long jOptLong3 = jSONObject2.optLong("inner_free_real");
        String str3 = "64M - ";
        if (jOptLong <= 1024) {
            str = "0 - 1K";
        } else if (jOptLong <= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
            str = "1K - 64K";
        } else if (jOptLong <= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
            str = "64K - 512K";
        } else if (jOptLong <= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            str = "512K - 1M";
        } else {
            str = jOptLong <= 67108864 ? "1M - 64M" : "64M - ";
        }
        if (jOptLong3 <= 1024) {
            str2 = "0 - 1K";
        } else if (jOptLong3 <= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
            str2 = "1K - 64K";
        } else if (jOptLong3 <= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
            str2 = "64K - 512K";
        } else if (jOptLong3 <= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            str2 = "512K - 1M";
        } else {
            str2 = jOptLong3 <= 67108864 ? "1M - 64M" : "64M - ";
        }
        if (jOptLong2 <= 1024) {
            str3 = "0 - 1K";
        } else if (jOptLong2 <= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
            str3 = "1K - 64K";
        } else if (jOptLong2 <= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
            str3 = "64K - 512K";
        } else if (jOptLong2 <= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            str3 = "512K - 1M";
        } else if (jOptLong2 <= 67108864) {
            str3 = "1M - 64M";
        }
        m44581a(jSONObject, "filters", "inner_free", str);
        m44581a(jSONObject, "filters", "inner_free_real", str2);
        m44581a(jSONObject, "filters", "sdcard_free", str3);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44585a(String str) {
        return C3979n.m45016d(str).exists();
    }

    /* JADX INFO: renamed from: b */
    public static void m44586b(JSONObject jSONObject, JSONObject jSONObject2) {
        Object objOpt;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        if (jSONObject == null || jSONObject2 == null || jSONObject2.length() <= 0) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt2 = jSONObject.opt(next);
                if (objOpt2 == null) {
                    objOpt = jSONObject2.opt(next);
                } else {
                    if (objOpt2 instanceof JSONObject) {
                        jSONObject3 = jSONObject.getJSONObject(next);
                        jSONObject4 = jSONObject2.getJSONObject(next);
                    } else if (objOpt2 instanceof JSONArray) {
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(next);
                        if (jSONArrayOptJSONArray != null) {
                            JSONArray jSONArray = (JSONArray) objOpt2;
                            if (jSONArray.length() == 1 && (jSONArray.opt(0) instanceof JSONObject) && (jSONArrayOptJSONArray.opt(0) instanceof JSONObject)) {
                                jSONObject3 = jSONArray.getJSONObject(0);
                                jSONObject4 = jSONArrayOptJSONArray.getJSONObject(0);
                            } else {
                                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                                    jSONArray.put(jSONArrayOptJSONArray.get(i3));
                                }
                            }
                        }
                    } else {
                        objOpt = jSONObject2.opt(next);
                    }
                    m44586b(jSONObject3, jSONObject4);
                }
                jSONObject.put(next, objOpt);
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m44587b(String str) {
        return ((long) C3994d.m45191c(str)) > C3993c.m45160i();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m44588c(String str) {
        return C3994d.m45188a(str) > 960;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m44589d(String str) {
        return C3994d.m45190b(str) > 350;
    }

    /* JADX INFO: renamed from: a */
    public C3926a m44590a(int i3, String str) {
        try {
            this.f52037a.put("miniapp_id", i3);
            this.f52037a.put("miniapp_version", str);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C3926a m44591a(long j3) {
        try {
            m44599a("app_start_time", Long.valueOf(j3));
            m44599a("app_start_time_readable", (Object) new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.getDefault()).format(new Date(j3)));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C3926a m44592a(Header header) {
        m44599a("header", header.m44578f());
        this.f52038b = header;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C3926a m44593a(C4001b c4001b) {
        m44599a("activity_trace", c4001b.m45277g());
        m44595a("activity_track", c4001b.m45279i());
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C3926a m44594a(String str, String str2) {
        Object objOpt = m44613h().opt("data");
        m44581a(objOpt instanceof JSONArray ? ((JSONArray) objOpt).optJSONObject(0) : m44613h(), "filters", str, str2);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C3926a m44595a(String str, JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject = m44613h().optJSONObject("custom_long");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            m44599a("custom_long", jSONObjectOptJSONObject);
        }
        try {
            jSONObjectOptJSONObject.put(str, jSONArray);
        } catch (JSONException unused) {
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C3926a m44596a(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null || list.isEmpty()) {
            m44599a("patch_info", (Object) jSONArray);
            return this;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        m44599a("patch_info", (Object) jSONArray);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C3926a m44597a(Map<String, Integer> map) {
        JSONArray jSONArray = new JSONArray();
        try {
            if (map == null) {
                this.f52037a.put("plugin_info", jSONArray);
                return this;
            }
            for (String str : map.keySet()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("package_name", str);
                jSONObject.put("version_code", map.get(str));
                jSONArray.put(jSONObject);
            }
            this.f52037a.put("plugin_info", jSONArray);
            return this;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public C3926a m44598a(JSONObject jSONObject) {
        m44599a("header", jSONObject);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m44599a(@NonNull String str, @Nullable Object obj) {
        try {
            this.f52037a.put(str, obj);
        } catch (Exception e3) {
            C3981p.m45048b((Throwable) e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m44600a() {
        Object objOpt = m44613h().opt("data");
        return objOpt instanceof JSONArray ? !C3976k.m44977a(((JSONArray) objOpt).optJSONObject(0), "logcat") : !C3976k.m44977a(this.f52037a, "logcat");
    }

    /* JADX INFO: renamed from: b */
    public C3926a m44601b(String str, String str2) {
        Object objOpt = m44613h().opt("data");
        m44581a(objOpt instanceof JSONArray ? ((JSONArray) objOpt).optJSONObject(0) : m44613h(), "custom", str, str2);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C3926a m44602b(Map<Integer, String> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            for (Integer num : map.keySet()) {
                try {
                    jSONObject.put(String.valueOf(num), map.get(num));
                } catch (JSONException e3) {
                    C3981p.m45048b((Throwable) e3);
                }
            }
            try {
                this.f52037a.put("sdk_info", jSONObject);
            } catch (JSONException e4) {
                e4.printStackTrace();
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C3926a m44603b(JSONObject jSONObject) {
        m44584a(this.f52037a, jSONObject);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m44604b() {
        m44594a("has_logcat", String.valueOf(m44600a()));
    }

    /* JADX INFO: renamed from: c */
    public C3926a m44605c(Map<? extends String, ? extends String> map) {
        if (map != null) {
            JSONObject jSONObjectM44609e = m44609e("filters");
            for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
                try {
                    jSONObjectM44609e.put(entry.getKey(), entry.getValue());
                } catch (JSONException unused) {
                }
            }
            m44599a("filters", jSONObjectM44609e);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m44606c() {
        m44594a("is_64_devices", String.valueOf(Header.m44558a()));
        m44594a("is_64_runtime", String.valueOf(NativeImpl.m45130e()));
        m44594a("is_x86_devices", String.valueOf(Header.m44561b()));
    }

    /* JADX INFO: renamed from: c */
    public void m44607c(@NonNull JSONObject jSONObject) {
        m44586b(this.f52037a, jSONObject);
    }

    /* JADX INFO: renamed from: d */
    public boolean m44608d() {
        return m44588c(C3944i.m44755f());
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m44609e(String str) {
        Object objOpt = m44613h().opt("data");
        JSONObject jSONObjectOptJSONObject = objOpt instanceof JSONArray ? ((JSONArray) objOpt).optJSONObject(0) : m44613h();
        if (jSONObjectOptJSONObject == null) {
            return new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject2 != null) {
            return jSONObjectOptJSONObject2;
        }
        JSONObject jSONObject = new JSONObject();
        m44599a(str, jSONObject);
        return jSONObject;
    }

    /* JADX INFO: renamed from: e */
    public boolean m44610e() {
        return m44589d(C3944i.m44755f());
    }

    /* JADX INFO: renamed from: f */
    public boolean m44611f() {
        return m44587b(C3944i.m44755f());
    }

    /* JADX INFO: renamed from: g */
    public boolean m44612g() {
        return m44585a(C3944i.m44755f());
    }

    /* JADX INFO: renamed from: h */
    public JSONObject m44613h() {
        return this.f52037a;
    }

    /* JADX INFO: renamed from: i */
    public Header m44614i() {
        if (this.f52038b == null) {
            Header header = new Header(C3944i.m44756g());
            this.f52038b = header;
            m44592a(header);
        }
        return this.f52038b;
    }
}
