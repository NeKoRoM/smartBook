package com.apm.insight.nativecrash;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.apm.insight.C3902b;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.entity.C3926a;
import com.apm.insight.p021a.C3899a;
import com.apm.insight.p022b.C3909g;
import com.apm.insight.p022b.C3913k;
import com.apm.insight.p023c.C3917b;
import com.apm.insight.p033k.C3954b;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.p034l.C3986u;
import com.apm.insight.runtime.C3999a;
import com.apm.insight.runtime.C4025o;
import com.apm.insight.runtime.p035a.AbstractC4002c;
import com.apm.insight.runtime.p035a.C4005f;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.nativecrash.b */
/* JADX INFO: loaded from: classes11.dex */
public class C3992b {
    /* JADX INFO: renamed from: a */
    public static int m45145a() {
        return 6;
    }

    /* JADX INFO: renamed from: a */
    private static void m45147a(String str, String str2, String str3) {
        for (ICrashCallback iCrashCallback : C4025o.m45367a().m45313d()) {
            try {
                if (iCrashCallback instanceof C3902b) {
                    ((C3902b) iCrashCallback).m44426a(CrashType.NATIVE, str, str3, str2);
                } else {
                    iCrashCallback.onCrash(CrashType.NATIVE, str, null);
                }
            } catch (Throwable th) {
                C3915c.m44529a().m44537a("NPTH_CATCH", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    /* JADX INFO: renamed from: b */
    public static String m45148b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (C14170v8.h.f104162Z.equalsIgnoreCase(str)) {
            return C3986u.m45077a(Looper.getMainLooper().getThread().getStackTrace());
        }
        ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        int iActiveCount = threadGroup.activeCount();
        Thread[] threadArr = new Thread[iActiveCount + (iActiveCount / 2)];
        int iEnumerate = threadGroup.enumerate(threadArr);
        for (int i3 = 0; i3 < iEnumerate; i3++) {
            String name = threadArr[i3].getName();
            if (!TextUtils.isEmpty(name) && (name.equals(str) || name.startsWith(str) || name.endsWith(str))) {
                return C3986u.m45077a(threadArr[i3].getStackTrace());
            }
        }
        try {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                String name2 = entry.getKey().getName();
                if (!name2.equals(str) && !name2.startsWith(str) && !name2.endsWith(str)) {
                }
                return C3986u.m45077a(entry.getValue());
            }
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
        }
        return "";
    }

    @Keep
    public static void onNativeCrash(final String str) {
        String strM45201c;
        String strM45197a;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C3981p.m45041a((Object) "[onNativeCrash] enter");
        try {
            try {
                C3954b.m44795a().m44817b();
                final File fileM45018e = C3979n.m45018e(new File(C3979n.m45000a(), C3944i.m44755f()));
                C3926a c3926aM45300a = C4005f.m45298a().m45300a(CrashType.NATIVE, null, new AbstractC4002c.a() { // from class: com.apm.insight.nativecrash.b.1
                    @Override // com.apm.insight.runtime.p035a.AbstractC4002c.a
                    /* JADX INFO: renamed from: a */
                    public C3926a mo44695a(int i3, C3926a c3926a) {
                        String str2;
                        String str3 = C13781a.f101796g;
                        if (i3 != 1) {
                            if (i3 == 2) {
                                JSONArray jSONArrayM44503c = C3909g.m44478b().m44503c();
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                JSONObject jSONObjectM44508a = C3909g.m44478b().m44500a(jUptimeMillis).m44508a();
                                JSONArray jSONArrayM44526a = C3913k.m44526a(100, jUptimeMillis);
                                c3926a.m44599a("history_message", (Object) jSONArrayM44503c);
                                c3926a.m44599a("current_message", jSONObjectM44508a);
                                c3926a.m44599a("pending_messages", (Object) jSONArrayM44526a);
                                c3926a.m44594a("disable_looper_monitor", String.valueOf(C3999a.m45216d()));
                                c3926a.m44594a("npth_force_apm_crash", String.valueOf(C3917b.m44533a()));
                            } else if (i3 != 3) {
                                if (i3 == 4) {
                                    C3966a.m44895a(C3944i.m44756g(), c3926a.m44613h());
                                }
                            } else if (C3999a.m45217e()) {
                                c3926a.m44599a("all_thread_stacks", C3986u.m45090b(str));
                                str2 = "has_all_thread_stack";
                            }
                            return c3926a;
                        }
                        String str4 = str;
                        if (str4 != null && str4.length() != 0) {
                            c3926a.m44599a("java_data", (Object) C3992b.m45148b(str));
                        }
                        if (!Npth.hasCrashWhenNativeCrash()) {
                            str3 = "false";
                        }
                        str2 = "crash_after_crash";
                        c3926a.m44594a(str2, str3);
                        return c3926a;
                    }

                    @Override // com.apm.insight.runtime.p035a.AbstractC4002c.a
                    /* JADX INFO: renamed from: a */
                    public C3926a mo44696a(int i3, C3926a c3926a, boolean z2) {
                        try {
                            JSONObject jSONObjectM44613h = c3926a.m44613h();
                            if (jSONObjectM44613h.length() > 0) {
                                C3973h.m44944a(new File(fileM45018e.getAbsolutePath() + '.' + i3), jSONObjectM44613h, false);
                            }
                        } catch (IOException e3) {
                            C3915c.m44529a().m44537a("NPTH_CATCH", e3);
                        }
                        if (i3 == 0) {
                            C3899a.m44421a().m44425b();
                            C3899a.m44421a().m44422a(CrashType.NATIVE, jCurrentTimeMillis, C3944i.m44755f());
                        }
                        return c3926a;
                    }

                    @Override // com.apm.insight.runtime.p035a.AbstractC4002c.a
                    /* JADX INFO: renamed from: a */
                    public void mo44697a(Throwable th) {
                    }
                }, true);
                JSONObject jSONObjectM44613h = c3926aM45300a.m44613h();
                if (jSONObjectM44613h != null && jSONObjectM44613h.length() != 0) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j3 = jCurrentTimeMillis2 - jCurrentTimeMillis;
                    try {
                        jSONObjectM44613h.put("java_end", jCurrentTimeMillis2);
                        c3926aM45300a.m44601b("crash_cost", String.valueOf(j3));
                        c3926aM45300a.m44594a("crash_cost", String.valueOf(j3 / 1000));
                    } catch (Throwable unused) {
                    }
                    File file = new File(fileM45018e.getAbsolutePath() + ".tmp");
                    C3973h.m44944a(file, jSONObjectM44613h, false);
                    file.renameTo(fileM45018e);
                }
                if (C4025o.m45367a().m45313d().isEmpty()) {
                    return;
                }
                File file2 = new File(C3979n.m45000a(), C3944i.m44755f());
                C3995e c3995e = new C3995e(file2);
                c3995e.m45200b(file2);
                strM45201c = c3995e.m45201c();
                strM45197a = c3995e.m45197a();
                m45147a(strM45201c, strM45197a, str);
            } catch (Throwable th) {
                try {
                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                    if (C4025o.m45367a().m45313d().isEmpty()) {
                        return;
                    }
                    File file3 = new File(C3979n.m45000a(), C3944i.m44755f());
                    C3995e c3995e2 = new C3995e(file3);
                    c3995e2.m45200b(file3);
                    strM45201c = c3995e2.m45201c();
                    strM45197a = c3995e2.m45197a();
                } catch (Throwable th2) {
                    try {
                        if (!C4025o.m45367a().m45313d().isEmpty()) {
                            File file4 = new File(C3979n.m45000a(), C3944i.m44755f());
                            C3995e c3995e3 = new C3995e(file4);
                            c3995e3.m45200b(file4);
                            m45147a(c3995e3.m45201c(), c3995e3.m45197a(), str);
                        }
                    } catch (Throwable unused2) {
                        m45147a("", null, str);
                    }
                    throw th2;
                }
            }
        } catch (Throwable unused3) {
            m45147a("", null, str);
        }
    }
}
