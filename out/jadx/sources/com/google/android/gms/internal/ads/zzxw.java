package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzxw {
    public final int zza;
    public final zzbw zzb;
    public final int zzc;
    public final zzad zzd;

    public zzxw(int i3, zzbw zzbwVar, int i4) {
        this.zza = i3;
        this.zzb = zzbwVar;
        this.zzc = i4;
        this.zzd = zzbwVar.zzb(i4);
    }

    public abstract int zzb();

    public abstract boolean zzc(zzxw zzxwVar);
}
