package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Preconditions {
    /* JADX INFO: renamed from: A */
    public static void m79286A(boolean z2, String str, Object obj, Object obj2) {
        if (!z2) {
            throw new IllegalStateException(Strings.m79366b(str, obj, obj2));
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m79287a(int i3, int i4, String str) {
        if (i3 < 0) {
            return Strings.m79366b("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return Strings.m79366b("%s (%s) must be less than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        StringBuilder sb = new StringBuilder(26);
        sb.append("negative size: ");
        sb.append(i4);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    private static String m79288b(int i3, int i4, String str) {
        if (i3 < 0) {
            return Strings.m79366b("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return Strings.m79366b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        StringBuilder sb = new StringBuilder(26);
        sb.append("negative size: ");
        sb.append(i4);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: c */
    private static String m79289c(int i3, int i4, int i5) {
        if (i3 < 0 || i3 > i5) {
            return m79288b(i3, i5, "start index");
        }
        return (i4 < 0 || i4 > i5) ? m79288b(i4, i5, "end index") : Strings.m79366b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: d */
    public static void m79290d(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m79291e(boolean z2, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m79292f(boolean z2, String str, char c3) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.m79366b(str, Character.valueOf(c3)));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m79293g(boolean z2, String str, int i3) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.m79366b(str, Integer.valueOf(i3)));
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m79294h(boolean z2, String str, int i3, int i4) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.m79366b(str, Integer.valueOf(i3), Integer.valueOf(i4)));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m79295i(boolean z2, String str, long j3) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.m79366b(str, Long.valueOf(j3)));
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m79296j(boolean z2, String str, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.m79366b(str, obj));
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m79297k(boolean z2, String str, Object obj, int i3) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.m79366b(str, obj, Integer.valueOf(i3)));
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m79298l(boolean z2, String str, Object obj, Object obj2) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.m79366b(str, obj, obj2));
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m79299m(boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.m79366b(str, obj, obj2, obj3));
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m79300n(boolean z2, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (!z2) {
            throw new IllegalArgumentException(Strings.m79366b(str, obj, obj2, obj3, obj4));
        }
    }

    /* JADX INFO: renamed from: o */
    public static int m79301o(int i3, int i4) {
        return m79302p(i3, i4, "index");
    }

    /* JADX INFO: renamed from: p */
    public static int m79302p(int i3, int i4, String str) {
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(m79287a(i3, i4, str));
        }
        return i3;
    }

    /* JADX INFO: renamed from: q */
    public static Object m79303q(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: r */
    public static Object m79304r(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* JADX INFO: renamed from: s */
    public static Object m79305s(Object obj, String str, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(Strings.m79366b(str, obj2));
    }

    /* JADX INFO: renamed from: t */
    public static int m79306t(int i3, int i4) {
        return m79307u(i3, i4, "index");
    }

    /* JADX INFO: renamed from: u */
    public static int m79307u(int i3, int i4, String str) {
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(m79288b(i3, i4, str));
        }
        return i3;
    }

    /* JADX INFO: renamed from: v */
    public static void m79308v(int i3, int i4, int i5) {
        if (i3 < 0 || i4 < i3 || i4 > i5) {
            throw new IndexOutOfBoundsException(m79289c(i3, i4, i5));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m79309w(boolean z2) {
        if (!z2) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m79310x(boolean z2, Object obj) {
        if (!z2) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m79311y(boolean z2, String str, int i3) {
        if (!z2) {
            throw new IllegalStateException(Strings.m79366b(str, Integer.valueOf(i3)));
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m79312z(boolean z2, String str, Object obj) {
        if (!z2) {
            throw new IllegalStateException(Strings.m79366b(str, obj));
        }
    }
}
