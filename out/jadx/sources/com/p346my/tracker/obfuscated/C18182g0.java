package com.p346my.tracker.obfuscated;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.g0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C18182g0 {

    /* JADX INFO: renamed from: a */
    private static final Integer f129842a = 1;

    /* JADX INFO: renamed from: b */
    private static final AtomicBoolean f129843b = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    static boolean m118574a(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if ("debug_phone".equals(Settings.Secure.getString(contentResolver, "bluetooth_name"))) {
                return true;
            }
        } catch (Throwable unused) {
            C18276z0.m119118b("LoggingHandler: case 0 failure");
        }
        try {
            if ("debug_phone".equals(Settings.System.getString(contentResolver, "bluetooth_name"))) {
                return true;
            }
        } catch (Throwable unused2) {
            C18276z0.m119118b("LoggingHandler: case 1 failure");
        }
        try {
            return "debug_phone".equals(Settings.Global.getString(contentResolver, "device_name"));
        } catch (Throwable unused3) {
            C18276z0.m119118b("LoggingHandler: case 2 failure");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    static boolean m118575b(Context context) {
        if (String.valueOf(f129842a).equals(C18267x0.m119103a(String.format("%s_mytracker_debug", context.getPackageName())))) {
            C18276z0.m119114a("LoggingHandler: debug data in SystemProperties has been found");
            return true;
        }
        C18276z0.m119114a("LoggingHandler: no debug data in SystemProperties");
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void m118576c(final Context context) {
        if (!f129843b.compareAndSet(false, true)) {
            C18276z0.m119114a("LoggingHandler: instance has already been initialized");
        } else if (C18276z0.m119117a()) {
            C18276z0.m119114a("LoggingHandler: tracing has already been enabled");
        } else {
            C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.v1
                @Override // java.lang.Runnable
                public final void run() {
                    C18182g0.m118577d(context);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m118577d(Context context) {
        String str;
        if (m118574a(context)) {
            C18276z0.m119116a(true);
            str = "LoggingHandler: debug mode is enabled by device name";
        } else {
            if (!f129842a.equals((Integer) C18267x0.m119102a(context, "com.my.tracker.debugMode", Integer.class))) {
                if (m118575b(context)) {
                    C18276z0.m119116a(true);
                    C18276z0.m119114a("LoggingHandler: debug mode is enabled by system properties");
                    return;
                }
                return;
            }
            C18276z0.m119116a(true);
            str = "LoggingHandler: debug mode is enabled by manifest metadata";
        }
        C18276z0.m119114a(str);
    }
}
