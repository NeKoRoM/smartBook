package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class TraceCompat {

    /* JADX INFO: renamed from: a */
    private static long f35703a;

    /* JADX INFO: renamed from: b */
    private static Method f35704b;

    /* JADX INFO: renamed from: c */
    private static Method f35705c;

    /* JADX INFO: renamed from: d */
    private static Method f35706d;

    /* JADX INFO: renamed from: e */
    private static Method f35707e;

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27478a(String str, int i3) {
            Trace.beginAsyncSection(str, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m27479b(String str, int i3) {
            Trace.endAsyncSection(str, i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static boolean m27480c() {
            return Trace.isEnabled();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m27481d(String str, long j3) {
            Trace.setCounter(str, j3);
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f35703a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f35704b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f35705c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f35706d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f35707e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e3) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m27476a(String str) {
        Trace.beginSection(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m27477b() {
        Trace.endSection();
    }
}
