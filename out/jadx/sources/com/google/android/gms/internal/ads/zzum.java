package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzum extends zzwt {
    private final boolean zzb;
    private final zzbu zzc;
    private final zzbt zzd;
    private zzuk zze;

    @Nullable
    private zzuj zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public zzum(zzut zzutVar, boolean z2) {
        boolean z3;
        super(zzutVar);
        if (z2) {
            zzutVar.zzv();
            z3 = true;
        } else {
            z3 = false;
        }
        this.zzb = z3;
        this.zzc = new zzbu();
        this.zzd = new zzbt();
        zzutVar.zzM();
        this.zze = zzuk.zzq(zzutVar.zzJ());
    }

    private final Object zzK(Object obj) {
        return (this.zze.zze == null || !obj.equals(zzuk.zzc)) ? obj : this.zze.zze;
    }

    @RequiresNonNull
    private final boolean zzL(long j3) {
        zzuj zzujVar = this.zzf;
        int iZza = this.zze.zza(zzujVar.zza.zza);
        if (iZza == -1) {
            return false;
        }
        zzuk zzukVar = this.zze;
        zzbt zzbtVar = this.zzd;
        zzukVar.zzd(iZza, zzbtVar, false);
        long j4 = zzbtVar.zzd;
        if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
            j3 = Math.max(0L, j4 - 1);
        }
        zzujVar.zzs(j3);
        return true;
    }

    public final zzbv zzC() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    @Nullable
    protected final zzur zzD(zzur zzurVar) {
        Object obj = this.zze.zze;
        Object obj2 = zzurVar.zza;
        if (obj != null && this.zze.zze.equals(obj2)) {
            obj2 = zzuk.zzc;
        }
        return zzurVar.zza(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    @Override // com.google.android.gms.internal.ads.zzwt
    protected final void zzE(zzbv zzbvVar) {
        long j3;
        zzur zzurVarZza = null;
        if (this.zzh) {
            this.zze = this.zze.zzp(zzbvVar);
            zzuj zzujVar = this.zzf;
            if (zzujVar != null) {
                zzL(zzujVar.zzn());
            }
        } else if (zzbvVar.zzo()) {
            this.zze = this.zzi ? this.zze.zzp(zzbvVar) : zzuk.zzr(zzbvVar, zzbu.zza, zzuk.zzc);
        } else {
            zzbvVar.zze(0, this.zzc, 0L);
            Object obj = this.zzc.zzb;
            zzuj zzujVar2 = this.zzf;
            if (zzujVar2 != null) {
                long jZzq = zzujVar2.zzq();
                this.zze.zzn(zzujVar2.zza.zza, this.zzd);
                this.zze.zze(0, this.zzc, 0L);
                if (jZzq != 0) {
                    j3 = jZzq;
                } else {
                    j3 = 0;
                }
            } else {
                j3 = 0;
            }
            Pair pairZzl = zzbvVar.zzl(this.zzc, this.zzd, 0, j3);
            Object obj2 = pairZzl.first;
            long jLongValue = ((Long) pairZzl.second).longValue();
            this.zze = this.zzi ? this.zze.zzp(zzbvVar) : zzuk.zzr(zzbvVar, obj, obj2);
            zzuj zzujVar3 = this.zzf;
            if (zzujVar3 != null && zzL(jLongValue)) {
                zzur zzurVar = zzujVar3.zza;
                zzurVarZza = zzurVar.zza(zzK(zzurVar.zza));
            }
        }
        this.zzi = true;
        this.zzh = true;
        zzo(this.zze);
        if (zzurVarZza != null) {
            zzuj zzujVar4 = this.zzf;
            zzujVar4.getClass();
            zzujVar4.zzr(zzurVarZza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public final void zzF() {
        if (this.zzb) {
            return;
        }
        this.zzg = true;
        zzB(null, ((zzwt) this).zza);
    }

    @Override // com.google.android.gms.internal.ads.zzwt, com.google.android.gms.internal.ads.zzut
    public final void zzG(zzup zzupVar) {
        ((zzuj) zzupVar).zzt();
        if (zzupVar == this.zzf) {
            this.zzf = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwt, com.google.android.gms.internal.ads.zzut
    /* JADX INFO: renamed from: zzH, reason: merged with bridge method [inline-methods] */
    public final zzuj zzI(zzur zzurVar, zzys zzysVar, long j3) {
        zzuj zzujVar = new zzuj(zzurVar, zzysVar, j3);
        zzujVar.zzu(((zzwt) this).zza);
        if (this.zzh) {
            zzujVar.zzr(zzurVar.zza(zzK(zzurVar.zza)));
        } else {
            this.zzf = zzujVar;
            if (!this.zzg) {
                this.zzg = true;
                zzB(null, ((zzwt) this).zza);
            }
        }
        return zzujVar;
    }

    @Override // com.google.android.gms.internal.ads.zztz, com.google.android.gms.internal.ads.zztq
    public final void zzq() {
        this.zzh = false;
        this.zzg = false;
        super.zzq();
    }

    @Override // com.google.android.gms.internal.ads.zztq, com.google.android.gms.internal.ads.zzut
    public final void zzt(zzaw zzawVar) {
        if (this.zzi) {
            this.zze = this.zze.zzp(new zzwp(this.zze.zzb, zzawVar));
        } else {
            this.zze = zzuk.zzq(zzawVar);
        }
        ((zzwt) this).zza.zzt(zzawVar);
    }

    @Override // com.google.android.gms.internal.ads.zztz, com.google.android.gms.internal.ads.zzut
    public final void zzz() {
    }
}
