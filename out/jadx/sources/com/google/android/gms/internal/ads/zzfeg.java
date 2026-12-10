package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class zzfeg implements zzeni {
    private final Context zza;
    private final Executor zzb;
    private final zzchk zzc;
    private final zzfdw zzd;
    private final zzfck zze;
    private final zzffg zzf;
    private final zzfko zzg;
    private final zzffm zzh;
    private ListenableFuture zzi;

    public zzfeg(Context context, Executor executor, zzchk zzchkVar, zzfck zzfckVar, zzfdw zzfdwVar, zzffm zzffmVar, zzffg zzffgVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzchkVar;
        this.zze = zzfckVar;
        this.zzd = zzfdwVar;
        this.zzh = zzffmVar;
        this.zzf = zzffgVar;
        this.zzg = zzchkVar.zzz();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzdov zzk(zzfci zzfciVar) {
        zzdov zzdovVarZzi = this.zzc.zzi();
        zzcvu zzcvuVar = new zzcvu();
        zzcvuVar.zze(this.zza);
        zzcvuVar.zzi(((zzfee) zzfciVar).zza);
        zzcvuVar.zzh(this.zzf);
        zzdovVarZzi.zzd(zzcvuVar.zzj());
        zzdovVarZzi.zzc(new zzdcd().zzn());
        return zzdovVarZzi;
    }

    @Override // com.google.android.gms.internal.ads.zzeni
    public final boolean zza() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005f  */
    @Override // com.google.android.gms.internal.ads.zzeni
    public final boolean zzb(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzeng zzengVar, zzenh zzenhVar) throws RemoteException {
        zzfkl zzfklVar;
        zzbwq zzbwqVar = new zzbwq(zzmVar, str);
        if (zzbwqVar.zzb == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzg("Ad unit ID should not be null for rewarded video ad.");
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfdz
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzi();
                }
            });
        } else {
            ListenableFuture listenableFuture = this.zzi;
            if (listenableFuture == null || listenableFuture.isDone()) {
                if (((Boolean) zzbeg.zzc.zze()).booleanValue()) {
                    zzfck zzfckVar = this.zze;
                    if (zzfckVar.zzd() != null) {
                        zzfkl zzfklVarZzh = ((zzdow) zzfckVar.zzd()).zzh();
                        zzfklVarZzh.zzi(5);
                        zzfklVarZzh.zzb(zzbwqVar.zza.zzp);
                        zzfklVarZzh.zzf(zzbwqVar.zza.zzm);
                        zzfklVar = zzfklVarZzh;
                    } else {
                        zzfklVar = null;
                    }
                } else {
                    zzfklVar = null;
                }
                zzfgl.zza(this.zza, zzbwqVar.zza.zzf);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziz)).booleanValue() && zzbwqVar.zza.zzf) {
                    this.zzc.zzl().zzo(true);
                }
                Bundle bundleZza = zzdrx.zza(new Pair(zzdrv.PUBLIC_API_CALL.zza(), Long.valueOf(zzbwqVar.zza.zzz)), new Pair(zzdrv.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis())));
                zzffm zzffmVar = this.zzh;
                zzffmVar.zzt(zzbwqVar.zzb);
                zzffmVar.zzs(com.google.android.gms.ads.internal.client.zzs.zzd());
                zzffmVar.zzH(zzbwqVar.zza);
                zzffmVar.zzA(bundleZza);
                Context context = this.zza;
                zzffo zzffoVarZzJ = zzffmVar.zzJ();
                zzfka zzfkaVarZzb = zzfjz.zzb(context, zzfkk.zzf(zzffoVarZzJ), 5, zzbwqVar.zza);
                zzfee zzfeeVar = new zzfee(null);
                zzfeeVar.zza = zzffoVarZzJ;
                ListenableFuture listenableFutureZzc = this.zze.zzc(new zzfcl(zzfeeVar, null), new zzfcj() { // from class: com.google.android.gms.internal.ads.zzfea
                    @Override // com.google.android.gms.internal.ads.zzfcj
                    public final zzcvs zza(zzfci zzfciVar) {
                        return this.zza.zzk(zzfciVar);
                    }
                }, null);
                this.zzi = listenableFutureZzc;
                zzgei.zzr(listenableFutureZzc, new zzfed(this, zzenhVar, zzfklVar, zzfkaVarZzb, zzfeeVar), this.zzb);
                return true;
            }
        }
        return false;
    }

    final /* synthetic */ void zzi() {
        this.zzd.zzdB(zzfgq.zzd(6, null, null));
    }

    final void zzj(int i3) {
        this.zzh.zzp().zza(i3);
    }
}
