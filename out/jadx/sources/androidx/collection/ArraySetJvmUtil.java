package androidx.collection;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes10.dex */
class ArraySetJvmUtil {
    /* JADX INFO: renamed from: a */
    static Object[] m2196a(Object[] objArr, int i3) {
        if (objArr.length < i3) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i3);
        }
        if (objArr.length > i3) {
            objArr[i3] = null;
        }
        return objArr;
    }
}
