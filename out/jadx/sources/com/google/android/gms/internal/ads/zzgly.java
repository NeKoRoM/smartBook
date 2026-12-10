package com.google.android.gms.internal.ads;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgly {
    public static byte[] zza(byte[] bArr, byte[] bArr2) {
        long jZzb = zzb(bArr, 0, 0);
        long jZzb2 = zzb(bArr, 3, 2) & 67108611;
        long jZzb3 = zzb(bArr, 6, 4) & 67092735;
        long jZzb4 = zzb(bArr, 9, 6) & 66076671;
        long jZzb5 = zzb(bArr, 12, 8) & 1048575;
        int i3 = 17;
        byte[] bArr3 = new byte[17];
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        int i4 = 0;
        while (true) {
            int length = bArr2.length;
            if (i4 >= length) {
                long j8 = j3 + (j4 >> 26);
                long j9 = j8 & 67108863;
                long j10 = j5 + (j8 >> 26);
                long j11 = j10 & 67108863;
                long j12 = j6 + (j10 >> 26);
                long j13 = j12 & 67108863;
                long j14 = j7 + ((j12 >> 26) * 5);
                long j15 = j14 & 67108863;
                long j16 = j15 + 5;
                long j17 = (j4 & 67108863) + (j14 >> 26);
                long j18 = j17 + (j16 >> 26);
                long j19 = (j18 >> 26) + j9;
                long j20 = j11 + (j19 >> 26);
                long j21 = (j13 + (j20 >> 26)) - 67108864;
                long j22 = j21 >> 63;
                long j23 = ~j22;
                long j24 = (j17 & j22) | (j18 & 67108863 & j23);
                long j25 = (j9 & j22) | (j19 & 67108863 & j23);
                long j26 = (j11 & j22) | (j20 & 67108863 & j23);
                long j27 = (j13 & j22) | (j21 & j23);
                long jZzc = (((j22 & j15) | (j16 & 67108863 & j23) | (j24 << 26)) & 4294967295L) + zzc(bArr, 16);
                long jZzc2 = (((j24 >> 6) | (j25 << 20)) & 4294967295L) + zzc(bArr, 20);
                long jZzc3 = (((j25 >> 12) | (j26 << 14)) & 4294967295L) + zzc(bArr, 24);
                long jZzc4 = (((j26 >> 18) | (j27 << 8)) & 4294967295L) + zzc(bArr, 28);
                byte[] bArr4 = new byte[16];
                zzd(bArr4, jZzc & 4294967295L, 0);
                long j28 = jZzc2 + (jZzc >> 32);
                zzd(bArr4, j28 & 4294967295L, 4);
                long j29 = jZzc3 + (j28 >> 32);
                zzd(bArr4, j29 & 4294967295L, 8);
                zzd(bArr4, (jZzc4 + (j29 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
            int iMin = Math.min(16, length - i4);
            System.arraycopy(bArr2, i4, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, i3, (byte) 0);
            }
            long j30 = jZzb5 * 5;
            long j31 = jZzb4 * 5;
            long j32 = jZzb3 * 5;
            long jZzb6 = j7 + zzb(bArr3, 0, 0);
            long jZzb7 = j4 + zzb(bArr3, 3, 2);
            long jZzb8 = j3 + zzb(bArr3, 6, 4);
            long jZzb9 = j5 + zzb(bArr3, 9, 6);
            long jZzb10 = j6 + (zzb(bArr3, 12, 8) | ((long) (bArr3[16] << Ascii.CAN)));
            long j33 = jZzb7 * jZzb;
            long j34 = jZzb7 * jZzb2;
            long j35 = jZzb7 * jZzb3;
            long j36 = jZzb9 * jZzb;
            long j37 = jZzb7 * jZzb4;
            long j38 = jZzb10 * jZzb;
            long j39 = (jZzb6 * jZzb) + (jZzb7 * j30) + (jZzb8 * j31) + (jZzb9 * j32) + (jZzb2 * 5 * jZzb10);
            long j40 = (jZzb6 * jZzb2) + j33 + (jZzb8 * j30) + (jZzb9 * j31) + (j32 * jZzb10) + (j39 >> 26);
            long j41 = (jZzb6 * jZzb3) + j34 + (jZzb8 * jZzb) + (jZzb9 * j30) + (j31 * jZzb10) + (j40 >> 26);
            long j42 = (jZzb6 * jZzb4) + j35 + (jZzb8 * jZzb2) + j36 + (jZzb10 * j30) + (j41 >> 26);
            long j43 = (jZzb6 * jZzb5) + j37 + (jZzb8 * jZzb3) + (jZzb9 * jZzb2) + j38 + (j42 >> 26);
            long j44 = (j39 & 67108863) + ((j43 >> 26) * 5);
            j4 = (j40 & 67108863) + (j44 >> 26);
            i4 += 16;
            j3 = j41 & 67108863;
            j5 = j42 & 67108863;
            j6 = j43 & 67108863;
            i3 = 17;
            j7 = j44 & 67108863;
        }
    }

    private static long zzb(byte[] bArr, int i3, int i4) {
        return (zzc(bArr, i3) >> i4) & 67108863;
    }

    private static long zzc(byte[] bArr, int i3) {
        int i4 = bArr[i3] & 255;
        int i5 = bArr[i3 + 1] & 255;
        int i6 = bArr[i3 + 2] & 255;
        return ((long) (((bArr[i3 + 3] & 255) << 24) | (i5 << 8) | i4 | (i6 << 16))) & 4294967295L;
    }

    private static void zzd(byte[] bArr, long j3, int i3) {
        for (int i4 = 0; i4 < 4; i4++) {
            bArr[i3 + i4] = (byte) (255 & j3);
            j3 >>= 8;
        }
    }
}
