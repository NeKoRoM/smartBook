package com.apm.insight.p022b;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.C3915c;
import com.apm.insight.InterfaceC3931f;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3982q;
import com.apm.insight.p034l.C3986u;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.b.d */
/* JADX INFO: loaded from: classes12.dex */
public class C3906d {

    /* JADX INFO: renamed from: a */
    private static String f51920a = null;

    /* JADX INFO: renamed from: b */
    private static long f51921b = -1;

    /* JADX INFO: renamed from: c */
    private static boolean f51922c;

    /* JADX INFO: renamed from: d */
    private static FileObserver f51923d;

    /* JADX INFO: renamed from: e */
    private static ActivityManager.ProcessErrorStateInfo f51924e;

    /* JADX INFO: renamed from: a */
    static String m44465a(Context context, int i3) {
        if (C3982q.m45053a(256)) {
            f51922c = false;
            return "TEST_ANR_INFO";
        }
        if (SystemClock.uptimeMillis() - f51921b < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            return null;
        }
        try {
            ActivityManager.ProcessErrorStateInfo processErrorStateInfoM44893a = C3966a.m44893a(context, i3);
            if (processErrorStateInfoM44893a != null && Process.myPid() == processErrorStateInfoM44893a.pid) {
                ActivityManager.ProcessErrorStateInfo processErrorStateInfo = f51924e;
                if (processErrorStateInfo != null && C3903a.m44430a(processErrorStateInfo, processErrorStateInfoM44893a)) {
                    return null;
                }
                f51924e = processErrorStateInfoM44893a;
                f51920a = null;
                f51921b = SystemClock.uptimeMillis();
                f51922c = false;
                return C3903a.m44429a(processErrorStateInfoM44893a);
            }
        } catch (Throwable unused) {
        }
        String str = f51920a;
        if (str == null) {
            return null;
        }
        f51922c = true;
        f51920a = null;
        f51921b = SystemClock.uptimeMillis();
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m44467a(boolean z2) {
        try {
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("thread_number", 1);
            jSONObject.put("mainStackFromTrace", C3986u.m45077a(stackTrace));
            return jSONObject;
        } catch (Throwable th) {
            C3915c.m44529a().m44537a("NPTH_CATCH", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44468a(final String str, final InterfaceC3931f interfaceC3931f) {
        FileObserver fileObserver = f51923d;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        FileObserver fileObserver2 = new FileObserver(str, 136) { // from class: com.apm.insight.b.d.1
            @Override // android.os.FileObserver
            public void onEvent(int i3, @Nullable String str2) {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    String unused = C3906d.f51920a = interfaceC3931f.m44650a(str, str2);
                } catch (Throwable th) {
                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                }
            }
        };
        f51923d = fileObserver2;
        fileObserver2.startWatching();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44469a() {
        return f51922c;
    }

    /* JADX INFO: renamed from: b */
    public static void m44470b() {
        f51924e = null;
    }
}
