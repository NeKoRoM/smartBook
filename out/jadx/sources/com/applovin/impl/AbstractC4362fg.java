package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.fg */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC4362fg {
    /* JADX INFO: renamed from: a */
    static Object m48016a(Object obj, int i3) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i3);
    }

    /* JADX INFO: renamed from: a */
    static Object[] m48017a(Object... objArr) {
        return m48018a(objArr, objArr.length);
    }

    /* JADX INFO: renamed from: a */
    static Object[] m48018a(Object[] objArr, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            m48016a(objArr[i4], i4);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: b */
    public static Object[] m48019b(Object[] objArr, int i3) {
        return AbstractC4722mh.m50138a(objArr, i3);
    }
}
