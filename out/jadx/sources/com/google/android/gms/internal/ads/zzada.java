package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes8.dex */
public final class zzada implements zzadq {
    private final zzadc zza;
    private final long zzb;

    public zzada(zzadc zzadcVar, long j3) {
        this.zza = zzadcVar;
        this.zzb = j3;
    }

    private final zzadr zzb(long j3, long j4) {
        return new zzadr((j3 * 1000000) / ((long) this.zza.zze), this.zzb + j4);
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final long zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final zzado zzg(long j3) {
        zzdb.zzb(this.zza.zzk);
        zzadc zzadcVar = this.zza;
        zzadb zzadbVar = zzadcVar.zzk;
        long[] jArr = zzadbVar.zza;
        long[] jArr2 = zzadbVar.zzb;
        int iZzd = zzen.zzd(jArr, zzadcVar.zzb(j3), true, false);
        zzadr zzadrVarZzb = zzb(iZzd == -1 ? 0L : jArr[iZzd], iZzd != -1 ? jArr2[iZzd] : 0L);
        if (zzadrVarZzb.zzb == j3 || iZzd == jArr.length - 1) {
            return new zzado(zzadrVarZzb, zzadrVarZzb);
        }
        int i3 = iZzd + 1;
        return new zzado(zzadrVarZzb, zzb(jArr[i3], jArr2[i3]));
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final boolean zzh() {
        return true;
    }
}
