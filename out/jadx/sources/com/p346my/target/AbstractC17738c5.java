package com.p346my.target;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;

/* JADX INFO: renamed from: com.my.target.c5 */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC17738c5 {

    /* JADX INFO: renamed from: a */
    public static final Integer f127947a = 1;

    /* JADX INFO: renamed from: b */
    public static boolean f127948b;

    /* JADX INFO: renamed from: a */
    public static boolean m116590a(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if ("debug_phone".equals(Settings.Secure.getString(contentResolver, "bluetooth_name"))) {
                return true;
            }
        } catch (Throwable unused) {
            AbstractC17864ja.m117088b("LoggingUtils: case 0 failure");
        }
        try {
            if ("debug_phone".equals(Settings.System.getString(contentResolver, "bluetooth_name"))) {
                return true;
            }
        } catch (Throwable unused2) {
            AbstractC17864ja.m117088b("LoggingUtils: case 1 failure");
        }
        try {
            return "debug_phone".equals(Settings.Global.getString(contentResolver, "device_name"));
        } catch (Throwable unused3) {
            AbstractC17864ja.m117088b("LoggingUtils: case 2 failure");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m116591b(Context context) {
        if (String.valueOf(f127947a).equals(AbstractC17830ha.m116947a(String.format("%s_mytarget_debug", context.getPackageName())))) {
            AbstractC17864ja.m117087a("LoggingUtils: debug data in SystemProperties has been found");
            return true;
        }
        AbstractC17864ja.m117087a("LoggingUtils: no debug data in SystemProperties");
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void m116592c(Context context) {
        if (AbstractC17864ja.f128336a || f127948b) {
            return;
        }
        f127948b = true;
        try {
            if (m116590a(context)) {
                AbstractC17864ja.f128336a = true;
                AbstractC17864ja.m117087a("LoggingUtils: debug mode is enabled by device name");
                return;
            }
            if (f127947a.equals((Integer) AbstractC17830ha.m116946a(context, "com.my.target.debugMode", Integer.class))) {
                AbstractC17864ja.f128336a = true;
                AbstractC17864ja.m117087a("LoggingUtils: debug mode is enabled by manifest metadata");
            } else if (m116591b(context)) {
                AbstractC17864ja.f128336a = true;
                AbstractC17864ja.m117087a("LoggingUtils: debug mode is enabled by system properties");
            }
        } catch (Throwable unused) {
        }
    }
}
