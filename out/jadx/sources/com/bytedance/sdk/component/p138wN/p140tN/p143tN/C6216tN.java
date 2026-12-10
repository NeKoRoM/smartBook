package com.bytedance.sdk.component.p138wN.p140tN.p143tN;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.tN.tN */
/* JADX INFO: loaded from: classes13.dex */
public class C6216tN {
    private static final char[] YFl = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String YFl(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                    messageDigest.update(str.getBytes(C16907C.UTF8_NAME));
                    return YFl(messageDigest.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String YFl(byte[] bArr) {
        if (bArr != null) {
            return YFl(bArr, 0, bArr.length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static String YFl(byte[] bArr, int i3, int i4) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        if (i3 < 0 || i3 + i4 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i5 = i4 * 2;
        char[] cArr = new char[i5];
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            byte b3 = bArr[i7 + i3];
            int i8 = i6 + 1;
            char[] cArr2 = YFl;
            cArr[i6] = cArr2[(b3 & 255) >> 4];
            i6 += 2;
            cArr[i8] = cArr2[b3 & Ascii.f52489SI];
        }
        return new String(cArr, 0, i5);
    }
}
