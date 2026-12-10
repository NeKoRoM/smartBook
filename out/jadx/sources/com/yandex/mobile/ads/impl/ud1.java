package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ud1 {
    @CanIgnoreReturnValue
    /* JADX INFO: renamed from: a */
    public static <T> T m141394a(@CheckForNull T t2) {
        t2.getClass();
        return t2;
    }

    /* JADX INFO: renamed from: a */
    private static String m141395a(int i3, int i4, String str) {
        if (i3 < 0) {
            return fw1.m136474a("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return fw1.m136474a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IllegalArgumentException(C22550uc.m141386a("negative size: ", i4));
    }

    @CanIgnoreReturnValue
    /* JADX INFO: renamed from: a */
    public static void m141396a(int i3, int i4) {
        String strM136474a;
        if (i3 < 0 || i3 >= i4) {
            if (i3 < 0) {
                strM136474a = fw1.m136474a("%s (%s) must not be negative", "index", Integer.valueOf(i3));
            } else {
                if (i4 < 0) {
                    throw new IllegalArgumentException(C22550uc.m141386a("negative size: ", i4));
                }
                strM136474a = fw1.m136474a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strM136474a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m141397a(int i3, int i4, int i5) {
        String strM141395a;
        if (i3 < 0 || i4 < i3 || i4 > i5) {
            if (i3 < 0 || i3 > i5) {
                strM141395a = m141395a(i3, i5, "start index");
            } else {
                strM141395a = (i4 < 0 || i4 > i5) ? m141395a(i4, i5, "end index") : fw1.m136474a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strM141395a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m141398a(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    @CanIgnoreReturnValue
    /* JADX INFO: renamed from: b */
    public static void m141399b(int i3, int i4) {
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(m141395a(i3, i4, "index"));
        }
    }
}
