package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes11.dex */
@KeepForSdk
public class MurmurHash3 {
    private MurmurHash3() {
    }

    @KeepForSdk
    public static int murmurhash3_x86_32(@NonNull byte[] bArr, int i3, int i4, int i5) {
        int i6;
        int i7 = i3;
        while (true) {
            i6 = (i4 & (-4)) + i3;
            if (i7 >= i6) {
                break;
            }
            int i8 = ((bArr[i7] & 255) | ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7 + 2] & 255) << 16) | (bArr[i7 + 3] << 24)) * (-862048943);
            int i9 = i5 ^ (((i8 >>> 17) | (i8 << 15)) * 461845907);
            i5 = (((i9 >>> 19) | (i9 << 13)) * 5) - 430675100;
            i7 += 4;
        }
        int i10 = i4 & 3;
        int i11 = 0;
        if (i10 == 1) {
            int i12 = ((bArr[i6] & 255) | i11) * (-862048943);
            i5 ^= ((i12 >>> 17) | (i12 << 15)) * 461845907;
        } else {
            if (i10 != 2) {
                i11 = i10 == 3 ? (bArr[i6 + 2] & 255) << 16 : 0;
            }
            i11 |= (bArr[i6 + 1] & 255) << 8;
            int i13 = ((bArr[i6] & 255) | i11) * (-862048943);
            i5 ^= ((i13 >>> 17) | (i13 << 15)) * 461845907;
        }
        int i14 = i5 ^ i4;
        int i15 = (i14 ^ (i14 >>> 16)) * (-2048144789);
        int i16 = (i15 ^ (i15 >>> 13)) * (-1028477387);
        return i16 ^ (i16 >>> 16);
    }
}
