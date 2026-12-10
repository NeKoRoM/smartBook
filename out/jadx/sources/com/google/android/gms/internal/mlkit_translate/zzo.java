package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: loaded from: classes7.dex */
public class zzo {
    zzo() {
    }

    static int zzb(int i3, int i4) {
        int i5 = i3 + (i3 >> 1) + 1;
        if (i5 < i4) {
            int iHighestOneBit = Integer.highestOneBit(i4 - 1);
            i5 = iHighestOneBit + iHighestOneBit;
        }
        if (i5 < 0) {
            return Integer.MAX_VALUE;
        }
        return i5;
    }
}
