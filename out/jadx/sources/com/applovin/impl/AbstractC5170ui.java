package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.ui */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC5170ui {
    /* JADX INFO: renamed from: a */
    public static int m53003a(int i3, int i4) {
        for (int i5 = 1; i5 <= 2; i5++) {
            int i6 = (i3 + i5) % 3;
            if (m53004b(i6, i4)) {
                return i6;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m53004b(int i3, int i4) {
        if (i3 == 0) {
            return true;
        }
        if (i3 != 1) {
            return i3 == 2 && (i4 & 2) != 0;
        }
        return (i4 & 1) != 0;
    }
}
