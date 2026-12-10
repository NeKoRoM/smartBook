package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes14.dex */
final class zzhbp extends zzhbn {
    zzhbp() {
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    final /* bridge */ /* synthetic */ Object zza(Object obj) {
        zzgyx zzgyxVar = (zzgyx) obj;
        zzhbo zzhboVar = zzgyxVar.zzt;
        if (zzhboVar != zzhbo.zzc()) {
            return zzhboVar;
        }
        zzhbo zzhboVarZzf = zzhbo.zzf();
        zzgyxVar.zzt = zzhboVarZzf;
        return zzhboVarZzf;
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    final /* synthetic */ Object zzb() {
        return zzhbo.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    final /* synthetic */ Object zzc(Object obj) {
        zzhbo zzhboVar = (zzhbo) obj;
        zzhboVar.zzh();
        return zzhboVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    final /* bridge */ /* synthetic */ void zzd(Object obj, int i3, int i4) {
        ((zzhbo) obj).zzj((i3 << 3) | 5, Integer.valueOf(i4));
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    final /* bridge */ /* synthetic */ void zze(Object obj, int i3, long j3) {
        ((zzhbo) obj).zzj((i3 << 3) | 1, Long.valueOf(j3));
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    final /* bridge */ /* synthetic */ void zzf(Object obj, int i3, Object obj2) {
        ((zzhbo) obj).zzj((i3 << 3) | 3, (zzhbo) obj2);
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    final /* bridge */ /* synthetic */ void zzg(Object obj, int i3, zzgxp zzgxpVar) {
        ((zzhbo) obj).zzj((i3 << 3) | 2, zzgxpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    final /* bridge */ /* synthetic */ void zzh(Object obj, int i3, long j3) {
        ((zzhbo) obj).zzj(i3 << 3, Long.valueOf(j3));
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    final void zzi(Object obj) {
        ((zzgyx) obj).zzt.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzhbn
    final /* synthetic */ void zzj(Object obj, Object obj2) {
        ((zzgyx) obj).zzt = (zzhbo) obj2;
    }
}
