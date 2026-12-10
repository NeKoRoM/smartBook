package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes5.dex */
final class zzejx implements zzdgv {
    private final Context zza;
    private final zzdpn zzb;
    private final zzffo zzc;
    private final VersionInfoParcel zzd;
    private final zzfet zze;
    private final ListenableFuture zzf;
    private final zzcfk zzg;
    private final zzbju zzh;
    private final boolean zzi;
    private final zzeea zzj;
    private final zzdsh zzk;

    zzejx(Context context, zzdpn zzdpnVar, zzffo zzffoVar, VersionInfoParcel versionInfoParcel, zzfet zzfetVar, ListenableFuture listenableFuture, zzcfk zzcfkVar, zzbju zzbjuVar, boolean z2, zzeea zzeeaVar, zzdsh zzdshVar) {
        this.zza = context;
        this.zzb = zzdpnVar;
        this.zzc = zzffoVar;
        this.zzd = versionInfoParcel;
        this.zze = zzfetVar;
        this.zzf = listenableFuture;
        this.zzg = zzcfkVar;
        this.zzh = zzbjuVar;
        this.zzi = z2;
        this.zzj = zzeeaVar;
        this.zzk = zzdshVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:21:0x009a  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00be  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f5  */
    @Override // com.google.android.gms.internal.ads.zzdgv
    public final void zza(boolean z2, Context context, zzcwz zzcwzVar) {
        zzcfk zzcfkVar;
        zzcfk zzcfkVar2;
        boolean zZze;
        boolean z3;
        boolean zZzd;
        float fZza;
        zzdos zzdosVar = (zzdos) zzgei.zzq(this.zzf);
        try {
            zzfet zzfetVar = this.zze;
            if (this.zzg.zzaG()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaU)).booleanValue()) {
                    final zzcfk zzcfkVarZza = this.zzb.zza(this.zzc.zze, null, null);
                    zzbkj.zzb(zzcfkVarZza, zzdosVar.zzg());
                    final zzdpr zzdprVar = new zzdpr();
                    zzdprVar.zza(this.zza, zzcfkVarZza.zzF());
                    zzdosVar.zzl().zzi(zzcfkVarZza, true, this.zzi ? this.zzh : null, this.zzk.zza());
                    zzcfkVarZza.zzN().zzB(new zzcha() { // from class: com.google.android.gms.internal.ads.zzejv
                        @Override // com.google.android.gms.internal.ads.zzcha
                        public final void zza(boolean z4, int i3, String str, String str2) {
                            zzdprVar.zzb();
                            zzcfk zzcfkVar3 = zzcfkVarZza;
                            zzcfkVar3.zzab();
                            zzcfkVar3.zzN().zzr();
                        }
                    });
                    zzcfkVarZza.zzN().zzI(new zzchb() { // from class: com.google.android.gms.internal.ads.zzejw
                        @Override // com.google.android.gms.internal.ads.zzchb
                        public final void zza() {
                            zzcfkVarZza.zzaa();
                        }
                    });
                    zzfey zzfeyVar = zzfetVar.zzs;
                    zzcfkVarZza.zzae(zzfeyVar.zzb, zzfeyVar.zza, null);
                    zzcfkVar = zzcfkVarZza;
                } else {
                    zzcfkVar2 = this.zzg;
                }
                zzcfkVar.zzaq(true);
                if (this.zzi) {
                    zZze = this.zzh.zze(false);
                } else {
                    zZze = false;
                }
                com.google.android.gms.ads.internal.zzv.zzq();
                Context context2 = this.zza;
                z3 = this.zzi;
                boolean zZzI = com.google.android.gms.ads.internal.util.zzs.zzI(context2);
                if (z3) {
                    zZzd = this.zzh.zzd();
                } else {
                    zZzd = false;
                }
                if (this.zzi) {
                    fZza = this.zzh.zza();
                } else {
                    fZza = 0.0f;
                }
                zzfet zzfetVar2 = this.zze;
                com.google.android.gms.ads.internal.zzl zzlVar = new com.google.android.gms.ads.internal.zzl(zZze, zZzI, zZzd, fZza, -1, z2, zzfetVar2.zzO, zzfetVar2.zzP);
                if (zzcwzVar != null) {
                    zzcwzVar.zzf();
                }
                com.google.android.gms.ads.internal.zzv.zzj();
                zzdgk zzdgkVarZzh = zzdosVar.zzh();
                zzfet zzfetVar3 = this.zze;
                VersionInfoParcel versionInfoParcel = this.zzd;
                int i3 = zzfetVar3.zzQ;
                String str = zzfetVar3.zzB;
                zzfey zzfeyVar2 = zzfetVar3.zzs;
                String str2 = zzfeyVar2.zzb;
                String str3 = zzfeyVar2.zza;
                zzffo zzffoVar = this.zzc;
                com.google.android.gms.ads.internal.overlay.zzn.zza(context, new AdOverlayInfoParcel((com.google.android.gms.ads.internal.client.zza) null, zzdgkVarZzh, (com.google.android.gms.ads.internal.overlay.zzac) null, zzcfkVar, i3, versionInfoParcel, str, zzlVar, str2, str3, zzffoVar.zzf, zzcwzVar, zzfetVar3.zzai ? this.zzj : null), true);
            }
            zzcfkVar2 = this.zzg;
            zzcfkVar = zzcfkVar2;
            zzcfkVar.zzaq(true);
            if (this.zzi) {
                zZze = this.zzh.zze(false);
            } else {
                zZze = false;
            }
            com.google.android.gms.ads.internal.zzv.zzq();
            Context context3 = this.zza;
            z3 = this.zzi;
            boolean zZzI2 = com.google.android.gms.ads.internal.util.zzs.zzI(context3);
            if (z3) {
                zZzd = this.zzh.zzd();
            } else {
                zZzd = false;
            }
            if (this.zzi) {
                fZza = this.zzh.zza();
            } else {
                fZza = 0.0f;
            }
            zzfet zzfetVar4 = this.zze;
            com.google.android.gms.ads.internal.zzl zzlVar2 = new com.google.android.gms.ads.internal.zzl(zZze, zZzI2, zZzd, fZza, -1, z2, zzfetVar4.zzO, zzfetVar4.zzP);
            if (zzcwzVar != null) {
                zzcwzVar.zzf();
            }
            com.google.android.gms.ads.internal.zzv.zzj();
            zzdgk zzdgkVarZzh2 = zzdosVar.zzh();
            zzfet zzfetVar5 = this.zze;
            VersionInfoParcel versionInfoParcel2 = this.zzd;
            int i4 = zzfetVar5.zzQ;
            String str4 = zzfetVar5.zzB;
            zzfey zzfeyVar3 = zzfetVar5.zzs;
            String str5 = zzfeyVar3.zzb;
            String str6 = zzfeyVar3.zza;
            zzffo zzffoVar2 = this.zzc;
            if (zzfetVar5.zzai) {
            }
            com.google.android.gms.ads.internal.overlay.zzn.zza(context, new AdOverlayInfoParcel((com.google.android.gms.ads.internal.client.zza) null, zzdgkVarZzh2, (com.google.android.gms.ads.internal.overlay.zzac) null, zzcfkVar, i4, versionInfoParcel2, str4, zzlVar2, str5, str6, zzffoVar2.zzf, zzcwzVar, zzfetVar5.zzai ? this.zzj : null), true);
        } catch (zzcfw e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("", e3);
        }
    }
}
