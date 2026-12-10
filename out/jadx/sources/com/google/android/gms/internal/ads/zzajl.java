package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
final class zzajl implements zzajr {
    private final zzajq zza;
    private final long zzb;
    private final long zzc;
    private final zzajw zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    public zzajl(zzajw zzajwVar, long j3, long j4, long j5, long j6, boolean z2) {
        zzdb.zzd(j3 >= 0 && j4 > j3);
        this.zzd = zzajwVar;
        this.zzb = j3;
        this.zzc = j4;
        if (j5 == j4 - j3 || z2) {
            this.zzf = j6;
            this.zze = 4;
        } else {
            this.zze = 0;
        }
        this.zza = new zzajq();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    @Override // com.google.android.gms.internal.ads.zzajr
    public final long zzd(zzacs zzacsVar) throws IOException {
        long jMax;
        int i3 = this.zze;
        if (i3 == 0) {
            long jZzf = zzacsVar.zzf();
            this.zzg = jZzf;
            this.zze = 1;
            long j3 = this.zzc - 65307;
            if (j3 > jZzf) {
                return j3;
            }
        } else if (i3 != 1) {
            if (i3 == 2) {
                long j4 = this.zzi;
                long j5 = this.zzj;
                if (j4 == j5) {
                    jMax = -1;
                } else {
                    long jZzf2 = zzacsVar.zzf();
                    if (this.zza.zzc(zzacsVar, j5)) {
                        this.zza.zzb(zzacsVar, false);
                        zzacsVar.zzj();
                        long j6 = this.zzh;
                        zzajq zzajqVar = this.zza;
                        long j7 = zzajqVar.zzb;
                        long j8 = j6 - j7;
                        int i4 = zzajqVar.zzd + zzajqVar.zze;
                        if (j8 < 0 || j8 >= 72000) {
                            if (j8 < 0) {
                                this.zzj = jZzf2;
                                this.zzl = j7;
                            } else {
                                this.zzi = ((long) i4) + zzacsVar.zzf();
                                this.zzk = j7;
                            }
                            long j9 = this.zzj;
                            long j10 = this.zzi;
                            long j11 = j9 - j10;
                            if (j11 < 100000) {
                                this.zzj = j10;
                                jMax = j10;
                            } else {
                                jMax = Math.max(j10, Math.min((zzacsVar.zzf() - (((long) i4) * (j8 <= 0 ? 2L : 1L))) + ((j8 * j11) / (this.zzl - this.zzk)), j9 - 1));
                            }
                        } else {
                            jMax = -1;
                        }
                    } else {
                        jMax = this.zzi;
                        if (jMax == jZzf2) {
                            throw new IOException("No ogg page can be found.");
                        }
                    }
                }
                if (jMax != -1) {
                    return jMax;
                }
                this.zze = 3;
            } else if (i3 != 3) {
                return -1L;
            }
            while (true) {
                this.zza.zzc(zzacsVar, -1L);
                this.zza.zzb(zzacsVar, false);
                zzajq zzajqVar2 = this.zza;
                if (zzajqVar2.zzb > this.zzh) {
                    zzacsVar.zzj();
                    this.zze = 4;
                    return -(this.zzk + 2);
                }
                zzacsVar.zzk(zzajqVar2.zzd + zzajqVar2.zze);
                this.zzi = zzacsVar.zzf();
                this.zzk = this.zza.zzb;
            }
        }
        this.zza.zza();
        if (!this.zza.zzc(zzacsVar, -1L)) {
            throw new EOFException();
        }
        this.zza.zzb(zzacsVar, false);
        zzajq zzajqVar3 = this.zza;
        zzacsVar.zzk(zzajqVar3.zzd + zzajqVar3.zze);
        long j12 = this.zza.zzb;
        while (true) {
            zzajq zzajqVar4 = this.zza;
            if ((zzajqVar4.zza & 4) == 4 || !zzajqVar4.zzc(zzacsVar, -1L) || zzacsVar.zzf() >= this.zzc || !this.zza.zzb(zzacsVar, true)) {
                break;
            }
            zzajq zzajqVar5 = this.zza;
            if (!zzacv.zze(zzacsVar, zzajqVar5.zzd + zzajqVar5.zze)) {
                break;
            }
            j12 = this.zza.zzb;
        }
        this.zzf = j12;
        this.zze = 4;
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzajr
    @Nullable
    public final /* bridge */ /* synthetic */ zzadq zze() {
        zzajk zzajkVar = null;
        if (this.zzf != 0) {
            return new zzajj(this, zzajkVar);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzajr
    public final void zzg(long j3) {
        this.zzh = Math.max(0L, Math.min(j3, this.zzf - 1));
        this.zze = 2;
        this.zzi = this.zzb;
        this.zzj = this.zzc;
        this.zzk = 0L;
        this.zzl = this.zzf;
    }
}
