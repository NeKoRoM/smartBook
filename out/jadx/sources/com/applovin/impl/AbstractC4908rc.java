package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;

/* JADX INFO: renamed from: com.applovin.impl.rc */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC4908rc {
    /* JADX INFO: renamed from: a */
    public static int m51214a(long j3) {
        return (int) (j3 ^ (j3 >>> 32));
    }

    /* JADX INFO: renamed from: a */
    public static int m51215a(long j3, long j4) {
        if (j3 < j4) {
            return -1;
        }
        return j3 > j4 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static long m51216a(long... jArr) {
        Preconditions.checkArgument(jArr.length > 0);
        long j3 = jArr[0];
        for (int i3 = 1; i3 < jArr.length; i3++) {
            long j4 = jArr[i3];
            if (j4 > j3) {
                j3 = j4;
            }
        }
        return j3;
    }
}
