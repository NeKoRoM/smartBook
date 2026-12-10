package com.apm.insight.runtime;

import com.apm.insight.C3944i;
import com.apm.insight.MonitorCrash;

/* JADX INFO: renamed from: com.apm.insight.runtime.m */
/* JADX INFO: loaded from: classes11.dex */
public class C4023m {

    /* JADX INFO: renamed from: a */
    private static MonitorCrash f52402a = null;

    /* JADX INFO: renamed from: b */
    private static int f52403b = -1;

    /* JADX INFO: renamed from: c */
    private static int f52404c;

    /* JADX INFO: renamed from: a */
    public static MonitorCrash m45357a() {
        if (f52402a == null) {
            MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(C3944i.m44756g(), "239017", 1030842L, "1.3.8.nourl-alpha.22", "com.apm.insight");
            f52402a = monitorCrashInitSDK;
            monitorCrashInitSDK.config().setChannel("release");
        }
        return f52402a;
    }

    /* JADX INFO: renamed from: a */
    public static void m45358a(Throwable th, String str) {
        if (C3944i.m44756g() != null && m45359b()) {
            m45357a().reportCustomErr(str, "INNER", th);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m45359b() {
        if (f52403b == -1) {
            f52403b = 5;
        }
        int i3 = f52404c;
        if (i3 >= f52403b) {
            return false;
        }
        f52404c = i3 + 1;
        return true;
    }
}
