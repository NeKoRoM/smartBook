package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes13.dex */
final class zzaek implements zzaef {
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzaek(int i3, int i4, int i5, int i6) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = i5;
    }

    public static zzaek zzb(zzed zzedVar) {
        int iZzi = zzedVar.zzi();
        zzedVar.zzM(8);
        int iZzi2 = zzedVar.zzi();
        int iZzi3 = zzedVar.zzi();
        zzedVar.zzM(4);
        int iZzi4 = zzedVar.zzi();
        zzedVar.zzM(12);
        return new zzaek(iZzi, iZzi2, iZzi3, iZzi4);
    }

    @Override // com.google.android.gms.internal.ads.zzaef
    public final int zza() {
        return 1751742049;
    }
}
