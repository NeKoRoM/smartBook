package com.apm.insight.nativecrash;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.p022b.C3906d;
import com.apm.insight.p022b.C3908f;
import com.apm.insight.p022b.C3909g;
import com.apm.insight.p030h.C3942b;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3985t;
import com.apm.insight.p034l.C3988w;
import java.io.File;

/* JADX INFO: loaded from: classes12.dex */
public class NativeImpl {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f52273a = false;

    /* JADX INFO: renamed from: b */
    private static volatile boolean f52274b = false;

    /* JADX INFO: renamed from: c */
    private static boolean f52275c = true;

    /* JADX INFO: renamed from: a */
    public static int m45110a(int i3) {
        if (f52273a && i3 >= 0) {
            try {
                return doLock("", i3);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static String m45111a(String str) {
        if (f52273a) {
            return doGetCrashHeader(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m45112a(int i3, String str) {
        if (!f52273a || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            doWriteFile(i3, str, str.length());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45113a(long j3) {
    }

    /* JADX INFO: renamed from: a */
    public static void m45114a(File file) {
        if (f52273a) {
            doRebuildTombstone(C3979n.m45011c(file).getAbsolutePath(), C3979n.m45007b(file).getAbsolutePath(), C3979n.m45015d(file).getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45115a(String str, String str2, String str3) {
        if (f52273a) {
            try {
                doDumpLogcat(str, str2, str3);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45116a(boolean z2) {
        f52275c = z2;
        if (f52273a) {
            doSetResendSigQuit(z2 ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45117a() {
        if (f52274b) {
            return f52273a;
        }
        f52274b = true;
        if (!f52273a) {
            f52273a = C3985t.m45072a("apminsighta");
        }
        return f52273a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45118a(@NonNull Context context) {
        String strM44724a;
        boolean zM45117a = m45117a();
        if (zM45117a) {
            String str = C3979n.m45031j(context) + "/apminsight";
            if (new File(context.getApplicationInfo().nativeLibraryDir, "libapminsightb.so").exists()) {
                strM44724a = context.getApplicationInfo().nativeLibraryDir;
            } else {
                strM44724a = C3942b.m44724a();
                C3942b.m44727b("apminsightb");
            }
            doStart(Build.VERSION.SDK_INT, strM44724a, str, C3944i.m44755f(), C3944i.m44761l());
        }
        return zM45117a;
    }

    /* JADX INFO: renamed from: b */
    public static int m45119b() {
        if (f52273a) {
            return doCreateCallbackThread();
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static void m45120b(int i3) {
        if (f52273a) {
            try {
                doCloseFile(i3);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m45121b(long j3) {
        if (f52273a) {
            try {
                doSetAlogFlushAddr(j3);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m45122b(String str) {
        if (f52273a) {
            doDumpHprof(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m45123c(String str) {
        if (f52273a && !TextUtils.isEmpty(str)) {
            try {
                return doLock(str, -1);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static long m45124c(int i3) {
        if (f52273a) {
            return doGetThreadCpuTime(i3);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public static void m45125c() {
    }

    /* JADX INFO: renamed from: c */
    public static void m45126c(long j3) {
        if (f52273a) {
            try {
                doSetAlogLogDirAddr(j3);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m45127d(String str) {
        if (f52273a) {
            try {
                doDumpMemInfo(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m45128d() {
        if (!f52273a) {
            return false;
        }
        try {
            return doCheckNativeCrash();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Keep
    private static native boolean doCheckNativeCrash();

    @Keep
    private static native void doCloseFile(int i3);

    @Keep
    private static native int doCreateCallbackThread();

    @Keep
    private static native void doDump(String str);

    @Keep
    private static native void doDumpFds(String str);

    @Keep
    private static native void doDumpHprof(String str);

    @Keep
    private static native void doDumpLogcat(String str, String str2, String str3);

    @Keep
    private static native void doDumpMaps(String str);

    @Keep
    private static native void doDumpMemInfo(String str);

    @Keep
    private static native void doDumpThreads(String str);

    @Keep
    private static native long doGetAppCpuTime();

    @Keep
    private static native long doGetChildCpuTime();

    @Keep
    private static native String doGetCrashHeader(String str);

    @Keep
    private static native long doGetDeviceCpuTime();

    @Keep
    private static native int doGetFDCount();

    @Keep
    private static native String[] doGetFdDump(int i3, int i4, int[] iArr, String[] strArr);

    @Keep
    private static native long doGetFreeMemory();

    @Keep
    private static native long doGetThreadCpuTime(int i3);

    @Keep
    private static native int doGetThreadsCount();

    @Keep
    private static native long doGetTotalMemory();

    @Keep
    private static native long doGetVMSize();

    @Keep
    private static native void doInitThreadDump();

    @Keep
    private static native int doLock(String str, int i3);

    @Keep
    private static native int doOpenFile(String str);

    @Keep
    private static native void doRebuildTombstone(String str, String str2, String str3);

    @Keep
    private static native void doSetAlogConfigPath(String str);

    @Keep
    private static native void doSetAlogFlushAddr(long j3);

    @Keep
    private static native void doSetAlogLogDirAddr(long j3);

    @Keep
    private static native void doSetResendSigQuit(int i3);

    @Keep
    private static native void doSetUploadEnd();

    @Keep
    private static native void doSignalMainThread();

    @Keep
    private static native int doStart(int i3, String str, String str2, String str3, int i4);

    @Keep
    private static native void doStartAnrMonitor(int i3);

    @Keep
    private static native void doWriteFile(int i3, String str, int i4);

    /* JADX INFO: renamed from: e */
    public static void m45129e(String str) {
        if (f52273a) {
            try {
                doDumpFds(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m45130e() {
        if (!f52273a) {
            return false;
        }
        try {
            return is64Bit();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m45131f() {
        C3988w.m45108a(new Runnable() { // from class: com.apm.insight.nativecrash.NativeImpl.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    NativeImpl.m45141l();
                } catch (Throwable th) {
                    try {
                        C3915c.m44530a(th, "NPTH_ANR_MONITOR_ERROR");
                    } catch (Throwable unused) {
                    }
                }
            }
        }, "NPTH-AnrMonitor");
    }

    /* JADX INFO: renamed from: f */
    public static void m45132f(String str) {
        if (f52273a) {
            try {
                doDumpMaps(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m45133g(String str) {
        if (f52273a) {
            try {
                doDumpThreads(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m45134g() {
        return f52275c;
    }

    /* JADX INFO: renamed from: h */
    public static int m45135h(String str) {
        if (!f52273a) {
            return -1;
        }
        try {
            return doOpenFile(str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m45136h() {
        if (f52273a) {
            doSignalMainThread();
        }
    }

    @Keep
    private static void handleNativeCrash(String str) {
        C3992b.onNativeCrash(str);
    }

    /* JADX INFO: renamed from: i */
    public static void m45137i() {
        if (f52273a) {
            doSetUploadEnd();
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m45138i(String str) {
        if (f52273a) {
            doDump(str);
        }
    }

    @Keep
    private static native boolean is64Bit();

    /* JADX INFO: renamed from: j */
    public static void m45139j() {
        if (f52273a) {
            doInitThreadDump();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static void m45141l() {
        if (f52273a) {
            try {
                doStartAnrMonitor(Build.VERSION.SDK_INT);
            } catch (Throwable unused) {
            }
        }
    }

    @Keep
    private static void reportEventForAnrMonitor() {
        try {
            System.currentTimeMillis();
            C3944i.m44759j();
            C3908f.m44476b(true);
            C3906d.m44470b();
            C3909g.m44477a(C3944i.m44756g()).m44479a().m44454e();
        } catch (Throwable unused) {
        }
    }
}
