package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
final class zzael implements zzaef {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    private zzael(int i3, int i4, int i5, int i6, int i7, int i8) {
        this.zza = i3;
        this.zzb = i5;
        this.zzc = i6;
        this.zzd = i7;
        this.zze = i8;
    }

    public static zzael zzb(zzed zzedVar) {
        int iZzi = zzedVar.zzi();
        zzedVar.zzM(12);
        int iZzi2 = zzedVar.zzi();
        int iZzi3 = zzedVar.zzi();
        int iZzi4 = zzedVar.zzi();
        zzedVar.zzM(4);
        int iZzi5 = zzedVar.zzi();
        int iZzi6 = zzedVar.zzi();
        zzedVar.zzM(8);
        return new zzael(iZzi, iZzi2, iZzi3, iZzi4, iZzi5, iZzi6);
    }

    @Override // com.google.android.gms.internal.ads.zzaef
    public final int zza() {
        return 1752331379;
    }
}
