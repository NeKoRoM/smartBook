package com.bykv.p040vk.openvk.preload.geckox.utils;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.InputStream;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.utils.g */
/* JADX INFO: loaded from: classes8.dex */
public final class C5663g {

    /* JADX INFO: renamed from: a */
    static final char[] f62894a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    private static String m56128a(byte[] bArr, int i3) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        if (i3 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i4 = i3 * 2;
        char[] cArr = new char[i4];
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            byte b3 = bArr[i6];
            int i7 = i5 + 1;
            char[] cArr2 = f62894a;
            cArr[i5] = cArr2[(b3 & 255) >> 4];
            i5 += 2;
            cArr[i7] = cArr2[b3 & Ascii.f52489SI];
        }
        return new String(cArr, 0, i4);
    }

    /* JADX INFO: renamed from: a */
    public static void m56129a(InputStream inputStream, String str) throws Exception {
        if (str == null) {
            throw new RuntimeException("md5 check failed: md5 == null");
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            try {
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i3 = inputStream.read(bArr, 0, 4096);
                        if (i3 == -1) {
                            break;
                        } else {
                            messageDigest.update(bArr, 0, i3);
                        }
                        CloseableUtils.close(inputStream);
                        throw th;
                    }
                    CloseableUtils.close(inputStream);
                    try {
                        byte[] bArrDigest = messageDigest.digest();
                        String strM56128a = m56128a(bArrDigest, bArrDigest.length);
                        if (str.equals(strM56128a)) {
                            return;
                        }
                        throw new RuntimeException("md5 check failed file: local md5:" + strM56128a + " expect md5:" + str);
                    } catch (Exception e3) {
                        throw new RuntimeException("md5 check failed:" + e3.getMessage(), e3);
                    }
                } catch (Exception e4) {
                    throw new RuntimeException("md5 check failed:" + e4.getMessage(), e4);
                }
            } catch (Throwable th) {
                CloseableUtils.close(inputStream);
                throw th;
            }
        } catch (Exception e5) {
            throw new RuntimeException("md5 check failed:" + e5.getMessage(), e5);
        }
    }
}
