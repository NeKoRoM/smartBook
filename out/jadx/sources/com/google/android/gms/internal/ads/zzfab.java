package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzfab implements zzeni {
    protected final zzchk zza;
    private final Context zzb;
    private final Executor zzc;
    private final zzfar zzd;
    private final zzfck zze;
    private final VersionInfoParcel zzf;
    private final ViewGroup zzg;
    private final zzfko zzh;
    private final zzffm zzi;

    @Nullable
    private ListenableFuture zzj;

    protected zzfab(Context context, Executor executor, zzchk zzchkVar, zzfck zzfckVar, zzfar zzfarVar, zzffm zzffmVar, VersionInfoParcel versionInfoParcel) {
        this.zzb = context;
        this.zzc = executor;
        this.zza = zzchkVar;
        this.zze = zzfckVar;
        this.zzd = zzfarVar;
        this.zzi = zzffmVar;
        this.zzf = versionInfoParcel;
        this.zzg = new FrameLayout(context);
        this.zzh = zzchkVar.zzz();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized zzcvs zzm(zzfci zzfciVar) {
        zzezz zzezzVar = (zzezz) zzfciVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhP)).booleanValue()) {
            zzcpa zzcpaVar = new zzcpa(this.zzg);
            zzcvu zzcvuVar = new zzcvu();
            zzcvuVar.zze(this.zzb);
            zzcvuVar.zzi(zzezzVar.zza);
            zzcvw zzcvwVarZzj = zzcvuVar.zzj();
            zzdcd zzdcdVar = new zzdcd();
            zzdcdVar.zzc(this.zzd, this.zzc);
            zzdcdVar.zzl(this.zzd, this.zzc);
            return zze(zzcpaVar, zzcvwVarZzj, zzdcdVar.zzn());
        }
        zzfar zzfarVarZzi = zzfar.zzi(this.zzd);
        zzdcd zzdcdVar2 = new zzdcd();
        zzdcdVar2.zzb(zzfarVarZzi, this.zzc);
        zzdcdVar2.zzg(zzfarVarZzi, this.zzc);
        zzdcdVar2.zzh(zzfarVarZzi, this.zzc);
        zzdcdVar2.zzi(zzfarVarZzi, this.zzc);
        zzdcdVar2.zzc(zzfarVarZzi, this.zzc);
        zzdcdVar2.zzl(zzfarVarZzi, this.zzc);
        zzdcdVar2.zzm(zzfarVarZzi);
        zzcpa zzcpaVar2 = new zzcpa(this.zzg);
        zzcvu zzcvuVar2 = new zzcvu();
        zzcvuVar2.zze(this.zzb);
        zzcvuVar2.zzi(zzezzVar.zza);
        return zze(zzcpaVar2, zzcvuVar2.zzj(), zzdcdVar2.zzn());
    }

    @Override // com.google.android.gms.internal.ads.zzeni
    public final boolean zza() {
        ListenableFuture listenableFuture = this.zzj;
        return (listenableFuture == null || listenableFuture.isDone()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    @Override // com.google.android.gms.internal.ads.zzeni
    public final synchronized boolean zzb(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzeng zzengVar, zzenh zzenhVar) throws RemoteException {
        zzfkl zzfklVar;
        try {
            if (!zzmVar.zzb()) {
                boolean z2 = ((Boolean) zzbel.zzd.zze()).booleanValue() && ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkP)).booleanValue();
                if (this.zzf.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkQ)).intValue() || !z2) {
                    Preconditions.checkMainThread("loadAd must be called on the main UI thread.");
                }
            }
            if (str == null) {
                com.google.android.gms.ads.internal.util.client.zzm.zzg("Ad unit ID should not be null for app open ad.");
                this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzezv
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzk();
                    }
                });
                return false;
            }
            if (this.zzj != null) {
                return false;
            }
            if (((Boolean) zzbeg.zzc.zze()).booleanValue()) {
                zzfck zzfckVar = this.zze;
                if (zzfckVar.zzd() != null) {
                    zzfkl zzfklVarZzh = ((zzcon) zzfckVar.zzd()).zzh();
                    zzfklVarZzh.zzi(7);
                    zzfklVarZzh.zzb(zzmVar.zzp);
                    zzfklVarZzh.zzf(zzmVar.zzm);
                    zzfklVar = zzfklVarZzh;
                } else {
                    zzfklVar = null;
                }
            } else {
                zzfklVar = null;
            }
            zzfgl.zza(this.zzb, zzmVar.zzf);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziz)).booleanValue() && zzmVar.zzf) {
                this.zza.zzl().zzo(true);
            }
            Bundle bundleZza = zzdrx.zza(new Pair(zzdrv.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.zzz)), new Pair(zzdrv.DYNAMITE_ENTER.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis())));
            zzffm zzffmVar = this.zzi;
            zzffmVar.zzt(str);
            zzffmVar.zzs(com.google.android.gms.ads.internal.client.zzs.zzb());
            zzffmVar.zzH(zzmVar);
            zzffmVar.zzA(bundleZza);
            Context context = this.zzb;
            zzffo zzffoVarZzJ = zzffmVar.zzJ();
            zzfka zzfkaVarZzb = zzfjz.zzb(context, zzfkk.zzf(zzffoVarZzJ), 7, zzmVar);
            zzezz zzezzVar = new zzezz(null);
            zzezzVar.zza = zzffoVarZzJ;
            ListenableFuture listenableFutureZzc = this.zze.zzc(new zzfcl(zzezzVar, null), new zzfcj() { // from class: com.google.android.gms.internal.ads.zzezw
                @Override // com.google.android.gms.internal.ads.zzfcj
                public final zzcvs zza(zzfci zzfciVar) {
                    return this.zza.zzm(zzfciVar);
                }
            }, null);
            this.zzj = listenableFutureZzc;
            zzgei.zzr(listenableFutureZzc, new zzezy(this, zzenhVar, zzfklVar, zzfkaVarZzb, zzezzVar), this.zzc);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    protected abstract zzcvs zze(zzcpa zzcpaVar, zzcvw zzcvwVar, zzdcf zzdcfVar);

    final /* synthetic */ void zzk() {
        this.zzd.zzdB(zzfgq.zzd(6, null, null));
    }

    public final void zzl(com.google.android.gms.ads.internal.client.zzy zzyVar) {
        this.zzi.zzu(zzyVar);
    }
}
