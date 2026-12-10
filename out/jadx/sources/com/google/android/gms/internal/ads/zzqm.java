package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzqm {
    private final zzcm[] zza;
    private final zzre zzb;
    private final zzcp zzc;

    public zzqm(zzcm... zzcmVarArr) {
        zzre zzreVar = new zzre();
        zzcp zzcpVar = new zzcp();
        zzcm[] zzcmVarArr2 = {zzreVar, zzcpVar};
        this.zza = zzcmVarArr2;
        System.arraycopy(zzcmVarArr, 0, zzcmVarArr2, 0, 0);
        this.zzb = zzreVar;
        this.zzc = zzcpVar;
    }

    public final long zza(long j3) {
        return this.zzc.zzg() ? this.zzc.zzi(j3) : j3;
    }

    public final long zzb() {
        return this.zzb.zzo();
    }

    public final zzbj zzc(zzbj zzbjVar) {
        this.zzc.zzk(zzbjVar.zzb);
        this.zzc.zzj(zzbjVar.zzc);
        return zzbjVar;
    }

    public final boolean zzd(boolean z2) {
        this.zzb.zzp(z2);
        return z2;
    }

    public final zzcm[] zze() {
        return this.zza;
    }
}
