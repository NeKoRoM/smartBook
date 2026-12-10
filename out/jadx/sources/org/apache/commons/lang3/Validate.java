package org.apache.commons.lang3;

import java.util.function.Supplier;

/* JADX INFO: loaded from: classes10.dex */
public class Validate {
    /* JADX INFO: renamed from: d */
    public static void m163116d(long j3, long j4, long j5, String str) {
        if (j5 < j3 || j5 > j4) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m163117e(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException("The validated expression is false");
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m163118f(boolean z2, String str, Object... objArr) {
        if (!z2) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    /* JADX INFO: renamed from: j */
    public static Object[] m163122j(Object[] objArr) {
        return m163123k(objArr, "The validated array contains null element at index: %d", new Object[0]);
    }

    /* JADX INFO: renamed from: k */
    public static Object[] m163123k(Object[] objArr, String str, Object... objArr2) {
        m163127o(objArr);
        for (int i3 = 0; i3 < objArr.length; i3++) {
            if (objArr[i3] == null) {
                throw new IllegalArgumentException(String.format(str, ArrayUtils.m163020b(objArr2, Integer.valueOf(i3))));
            }
        }
        return objArr;
    }

    /* JADX INFO: renamed from: l */
    public static CharSequence m163124l(CharSequence charSequence, final String str, final Object... objArr) {
        AbstractC25746f.m163321a(charSequence, new Supplier() { // from class: org.apache.commons.lang3.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return String.format(str, objArr);
            }
        });
        if (charSequence.length() != 0) {
            return charSequence;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* JADX INFO: renamed from: m */
    public static Object[] m163125m(Object[] objArr) {
        return m163126n(objArr, "The validated array is empty", new Object[0]);
    }

    /* JADX INFO: renamed from: n */
    public static Object[] m163126n(Object[] objArr, final String str, final Object... objArr2) {
        AbstractC25746f.m163321a(objArr, new Supplier() { // from class: org.apache.commons.lang3.h
            @Override // java.util.function.Supplier
            public final Object get() {
                return String.format(str, objArr2);
            }
        });
        if (objArr.length != 0) {
            return objArr;
        }
        throw new IllegalArgumentException(String.format(str, objArr2));
    }

    /* JADX INFO: renamed from: o */
    public static Object m163127o(Object obj) {
        return m163128p(obj, "The validated object is null", new Object[0]);
    }

    /* JADX INFO: renamed from: p */
    public static Object m163128p(Object obj, final String str, final Object... objArr) {
        return AbstractC25746f.m163321a(obj, new Supplier() { // from class: org.apache.commons.lang3.g
            @Override // java.util.function.Supplier
            public final Object get() {
                return String.format(str, objArr);
            }
        });
    }
}
