package com.google.android.gms.internal.ads;

import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes7.dex */
abstract class zzajw {
    private zzadx zzb;
    private zzacu zzc;
    private zzajr zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private final zzajp zza = new zzajp();
    private zzajt zzj = new zzajt();

    protected abstract long zza(zzed zzedVar);

    protected void zzb(boolean z2) {
        int i3;
        if (z2) {
            this.zzj = new zzajt();
            this.zzf = 0L;
            i3 = 0;
        } else {
            i3 = 1;
        }
        this.zzh = i3;
        this.zze = -1L;
        this.zzg = 0L;
    }

    @EnsuresNonNullIf
    protected abstract boolean zzc(zzed zzedVar, long j3, zzajt zzajtVar) throws IOException;

    final int zze(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        zzdb.zzb(this.zzb);
        int i3 = zzen.zza;
        int i4 = this.zzh;
        if (i4 == 0) {
            while (this.zza.zze(zzacsVar)) {
                long jZzf = zzacsVar.zzf();
                long j3 = this.zzf;
                this.zzk = jZzf - j3;
                if (zzc(this.zza.zza(), j3, this.zzj)) {
                    this.zzf = zzacsVar.zzf();
                } else {
                    zzad zzadVar = this.zzj.zza;
                    this.zzi = zzadVar.zzD;
                    if (!this.zzm) {
                        this.zzb.zzl(zzadVar);
                        this.zzm = true;
                    }
                    zzajr zzajrVar = this.zzj.zzb;
                    if (zzajrVar != null) {
                        this.zzd = zzajrVar;
                    } else if (zzacsVar.zzd() == -1) {
                        this.zzd = new zzaju(null);
                    } else {
                        zzajq zzajqVarZzb = this.zza.zzb();
                        this.zzd = new zzajl(this, this.zzf, zzacsVar.zzd(), zzajqVarZzb.zzd + zzajqVarZzb.zze, zzajqVarZzb.zzb, (zzajqVarZzb.zza & 4) != 0);
                    }
                    this.zzh = 2;
                    this.zza.zzd();
                }
            }
            this.zzh = 3;
            return -1;
        }
        if (i4 == 1) {
            zzacsVar.zzk((int) this.zzf);
            this.zzh = 2;
            return 0;
        }
        if (i4 != 2) {
            return -1;
        }
        long jZzd = this.zzd.zzd(zzacsVar);
        if (jZzd >= 0) {
            zzadnVar.zza = jZzd;
            return 1;
        }
        if (jZzd < -1) {
            zzi(-(jZzd + 2));
        }
        if (!this.zzl) {
            zzadq zzadqVarZze = this.zzd.zze();
            zzdb.zzb(zzadqVarZze);
            this.zzc.zzO(zzadqVarZze);
            this.zzl = true;
        }
        if (this.zzk <= 0 && !this.zza.zze(zzacsVar)) {
            this.zzh = 3;
            return -1;
        }
        this.zzk = 0L;
        zzed zzedVarZza = this.zza.zza();
        long jZza = zza(zzedVarZza);
        if (jZza >= 0) {
            long j4 = this.zzg;
            if (j4 + jZza >= this.zze) {
                long jZzf2 = zzf(j4);
                this.zzb.zzq(zzedVarZza, zzedVarZza.zze());
                this.zzb.zzs(jZzf2, 1, zzedVarZza.zze(), 0, null);
                this.zze = -1L;
            }
        }
        this.zzg += jZza;
        return 0;
    }

    protected final long zzf(long j3) {
        return (j3 * 1000000) / ((long) this.zzi);
    }

    protected final long zzg(long j3) {
        return (((long) this.zzi) * j3) / 1000000;
    }

    final void zzh(zzacu zzacuVar, zzadx zzadxVar) {
        this.zzc = zzacuVar;
        this.zzb = zzadxVar;
        zzb(true);
    }

    protected void zzi(long j3) {
        this.zzg = j3;
    }

    final void zzj(long j3, long j4) {
        this.zza.zzc();
        if (j3 == 0) {
            zzb(!this.zzl);
            return;
        }
        if (this.zzh != 0) {
            long jZzg = zzg(j4);
            this.zze = jZzg;
            zzajr zzajrVar = this.zzd;
            int i3 = zzen.zza;
            zzajrVar.zzg(jZzg);
            this.zzh = 2;
        }
    }
}
