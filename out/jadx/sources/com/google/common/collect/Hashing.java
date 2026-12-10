package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Hashing {
    /* JADX INFO: renamed from: a */
    static int m80156a(int i3, double d3) {
        int iMax = Math.max(i3, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d3 * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i4 = iHighestOneBit << 1;
        if (i4 > 0) {
            return i4;
        }
        return 1073741824;
    }

    /* JADX INFO: renamed from: b */
    static boolean m80157b(int i3, int i4, double d3) {
        return ((double) i3) > d3 * ((double) i4) && i4 < 1073741824;
    }

    /* JADX INFO: renamed from: c */
    static int m80158c(int i3) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i3) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: d */
    static int m80159d(Object obj) {
        return m80158c(obj == null ? 0 : obj.hashCode());
    }
}
