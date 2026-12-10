package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzadj {
    public int zza;

    @Nullable
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;

    public zzadj() {
    }

    public zzadj(zzadj zzadjVar) {
        this.zza = zzadjVar.zza;
        this.zzb = zzadjVar.zzb;
        this.zzc = zzadjVar.zzc;
        this.zzd = zzadjVar.zzd;
        this.zze = zzadjVar.zze;
        this.zzf = zzadjVar.zzf;
        this.zzg = zzadjVar.zzg;
    }

    public final boolean zza(int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        if (!zzadk.zzm(i3) || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0 || (i6 = (i3 >>> 12) & 15) == 0 || i6 == 15 || (i7 = (i3 >>> 10) & 3) == 3) {
            return false;
        }
        int i8 = i6 - 1;
        this.zza = i4;
        this.zzb = zzadk.zza[3 - i5];
        int i9 = zzadk.zzb[i7];
        this.zzd = i9;
        if (i4 == 2) {
            i9 /= 2;
            this.zzd = i9;
        } else if (i4 == 0) {
            i9 /= 4;
            this.zzd = i9;
        }
        int i10 = (i3 >>> 9) & 1;
        this.zzg = zzadk.zzl(i4, i5);
        if (i5 == 3) {
            int i11 = i4 == 3 ? zzadk.zzc[i8] : zzadk.zzd[i8];
            this.zzf = i11;
            this.zzc = (((i11 * 12) / i9) + i10) * 4;
        } else {
            if (i4 == 3) {
                int i12 = i5 == 2 ? zzadk.zze[i8] : zzadk.zzf[i8];
                this.zzf = i12;
                this.zzc = ((i12 * 144) / i9) + i10;
            } else {
                int i13 = zzadk.zzg[i8];
                this.zzf = i13;
                this.zzc = (((i5 == 1 ? 72 : 144) * i13) / i9) + i10;
            }
        }
        this.zze = ((i3 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
