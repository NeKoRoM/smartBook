package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzche {
    public final int zza;
    public final int zzb;
    private final int zzc;

    private zzche(int i3, int i4, int i5) {
        this.zzc = i3;
        this.zzb = i4;
        this.zza = i5;
    }

    public static zzche zza() {
        return new zzche(0, 0, 0);
    }

    public static zzche zzb(int i3, int i4) {
        return new zzche(1, i3, i4);
    }

    public static zzche zzc(com.google.android.gms.ads.internal.client.zzs zzsVar) {
        if (zzsVar.zzd) {
            return new zzche(3, 0, 0);
        }
        if (zzsVar.zzi) {
            return new zzche(2, 0, 0);
        }
        return zzsVar.zzh ? new zzche(0, 0, 0) : new zzche(1, zzsVar.zzf, zzsVar.zzc);
    }

    public static zzche zzd() {
        return new zzche(5, 0, 0);
    }

    public static zzche zze() {
        return new zzche(4, 0, 0);
    }

    public final boolean zzf() {
        return this.zzc == 0;
    }

    public final boolean zzg() {
        return this.zzc == 2;
    }

    public final boolean zzh() {
        return this.zzc == 5;
    }

    public final boolean zzi() {
        return this.zzc == 3;
    }

    public final boolean zzj() {
        return this.zzc == 4;
    }
}
