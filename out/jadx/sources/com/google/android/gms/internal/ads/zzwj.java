package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public final class zzwj {
    private final Random zza;
    private final int[] zzb;
    private final int[] zzc;

    public zzwj(int i3) {
        this(0, new Random());
    }

    private zzwj(int i3, Random random) {
        this(new int[0], random);
    }

    private zzwj(int[] iArr, Random random) {
        this.zzb = iArr;
        this.zza = random;
        this.zzc = new int[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.zzc[iArr[i3]] = i3;
        }
    }

    public final int zza() {
        int[] iArr = this.zzb;
        if (iArr.length > 0) {
            return iArr[0];
        }
        return -1;
    }

    public final int zzb() {
        int[] iArr = this.zzb;
        int length = iArr.length;
        if (length > 0) {
            return iArr[length - 1];
        }
        return -1;
    }

    public final int zzc() {
        return this.zzb.length;
    }

    public final int zzd(int i3) {
        int i4 = this.zzc[i3] + 1;
        int[] iArr = this.zzb;
        if (i4 < iArr.length) {
            return iArr[i4];
        }
        return -1;
    }

    public final int zze(int i3) {
        int i4 = this.zzc[i3] - 1;
        if (i4 >= 0) {
            return this.zzb[i4];
        }
        return -1;
    }

    public final zzwj zzf() {
        return new zzwj(0, new Random(this.zza.nextLong()));
    }

    public final zzwj zzg(int i3, int i4) {
        int[] iArr = new int[i4];
        int[] iArr2 = new int[i4];
        int i5 = 0;
        int i6 = 0;
        while (i6 < i4) {
            iArr[i6] = this.zza.nextInt(this.zzb.length + 1);
            int i7 = i6 + 1;
            int iNextInt = this.zza.nextInt(i7);
            iArr2[i6] = iArr2[iNextInt];
            iArr2[iNextInt] = i6;
            i6 = i7;
        }
        Arrays.sort(iArr);
        int[] iArr3 = new int[this.zzb.length + i4];
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr4 = this.zzb;
            if (i5 >= iArr4.length + i4) {
                return new zzwj(iArr3, new Random(this.zza.nextLong()));
            }
            if (i8 >= i4 || i9 != iArr[i8]) {
                int i10 = i9 + 1;
                int i11 = iArr4[i9];
                iArr3[i5] = i11;
                if (i11 >= 0) {
                    iArr3[i5] = i11 + i4;
                }
                i9 = i10;
            } else {
                iArr3[i5] = iArr2[i8];
                i8++;
            }
            i5++;
        }
    }

    public final zzwj zzh(int i3, int i4) {
        int[] iArr = new int[this.zzb.length - i4];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr2 = this.zzb;
            if (i5 >= iArr2.length) {
                return new zzwj(iArr, new Random(this.zza.nextLong()));
            }
            int i7 = iArr2[i5];
            if (i7 < 0 || i7 >= i4) {
                int i8 = i5 - i6;
                if (i7 >= 0) {
                    i7 -= i4;
                }
                iArr[i8] = i7;
            } else {
                i6++;
            }
            i5++;
        }
    }
}
