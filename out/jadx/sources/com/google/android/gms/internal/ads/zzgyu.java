package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes9.dex */
final class zzgyu implements zzgyl {
    final int zza;
    final zzhca zzb;
    final boolean zzc;
    final boolean zzd;

    zzgyu(zzgzc zzgzcVar, int i3, zzhca zzhcaVar, boolean z2, boolean z3) {
        this.zza = i3;
        this.zzb = zzhcaVar;
        this.zzc = z2;
        this.zzd = z3;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.zza - ((zzgyu) obj).zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgyl
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgyl
    public final zzhca zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgyl
    public final zzhcb zzc() {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgyl
    public final boolean zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgyl
    public final boolean zze() {
        return this.zzc;
    }
}
