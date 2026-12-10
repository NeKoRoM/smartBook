package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzaeg implements zzadq {
    final /* synthetic */ zzaej zza;
    private final long zzb;

    public zzaeg(zzaej zzaejVar, long j3) {
        this.zza = zzaejVar;
        this.zzb = j3;
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final long zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final zzado zzg(long j3) {
        zzado zzadoVarZza = this.zza.zzi[0].zza(j3);
        int i3 = 1;
        while (true) {
            zzaej zzaejVar = this.zza;
            if (i3 >= zzaejVar.zzi.length) {
                return zzadoVarZza;
            }
            zzado zzadoVarZza2 = zzaejVar.zzi[i3].zza(j3);
            if (zzadoVarZza2.zza.zzc < zzadoVarZza.zza.zzc) {
                zzadoVarZza = zzadoVarZza2;
            }
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final boolean zzh() {
        return true;
    }
}
