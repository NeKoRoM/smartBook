package com.bytedance.sdk.openadsdk.utils;

import com.applovin.exoplayer2.common.base.Ascii;
import java.security.SecureRandom;
import java.util.UUID;
import okio.Utf8;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.Ne */
/* JADX INFO: loaded from: classes11.dex */
public class C6958Ne {
    private static final ThreadLocal<SecureRandom> YFl = new ThreadLocal<>();

    public static String YFl() {
        byte[] bArr = new byte[16];
        ThreadLocal<SecureRandom> threadLocal = YFl;
        SecureRandom secureRandom = threadLocal.get();
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
            threadLocal.set(secureRandom);
        }
        secureRandom.nextBytes(bArr);
        byte b3 = (byte) (bArr[6] & Ascii.f52489SI);
        bArr[6] = b3;
        bArr[6] = (byte) (b3 | 64);
        byte b4 = (byte) (bArr[8] & Utf8.REPLACEMENT_BYTE);
        bArr[8] = b4;
        bArr[8] = (byte) (b4 | 128);
        long j3 = 0;
        long j4 = 0;
        for (int i3 = 0; i3 < 8; i3++) {
            j4 = (j4 << 8) | ((long) (bArr[i3] & 255));
        }
        for (int i4 = 8; i4 < 16; i4++) {
            j3 = (j3 << 8) | ((long) (bArr[i4] & 255));
        }
        return new UUID(j4, j3).toString();
    }
}
