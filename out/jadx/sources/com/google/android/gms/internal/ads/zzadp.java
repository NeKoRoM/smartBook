package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public class zzadp implements zzadq {
    private final long zza;
    private final zzado zzb;

    public zzadp(long j3, long j4) {
        this.zza = j3;
        zzadr zzadrVar = j4 == 0 ? zzadr.zza : new zzadr(0L, j4);
        this.zzb = new zzado(zzadrVar, zzadrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final zzado zzg(long j3) {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final boolean zzh() {
        return false;
    }
}
