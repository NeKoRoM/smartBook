package org.apache.commons.lang3;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes8.dex */
public class ArraySorter {
    /* JADX INFO: renamed from: a */
    public static char[] m163007a(char[] cArr) {
        Arrays.sort(cArr);
        return cArr;
    }

    /* JADX INFO: renamed from: b */
    public static int[] m163008b(int[] iArr) {
        Arrays.sort(iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    public static Object[] m163009c(Object[] objArr, Comparator comparator) {
        Arrays.sort(objArr, comparator);
        return objArr;
    }
}
