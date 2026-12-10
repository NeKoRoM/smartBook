package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes14.dex */
final class zzfyy {
    static int zza(int i3) {
        return (i3 < 32 ? 4 : 2) * (i3 + 1);
    }

    static int zzb(@CheckForNull Object obj, @CheckForNull Object obj2, int i3, Object obj3, int[] iArr, Object[] objArr, @CheckForNull Object[] objArr2) {
        int iZzb = zzfzg.zzb(obj);
        int i4 = iZzb & i3;
        int iZzc = zzc(obj3, i4);
        if (iZzc != 0) {
            int i5 = ~i3;
            int i6 = iZzb & i5;
            int i7 = -1;
            while (true) {
                int i8 = iZzc - 1;
                int i9 = iArr[i8];
                int i10 = i9 & i3;
                if ((i9 & i5) != i6 || !zzfwn.zza(obj, objArr[i8]) || (objArr2 != null && !zzfwn.zza(obj2, objArr2[i8]))) {
                    if (i10 == 0) {
                        break;
                    }
                    i7 = i8;
                    iZzc = i10;
                } else {
                    if (i7 == -1) {
                        zze(obj3, i4, i10);
                    } else {
                        iArr[i7] = (iArr[i7] & i5) | (i10 & i3);
                    }
                    return i8;
                }
            }
        }
        return -1;
    }

    static int zzc(Object obj, int i3) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i3] & 255;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i3] : ((int[]) obj)[i3];
    }

    static Object zzd(int i3) {
        if (i3 >= 2 && i3 <= 1073741824 && Integer.highestOneBit(i3) == i3) {
            if (i3 <= 256) {
                return new byte[i3];
            }
            return i3 <= 65536 ? new short[i3] : new int[i3];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i3);
    }

    static void zze(Object obj, int i3, int i4) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i3] = (byte) i4;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i3] = (short) i4;
        } else {
            ((int[]) obj)[i3] = i4;
        }
    }
}
