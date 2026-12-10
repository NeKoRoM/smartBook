package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes10.dex */
final class zzaid {
    public final int zza;
    public int zzb;
    public int zzc;
    public long zzd;
    private final boolean zze;
    private final zzed zzf;
    private final zzed zzg;
    private int zzh;
    private int zzi;

    public zzaid(zzed zzedVar, zzed zzedVar2, boolean z2) throws zzbh {
        this.zzg = zzedVar;
        this.zzf = zzedVar2;
        this.zze = z2;
        zzedVar2.zzL(12);
        this.zza = zzedVar2.zzp();
        zzedVar.zzL(12);
        this.zzi = zzedVar.zzp();
        zzacv.zzb(zzedVar.zzg() == 1, "first_chunk must be 1");
        this.zzb = -1;
    }

    public final boolean zza() {
        int i3 = this.zzb + 1;
        this.zzb = i3;
        if (i3 == this.zza) {
            return false;
        }
        this.zzd = this.zze ? this.zzf.zzw() : this.zzf.zzu();
        if (this.zzb == this.zzh) {
            this.zzc = this.zzg.zzp();
            this.zzg.zzM(4);
            int i4 = this.zzi - 1;
            this.zzi = i4;
            this.zzh = i4 > 0 ? (-1) + this.zzg.zzp() : -1;
        }
        return true;
    }
}
