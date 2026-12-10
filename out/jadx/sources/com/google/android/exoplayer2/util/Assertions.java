package com.google.android.exoplayer2.util;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class Assertions {
    /* JADX INFO: renamed from: a */
    public static void m73582a(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m73583b(boolean z2, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m73584c(int i3, int i4, int i5) {
        if (i3 < i4 || i3 >= i5) {
            throw new IndexOutOfBoundsException();
        }
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public static String m73585d(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    public static Object m73586e(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public static Object m73587f(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* JADX INFO: renamed from: g */
    public static void m73588g(boolean z2) {
        if (!z2) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m73589h(boolean z2, Object obj) {
        if (!z2) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: i */
    public static Object m73590i(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: j */
    public static Object m73591j(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException(String.valueOf(obj2));
    }
}
