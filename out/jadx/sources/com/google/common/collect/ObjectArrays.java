package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ObjectArrays {
    /* JADX INFO: renamed from: a */
    static Object m80856a(Object obj, int i3) {
        if (obj != null) {
            return obj;
        }
        StringBuilder sb = new StringBuilder(20);
        sb.append("at index ");
        sb.append(i3);
        throw new NullPointerException(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    static Object[] m80857b(Object... objArr) {
        m80858c(objArr, objArr.length);
        return objArr;
    }

    /* JADX INFO: renamed from: c */
    static Object[] m80858c(Object[] objArr, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            m80856a(objArr[i4], i4);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: d */
    public static Object[] m80859d(Object[] objArr, Object[] objArr2, Class cls) {
        Object[] objArrM80861f = m80861f(cls, objArr.length + objArr2.length);
        System.arraycopy(objArr, 0, objArrM80861f, 0, objArr.length);
        System.arraycopy(objArr2, 0, objArrM80861f, objArr.length, objArr2.length);
        return objArrM80861f;
    }

    /* JADX INFO: renamed from: e */
    private static Object[] m80860e(Iterable iterable, Object[] objArr) {
        Iterator it = iterable.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            objArr[i3] = it.next();
            i3++;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: f */
    public static Object[] m80861f(Class cls, int i3) {
        return (Object[]) Array.newInstance((Class<?>) cls, i3);
    }

    /* JADX INFO: renamed from: g */
    public static Object[] m80862g(Object[] objArr, int i3) {
        return Platform.m80912b(objArr, i3);
    }

    /* JADX INFO: renamed from: h */
    static Object[] m80863h(Collection collection) {
        return m80860e(collection, new Object[collection.size()]);
    }

    /* JADX INFO: renamed from: i */
    static Object[] m80864i(Collection collection, Object[] objArr) {
        int size = collection.size();
        if (objArr.length < size) {
            objArr = m80862g(objArr, size);
        }
        m80860e(collection, objArr);
        if (objArr.length > size) {
            objArr[size] = null;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: j */
    static Object[] m80865j(Object[] objArr, int i3, int i4, Object[] objArr2) {
        Preconditions.m79308v(i3, i3 + i4, objArr.length);
        if (objArr2.length < i4) {
            objArr2 = m80862g(objArr2, i4);
        } else if (objArr2.length > i4) {
            objArr2[i4] = null;
        }
        System.arraycopy(objArr, i3, objArr2, 0, i4);
        return objArr2;
    }
}
