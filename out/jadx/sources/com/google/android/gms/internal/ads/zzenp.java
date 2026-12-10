package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public final class zzenp implements zzeni {
    private final zzffm zza;
    private final zzchk zzb;
    private final Context zzc;
    private final zzenf zzd;
    private final zzfko zze;

    @Nullable
    private zzcsf zzf;

    public zzenp(zzchk zzchkVar, Context context, zzenf zzenfVar, zzffm zzffmVar) {
        this.zzb = zzchkVar;
        this.zzc = context;
        this.zzd = zzenfVar;
        this.zza = zzffmVar;
        this.zze = zzchkVar.zzz();
        zzffmVar.zzv(zzenfVar.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzeni
    public final boolean zza() {
        zzcsf zzcsfVar = this.zzf;
        return zzcsfVar != null && zzcsfVar.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzeni
    public final boolean zzb(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzeng zzengVar, zzenh zzenhVar) throws RemoteException {
        zzfkl zzfklVar;
        com.google.android.gms.ads.internal.zzv.zzq();
        if (com.google.android.gms.ads.internal.util.zzs.zzH(this.zzc) && zzmVar.zzs == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to load the ad because app ID is missing.");
            this.zzb.zzC().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzenk
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzf();
                }
            });
            return false;
        }
        if (str == null) {
            com.google.android.gms.ads.internal.util.client.zzm.zzg("Ad unit ID should not be null for NativeAdLoader.");
            this.zzb.zzC().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzenl
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzg();
                }
            });
            return false;
        }
        zzfgl.zza(this.zzc, zzmVar.zzf);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziz)).booleanValue() && zzmVar.zzf) {
            this.zzb.zzl().zzo(true);
        }
        int i3 = ((zzenj) zzengVar).zza;
        long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
        String strZza = zzdrv.PUBLIC_API_CALL.zza();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        Bundle bundleZza = zzdrx.zza(new Pair(strZza, lValueOf), new Pair(zzdrv.DYNAMITE_ENTER.zza(), lValueOf));
        zzffm zzffmVar = this.zza;
        zzffmVar.zzH(zzmVar);
        zzffmVar.zzA(bundleZza);
        zzffmVar.zzC(i3);
        Context context = this.zzc;
        zzffo zzffoVarZzJ = zzffmVar.zzJ();
        zzfka zzfkaVarZzb = zzfjz.zzb(context, zzfkk.zzf(zzffoVarZzJ), 8, zzmVar);
        com.google.android.gms.ads.internal.client.zzcm zzcmVar = zzffoVarZzJ.zzn;
        if (zzcmVar != null) {
            this.zzd.zzd().zzm(zzcmVar);
        }
        zzdhi zzdhiVarZzh = this.zzb.zzh();
        zzcvu zzcvuVar = new zzcvu();
        zzcvuVar.zze(this.zzc);
        zzcvuVar.zzi(zzffoVarZzJ);
        zzdhiVarZzh.zzf(zzcvuVar.zzj());
        zzdcd zzdcdVar = new zzdcd();
        zzdcdVar.zzk(this.zzd.zzd(), this.zzb.zzC());
        zzdhiVarZzh.zze(zzdcdVar.zzn());
        zzdhiVarZzh.zzd(this.zzd.zzc());
        zzdhiVarZzh.zzc(new zzcpa(null));
        zzdhj zzdhjVarZzg = zzdhiVarZzh.zzg();
        if (((Boolean) zzbeg.zzc.zze()).booleanValue()) {
            zzfkl zzfklVarZzf = zzdhjVarZzg.zzf();
            zzfklVarZzf.zzi(8);
            zzfklVarZzf.zzb(zzmVar.zzp);
            zzfklVarZzf.zzf(zzmVar.zzm);
            zzfklVar = zzfklVarZzf;
        } else {
            zzfklVar = null;
        }
        this.zzb.zzy().zzc(1);
        zzchk zzchkVar = this.zzb;
        zzges zzgesVarZzc = zzfin.zzc();
        ScheduledExecutorService scheduledExecutorServiceZzD = zzchkVar.zzD();
        zzcsy zzcsyVarZza = zzdhjVarZzg.zza();
        zzcsf zzcsfVar = new zzcsf(zzgesVarZzc, scheduledExecutorServiceZzD, zzcsyVarZza.zzi(zzcsyVarZza.zzj()));
        this.zzf = zzcsfVar;
        zzcsfVar.zze(new zzeno(this, zzenhVar, zzfklVar, zzfkaVarZzb, zzdhjVarZzg));
        return true;
    }

    final /* synthetic */ void zzf() {
        this.zzd.zza().zzdB(zzfgq.zzd(4, null, null));
    }

    final /* synthetic */ void zzg() {
        this.zzd.zza().zzdB(zzfgq.zzd(6, null, null));
    }
}
