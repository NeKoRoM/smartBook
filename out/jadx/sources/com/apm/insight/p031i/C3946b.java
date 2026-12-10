package com.apm.insight.p031i;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.C3926a;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p022b.C3909g;
import com.apm.insight.p022b.C3913k;
import com.apm.insight.p023c.C3917b;
import com.apm.insight.p029g.C3935a;
import com.apm.insight.p029g.InterfaceC3937c;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3982q;
import com.apm.insight.p034l.C3986u;
import com.apm.insight.runtime.C3999a;
import com.apm.insight.runtime.C4021k;
import com.apm.insight.runtime.p035a.AbstractC4002c;
import com.apm.insight.runtime.p035a.C4001b;
import com.apm.insight.runtime.p035a.C4005f;
import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;
import ru.yoomoney.sdk.yooprofiler.YooProfilerImpl;

/* JADX INFO: renamed from: com.apm.insight.i.b */
/* JADX INFO: loaded from: classes10.dex */
public class C3946b implements InterfaceC3937c {

    /* JADX INFO: renamed from: a */
    private Context f52131a;

    public C3946b(@NonNull Context context) {
        this.f52131a = context;
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m44774b(final long j3, final Thread thread, final Throwable th, final String str, File file, final String str2, final boolean z2) {
        final File file2 = new File(C3979n.m45001a(this.f52131a), str);
        C3935a.m44667a().m44684a(file2.getName());
        file2.mkdirs();
        C3973h.m44963f(file2);
        final boolean zM45095c = C3986u.m45095c(th);
        C3926a c3926aM45300a = C4005f.m45298a().m45300a(CrashType.LAUNCH, null, new AbstractC4002c.a() { // from class: com.apm.insight.i.b.1

            /* JADX INFO: renamed from: a */
            long f52132a = 0;

            @Override // com.apm.insight.runtime.p035a.AbstractC4002c.a
            /* JADX INFO: renamed from: a */
            public C3926a mo44695a(int i3, C3926a c3926a) {
                String str3;
                String strValueOf;
                this.f52132a = SystemClock.uptimeMillis();
                if (i3 == 0) {
                    c3926a.m44599a("stack", (Object) C3986u.m45074a(th));
                    c3926a.m44599a(YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME, "start_crash");
                    c3926a.m44599a("isOOM", Boolean.valueOf(zM45095c));
                    c3926a.m44599a("crash_time", Long.valueOf(j3));
                    c3926a.m44599a("launch_mode", Integer.valueOf(C4001b.m45238b()));
                    c3926a.m44599a("launch_time", Long.valueOf(C4001b.m45243c()));
                    String str4 = str2;
                    if (str4 != null) {
                        c3926a.m44599a("crash_md5", (Object) str4);
                        c3926a.m44594a("crash_md5", str2);
                        boolean z3 = z2;
                        if (z3) {
                            str3 = "has_ignore";
                            strValueOf = String.valueOf(z3);
                            c3926a.m44594a(str3, strValueOf);
                        }
                    }
                } else if (i3 == 1) {
                    c3926a.m44599a("timestamp", Long.valueOf(j3));
                    c3926a.m44599a("main_process", Boolean.valueOf(C3966a.m44901b(C3946b.this.f52131a)));
                    c3926a.m44599a("crash_type", CrashType.JAVA);
                    Thread thread2 = thread;
                    c3926a.m44599a("crash_thread_name", (Object) (thread2 != null ? thread2.getName() : ""));
                    c3926a.m44599a(ScarConstants.TOKEN_ID_KEY, Integer.valueOf(Process.myTid()));
                    c3926a.m44594a("crash_after_crash", Npth.hasCrashWhenJavaCrash() ? C13781a.f101796g : "false");
                    c3926a.m44594a("crash_after_native", NativeImpl.m45128d() ? C13781a.f101796g : "false");
                    C3935a.m44667a().m44685a(thread, th, true, c3926a);
                } else if (i3 == 2) {
                    if (zM45095c) {
                        C3966a.m44895a(C3946b.this.f52131a, c3926a.m44613h());
                    }
                    c3926a.m44599a("launch_did", (Object) C3945a.m44771a(C3946b.this.f52131a));
                    JSONArray jSONArrayM44503c = C3909g.m44478b().m44503c();
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    JSONObject jSONObjectM44508a = C3909g.m44478b().m44500a(jUptimeMillis).m44508a();
                    JSONArray jSONArrayM44526a = C3913k.m44526a(100, jUptimeMillis);
                    c3926a.m44599a("history_message", (Object) jSONArrayM44503c);
                    c3926a.m44599a("current_message", jSONObjectM44508a);
                    c3926a.m44599a("pending_messages", (Object) jSONArrayM44526a);
                    c3926a.m44594a("disable_looper_monitor", String.valueOf(C3999a.m45216d()));
                    strValueOf = String.valueOf(C3917b.m44533a());
                    str3 = "npth_force_apm_crash";
                    c3926a.m44594a(str3, strValueOf);
                } else if (i3 == 3) {
                    JSONObject jSONObjectM45090b = C3986u.m45090b(Thread.currentThread().getName());
                    if (jSONObjectM45090b != null) {
                        c3926a.m44599a("all_thread_stacks", jSONObjectM45090b);
                    }
                    c3926a.m44599a("logcat", (Object) C4021k.m45349b(C3944i.m44755f()));
                } else if (i3 != 4) {
                    if (i3 == 5) {
                        c3926a.m44599a("crash_uuid", (Object) str);
                    }
                } else if (!zM45095c) {
                    C3966a.m44895a(C3946b.this.f52131a, c3926a.m44613h());
                }
                return c3926a;
            }

            @Override // com.apm.insight.runtime.p035a.AbstractC4002c.a
            /* JADX INFO: renamed from: a */
            public C3926a mo44696a(int i3, C3926a c3926a, boolean z3) {
                if (C3982q.m45053a(C3982q.m45054b(i3))) {
                    return c3926a;
                }
                try {
                    C3973h.m44944a(new File(file2, file2.getName() + "." + i3), c3926a.m44613h(), false);
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                return c3926a;
            }

            @Override // com.apm.insight.runtime.p035a.AbstractC4002c.a
            /* JADX INFO: renamed from: a */
            public void mo44697a(Throwable th2) {
            }
        }, true);
        long jCurrentTimeMillis = System.currentTimeMillis() - j3;
        try {
            c3926aM45300a.m44594a("crash_type", "normal");
            c3926aM45300a.m44601b("crash_cost", String.valueOf(jCurrentTimeMillis));
            c3926aM45300a.m44594a("crash_cost", String.valueOf(jCurrentTimeMillis / 1000));
        } catch (Throwable th2) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th2);
        }
        if (C3982q.m45053a(4)) {
            return;
        }
        if (Npth.isStopUpload() || C3982q.m45053a(C13781a.f101803n)) {
        }
    }

    @Override // com.apm.insight.p029g.InterfaceC3937c
    /* JADX INFO: renamed from: a */
    public void mo44691a(long j3, Thread thread, Throwable th, String str, File file, String str2, boolean z2) {
        m44774b(j3, thread, th, str, file, str2, z2);
    }

    @Override // com.apm.insight.p029g.InterfaceC3937c
    /* JADX INFO: renamed from: a */
    public boolean mo44692a(Throwable th) {
        return true;
    }
}
