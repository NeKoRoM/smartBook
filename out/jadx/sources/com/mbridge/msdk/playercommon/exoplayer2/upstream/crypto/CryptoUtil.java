package com.mbridge.msdk.playercommon.exoplayer2.upstream.crypto;

/* JADX INFO: loaded from: classes10.dex */
final class CryptoUtil {
    private CryptoUtil() {
    }

    public static long getFNV64Hash(String str) {
        long j3 = 0;
        if (str == null) {
            return 0L;
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            long jCharAt = j3 ^ ((long) str.charAt(i3));
            j3 = jCharAt + (jCharAt << 1) + (jCharAt << 4) + (jCharAt << 5) + (jCharAt << 7) + (jCharAt << 8) + (jCharAt << 40);
        }
        return j3;
    }
}
