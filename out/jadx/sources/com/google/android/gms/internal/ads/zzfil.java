package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes14.dex */
public final class zzfil implements zzhfx {
    public static zzfil zza() {
        return zzfik.zza;
    }

    public static zzges zzc() {
        zzges zzgesVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfG)).booleanValue()) {
            zzgesVar = zzcaj.zzc;
        } else {
            zzgesVar = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfF)).booleanValue() ? zzcaj.zza : zzcaj.zze;
        }
        zzhgf.zzb(zzgesVar);
        return zzgesVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    public final /* synthetic */ Object zzb() {
        return zzc();
    }
}
