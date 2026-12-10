package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
abstract class zzhbw {
    zzhbw() {
    }

    static final String zzc(ByteBuffer byteBuffer, int i3, int i4) throws zzgzm {
        int i5;
        if ((((byteBuffer.limit() - i3) - i4) | i3 | i4) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        int i6 = i3 + i4;
        char[] cArr = new char[i4];
        int i7 = 0;
        while (i3 < i6) {
            byte b3 = byteBuffer.get(i3);
            if (!zzhbv.zzd(b3)) {
                break;
            }
            i3++;
            cArr[i7] = (char) b3;
            i7++;
        }
        int i8 = i7;
        while (i3 < i6) {
            int i9 = i3 + 1;
            byte b4 = byteBuffer.get(i3);
            if (zzhbv.zzd(b4)) {
                cArr[i8] = (char) b4;
                i8++;
                i3 = i9;
                while (i3 < i6) {
                    byte b5 = byteBuffer.get(i3);
                    if (!zzhbv.zzd(b5)) {
                        break;
                    }
                    i3++;
                    cArr[i8] = (char) b5;
                    i8++;
                }
            } else {
                if (zzhbv.zzf(b4)) {
                    if (i9 >= i6) {
                        throw new zzgzm("Protocol message had invalid UTF-8.");
                    }
                    i5 = i8 + 1;
                    i3 += 2;
                    zzhbv.zzc(b4, byteBuffer.get(i9), cArr, i8);
                } else if (zzhbv.zze(b4)) {
                    if (i9 >= i6 - 1) {
                        throw new zzgzm("Protocol message had invalid UTF-8.");
                    }
                    i5 = i8 + 1;
                    int i10 = i3 + 2;
                    i3 += 3;
                    zzhbv.zzb(b4, byteBuffer.get(i9), byteBuffer.get(i10), cArr, i8);
                } else {
                    if (i9 >= i6 - 2) {
                        throw new zzgzm("Protocol message had invalid UTF-8.");
                    }
                    byte b6 = byteBuffer.get(i9);
                    int i11 = i3 + 3;
                    byte b7 = byteBuffer.get(i3 + 2);
                    i3 += 4;
                    zzhbv.zza(b4, b6, b7, byteBuffer.get(i11), cArr, i8);
                    i8 += 2;
                }
                i8 = i5;
            }
        }
        return new String(cArr, 0, i8);
    }

    abstract int zza(int i3, byte[] bArr, int i4, int i5);

    abstract String zzb(byte[] bArr, int i3, int i4) throws zzgzm;
}
