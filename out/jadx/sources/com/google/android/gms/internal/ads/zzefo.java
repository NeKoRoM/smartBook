package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes8.dex */
final class zzefo implements zzdgv {
    private final VersionInfoParcel zza;
    private final ListenableFuture zzb;
    private final zzfet zzc;
    private final zzcfk zzd;
    private final zzffo zze;
    private final zzbju zzf;
    private final boolean zzg;
    private final zzeea zzh;

    zzefo(VersionInfoParcel versionInfoParcel, ListenableFuture listenableFuture, zzfet zzfetVar, zzcfk zzcfkVar, zzffo zzffoVar, boolean z2, zzbju zzbjuVar, zzeea zzeeaVar) {
        this.zza = versionInfoParcel;
        this.zzb = listenableFuture;
        this.zzc = zzfetVar;
        this.zzd = zzcfkVar;
        this.zze = zzffoVar;
        this.zzg = z2;
        this.zzf = zzbjuVar;
        this.zzh = zzeeaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdgv
    public final void zza(boolean z2, Context context, zzcwz zzcwzVar) {
        int i3;
        zzcoo zzcooVar = (zzcoo) zzgei.zzq(this.zzb);
        this.zzd.zzaq(true);
        boolean zZze = this.zzg ? this.zzf.zze(true) : true;
        boolean z3 = this.zzg;
        com.google.android.gms.ads.internal.zzl zzlVar = new com.google.android.gms.ads.internal.zzl(zZze, true, z3 ? this.zzf.zzd() : false, z3 ? this.zzf.zza() : 0.0f, -1, z2, this.zzc.zzO, false);
        if (zzcwzVar != null) {
            zzcwzVar.zzf();
        }
        com.google.android.gms.ads.internal.zzv.zzj();
        zzdgk zzdgkVarZzg = zzcooVar.zzg();
        zzcfk zzcfkVar = this.zzd;
        int i4 = this.zzc.zzQ;
        if (i4 == -1) {
            com.google.android.gms.ads.internal.client.zzy zzyVar = this.zze.zzj;
            if (zzyVar != null) {
                int i5 = zzyVar.zza;
                if (i5 == 1) {
                    i3 = 7;
                } else if (i5 == 2) {
                    i3 = 6;
                }
            }
            com.google.android.gms.ads.internal.util.client.zzm.zze("Error setting app open orientation; no targeting orientation available.");
            i4 = this.zzc.zzQ;
            i3 = i4;
        } else {
            i3 = i4;
        }
        VersionInfoParcel versionInfoParcel = this.zza;
        zzfet zzfetVar = this.zzc;
        String str = zzfetVar.zzB;
        zzfey zzfeyVar = zzfetVar.zzs;
        com.google.android.gms.ads.internal.overlay.zzn.zza(context, new AdOverlayInfoParcel((com.google.android.gms.ads.internal.client.zza) null, zzdgkVarZzg, (com.google.android.gms.ads.internal.overlay.zzac) null, zzcfkVar, i3, versionInfoParcel, str, zzlVar, zzfeyVar.zzb, zzfeyVar.zza, this.zze.zzf, zzcwzVar, zzfetVar.zzai ? this.zzh : null), true);
    }
}
