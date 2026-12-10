package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes13.dex */
final class zzkq {
    public final zzup zza;
    public final Object zzb;
    public final zzwg[] zzc;
    public boolean zzd;
    public boolean zze;
    public zzkr zzf;
    public boolean zzg;
    private final boolean[] zzh;
    private final zzlq[] zzi;
    private final zzyj zzj;
    private final zzlf zzk;

    @Nullable
    private zzkq zzl;
    private zzwr zzm;
    private zzyk zzn;
    private long zzo;

    public zzkq(zzlq[] zzlqVarArr, long j3, zzyj zzyjVar, zzys zzysVar, zzlf zzlfVar, zzkr zzkrVar, zzyk zzykVar) {
        this.zzi = zzlqVarArr;
        this.zzo = j3;
        this.zzj = zzyjVar;
        this.zzk = zzlfVar;
        zzur zzurVar = zzkrVar.zza;
        this.zzb = zzurVar.zza;
        this.zzf = zzkrVar;
        this.zzm = zzwr.zza;
        this.zzn = zzykVar;
        this.zzc = new zzwg[2];
        this.zzh = new boolean[2];
        long j4 = zzkrVar.zzb;
        long j5 = zzkrVar.zzd;
        zzup zzupVarZzp = zzlfVar.zzp(zzurVar, zzysVar, j4);
        this.zza = j5 != C16907C.TIME_UNSET ? new zztv(zzupVarZzp, true, 0L, j5) : zzupVarZzp;
    }

    private final void zzs() {
        if (!zzu()) {
            return;
        }
        int i3 = 0;
        while (true) {
            zzyk zzykVar = this.zzn;
            if (i3 >= zzykVar.zza) {
                return;
            }
            zzykVar.zzb(i3);
            zzyd zzydVar = this.zzn.zzc[i3];
            i3++;
        }
    }

    private final void zzt() {
        if (!zzu()) {
            return;
        }
        int i3 = 0;
        while (true) {
            zzyk zzykVar = this.zzn;
            if (i3 >= zzykVar.zza) {
                return;
            }
            zzykVar.zzb(i3);
            zzyd zzydVar = this.zzn.zzc[i3];
            i3++;
        }
    }

    private final boolean zzu() {
        return this.zzl == null;
    }

    public final long zza(zzyk zzykVar, long j3, boolean z2) {
        return zzb(zzykVar, j3, false, new boolean[2]);
    }

    public final long zzb(zzyk zzykVar, long j3, boolean z2, boolean[] zArr) {
        int i3 = 0;
        while (true) {
            boolean z3 = true;
            if (i3 >= zzykVar.zza) {
                break;
            }
            boolean[] zArr2 = this.zzh;
            if (z2 || !zzykVar.zza(this.zzn, i3)) {
                z3 = false;
            }
            zArr2[i3] = z3;
            i3++;
        }
        int i4 = 0;
        while (true) {
            zzlq[] zzlqVarArr = this.zzi;
            if (i4 >= 2) {
                break;
            }
            zzlqVarArr[i4].zzb();
            i4++;
        }
        zzs();
        this.zzn = zzykVar;
        zzt();
        long jZzf = this.zza.zzf(zzykVar.zzc, this.zzh, this.zzc, zArr, j3);
        int i5 = 0;
        while (true) {
            zzlq[] zzlqVarArr2 = this.zzi;
            if (i5 >= 2) {
                break;
            }
            zzlqVarArr2[i5].zzb();
            i5++;
        }
        this.zze = false;
        int i6 = 0;
        while (true) {
            zzwg[] zzwgVarArr = this.zzc;
            if (i6 >= 2) {
                return jZzf;
            }
            if (zzwgVarArr[i6] != null) {
                zzdb.zzf(zzykVar.zzb(i6));
                this.zzi[i6].zzb();
                this.zze = true;
            } else {
                zzdb.zzf(zzykVar.zzc[i6] == null);
            }
            i6++;
        }
    }

