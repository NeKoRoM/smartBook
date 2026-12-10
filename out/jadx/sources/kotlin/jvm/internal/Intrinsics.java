package kotlin.jvm.internal;

import java.util.Arrays;
import kotlin.KotlinNullPointerException;
import kotlin.SinceKotlin;
import kotlin.UninitializedPropertyAccessException;

/* JADX INFO: loaded from: classes9.dex */
public class Intrinsics {

    @SinceKotlin
    public static class Kotlin {
    }

    /* JADX INFO: renamed from: A */
    public static void m151733A(String str) {
        throw ((UninitializedPropertyAccessException) m151751q(new UninitializedPropertyAccessException(str)));
    }

    /* JADX INFO: renamed from: B */
    public static void m151734B(String str) {
        m151733A("lateinit property " + str + " has not been initialized");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m151735a(Double d3, double d4) {
        return d3 != null && d3.doubleValue() == d4;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m151736b(Double d3, Double d4) {
        if (d3 == null) {
            if (d4 != null) {
                return false;
            }
        } else if (d4 == null || d3.doubleValue() != d4.doubleValue()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m151737c(Float f3, float f4) {
        return f3 != null && f3.floatValue() == f4;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m151738d(Float f3, Float f4) {
        if (f3 == null) {
            if (f4 != null) {
                return false;
            }
        } else if (f4 == null || f3.floatValue() != f4.floatValue()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m151739e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: f */
    public static void m151740f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m151751q(new IllegalStateException(str + " must not be null")));
    }

    /* JADX INFO: renamed from: g */
    public static void m151741g(Object obj) {
        if (obj == null) {
            m151754t();
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m151742h(Object obj, String str) {
        if (obj == null) {
            m151755u(str);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m151743i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m151751q(new NullPointerException(str + " must not be null")));
    }

    /* JADX INFO: renamed from: j */
    public static void m151744j(Object obj, String str) {
        if (obj == null) {
            m151758x(str);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m151745k(Object obj, String str) {
        if (obj == null) {
            m151757w(str);
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m151746l(int i3, int i4) {
        if (i3 < i4) {
            return -1;
        }
        return i3 == i4 ? 0 : 1;
    }

    /* JADX INFO: renamed from: m */
    public static int m151747m(long j3, long j4) {
        if (j3 < j4) {
            return -1;
        }
        return j3 == j4 ? 0 : 1;
    }

    /* JADX INFO: renamed from: n */
    private static String m151748n(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = Intrinsics.class.getName();
        int i3 = 0;
        while (!stackTrace[i3].getClassName().equals(name)) {
            i3++;
        }
        while (stackTrace[i3].getClassName().equals(name)) {
            i3++;
        }
        StackTraceElement stackTraceElement = stackTrace[i3];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    /* JADX INFO: renamed from: o */
    public static void m151749o() {
        m151759y();
    }

    /* JADX INFO: renamed from: p */
    public static void m151750p(int i3, String str) {
        m151759y();
    }

    /* JADX INFO: renamed from: q */
    private static Throwable m151751q(Throwable th) {
        return m151752r(th, Intrinsics.class.getName());
    }

    /* JADX INFO: renamed from: r */
    static Throwable m151752r(Throwable th, String str) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i3 = -1;
        for (int i4 = 0; i4 < length; i4++) {
            if (str.equals(stackTrace[i4].getClassName())) {
                i3 = i4;
            }
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i3 + 1, length));
        return th;
    }

    /* JADX INFO: renamed from: s */
    public static String m151753s(String str, Object obj) {
        return str + obj;
    }

    /* JADX INFO: renamed from: t */
    public static void m151754t() {
        throw ((NullPointerException) m151751q(new NullPointerException()));
    }

    /* JADX INFO: renamed from: u */
    public static void m151755u(String str) {
        throw ((NullPointerException) m151751q(new NullPointerException(str)));
    }

    /* JADX INFO: renamed from: v */
    public static void m151756v() {
        throw ((KotlinNullPointerException) m151751q(new KotlinNullPointerException()));
    }

    /* JADX INFO: renamed from: w */
    private static void m151757w(String str) {
        throw ((IllegalArgumentException) m151751q(new IllegalArgumentException(m151748n(str))));
    }

    /* JADX INFO: renamed from: x */
    private static void m151758x(String str) {
        throw ((NullPointerException) m151751q(new NullPointerException(m151748n(str))));
    }

    /* JADX INFO: renamed from: y */
    public static void m151759y() {
        m151760z("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* JADX INFO: renamed from: z */
    public static void m151760z(String str) {
        throw new UnsupportedOperationException(str);
    }
}
