package com.fasterxml.jackson.databind.util;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class CompactStringObjectMap implements Serializable {

    /* JADX INFO: renamed from: f */
    private static final CompactStringObjectMap f71523f = new CompactStringObjectMap(1, 0, new Object[4]);

    /* JADX INFO: renamed from: b */
    private final int f71524b;

    /* JADX INFO: renamed from: c */
    private final int f71525c;

    /* JADX INFO: renamed from: d */
    private final Object[] f71526d;

    private CompactStringObjectMap(int i3, int i4, Object[] objArr) {
        this.f71524b = i3;
        this.f71525c = i4;
        this.f71526d = objArr;
    }

    /* JADX INFO: renamed from: a */
    private final Object m65558a(String str, int i3, Object obj) {
        if (obj == null) {
            return null;
        }
        int i4 = this.f71524b + 1;
        int i5 = ((i3 >> 1) + i4) << 1;
        Object obj2 = this.f71526d[i5];
        if (str.equals(obj2)) {
            return this.f71526d[i5 + 1];
        }
        if (obj2 != null) {
            int i6 = (i4 + (i4 >> 1)) << 1;
            int i7 = this.f71525c + i6;
            while (i6 < i7) {
                Object obj3 = this.f71526d[i6];
                if (obj3 == str || str.equals(obj3)) {
                    return this.f71526d[i6 + 1];
                }
                i6 += 2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static CompactStringObjectMap m65559b(Map map) {
        if (map.isEmpty()) {
            return f71523f;
        }
        int iM65560e = m65560e(map.size());
        int i3 = iM65560e - 1;
        int i4 = (iM65560e >> 1) + iM65560e;
        Object[] objArrCopyOf = new Object[i4 * 2];
        int i5 = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                int iHashCode = str.hashCode() & i3;
                int i6 = iHashCode + iHashCode;
                if (objArrCopyOf[i6] != null) {
                    i6 = ((iHashCode >> 1) + iM65560e) << 1;
                    if (objArrCopyOf[i6] != null) {
                        i6 = (i4 << 1) + i5;
                        i5 += 2;
                        if (i6 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i6] = str;
                objArrCopyOf[i6 + 1] = entry.getValue();
            }
        }
        return new CompactStringObjectMap(i3, i5, objArrCopyOf);
    }

    /* JADX INFO: renamed from: e */
    private static final int m65560e(int i3) {
        if (i3 <= 5) {
            return 8;
        }
        if (i3 <= 12) {
            return 16;
        }
        int i4 = 32;
        while (i4 < i3 + (i3 >> 2)) {
            i4 += i4;
        }
        return i4;
    }

    /* JADX INFO: renamed from: c */
    public Object m65561c(String str) {
        int iHashCode = str.hashCode() & this.f71524b;
        int i3 = iHashCode << 1;
        Object obj = this.f71526d[i3];
        return (obj == str || str.equals(obj)) ? this.f71526d[i3 + 1] : m65558a(str, iHashCode, obj);
    }

    /* JADX INFO: renamed from: d */
    public Object m65562d(String str) {
        int length = this.f71526d.length;
        for (int i3 = 0; i3 < length; i3 += 2) {
            Object obj = this.f71526d[i3];
            if (obj != null && ((String) obj).equalsIgnoreCase(str)) {
                return this.f71526d[i3 + 1];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public List m65563f() {
        int length = this.f71526d.length;
        ArrayList arrayList = new ArrayList(length >> 2);
        for (int i3 = 0; i3 < length; i3 += 2) {
            Object obj = this.f71526d[i3];
            if (obj != null) {
                arrayList.add((String) obj);
            }
        }
        return arrayList;
    }
}
