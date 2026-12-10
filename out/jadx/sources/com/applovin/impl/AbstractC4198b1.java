package com.applovin.impl;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.applovin.impl.b1 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4198b1 {
    /* JADX INFO: renamed from: a */
    public static int m46362a(int i3, int i4, int i5) {
        if (i3 < i4 || i3 >= i5) {
            throw new IndexOutOfBoundsException();
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static Object m46363a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public static Object m46364a(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException(String.valueOf(obj2));
    }

    /* JADX INFO: renamed from: a */
    public static String m46365a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static void m46366a(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m46367a(boolean z2, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m46368b(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: b */
    public static void m46369b(boolean z2) {
        if (!z2) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m46370b(boolean z2, Object obj) {
        if (!z2) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }
}
