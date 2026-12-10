package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class zzyf {
    private final int[] zza;
    private final zzwr[] zzb;
    private final int[] zzc;
    private final int[][][] zzd;
    private final zzwr zze;

    @VisibleForTesting
    zzyf(String[] strArr, int[] iArr, zzwr[] zzwrVarArr, int[] iArr2, int[][][] iArr3, zzwr zzwrVar) {
        this.zza = iArr;
        this.zzb = zzwrVarArr;
        this.zzd = iArr3;
        this.zzc = iArr2;
        this.zze = zzwrVar;
    }

    public final int zza(int i3, int i4, boolean z2) {
        int i5 = this.zzb[i3].zzb(i4).zza;
        int[] iArr = new int[i5];
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            if ((this.zzd[i3][i4][i8] & 7) == 4) {
                iArr[i7] = i8;
                i7++;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
        String str = null;
        boolean z3 = false;
        int i9 = 0;
        int iMin = 16;
        while (i6 < iArrCopyOf.length) {
            String str2 = this.zzb[i3].zzb(i4).zzb(iArrCopyOf[i6]).zzo;
            int i10 = i9 + 1;
            if (i9 == 0) {
                str = str2;
            } else {
                z3 |= !Objects.equals(str, str2);
            }
            iMin = Math.min(iMin, this.zzd[i3][i4][i6] & 24);
            i6++;
            i9 = i10;
        }
        return z3 ? Math.min(iMin, this.zzc[i3]) : iMin;
    }

    public final int zzb(int i3, int i4, int i5) {
        return this.zzd[i3][i4][i5];
    }

    public final int zzc(int i3) {
        return this.zza[i3];
    }

    public final zzwr zzd(int i3) {
        return this.zzb[i3];
    }

    public final zzwr zze() {
        return this.zze;
    }
}
