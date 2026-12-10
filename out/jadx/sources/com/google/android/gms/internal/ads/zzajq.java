package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class zzajq {
    public int zza;
    public long zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public final int[] zzf = new int[255];
    private final zzed zzg = new zzed(255);

    zzajq() {
    }

    public final void zza() {
        this.zza = 0;
        this.zzb = 0L;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = 0;
    }

    public final boolean zzb(zzacs zzacsVar, boolean z2) throws IOException {
        zza();
        this.zzg.zzI(27);
        if (zzacv.zzc(zzacsVar, this.zzg.zzN(), 0, 27, z2) && this.zzg.zzu() == 1332176723) {
            if (this.zzg.zzm() != 0) {
                if (z2) {
                    return false;
                }
                throw zzbh.zzc("unsupported bit stream revision");
            }
            this.zza = this.zzg.zzm();
            this.zzb = this.zzg.zzr();
            this.zzg.zzs();
            this.zzg.zzs();
            this.zzg.zzs();
            int iZzm = this.zzg.zzm();
            this.zzc = iZzm;
            this.zzd = iZzm + 27;
            this.zzg.zzI(iZzm);
            if (zzacv.zzc(zzacsVar, this.zzg.zzN(), 0, this.zzc, z2)) {
                for (int i3 = 0; i3 < this.zzc; i3++) {
                    this.zzf[i3] = this.zzg.zzm();
                    this.zze += this.zzf[i3];
                }
                return true;
            }
        }
        return false;
    }

    public final boolean zzc(zzacs zzacsVar, long j3) throws IOException {
        zzdb.zzd(zzacsVar.zzf() == zzacsVar.zze());
        this.zzg.zzI(4);
        while (true) {
            if ((j3 != -1 && zzacsVar.zzf() + 4 >= j3) || !zzacv.zzc(zzacsVar, this.zzg.zzN(), 0, 4, true)) {
                break;
            }
            this.zzg.zzL(0);
            if (this.zzg.zzu() == 1332176723) {
                zzacsVar.zzj();
                return true;
            }
            zzacsVar.zzk(1);
        }
        do {
            if (j3 != -1 && zzacsVar.zzf() >= j3) {
                break;
            }
        } while (zzacsVar.zzc(1) != -1);
        return false;
    }
}
