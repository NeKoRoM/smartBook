package com.apm.insight.p028f;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C3927b;
import com.apm.insight.entity.C3928c;
import com.apm.insight.p033k.C3959g;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.p034l.C3986u;
import com.apm.insight.runtime.C4026p;
import com.apm.insight.runtime.p035a.C4005f;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.f.b */
/* JADX INFO: loaded from: classes13.dex */
public final class C3933b {
    @Nullable
    /* JADX INFO: renamed from: a */
    private static String m44652a(StackTraceElement[] stackTraceElementArr, int i3) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i3 < stackTraceElementArr.length) {
            C3986u.m45078a(stackTraceElementArr[i3], sb);
            i3++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m44654a(final Object obj, final Throwable th, final String str, final boolean z2, final Map<String, String> map, final String str2, @NonNull final String str3) {
        try {
            C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.f.b.2
                @Override // java.lang.Runnable
                public void run() {
                    C3933b.m44664c(obj, th, str, z2, map, str2, str3);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44655a(Throwable th, String str, boolean z2) {
        m44656a(th, str, z2, "core_exception_monitor");
    }

    /* JADX INFO: renamed from: a */
    public static void m44656a(Throwable th, String str, boolean z2, @NonNull String str2) {
        m44657a(th, str, z2, (Map<String, String>) null, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m44657a(final Throwable th, final String str, final boolean z2, final Map<String, String> map, @NonNull final String str2) {
        try {
            C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.f.b.1
                @Override // java.lang.Runnable
                public void run() {
                    C3933b.m44661b((Object) null, th, str, z2, (Map<String, String>) map, str2);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m44658a(Map<String, String> map, C3928c c3928c) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
                c3928c.m44599a("custom", jSONObject);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44660a(final StackTraceElement[] stackTraceElementArr, final int i3, @Nullable final String str, final String str2, final Map<String, String> map) {
        try {
            C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.f.b.3
                @Override // java.lang.Runnable
                public void run() {
                    C3933b.m44663b(stackTraceElementArr, i3, str, str2, "core_exception_monitor", (Map<String, String>) map);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m44661b(Object obj, Throwable th, String str, boolean z2, Map<String, String> map, @NonNull String str2) {
        m44664c(obj, th, str, z2, map, "EnsureNotReachHere", str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m44663b(StackTraceElement[] stackTraceElementArr, int i3, @Nullable String str, String str2, @NonNull String str3, Map<String, String> map) {
        StackTraceElement stackTraceElement;
        if (stackTraceElementArr != null) {
            try {
                if (stackTraceElementArr.length > i3 + 1 && (stackTraceElement = stackTraceElementArr[i3]) != null) {
                    String strM44652a = m44652a(stackTraceElementArr, i3);
                    if (TextUtils.isEmpty(strM44652a)) {
                        return;
                    }
                    C3928c c3928cM44629a = C3928c.m44629a(stackTraceElement, strM44652a, str, Thread.currentThread().getName(), true, str2, str3);
                    m44658a(map, c3928cM44629a);
                    C4005f.m45298a().m45299a(CrashType.ENSURE, c3928cM44629a);
                    C3959g.m44858a(c3928cM44629a);
                    C3981p.m45047b("[report] " + str);
                }
            } catch (Throwable th) {
                C3981p.m45048b(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m44664c(Object obj, Throwable th, String str, boolean z2, Map<String, String> map, String str2, @NonNull String str3) {
        if (th == null) {
            return;
        }
        try {
            StackTraceElement[] stackTrace = th.getStackTrace();
            StackTraceElement stackTraceElement = stackTrace[0];
            if (stackTraceElement == null) {
                return;
            }
            String strM45074a = C3986u.m45074a(th);
            if (TextUtils.isEmpty(strM45074a)) {
                return;
            }
            C3928c c3928cM44629a = C3928c.m44629a(stackTraceElement, strM45074a, str, Thread.currentThread().getName(), z2, str2, str3);
            if (obj != null) {
                c3928cM44629a.m44599a("exception_line_num", (Object) C3927b.m44618a(obj, th, stackTrace));
            }
            m44658a(map, c3928cM44629a);
            C4005f.m45298a().m45299a(CrashType.ENSURE, c3928cM44629a);
            C3959g.m44859a(obj, c3928cM44629a);
            C3981p.m45047b("[reportException] " + str);
        } catch (Throwable th2) {
            C3981p.m45048b(th2);
        }
    }
}
