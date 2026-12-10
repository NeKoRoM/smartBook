package com.apm.insight.p034l;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.entity.C3926a;
import com.apm.insight.p022b.C3908f;
import com.apm.insight.runtime.p035a.C4001b;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.l.a */
/* JADX INFO: loaded from: classes10.dex */
public final class C3966a {

    /* JADX INFO: renamed from: a */
    private static String f52236a;

    /* JADX INFO: renamed from: b */
    private static Class<?> f52237b;

    /* JADX INFO: renamed from: c */
    private static Field f52238c;

    /* JADX INFO: renamed from: d */
    private static Field f52239d;

    /* JADX INFO: renamed from: e */
    private static boolean f52240e;

    /* JADX INFO: renamed from: a */
    private static long m44892a(int i3) {
        if (i3 < 0) {
            return 0L;
        }
        return ((long) i3) * 1024;
    }

    /* JADX INFO: renamed from: a */
    public static ActivityManager.ProcessErrorStateInfo m44893a(Context context, int i3) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        int i4 = 0;
        while (i4 < i3) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.pid == iMyPid && processErrorStateInfo.condition == 2) {
                        return processErrorStateInfo;
                    }
                }
            }
            i4++;
            if (i3 == i4 || C3908f.m44475a()) {
                break;
            }
            SystemClock.sleep(200L);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static String m44894a() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int i3 = bufferedReader.read();
                    if (i3 <= 0) {
                        String string = sb.toString();
                        C3975j.m44967a(bufferedReader);
                        return string;
                    }
                    sb.append((char) i3);
                }
            } catch (Throwable unused) {
                C3975j.m44967a(bufferedReader);
                return null;
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44895a(Context context, JSONObject jSONObject) {
        try {
            m44897a(jSONObject);
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                m44900b(jSONObject, activityManager);
            }
            m44898a(jSONObject, activityManager);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44896a(String str) {
        f52236a = str;
    }

    /* JADX INFO: renamed from: a */
    private static void m44897a(JSONObject jSONObject) throws JSONException {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("dalvikPrivateDirty", m44892a(memoryInfo.dalvikPrivateDirty));
        jSONObject2.put("dalvikPss", m44892a(memoryInfo.dalvikPss));
        jSONObject2.put("dalvikSharedDirty", m44892a(memoryInfo.dalvikSharedDirty));
        jSONObject2.put("nativePrivateDirty", m44892a(memoryInfo.nativePrivateDirty));
        jSONObject2.put("nativePss", m44892a(memoryInfo.nativePss));
        jSONObject2.put("nativeSharedDirty", m44892a(memoryInfo.nativeSharedDirty));
        jSONObject2.put("otherPrivateDirty", m44892a(memoryInfo.otherPrivateDirty));
        jSONObject2.put("otherPss", m44892a(memoryInfo.otherPss));
        jSONObject2.put("otherSharedDirty", memoryInfo.otherSharedDirty);
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                String memoryStat = memoryInfo.getMemoryStat("summary.graphics");
                if (!TextUtils.isEmpty(memoryStat)) {
                    jSONObject2.put("summary.graphics", m44892a(Integer.parseInt(memoryStat)));
                }
            } catch (Throwable unused) {
            }
        }
        jSONObject2.put("totalPrivateClean", C3968c.m44908a(memoryInfo));
        jSONObject2.put("totalPrivateDirty", memoryInfo.getTotalPrivateDirty());
        jSONObject2.put("totalPss", m44892a(memoryInfo.getTotalPss()));
        jSONObject2.put("totalSharedClean", C3968c.m44909b(memoryInfo));
        jSONObject2.put("totalSharedDirty", m44892a(memoryInfo.getTotalSharedDirty()));
        jSONObject2.put("totalSwappablePss", m44892a(C3968c.m44910c(memoryInfo)));
        jSONObject.put("memory_info", jSONObject2);
    }

    /* JADX INFO: renamed from: a */
    private static void m44898a(JSONObject jSONObject, ActivityManager activityManager) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        C3926a.m44581a(jSONObject, "filters", "native_heap_leak", String.valueOf(Debug.getNativeHeapAllocatedSize() > 209715200));
        jSONObject2.put("native_heap_size", Debug.getNativeHeapSize());
        jSONObject2.put("native_heap_alloc_size", Debug.getNativeHeapAllocatedSize());
        jSONObject2.put("native_heap_free_size", Debug.getNativeHeapFreeSize());
        Runtime runtime = Runtime.getRuntime();
        long jMaxMemory = runtime.maxMemory();
        long jFreeMemory = runtime.freeMemory();
        long j3 = runtime.totalMemory();
        jSONObject2.put("max_memory", jMaxMemory);
        jSONObject2.put("free_memory", jFreeMemory);
        jSONObject2.put("total_memory", j3);
        C3926a.m44581a(jSONObject, "filters", "java_heap_leak", String.valueOf(((float) (j3 - jFreeMemory)) > ((float) jMaxMemory) * 0.95f));
        if (activityManager != null) {
            jSONObject2.put("memory_class", activityManager.getMemoryClass());
            jSONObject2.put("large_memory_class", activityManager.getLargeMemoryClass());
        }
        jSONObject.put("app_memory_info", jSONObject2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44899a(Context context) {
        if (context == null) {
            return C4001b.m45249d().m45276f();
        }
        return C4001b.m45249d().m45276f() || m44905f(context);
    }

    /* JADX INFO: renamed from: b */
    private static void m44900b(JSONObject jSONObject, ActivityManager activityManager) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        jSONObject2.put("availMem", memoryInfo.availMem);
        jSONObject2.put("lowMemory", memoryInfo.lowMemory);
        jSONObject2.put("threshold", memoryInfo.threshold);
        jSONObject2.put("totalMem", C3978m.m44998a(memoryInfo));
        jSONObject.put("sys_memory_info", jSONObject2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m44901b(Context context) {
        String strM44902c = m44902c(context);
        if (strM44902c != null && strM44902c.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            return false;
        }
        if (strM44902c == null || !strM44902c.equals(context.getPackageName())) {
            return strM44902c != null && strM44902c.equals(context.getApplicationInfo().processName);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static String m44902c(Context context) {
        if (!TextUtils.isEmpty(f52236a)) {
            return f52236a;
        }
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        String str = runningAppProcessInfo.processName;
                        f52236a = str;
                        return str;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        String strM44894a = m44894a();
        f52236a = strM44894a;
        return strM44894a == null ? "" : strM44894a;
    }

    /* JADX INFO: renamed from: d */
    public static String m44903d(Context context) {
        Class<?> clsM44906g = m44906g(context);
        if (f52238c == null && clsM44906g != null) {
            try {
                f52238c = clsM44906g.getDeclaredField("VERSION_NAME");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = f52238c;
        if (field == null) {
            return "";
        }
        try {
            return String.valueOf(field.get(null));
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m44904e(Context context) {
        Class<?> clsM44906g = m44906g(context);
        if (f52239d == null && clsM44906g != null) {
            try {
                f52239d = clsM44906g.getDeclaredField("VERSION_CODE");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = f52239d;
        if (field == null) {
            return -1;
        }
        try {
            return ((Integer) field.get(null)).intValue();
        } catch (Throwable unused2) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: f */
    private static boolean m44905f(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String packageName = context.getPackageName();
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.importance == 100) {
                        return packageName.equals(runningAppProcessInfo.pkgList[0]);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private static Class<?> m44906g(Context context) {
        if (f52237b == null && !f52240e) {
            try {
                f52237b = Class.forName(context.getPackageName() + ".BuildConfig");
            } catch (ClassNotFoundException unused) {
            }
            f52240e = true;
        }
        return f52237b;
    }
}
