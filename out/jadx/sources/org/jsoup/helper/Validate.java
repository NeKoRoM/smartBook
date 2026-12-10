package org.jsoup.helper;

/* JADX INFO: loaded from: classes14.dex */
public final class Validate {
    /* JADX INFO: renamed from: a */
    public static void m164093a(String str) {
        throw new ValidationException(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m164094b(boolean z2) {
        if (z2) {
            throw new ValidationException("Must be false");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m164095c(boolean z2) {
        if (!z2) {
            throw new ValidationException("Must be true");
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m164096d(boolean z2, String str) {
        if (!z2) {
            throw new ValidationException(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m164097e(Object[] objArr) {
        m164098f(objArr, "Array must not contain any null objects");
    }

    /* JADX INFO: renamed from: f */
    public static void m164098f(Object[] objArr, String str) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new ValidationException(str);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m164099g(String str) {
        if (str == null || str.length() == 0) {
            throw new ValidationException("String must not be empty");
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m164100h(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new ValidationException(str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m164101i(Object obj) {
        if (obj == null) {
            throw new ValidationException("Object must not be null");
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m164102j(Object obj, String str) {
        if (obj == null) {
            throw new ValidationException(str);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m164103k(Object obj, String str) {
        if (obj == null) {
            throw new ValidationException(String.format("The parameter '%s' must not be null.", str));
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m164104l(String str) {
        throw new IllegalStateException(str);
    }
}
