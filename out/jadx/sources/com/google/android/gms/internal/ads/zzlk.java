package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes8.dex */
final class zzlk extends zzuf {
    private final zzbu zzc;

    zzlk(zzll zzllVar, zzbv zzbvVar) {
        super(zzbvVar);
        this.zzc = new zzbu();
    }

    @Override // com.google.android.gms.internal.ads.zzuf, com.google.android.gms.internal.ads.zzbv
    public final zzbt zzd(int i3, zzbt zzbtVar, boolean z2) {
        zzbt zzbtVarZzd = this.zzb.zzd(i3, zzbtVar, z2);
        if (this.zzb.zze(zzbtVarZzd.zzc, this.zzc, 0L).zzb()) {
            zzbtVarZzd.zzi(zzbtVar.zza, zzbtVar.zzb, zzbtVar.zzc, zzbtVar.zzd, 0L, zzb.zza, true);
        } else {
            zzbtVarZzd.zzf = true;
        }
        return zzbtVarZzd;
    }
}
