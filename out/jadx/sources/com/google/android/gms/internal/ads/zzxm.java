package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes11.dex */
final class zzxm extends zzxw implements Comparable {
    private final int zze;
    private final int zzf;

    public zzxm(int i3, zzbw zzbwVar, int i4, zzxp zzxpVar, int i5) {
        super(i3, zzbwVar, i4);
        this.zze = zzlo.zza(i5, zzxpVar.zzN) ? 1 : 0;
        this.zzf = this.zzd.zza();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzxm zzxmVar) {
        return Integer.compare(this.zzf, zzxmVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzxw
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzxw
    public final /* bridge */ /* synthetic */ boolean zzc(zzxw zzxwVar) {
        return false;
    }
}
