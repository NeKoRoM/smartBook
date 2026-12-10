package com.bytedance.adsdk.p085Sg;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.Sg */
/* JADX INFO: loaded from: classes11.dex */
class C5693Sg {
    static final int[] YFl = new int[0];

    /* JADX INFO: renamed from: Sg */
    static final long[] f63021Sg = new long[0];

    /* JADX INFO: renamed from: tN */
    static final Object[] f63022tN = new Object[0];

    static int YFl(int[] iArr, int i3, int i4) {
        int i5 = i3 - 1;
        int i6 = 0;
        while (i6 <= i5) {
            int i7 = (i6 + i5) >>> 1;
            int i8 = iArr[i7];
            if (i8 < i4) {
                i6 = i7 + 1;
            } else {
                if (i8 <= i4) {
                    return i7;
                }
                i5 = i7 - 1;
            }
        }
        return ~i6;
    }
}
