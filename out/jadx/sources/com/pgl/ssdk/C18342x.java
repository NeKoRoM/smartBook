package com.pgl.ssdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.pgl.ssdk.ces.C18316a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.pgl.ssdk.x */
/* JADX INFO: loaded from: classes11.dex */
public class C18342x {

    /* JADX INFO: renamed from: a */
    private static int f130560a = -1;

    /* JADX INFO: renamed from: b */
    private static int f130561b = -1;

    /* JADX INFO: renamed from: a */
    private static boolean m119342a(Context context) {
        List<ActivityManager.AppTask> appTasks;
        if (context != null && (appTasks = ((ActivityManager) context.getSystemService("activity")).getAppTasks()) != null && !appTasks.isEmpty()) {
            for (ActivityManager.AppTask appTask : appTasks) {
                if (appTask.getTaskInfo() != null && m119343a(appTask.getTaskInfo().baseIntent)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m119343a(Intent intent) {
        return (intent == null || (intent.getFlags() & 8388608) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static void m119344b(Context context) {
        try {
            if (f130560a == -1 || f130561b == -1) {
                m119346d(context);
            }
            if (m119342a(context)) {
                f130560a++;
            }
            f130561b++;
            if (f130560a != 0) {
                m119347e(context);
                C18316a.meta(160, null, new int[]{f130560a, f130561b});
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m119345c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m119346d(Context context) {
        String strM119230a = C18301L.m119230a(context, "hac_date", null);
        if (!TextUtils.isEmpty(strM119230a)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            if (strM119230a.equals(simpleDateFormat.format(new Date()))) {
                SharedPreferences sharedPreferencesM119229a = C18301L.m119229a(context);
                int i3 = sharedPreferencesM119229a != null ? sharedPreferencesM119229a.getInt("hac", -1) : -1;
                SharedPreferences sharedPreferencesM119229a2 = C18301L.m119229a(context);
                int i4 = sharedPreferencesM119229a2 != null ? sharedPreferencesM119229a2.getInt("tac", -1) : -1;
                if (i3 != -1 && i4 != -1) {
                    f130560a = i3;
                    f130561b = i4;
                    return;
                }
            }
        }
        f130560a = 0;
        f130561b = 0;
    }

    /* JADX INFO: renamed from: e */
    private static void m119347e(Context context) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        C18301L.m119231b(context, "hac_date", simpleDateFormat.format(new Date()));
        int i3 = f130560a;
        SharedPreferences sharedPreferencesM119229a = C18301L.m119229a(context);
        if (sharedPreferencesM119229a != null) {
            sharedPreferencesM119229a.edit().putInt("hac", i3).apply();
        }
        int i4 = f130561b;
        SharedPreferences sharedPreferencesM119229a2 = C18301L.m119229a(context);
        if (sharedPreferencesM119229a2 != null) {
            sharedPreferencesM119229a2.edit().putInt("tac", i4).apply();
        }
    }
}
