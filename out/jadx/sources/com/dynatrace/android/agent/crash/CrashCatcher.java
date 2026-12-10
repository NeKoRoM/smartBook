package com.dynatrace.android.agent.crash;

import android.os.Process;
import com.dynatrace.android.agent.CrashReporter;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CrashCatcher {

    /* JADX INFO: renamed from: a */
    private static final String f68730a = Global.f68522a + "CrashCatcher";

    /* JADX INFO: renamed from: b */
    public static volatile boolean f68731b = false;

    /* JADX INFO: renamed from: c */
    private static List f68732c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private static Thread.UncaughtExceptionHandler f68733d = null;

    /* JADX INFO: renamed from: e */
    private static Throwable f68734e = null;

    /* JADX INFO: loaded from: classes.dex */
    private static class DTXAgentUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a */
        private static DTXAgentUncaughtExceptionHandler f68735a = new DTXAgentUncaughtExceptionHandler();

        private DTXAgentUncaughtExceptionHandler() {
        }

        /* JADX INFO: renamed from: a */
        static DTXAgentUncaughtExceptionHandler m61301a() {
            return f68735a;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (Global.f68523b) {
                Utility.m61513v(CrashCatcher.f68730a, String.format("Uncaught exception occurred in %s[name=%s, id=%d, pid=%d]", thread.getClass().getName(), thread.getName(), Long.valueOf(thread.getId()), Integer.valueOf(Process.myPid())));
            }
            if (CrashCatcher.f68734e != th) {
                Throwable unused = CrashCatcher.f68734e = th;
                CrashCatcher.m61299g(thread, th);
            }
            if (CrashCatcher.f68733d != null) {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = CrashCatcher.f68733d;
                if (Global.f68523b) {
                    Utility.m61513v(CrashCatcher.f68730a, "Passing exception to " + uncaughtExceptionHandler.getClass().getName());
                }
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m61297e() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null && (defaultUncaughtExceptionHandler instanceof DTXAgentUncaughtExceptionHandler)) {
            if (Global.f68523b) {
                Utility.m61509r(f68730a, "The agent crash handler is already registered.");
            }
        } else {
            f68733d = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(DTXAgentUncaughtExceptionHandler.m61301a());
            if (Global.f68523b) {
                Utility.m61509r(f68730a, "Registered agent crash handler");
            }
            f68731b = true;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m61298f(String str, String str2, String str3, String str4) {
        if (!Dynatrace.m61039d()) {
            if (Global.f68523b) {
                Utility.m61513v(f68730a, "Not reporting uncaught exception due to capturing state is off");
                return;
            }
            return;
        }
        for (CrashListener crashListener : f68732c) {
            try {
                crashListener.mo60965a(str, str2, str3, str4);
            } catch (Throwable th) {
                if (Global.f68523b) {
                    Utility.m61512u(f68730a, "Failed to process an uncaught exception by " + crashListener.toString(), th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m61299g(Thread thread, Throwable th) {
        CrashReporter.f68435d = true;
        if (!Dynatrace.m61039d()) {
            if (Global.f68523b) {
                Utility.m61513v(f68730a, "Not reporting uncaught exception due to capturing state is off");
                return;
            }
            return;
        }
        for (CrashListener crashListener : f68732c) {
            try {
                crashListener.mo60966b(thread, th);
            } catch (Throwable th2) {
                if (Global.f68523b) {
                    Utility.m61512u(f68730a, "Failed to process an uncaught exception by " + crashListener.toString(), th2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m61300h(CrashListener crashListener) {
        if (crashListener != null) {
            f68732c.add(crashListener);
        }
    }
}
