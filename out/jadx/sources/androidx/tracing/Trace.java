package androidx.tracing;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class Trace {

    /* JADX INFO: renamed from: a */
    private static long f47620a;

    /* JADX INFO: renamed from: b */
    private static Method f47621b;

    /* JADX INFO: renamed from: a */
    public static void m40835a(String str) {
        TraceApi18Impl.m40840a(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m40836b() {
        TraceApi18Impl.m40841b();
    }

    /* JADX INFO: renamed from: c */
    private static void m40837c(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m40838d() {
        try {
            if (f47621b == null) {
                return android.os.Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        return m40839e();
    }

    /* JADX INFO: renamed from: e */
    private static boolean m40839e() {
        try {
            if (f47621b == null) {
                f47620a = android.os.Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f47621b = android.os.Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f47621b.invoke(null, Long.valueOf(f47620a))).booleanValue();
        } catch (Exception e3) {
            m40837c("isTagEnabled", e3);
            return false;
        }
    }
}
