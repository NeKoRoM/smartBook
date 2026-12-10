package com.google.common.primitives;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtCompatible
public final class UnsignedInts {

    /* JADX INFO: loaded from: classes12.dex */
    enum LexicographicalComparator implements Comparator<int[]> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            int iMin = Math.min(iArr.length, iArr2.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                int i4 = iArr[i3];
                int i5 = iArr2[i3];
                if (i4 != i5) {
                    return UnsignedInts.m81774a(i4, i5);
                }
            }
            return iArr.length - iArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedInts.lexicographicalComparator()";
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m81774a(int i3, int i4) {
        return Ints.m81711e(m81775b(i3), m81775b(i4));
    }

    /* JADX INFO: renamed from: b */
    static int m81775b(int i3) {
        return i3 ^ Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: c */
    public static long m81776c(int i3) {
        return ((long) i3) & 4294967295L;
    }

    /* JADX INFO: renamed from: d */
    public static String m81777d(int i3, int i4) {
        return Long.toString(((long) i3) & 4294967295L, i4);
    }
}
