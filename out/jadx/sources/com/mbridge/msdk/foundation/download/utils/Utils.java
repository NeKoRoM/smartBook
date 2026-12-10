package com.mbridge.msdk.foundation.download.utils;

/* JADX INFO: loaded from: classes6.dex */
public final class Utils {
    private Utils() {
    }

    public static int getDownloadRate(long j3, long j4) {
        if (j3 == 0 || j4 == 0) {
            return 0;
        }
        if (j3 == j4) {
            return 100;
        }
        return (int) (((j4 * 1.0d) / (j3 * 1.0d)) * 100.0d);
    }
}