    public final long zzc() {
        if (!this.zzd) {
            return this.zzf.zzb;
        }
        long jZzb = this.zze ? this.zza.zzb() : Long.MIN_VALUE;
        return jZzb == Long.MIN_VALUE ? this.zzf.zze : jZzb;
    }

    public final long zzd() {
        if (this.zzd) {
            return this.zza.zzc();
        }
        return 0L;
    }

    public final long zze() {
        return this.zzo;
    }

    public final long zzf() {
        return this.zzf.zzb + this.zzo;
    }

    @Nullable
    public final zzkq zzg() {
        return this.zzl;
    }

    public final zzwr zzh() {
        return this.zzm;
    }

    public final zzyk zzi() {
        return this.zzn;
    }

    public final zzyk zzj(float f3, zzbv zzbvVar) throws zzig {
        zzyk zzykVarZzo = this.zzj.zzo(this.zzi, this.zzm, this.zzf.zza, zzbvVar);
        for (int i3 = 0; i3 < zzykVarZzo.zza; i3++) {
            boolean z2 = true;
            if (zzykVarZzo.zzb(i3)) {
                if (zzykVarZzo.zzc[i3] == null) {
                    this.zzi[i3].zzb();
                    z2 = false;
                }
                zzdb.zzf(z2);
            } else {
                zzdb.zzf(zzykVarZzo.zzc[i3] == null);
            }
        }
        for (zzyd zzydVar : zzykVarZzo.zzc) {
        }
        return zzykVarZzo;
    }

    public final void zzk(long j3, float f3, long j4) {
        zzdb.zzf(zzu());
        long j5 = j3 - this.zzo;
        zzkm zzkmVar = new zzkm();
        zzkmVar.zze(j5);
        zzkmVar.zzf(f3);
        zzkmVar.zzd(j4);
        this.zza.zzo(new zzko(zzkmVar, null));
    }

    public final void zzl(float f3, zzbv zzbvVar) throws zzig {
        this.zzd = true;
        this.zzm = this.zza.zzh();
        zzyk zzykVarZzj = zzj(f3, zzbvVar);
        zzkr zzkrVar = this.zzf;
        long jMax = zzkrVar.zzb;
        long j3 = zzkrVar.zze;
        if (j3 != C16907C.TIME_UNSET && jMax >= j3) {
            jMax = Math.max(0L, j3 - 1);
        }
        long jZza = zza(zzykVarZzj, jMax, false);
        long j4 = this.zzo;
        zzkr zzkrVar2 = this.zzf;
        this.zzo = j4 + (zzkrVar2.zzb - jZza);
        this.zzf = zzkrVar2.zzb(jZza);
    }

    public final void zzm(long j3) {
        zzdb.zzf(zzu());
        if (this.zzd) {
            this.zza.zzm(j3 - this.zzo);
        }
    }

    public final void zzn() {
        zzs();
        zzup zzupVar = this.zza;
        try {
            boolean z2 = zzupVar instanceof zztv;
            zzlf zzlfVar = this.zzk;
            if (z2) {
                zzlfVar.zzi(((zztv) zzupVar).zza);
            } else {
                zzlfVar.zzi(zzupVar);
            }
        } catch (RuntimeException e3) {
            zzdt.zzd("MediaPeriodHolder", "Period release failed.", e3);
        }
    }

    public final void zzo(@Nullable zzkq zzkqVar) {
        if (zzkqVar == this.zzl) {
            return;
        }
        zzs();
        this.zzl = zzkqVar;
        zzt();
    }

    public final void zzp(long j3) {
        this.zzo = j3;
    }

    public final void zzq() {
        zzup zzupVar = this.zza;
        if (zzupVar instanceof zztv) {
            long j3 = this.zzf.zzd;
            if (j3 == C16907C.TIME_UNSET) {
                j3 = Long.MIN_VALUE;
            }
            ((zztv) zzupVar).zzn(0L, j3);
        }
    }

    public final boolean zzr() {
        if (this.zzd) {
            return !this.zze || this.zza.zzb() == Long.MIN_VALUE;
        }
        return false;
    }
}
