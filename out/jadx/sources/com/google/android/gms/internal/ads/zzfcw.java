package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class zzfcw implements zzeni {
    private final Context zza;
    private final Executor zzb;
    private final zzchk zzc;
    private final zzems zzd;
    private final zzfdw zze;

    @Nullable
    private zzbdi zzf;
    private final zzfko zzg;
    private final zzffm zzh;
    private ListenableFuture zzi;

    public zzfcw(Context context, Executor executor, zzchk zzchkVar, zzems zzemsVar, zzfdw zzfdwVar, zzffm zzffmVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzchkVar;
        this.zzd = zzemsVar;
        this.zzh = zzffmVar;
        this.zze = zzfdwVar;
        this.zzg = zzchkVar.zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzeni
    public final boolean zza() {
        ListenableFuture listenableFuture = this.zzi;
        return (listenableFuture == null || listenableFuture.isDone()) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzeni
    public final boolean zzb(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzeng zzengVar, zzenh zzenhVar) {
        zzdgn zzdgnVarZzf;
        zzfkl zzfklVar;
        if (str == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzg("Ad unit ID should not be null for interstitial ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfcq
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzh();
                }
            });
            return false;
        }
        if (zza()) {
            return false;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziz)).booleanValue() && zzmVar.zzf) {
            this.zzc.zzl().zzo(true);
        }
        com.google.android.gms.ads.internal.client.zzs zzsVar = ((zzfcp) zzengVar).zza;
        Bundle bundleZza = zzdrx.zza(new Pair(zzdrv.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.zzz)), new Pair(zzdrv.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis())));
        zzffm zzffmVar = this.zzh;
        zzffmVar.zzt(str);
        zzffmVar.zzs(zzsVar);
        zzffmVar.zzH(zzmVar);
        zzffmVar.zzA(bundleZza);
        Context context = this.zza;
        zzffo zzffoVarZzJ = zzffmVar.zzJ();
        zzfka zzfkaVarZzb = zzfjz.zzb(context, zzfkk.zzf(zzffoVarZzJ), 4, zzmVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhQ)).booleanValue()) {
            zzdgm zzdgmVarZzg = this.zzc.zzg();
            zzcvu zzcvuVar = new zzcvu();
            zzcvuVar.zze(this.zza);
            zzcvuVar.zzi(zzffoVarZzJ);
            zzdgmVarZzg.zze(zzcvuVar.zzj());
            zzdcd zzdcdVar = new zzdcd();
            zzdcdVar.zzj(this.zzd, this.zzb);
            zzdcdVar.zzk(this.zzd, this.zzb);
            zzdgmVarZzg.zzd(zzdcdVar.zzn());
            zzdgmVarZzg.zzc(new zzelb(this.zzf));
            zzdgnVarZzf = zzdgmVarZzg.zzh();
        } else {
            zzdcd zzdcdVar2 = new zzdcd();
            zzfdw zzfdwVar = this.zze;
            if (zzfdwVar != null) {
                zzdcdVar2.zze(zzfdwVar, this.zzb);
                zzdcdVar2.zzf(this.zze, this.zzb);
                zzdcdVar2.zzb(this.zze, this.zzb);
            }
            zzdgm zzdgmVarZzg2 = this.zzc.zzg();
            zzcvu zzcvuVar2 = new zzcvu();
            zzcvuVar2.zze(this.zza);
            zzcvuVar2.zzi(zzffoVarZzJ);
            zzdgmVarZzg2.zze(zzcvuVar2.zzj());
            zzdcdVar2.zzj(this.zzd, this.zzb);
            zzdcdVar2.zze(this.zzd, this.zzb);
            zzdcdVar2.zzf(this.zzd, this.zzb);
            zzdcdVar2.zzb(this.zzd, this.zzb);
            zzdcdVar2.zza(this.zzd, this.zzb);
            zzdcdVar2.zzl(this.zzd, this.zzb);
            zzdcdVar2.zzk(this.zzd, this.zzb);
            zzdcdVar2.zzi(this.zzd, this.zzb);
            zzdcdVar2.zzc(this.zzd, this.zzb);
            zzdgmVarZzg2.zzd(zzdcdVar2.zzn());
            zzdgmVarZzg2.zzc(new zzelb(this.zzf));
            zzdgnVarZzf = zzdgmVarZzg2.zzh();
        }
        zzdgn zzdgnVar = zzdgnVarZzf;
        if (((Boolean) zzbeg.zzc.zze()).booleanValue()) {
            zzfkl zzfklVarZzf = zzdgnVar.zzf();
            zzfklVarZzf.zzi(4);
            zzfklVarZzf.zzb(zzmVar.zzp);
            zzfklVarZzf.zzf(zzmVar.zzm);
            zzfklVar = zzfklVarZzf;
        } else {
            zzfklVar = null;
        }
        zzcsy zzcsyVarZza = zzdgnVar.zza();
        ListenableFuture listenableFutureZzi = zzcsyVarZza.zzi(zzcsyVarZza.zzj());
        this.zzi = listenableFutureZzi;
        zzgei.zzr(listenableFutureZzi, new zzfcv(this, zzenhVar, zzfklVar, zzfkaVarZzb, zzdgnVar), this.zzb);
        return true;
    }

    final /* synthetic */ void zzh() {
        this.zzd.zzdB(zzfgq.zzd(6, null, null));
    }

    public final void zzi(zzbdi zzbdiVar) {
        this.zzf = zzbdiVar;
    }
}
