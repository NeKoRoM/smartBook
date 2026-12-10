package com.mbridge.msdk.tracker.network;

import android.util.Log;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.ae */
/* JADX INFO: loaded from: classes10.dex */
public class C17145ae {

    /* JADX INFO: renamed from: a */
    public static String f125550a = "TrackManager_Volley";

    /* JADX INFO: renamed from: b */
    private static final String f125551b = "com.mbridge.msdk.tracker.network.ae";

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.ae$a */
    static class a {

        /* JADX INFO: renamed from: a */
        private final List<C28370a> f125552a;

        /* JADX INFO: renamed from: b */
        private boolean f125553b;

        /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.ae$a$a, reason: collision with other inner class name */
        private static class C28370a {

            /* JADX INFO: renamed from: a */
            public final String f125554a;

            /* JADX INFO: renamed from: b */
            public final long f125555b;

            /* JADX INFO: renamed from: c */
            public final long f125556c;
        }

        protected final void finalize() throws Throwable {
            long j3;
            if (this.f125553b) {
                return;
            }
            this.f125553b = true;
            if (this.f125552a.size() == 0) {
                j3 = 0;
            } else {
                long j4 = this.f125552a.get(0).f125556c;
                List<C28370a> list = this.f125552a;
                j3 = list.get(list.size() - 1).f125556c - j4;
            }
            if (j3 > 0) {
                long j5 = this.f125552a.get(0).f125556c;
                C17145ae.m114661b("(%-4d ms) %s", Long.valueOf(j3), "Request on the loose");
                for (C28370a c28370a : this.f125552a) {
                    long j6 = c28370a.f125556c;
                    C17145ae.m114661b("(+%-4d) [%2d] %s", Long.valueOf(j6 - j5), Long.valueOf(c28370a.f125555b), c28370a.f125554a);
                    j5 = j6;
                }
            }
            C17145ae.m114662c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m114659a(String str, Object... objArr) {
    }

    /* JADX INFO: renamed from: a */
    public static void m114660a(Throwable th, String str, Object... objArr) {
        Log.e(f125550a, m114663d(str, objArr), th);
    }

    /* JADX INFO: renamed from: b */
    public static void m114661b(String str, Object... objArr) {
        Log.d(f125550a, m114663d(str, objArr));
    }

    /* JADX INFO: renamed from: c */
    public static void m114662c(String str, Object... objArr) {
        Log.e(f125550a, m114663d(str, objArr));
    }

    /* JADX INFO: renamed from: d */
    private static String m114663d(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i3 = 2; i3 < stackTrace.length; i3++) {
            if (!stackTrace[i3].getClassName().equals(f125551b)) {
                String className = stackTrace[i3].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                str2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1) + "." + stackTrace[i3].getMethodName();
                return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
            }
        }
        str2 = "<unknown>";
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }
}
