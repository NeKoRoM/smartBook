package com.yandex.div.internal;

import android.os.Looper;

/* JADX INFO: loaded from: classes11.dex */
public class Assert {

    /* JADX INFO: renamed from: a */
    private static AssertionErrorHandler f135461a = new AssertionErrorHandler() { // from class: com.yandex.div.internal.a
        @Override // com.yandex.div.internal.AssertionErrorHandler
        /* JADX INFO: renamed from: a */
        public final void mo123231a(AssertionError assertionError) {
            Assert.m123229r(assertionError);
        }
    };

    /* JADX INFO: renamed from: b */
    private static volatile boolean f135462b = false;

    /* JADX INFO: renamed from: b */
    public static void m123213b(int i3, int i4) {
        m123214c(null, i3, i4);
    }

    /* JADX INFO: renamed from: c */
    public static void m123214c(String str, long j3, long j4) {
        m123215d(str, Long.valueOf(j3), Long.valueOf(j4));
    }

    /* JADX INFO: renamed from: d */
    public static void m123215d(String str, Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return;
        }
        if (obj == null || !obj.equals(obj2)) {
            if (!(obj instanceof String) || !(obj2 instanceof String)) {
                m123224m(str, obj, obj2);
                return;
            }
            if (str == null) {
                str = "";
            }
            m123230s(new ComparisonFailure(str, (String) obj, (String) obj2));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m123216e() {
        m123219h("Code run not in main thread!", Looper.getMainLooper(), Looper.myLooper());
    }

    /* JADX INFO: renamed from: f */
    public static void m123217f(Object obj) {
        m123218g(null, obj);
    }

    /* JADX INFO: renamed from: g */
    public static void m123218g(String str, Object obj) {
        m123220i(str, obj == null);
    }

    /* JADX INFO: renamed from: h */
    public static void m123219h(String str, Object obj, Object obj2) {
        if (obj == obj2) {
            return;
        }
        m123225n(str, obj, obj2);
    }

    /* JADX INFO: renamed from: i */
    public static void m123220i(String str, boolean z2) {
        if (z2) {
            return;
        }
        m123222k(str);
    }

    /* JADX INFO: renamed from: j */
    public static void m123221j(boolean z2) {
        m123220i(null, z2);
    }

    /* JADX INFO: renamed from: k */
    public static void m123222k(String str) {
        if (f135462b) {
            if (str == null) {
                str = "";
            }
            m123230s(new AssertionError(str));
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m123223l(String str, Throwable th) {
        if (f135462b) {
            AssertionError assertionError = new AssertionError(str);
            assertionError.initCause(th);
            m123230s(assertionError);
        }
    }

    /* JADX INFO: renamed from: m */
    private static void m123224m(String str, Object obj, Object obj2) {
        m123222k(m123226o(str, obj, obj2));
    }

    /* JADX INFO: renamed from: n */
    private static void m123225n(String str, Object obj, Object obj2) {
        String str2;
        if (str != null) {
            str2 = str + " ";
        } else {
            str2 = "";
        }
        m123222k(str2 + "expected same:<" + obj + "> was not:<" + obj2 + ">");
    }

    /* JADX INFO: renamed from: o */
    static String m123226o(String str, Object obj, Object obj2) {
        String str2 = "";
        if (str != null && !str.equals("")) {
            str2 = str + " ";
        }
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        if (strValueOf.equals(strValueOf2)) {
            return str2 + "expected: " + m123227p(obj, strValueOf) + " but was: " + m123227p(obj2, strValueOf2);
        }
        return str2 + "expected:<" + strValueOf + "> but was:<" + strValueOf2 + ">";
    }

    /* JADX INFO: renamed from: p */
    private static String m123227p(Object obj, String str) {
        return (obj == null ? "null" : obj.getClass().getName()) + "<" + str + ">";
    }

    /* JADX INFO: renamed from: q */
    public static boolean m123228q() {
        return f135462b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m123229r(AssertionError assertionError) {
        throw assertionError;
    }

    /* JADX INFO: renamed from: s */
    private static void m123230s(AssertionError assertionError) {
        if (m123228q()) {
            f135461a.mo123231a(assertionError);
        }
    }
}
