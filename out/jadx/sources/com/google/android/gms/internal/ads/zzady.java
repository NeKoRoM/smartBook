package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public final class zzady {
    private final byte[] zza = new byte[10];
    private boolean zzb;
    private int zzc;
    private long zzd;
    private int zze;
    private int zzf;
    private int zzg;

    public final void zza(zzadx zzadxVar, @Nullable zzadw zzadwVar) {
        if (this.zzc > 0) {
            zzadxVar.zzs(this.zzd, this.zze, this.zzf, this.zzg, zzadwVar);
            this.zzc = 0;
        }
    }

    public final void zzb() {
        this.zzb = false;
        this.zzc = 0;
    }

    public final void zzc(zzadx zzadxVar, long j3, int i3, int i4, int i5, @Nullable zzadw zzadwVar) {
        zzdb.zzg(this.zzg <= i4 + i5, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.zzb) {
            int i6 = this.zzc;
            int i7 = i6 + 1;
            this.zzc = i7;
            if (i6 == 0) {
                this.zzd = j3;
                this.zze = i3;
                this.zzf = 0;
            }
            this.zzf += i4;
            this.zzg = i5;
            if (i7 >= 16) {
                zza(zzadxVar, zzadwVar);
            }
        }
    }

    public final void zzd(zzacs zzacsVar) throws IOException {
        if (this.zzb) {
            return;
        }
        zzacsVar.zzh(this.zza, 0, 10);
        zzacsVar.zzj();
        byte[] bArr = this.zza;
        int i3 = zzabr.zza;
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            this.zzb = true;
        }
    }
}
