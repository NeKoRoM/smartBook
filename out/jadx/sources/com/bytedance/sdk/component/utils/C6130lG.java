package com.bytedance.sdk.component.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.utils.lG */
/* JADX INFO: loaded from: classes10.dex */
public class C6130lG {
    private static String YFl;

    /* JADX INFO: renamed from: Sg */
    private static String m57494Sg() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static String m57495Sg(Context context) {
        if (!TextUtils.isEmpty(YFl)) {
            return YFl;
        }
        String strYFl = YFl();
        YFl = strYFl;
        if (!TextUtils.isEmpty(strYFl)) {
            return YFl;
        }
        String strM57494Sg = m57494Sg();
        YFl = strM57494Sg;
        if (!TextUtils.isEmpty(strM57494Sg)) {
            return YFl;
        }
        String strM57496tN = m57496tN(context);
        YFl = strM57496tN;
        return strM57496tN;
    }

    private static String YFl() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            return Application.getProcessName();
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean YFl(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return false;
        }
        return TextUtils.equals(context.getApplicationContext().getPackageName(), m57495Sg(context));
    }

    /* JADX INFO: renamed from: tN */
    private static String m57496tN(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return null;
    }
}
